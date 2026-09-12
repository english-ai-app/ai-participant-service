package com.EnglishApp.participant_service.domain.message;

import com.EnglishApp.participant_service.domain.dto.DetectedLabelDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetectImageSuccess implements Serializable {
    private List<DetectedLabelDTO> labels;
}
