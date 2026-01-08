package com.example.email_generator.controller;

import com.example.email_generator.dto.EmailRequest;
import com.example.email_generator.dto.EmailResponse;
import com.example.email_generator.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*") // Helpful for testing
public class EmailController {

    @Autowired
    private EmailService emailService;

    // This creates the POST endpoint at: http://localhost:8080/api/email/generate
    @PostMapping("/generate")
    public EmailResponse generateEmail(@RequestBody EmailRequest request) {
        return emailService.generateEmail(request);
    }
}