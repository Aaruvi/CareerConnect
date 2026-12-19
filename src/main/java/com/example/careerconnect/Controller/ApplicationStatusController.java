package com.example.careerconnect.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.JobApplication;
import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Repo.JobRepo;
import com.example.careerconnect.Repo.JobApplicationRepo;
import com.example.careerconnect.Repo.RecruiterProfileRepo;

@Controller
public class ApplicationStatusController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JobRepo jobRepo;

    @Autowired
    private JobApplicationRepo applicationRepo;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    @PostMapping("/recruiter/application/{applicationId}/status/{status}")
    public String updateApplicationStatus(
            @PathVariable Long applicationId,
            @PathVariable String status,
            Authentication authentication) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        JobApplication application = applicationRepo.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        Job job = application.getJob();

        if (!job.getRecruiter().getRecruiterId()
                .equals(recruiter.getRecruiterId())) {
            throw new RuntimeException("You are not authorized to update this application");
        }

        if (!status.equals("ACCEPTED") && !status.equals("REJECTED")) {
            throw new RuntimeException("Invalid application status");
        }

        application.setApplicationStatus(status);
        applicationRepo.save(application);

        return "redirect:/recruiter/applicants/" + job.getJobId();
    }
}

