package com.EnglishApp.participant_service.configuration;

import com.EnglishApp.participant_service.handler.ParticipantCommandHandler;
import io.eventuate.tram.commands.common.CommandNameMapping;
import io.eventuate.tram.commands.consumer.CommandDispatcher;
import io.eventuate.tram.commands.consumer.CommandDispatcherFactory;
import io.eventuate.tram.commands.consumer.CommandHandlers;
import io.eventuate.tram.commands.consumer.CommandHandlersBuilder;
import io.eventuate.tram.consumer.common.DuplicateMessageDetector;
import io.eventuate.tram.consumer.common.NoopDuplicateMessageDetector;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Configuration
public class AiParticipantConfiguration {
    public static final String AI_CHANNEL = "ai-participant-service";

    @Bean
    public DuplicateMessageDetector duplicateMessageDetector() {
        return new NoopDuplicateMessageDetector();
    }

    @Bean
    @Primary
    public CommandNameMapping commandNameMapping() {
        return new ContractCommandNameMapping();
    }

    @Bean
    public CommandHandlers aiCommandHandlers(List<ParticipantCommandHandler> participantCommandHandlers) {
        CommandHandlersBuilder builder = CommandHandlersBuilder.fromChannel(AI_CHANNEL);
        participantCommandHandlers.forEach(handler -> handler.register(builder));
        return builder.build();
    }

    @Bean
    public CommandDispatcher aiCommandDispatcher(CommandDispatcherFactory commandDispatcherFactory, CommandHandlers aiCommandHandlers) {
        return commandDispatcherFactory.make("aiParticipantCommandDispatcher", aiCommandHandlers);
    }
}
