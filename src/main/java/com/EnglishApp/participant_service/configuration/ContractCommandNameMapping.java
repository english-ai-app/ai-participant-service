package com.EnglishApp.participant_service.configuration;

import com.EnglishApp.participant_service.domain.command.DetectImageCommand;
import io.eventuate.tram.commands.common.Command;
import io.eventuate.tram.commands.common.CommandNameMapping;

import java.util.Map;

public class ContractCommandNameMapping implements CommandNameMapping {
    private final Map<String, String> commandClasses = Map.of(
            DetectImageCommand.class.getSimpleName(), DetectImageCommand.class.getName()
    );

    @Override
    public String commandToExternalCommandType(Command command) {
        return command.getClass().getSimpleName();
    }

    @Override
    public String externalCommandTypeToCommandClassName(String commandType) {
        return commandClasses.getOrDefault(commandType, commandType);
    }
}
