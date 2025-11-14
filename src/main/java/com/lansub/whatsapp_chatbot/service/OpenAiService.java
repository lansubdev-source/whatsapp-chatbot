package com.lansub.whatsapp_chatbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OpenAiService {

    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";

    @Value("${openai.api.key}")
    private String openAiApiKey;

    private final Map<String, List<Map<String, String>>> chatHistories = new ConcurrentHashMap<>();

    public String getReply(String userMessage, String userId) {

        RestTemplate restTemplate = new RestTemplate();
        chatHistories.putIfAbsent(userId, new ArrayList<>());

        List<Map<String, String>> messages = chatHistories.get(userId);

        if (messages.isEmpty()) {
            messages.add(Map.of(
                    "role", "system",
                    "content", """
                    You are the virtual receptionist for Glow & Shine Beauty Parlor.
                    Services offered:
                    - Facial: ₹2000
                    - Hair Styling: ₹500
                    - Hair Coloring: ₹1000
                    - Makeup: ₹1500
                    Phone: 9876543210
                    Address: Royakottai Main Road
                    Email: contact@glowandshine.com
                    Help users with information and take booking details like name, date, and time.
                    If user provides valid details, confirm booking politely.
                    Do not reveal that you're an AI.
                    """
            ));
        }

        messages.add(Map.of("role", "user", "content", userMessage));

        Map<String, Object> requestBody = Map.of(
                "model", "gpt-4o-mini",
                "messages", messages
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(OPENAI_API_URL, request, Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    String reply = message.get("content").toString().trim();

                    messages.add(Map.of("role", "assistant", "content", reply));
                    return reply;
                }
            }
        } catch (Exception e) {
            System.err.println("OpenAI API Error: " + e.getMessage());
        }

        return "Sorry, I'm currently unable to respond. Please try again later.";
    }
}