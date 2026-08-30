package com.EnglishApp.participant_service.client;

import com.EnglishApp.participant_service.dto.PythonDetectImageRequest;
import com.EnglishApp.participant_service.dto.PythonDetectImageResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PythonAiClient {
    private final RestClient restClient;

    public PythonAiClient(RestClient.Builder restClientBuilder, @Value("${ai-service.base-url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    public PythonDetectImageResponse detectImage(String imageUrl) {
        return restClient.post()
                .uri("/detect-image")
                .body(new PythonDetectImageRequest(imageUrl))
                .retrieve()
                .body(PythonDetectImageResponse.class);
    }
}
