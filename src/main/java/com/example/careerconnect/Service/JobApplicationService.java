
package com.example.careerconnect.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.mail.MailException;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.JobApplication;
import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Repo.JobApplicationRepo;
import com.example.careerconnect.Repo.JobRepo;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepo applicationRepo;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JobRepo jobRepo;

    public void applyForJob(User user, Long jobId) {

        Job job = jobRepo.findByJobIdAndStatus(jobId, "OPEN")
                .orElseThrow(() ->
                    new RuntimeException("Job not found or closed"));

        if (applicationRepo.findByUserAndJob(user, job).isPresent()) {
            throw new RuntimeException(
                "You have already applied for this job");
        }

        JobApplication application = new JobApplication();

        application.setUser(user);
        application.setJob(job);
        application.setAppliedAt(LocalDateTime.now());
        application.setApplicationStatus("PENDING");

        applicationRepo.save(application);

        try {
            emailService.sendEmail(
                user.getEmail(),
                "CareerConnect - Application Submitted",
                "Hello " + user.getFullName() + ",\n\n"
                + "Your job application has been submitted successfully.\n\n"
                + "Application Status: PENDING\n\n"
                + "Thank you for using CareerConnect!\n\n"
                + "Best Regards,\nCareerConnect Team"
            );

        } catch (MailException e) {
            System.out.println(
                "Email notification failed: " + e.getMessage());
        }
    }
}


