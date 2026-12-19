package com.example.careerconnect.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Service.JobPostingService;

import com.example.careerconnect.Repo.RecruiterProfileRepo;
import com.example.careerconnect.Repo.UserRepo;

@Controller
public class JobPostingController {

    @Autowired
    private JobPostingService jobPostingService;

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    @GetMapping("/recruiter/post-job")
    public String showPostJobForm(Authentication authentication, Model model) {

        if (authentication == null ||
            authentication.getAuthorities().stream()
            .noneMatch(a -> a.getAuthority().equals("ROLE_RECRUITER"))) {
            return "redirect:/dashboard";
        }

        model.addAttribute("job", new Job());

        return "post-job";
    }

    @PostMapping("/recruiter/post-job")
    public String postJob(
            @ModelAttribute("job") Job job,
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo
                .findByUser(user)
                .orElseThrow(() -> new RuntimeException(
                        "Recruiter profile not found"));

        jobPostingService.postJob(job, recruiter.getRecruiterId());

        return "redirect:/recruiter/post-job?success";
    }
  
    
}

