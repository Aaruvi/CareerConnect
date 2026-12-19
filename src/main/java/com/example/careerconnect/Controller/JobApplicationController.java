package com.example.careerconnect.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Service.JobApplicationService;

@Controller
public class JobApplicationController {

    @Autowired
    private JobApplicationService applicationService;

    @Autowired
    private UserRepo userRepo;

    @PostMapping("/jobs/apply/{jobId}")
    public String applyForJob(
            @PathVariable Long jobId,
            Authentication authentication) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        try {
            applicationService.applyForJob(user, jobId);
            return "redirect:/jobs?applied";

        } catch (RuntimeException e) {

            if ("You have already applied for this job".equals(e.getMessage())) {
                return "redirect:/jobs?alreadyApplied";
            }

            throw e;
        }
    }
}

