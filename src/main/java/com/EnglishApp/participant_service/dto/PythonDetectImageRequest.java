package com.EnglishApp.participant_service.dto;

public record PythonDetectImageRequest(
        String imageUrl,
        String imageBase64,
        String imageContentType,
        String imageFileName
) {
}
