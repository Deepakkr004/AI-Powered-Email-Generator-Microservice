package com.example.email_generator.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailResponse {
    private String generatedEmail;
    private long timeTakenMs; // This fulfills the "response time logs" requirement
}