package com.example.careerconnect.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Repo.JobRepo;

@Controller
public class JobDetailsController {

    @Autowired
    private JobRepo jobRepo;

    @GetMapping("/jobs/{jobId}")
    public String viewJobDetails(
            @PathVariable Long jobId,
            Model model) {

        Job job = jobRepo.findByJobIdAndStatus(jobId, "OPEN")
                .orElseThrow(() ->
                    new RuntimeException("Job not found"));

        model.addAttribute("job", job);

        return "job-details";
    }
}

