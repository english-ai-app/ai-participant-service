package com.EnglishApp.participant_service.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetectedLabelDTO {
    private String label;
    private double confidence;
    private BoundingBoxDTO boundingBox;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BoundingBoxDTO {
        private double x;
        private double y;
        private double width;
        private double height;
    }
}
