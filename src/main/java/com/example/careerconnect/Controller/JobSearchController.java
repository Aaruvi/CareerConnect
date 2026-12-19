
package com.example.careerconnect.Controller;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Repo.JobRepo;

@Controller
public class JobSearchController {

    @Autowired
    private JobRepo jobRepo;

    @GetMapping("/jobs")
    public String browseJobs(
            @RequestParam(required = false) String jobTitle,
            @RequestParam(required = false) String location,
            Model model) {

        if (jobTitle == null) {
            jobTitle = "";
        }

        if (location == null) {
            location = "";
        }

        if (!jobTitle.isEmpty() && !location.isEmpty()) {
            model.addAttribute("jobs",
                jobRepo.findByJobTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndStatus(
                    jobTitle, location, "OPEN"));
        } else if (!jobTitle.isEmpty()) {
            model.addAttribute("jobs",
                jobRepo.findByJobTitleContainingIgnoreCaseAndStatus(
                    jobTitle, "OPEN"));
        } else if (!location.isEmpty()) {
            model.addAttribute("jobs",
                jobRepo.findByLocationContainingIgnoreCaseAndStatus(
                    location, "OPEN"));
        } else {
            model.addAttribute("jobs", jobRepo.findByStatus("OPEN"));
        }

        model.addAttribute("jobTitle", jobTitle);
        model.addAttribute("location", location);

        return "jobs";
    }  
    
    @GetMapping("/jobs/details/{jobId}")
    public String viewJobDetails(
            @PathVariable Long jobId,
            Model model) {

        Job job = jobRepo.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!"OPEN".equals(job.getStatus())) {
            return "redirect:/jobs";
        }

        model.addAttribute("job", job);

        return "job-details";
    }
}


