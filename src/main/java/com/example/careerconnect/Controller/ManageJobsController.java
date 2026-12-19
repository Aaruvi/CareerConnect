package com.example.careerconnect.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Repo.RecruiterProfileRepo;
import com.example.careerconnect.Repo.JobApplicationRepo;
import com.example.careerconnect.Repo.JobRepo;

@Controller
public class ManageJobsController { 
	
	@Autowired
	private JobApplicationRepo jobApplicationRepo;

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    @Autowired
    private JobRepo jobRepo;

    @GetMapping("/recruiter/manage-jobs")
    public String manageJobs(Authentication authentication, Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        model.addAttribute("jobs",
                jobRepo.findByRecruiter_RecruiterId(recruiter.getRecruiterId()));

        return "manage-jobs";
    }
    

    @PostMapping("/recruiter/delete-job/{jobId}")
    public String deleteJob(
            @PathVariable Long jobId,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Job job = jobRepo.findByRecruiter_RecruiterIdAndJobId(
                recruiter.getRecruiterId(), jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // Check whether candidates have applied
        if (!jobApplicationRepo.findByJob(job).isEmpty()) {
            return "redirect:/recruiter/manage-jobs?hasApplications";
        }

        jobRepo.delete(job);

        return "redirect:/recruiter/manage-jobs?deleted";
    }

    @PostMapping("/recruiter/close-job/{jobId}")
    public String closeJob(
            @PathVariable Long jobId,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Job job = jobRepo.findByRecruiter_RecruiterIdAndJobId(
                recruiter.getRecruiterId(), jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setStatus("CLOSED");
        jobRepo.save(job);

        return "redirect:/recruiter/manage-jobs?updated";
    } 
    

    @GetMapping("/recruiter/edit-job/{jobId}")
    public String showEditJob(
            @PathVariable Long jobId,
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Job job = jobRepo.findByRecruiter_RecruiterIdAndJobId(
                recruiter.getRecruiterId(), jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        model.addAttribute("job", job);

        return "edit-job";
    }

    @PostMapping("/recruiter/edit-job/{jobId}")
    public String updateJob(
            @PathVariable Long jobId,
            @ModelAttribute("job") Job updatedJob,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Job existingJob = jobRepo.findByRecruiter_RecruiterIdAndJobId(
                recruiter.getRecruiterId(), jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        existingJob.setJobTitle(updatedJob.getJobTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setJobType(updatedJob.getJobType());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setExperienceRequired(updatedJob.getExperienceRequired());

        jobRepo.save(existingJob);

        return "redirect:/recruiter/manage-jobs?updated";
    }


}

