package com.EnglishApp.participant_service.handler.impl;

import com.EnglishApp.participant_service.domain.command.DetectImageCommand;
import com.EnglishApp.participant_service.dto.DetectedLabelDTO;
import com.EnglishApp.participant_service.domain.message.DetectImageFail;
import com.EnglishApp.participant_service.domain.message.DetectImageSuccess;
import com.EnglishApp.participant_service.client.PythonAiClient;
import com.EnglishApp.participant_service.dto.PythonDetectImageResponse;
import com.EnglishApp.participant_service.handler.ParticipantCommandHandler;
import io.eventuate.tram.commands.consumer.CommandHandlerReplyBuilder;
import io.eventuate.tram.commands.consumer.CommandMessage;
import io.eventuate.tram.messaging.common.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DetectImageCommandHandler implements ParticipantCommandHandler {
    private final PythonAiClient pythonAiClient;

    @Override
    public void register(io.eventuate.tram.commands.consumer.CommandHandlersBuilder builder) {
        builder.onMessage(DetectImageCommand.class, this::detectImage);
    }

    public Message detectImage(CommandMessage<DetectImageCommand> commandMessage) {
        DetectImageCommand command = commandMessage.getCommand();
        try {
            PythonDetectImageResponse response = pythonAiClient.detectImage(command.getImageUrl());
            List<DetectedLabelDTO> labels = response == null || response.labels() == null ? List.of() : response.labels();

            return CommandHandlerReplyBuilder.withSuccess(
                    DetectImageSuccess.builder()
                            .labels(labels)
                            .build()
            );
        } catch (Exception e) {
            log.error("Detect image command failed for userId={}, imageUrl={}", command.getUserId(), command.getImageUrl(), e);
            return CommandHandlerReplyBuilder.withFailure(
                    DetectImageFail.builder()
                            .errorCode("AI_DETECT_IMAGE_FAILED")
                            .message(e.getMessage())
                            .build()
            );
        }
    }
}
