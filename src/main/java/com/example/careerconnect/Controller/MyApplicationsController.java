package com.example.careerconnect.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.JobApplication;
import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Repo.JobApplicationRepo;

@Controller
public class MyApplicationsController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JobApplicationRepo applicationRepo;

    @GetMapping("/my-applications")
    public String myApplications(Authentication authentication, Model model) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<JobApplication> applications = applicationRepo.findByUser(user);

        model.addAttribute("applications", applications);

        return "my-applications";
    }
}

