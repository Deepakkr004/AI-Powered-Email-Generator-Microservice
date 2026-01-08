package com.example.email_generator.dto;

import lombok.Data;

@Data
public class EmailRequest {
    // These 3 fields are exactly what the assignment requires
    private String purpose;
    private String recipient_name;
    private String tone;
}