package com.EnglishApp.participant_service.handler;

import io.eventuate.tram.commands.consumer.CommandHandlersBuilder;

public interface ParticipantCommandHandler {
    void register(CommandHandlersBuilder builder);
}
