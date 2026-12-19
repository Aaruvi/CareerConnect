package com.example.careerconnect.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.careerconnect.Service.EmailService;

@RestController
public class EmailTestController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test-email")
    public String testEmail(@RequestParam String to) {

        emailService.sendEmail(
            to,
            "CareerConnect Email Test",
            "Hello! Your CareerConnect email notification system is working successfully."
        );

        return "Test email sent successfully!";
    }
}

