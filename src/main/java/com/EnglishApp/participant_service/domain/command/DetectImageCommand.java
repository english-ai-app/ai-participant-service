package com.EnglishApp.participant_service.domain.command;

import io.eventuate.tram.commands.common.Command;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetectImageCommand implements Command {
    private Long userId;
    private String imageUrl;
    private String imageBase64;
    private String imageContentType;
    private String imageFileName;
}
