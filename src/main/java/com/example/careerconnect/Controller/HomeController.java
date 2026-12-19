package com.example.careerconnect.Controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.careerconnect.Service.JobService;



@Controller
public class HomeController {

    private final JobService jobService;

    public HomeController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("jobs", jobService.getOpenJobs());

        return "home";
    }
}

