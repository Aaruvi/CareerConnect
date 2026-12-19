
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
public class CandidateDashboardController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JobApplicationRepo applicationRepo;

    @GetMapping("/candidate/dashboard")
    public String candidateDashboard(
            Authentication authentication,
            Model model) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<JobApplication> applications = applicationRepo.findByUser(user);

        long totalApplications = applications.size();

        long acceptedApplications = applications.stream()
                .filter(app -> "ACCEPTED".equals(app.getApplicationStatus()))
                .count();

        long rejectedApplications = applications.stream()
                .filter(app -> "REJECTED".equals(app.getApplicationStatus()))
                .count();

        long pendingApplications = applications.stream()
                .filter(app -> "PENDING".equals(app.getApplicationStatus()))
                .count();

        // Application notifications
        List<JobApplication> notifications = applications.stream()
                .filter(app -> "ACCEPTED".equals(app.getApplicationStatus())
                        || "REJECTED".equals(app.getApplicationStatus()))
                .toList();

        model.addAttribute("candidateName", user.getFullName());

        model.addAttribute("totalApplications", totalApplications);
        model.addAttribute("acceptedApplications", acceptedApplications);
        model.addAttribute("rejectedApplications", rejectedApplications);
        model.addAttribute("pendingApplications", pendingApplications);

        model.addAttribute("notifications", notifications);

        return "candidate-dashboard";
    }
}

