
package com.example.careerconnect.Controller;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.JobApplication;
import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Entity.CandidateProfile;

import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Service.EmailService;
import com.example.careerconnect.Repo.JobRepo;
import com.example.careerconnect.Repo.JobApplicationRepo;
import com.example.careerconnect.Repo.RecruiterProfileRepo;
import com.example.careerconnect.Repo.CandidateProfileRepo; 

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam; 

@Controller
public class RecruiterApplicantsController { 
	
	@Autowired
	private EmailService emailService;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JobRepo jobRepo;

    @Autowired
    private JobApplicationRepo applicationRepo;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    @Autowired
    private CandidateProfileRepo candidateProfileRepo;


    // View applicants for a recruiter's job
    @GetMapping("/recruiter/applicants/{jobId}")
    public String viewApplicants(
            @PathVariable Long jobId,
            Authentication authentication,
            Model model) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Job job = jobRepo.findByRecruiter_RecruiterIdAndJobId(
                recruiter.getRecruiterId(), jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        List<JobApplication> applications = applicationRepo.findByJob(job);

        Map<Long, CandidateProfile> candidateProfiles = new HashMap<>();

        for (JobApplication app : applications) {

            CandidateProfile profile = candidateProfileRepo
                    .findByUser(app.getUser())
                    .orElse(null);

            candidateProfiles.put(app.getUser().getUserId(), profile);
        }

        model.addAttribute("job", job);
        model.addAttribute("applications", applications);
        model.addAttribute("candidateProfiles", candidateProfiles);

        return "recruiter-applicants";
    }


    // Download candidate resume
    @GetMapping("/recruiter/resume/{userId}")
    public ResponseEntity<Resource> downloadCandidateResume(
            @PathVariable Long userId,
            Authentication authentication) throws IOException {

        User recruiterUser = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        RecruiterProfile recruiter = recruiterProfileRepo.findByUser(recruiterUser)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        CandidateProfile profile = candidateProfileRepo
                .findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Candidate profile not found"));

        boolean appliedToRecruitersJob = applicationRepo.findByUser(profile.getUser())
                .stream()
                .anyMatch(app -> app.getJob().getRecruiter()
                        .getRecruiterId().equals(recruiter.getRecruiterId()));

        if (!appliedToRecruitersJob || profile.getResumeName() == null
                || profile.getResumeName().isBlank()) {
            return ResponseEntity.notFound().build();
        }

        Path filePath = Paths.get("uploads/resumes")
                .resolve(profile.getResumeName())
                .normalize();

        Resource resource = new UrlResource(filePath.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"resume.pdf\"")
                .body(resource);
    }  
    


@PostMapping("/recruiter/application/update-status")
public String updateApplicationStatus(
        @RequestParam Long applicationId,
        @RequestParam Long jobId,
        @RequestParam String status,
        Authentication authentication) {

    User user = userRepo.findByEmail(authentication.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));

    RecruiterProfile recruiter = recruiterProfileRepo.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Recruiter not found"));

    Job job = jobRepo.findByRecruiter_RecruiterIdAndJobId(
            recruiter.getRecruiterId(), jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));

    JobApplication application = applicationRepo
            .findByApplicationIdAndJob(applicationId, job)
            .orElseThrow(() -> new RuntimeException("Application not found"));

    if (!List.of("PENDING", "SHORTLISTED", "REJECTED", "ACCEPTED")
            .contains(status)) {
        throw new IllegalArgumentException("Invalid application status");
    }

    String oldStatus = application.getApplicationStatus();

    application.setApplicationStatus(status);
    applicationRepo.save(application);

    // Send email only when the status actually changes
    if (!status.equals(oldStatus)
            && !status.equals("PENDING")) {

        try {
            User candidate = application.getUser(); 
            
            System.out.println("Sending status email...");
            System.out.println("Candidate email: " + candidate.getEmail());
            System.out.println("New status: " + status);

            emailService.sendApplicationStatusEmail(
                    candidate.getEmail(),
                    candidate.getFullName(),
                    job.getJobTitle(),
                    status
            ); 
            System.out.println("Status email sent successfully!");

        } catch (Exception e) {
            System.err.println(
                    "Application status email failed: " + e.getMessage());
        }
    }

    return "redirect:/recruiter/applicants/" + jobId;
}

}


