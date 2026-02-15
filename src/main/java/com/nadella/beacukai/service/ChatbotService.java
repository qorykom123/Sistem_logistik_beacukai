package com.nadella.beacukai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.List;
import java.util.Map;

@Service
public class ChatbotService {

    @Value("${mistral.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String ask(String question) {

        String url = "https://api.mistral.ai/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = Map.of(
                "model", "mistral-small",
                "messages", List.of(
                        Map.of("role", "system", "content",
                                "Kamu adalah Chatbot Bea Cukai Indonesia. Jawab seputar jalur pemeriksaan, impor, ekspor, dan dokumen kepabeanan."),
                        Map.of("role", "user", "content", question)
                )
        );

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);

        Map<String, Object> message =
                (Map<String, Object>) ((Map)
                        ((List) response.getBody().get("choices")).get(0))
                        .get("message");

        return message.get("content").toString();
    }
}
