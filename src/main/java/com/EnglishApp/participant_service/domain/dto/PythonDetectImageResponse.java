package com.EnglishApp.participant_service.domain.dto;

import java.util.List;

public record PythonDetectImageResponse(List<DetectedLabelDTO> labels) {
}
