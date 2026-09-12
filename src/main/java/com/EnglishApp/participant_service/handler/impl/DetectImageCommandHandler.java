package com.EnglishApp.participant_service.handler.impl;

import com.EnglishApp.participant_service.domain.command.DetectImageCommand;
import com.EnglishApp.participant_service.domain.message.DetectImageFail;
import com.EnglishApp.participant_service.domain.message.DetectImageSuccess;
import com.EnglishApp.participant_service.domain.dto.DetectedLabelDTO;
import com.EnglishApp.participant_service.client.PythonAiClient;
import com.EnglishApp.participant_service.domain.dto.PythonDetectImageRequest;
import com.EnglishApp.participant_service.domain.dto.PythonDetectImageResponse;
import com.EnglishApp.participant_service.handler.ParticipantCommandHandler;
import io.eventuate.tram.commands.consumer.CommandHandlerReplyBuilder;
import io.eventuate.tram.commands.consumer.CommandMessage;
import io.eventuate.tram.commands.common.ReplyMessageHeaders;
import io.eventuate.tram.messaging.common.Message;
import io.eventuate.tram.messaging.producer.MessageBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DetectImageCommandHandler implements ParticipantCommandHandler {
    private static final String ORCHESTRATOR_SUCCESS_REPLY_TYPE = "com.EnglishApp.orchestrator.domain.message.AI.DetectImageSuccess";
    private static final String ORCHESTRATOR_FAILURE_REPLY_TYPE = "com.EnglishApp.orchestrator.domain.message.AI.DetectImageFail";

    private final PythonAiClient pythonAiClient;

    @Override
    public void register(io.eventuate.tram.commands.consumer.CommandHandlersBuilder builder) {
        builder.onMessage(DetectImageCommand.class, this::detectImage);
    }

    public Message detectImage(CommandMessage<DetectImageCommand> commandMessage) {
        DetectImageCommand command = commandMessage.getCommand();
        try {
            log.info("ai_participant_detect_image_command userId={} source={} fileName={} contentType={} base64Bytes={}",
                    command.getUserId(),
                    command.getImageUrl() == null || command.getImageUrl().isBlank() ? "base64" : "url",
                    command.getImageFileName(),
                    command.getImageContentType(),
                    command.getImageBase64() == null ? 0 : command.getImageBase64().length());
            PythonDetectImageResponse response = pythonAiClient.detectImage(new PythonDetectImageRequest(
                    command.getImageUrl(),
                    command.getImageBase64(),
                    command.getImageContentType(),
                    command.getImageFileName()
            ));
            List<DetectedLabelDTO> labels = response == null || response.labels() == null ? List.of() : response.labels();

            log.info("ai_participant_detect_image_success userId={} labelsCount={} labels={}",
                    command.getUserId(), labels.size(), labels);
            return withReplyType(CommandHandlerReplyBuilder.withSuccess(
                    DetectImageSuccess.builder()
                            .labels(labels)
                            .build()
            ), ORCHESTRATOR_SUCCESS_REPLY_TYPE);
        } catch (Exception e) {
            log.error("Detect image command failed for userId={}, imageUrl={}", command.getUserId(), command.getImageUrl(), e);
            return withReplyType(CommandHandlerReplyBuilder.withFailure(
                    DetectImageFail.builder()
                            .errorCode("AI_DETECT_IMAGE_FAILED")
                            .message(e.getMessage())
                            .build()
            ), ORCHESTRATOR_FAILURE_REPLY_TYPE);
        }
    }

    private Message withReplyType(Message message, String replyType) {
        return MessageBuilder.withMessage(message)
                .withHeader(ReplyMessageHeaders.REPLY_TYPE, replyType)
                .build();
    }
}
