package com.example.email_generator.service;

import com.example.email_generator.dto.EmailRequest;
import com.example.email_generator.dto.EmailResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@Service
public class EmailService {

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public EmailResponse generateEmail(EmailRequest request) {
        long startTime = System.currentTimeMillis();

        // 1. Create the Prompt
        String userPrompt = "Write a " + request.getTone() + " email to " + request.getRecipient_name() +
                " about " + request.getPurpose() + ". Keep it professional and short.";

        // 2. Call Groq API
        String responseText = callGroqApi(userPrompt);

        long endTime = System.currentTimeMillis();
        return new EmailResponse(responseText, endTime - startTime);
    }

    private String callGroqApi(String prompt) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey); // Groq needs this header

            // Build Groq JSON Body
            // { "model": "llama3-8b-8192", "messages": [ { "role": "user", "content": "..."
            // } ] }
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "llama-3.3-70b-versatile"); // Using Llama 3 (Free & Fast)

            Map<String, String> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", prompt);

            List<Map<String, String>> messages = new ArrayList<>();
            messages.add(message);

            requestBody.put("messages", messages);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            // Execute Request
            ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, entity, Map.class);

            // Extract Response
            return extractText(response.getBody());

        } catch (Exception e) {
            return "Error generating email: " + e.getMessage();
        }
    }

    private String extractText(Map<String, Object> response) {
        try {
            // Path: choices[0] -> message -> content
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            Map<String, Object> firstChoice = choices.get(0);
            Map<String, Object> message = (Map<String, Object>) firstChoice.get("message");
            return (String) message.get("content");
        } catch (Exception e) {
            return "Error parsing AI response";
        }
    }
}