package com.EnglishApp.participant_service.client;

import com.EnglishApp.participant_service.domain.dto.PythonDetectImageRequest;
import com.EnglishApp.participant_service.domain.dto.PythonDetectImageResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class PythonAiClient {
    private final RestClient restClient;

    public PythonAiClient(RestClient.Builder restClientBuilder, @Value("${ai-service.base-url}") String baseUrl) {
        this.restClient = restClientBuilder
                .baseUrl(baseUrl)
                .requestFactory(new SimpleClientHttpRequestFactory())
                .build();
    }

    public PythonDetectImageResponse detectImage(PythonDetectImageRequest request) {
        log.info("python_ai_detect_image_request source={} fileName={} contentType={} base64Bytes={}",
                request.imageUrl() == null || request.imageUrl().isBlank() ? "base64" : "url",
                request.imageFileName(),
                request.imageContentType(),
                request.imageBase64() == null ? 0 : request.imageBase64().length());
        PythonDetectImageResponse response = restClient.post()
                .uri("/detect-image")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(PythonDetectImageResponse.class);
        log.info("python_ai_detect_image_response labelsCount={}",
                response == null || response.labels() == null ? 0 : response.labels().size());
        return response;
    }
}
