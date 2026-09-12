package com.EnglishApp.participant_service.domain.dto;

public record PythonDetectImageRequest(
        String imageUrl,
        String imageBase64,
        String imageContentType,
        String imageFileName
) {
}
