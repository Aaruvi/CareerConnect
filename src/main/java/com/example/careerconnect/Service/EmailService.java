
package com.example.careerconnect.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }

    // Send application status notification
    public void sendApplicationStatusEmail(
            String to, String candidateName,
            String jobTitle, String status) {

        String subject = "CareerConnect - Application Status Update";

        String body = "Hello " + candidateName + ",\n\n";

        body += "Your application status has been updated.\n\n";
        body += "Job Title: " + jobTitle + "\n";
        body += "Application Status: " + status + "\n\n";

        if ("SHORTLISTED".equals(status)) {
            body += "Congratulations! You have been shortlisted for this position.\n";
        } else if ("ACCEPTED".equals(status)) {
            body += "Congratulations! Your application has been accepted.\n";
        } else if ("REJECTED".equals(status)) {
            body += "Thank you for your interest. Unfortunately, your application was not selected.\n";
        }

        body += "\nThank you for using CareerConnect.\n";
        body += "\nBest Regards,\nCareerConnect Team";

        sendEmail(to, subject, body);
    }
}

