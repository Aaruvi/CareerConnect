package com.example.careerconnect.Controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.careerconnect.Entity.CandidateProfile;
import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Repo.CandidateProfileRepo;
import com.example.careerconnect.Repo.UserRepo;  

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CandidateProfileController {

    @Autowired
    private CandidateProfileRepo profileRepo;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/candidate/profile")
    public String viewProfile(Authentication authentication, Model model) {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<CandidateProfile> profile =
                profileRepo.findByUser(user);

        CandidateProfile candidateProfile = profile.orElseGet(() -> {
            CandidateProfile newProfile = new CandidateProfile();
            newProfile.setUser(user);
            return newProfile;
        });

        model.addAttribute("candidateName", user.getFullName());
        model.addAttribute("profile", candidateProfile);

        return "candidate-profile";
    } 
    
    @GetMapping("/candidate/resume")
    public ResponseEntity<Resource> downloadResume(
            Authentication authentication) throws IOException {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        CandidateProfile profile = profileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        if (profile.getResumeName() == null || profile.getResumeName().isBlank()) {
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
                        "attachment; filename=\"" + profile.getResumeName() + "\"")
                .body(resource);
    }

    @PostMapping("/candidate/profile")
    public String saveProfile(
            @ModelAttribute("profile") CandidateProfile profile,
            @RequestParam("resumeFile") MultipartFile resumeFile,
            Authentication authentication) throws IOException {

        User user = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        CandidateProfile existingProfile = profileRepo.findByUser(user)
                .orElseGet(CandidateProfile::new);

        existingProfile.setUser(user);
        existingProfile.setPhone(profile.getPhone());
        existingProfile.setEducation(profile.getEducation());
        existingProfile.setSkills(profile.getSkills());

        if (!resumeFile.isEmpty()) {

            if (!resumeFile.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
                throw new RuntimeException("Only PDF files are allowed");
            }

            String uploadDir = "uploads/resumes/";

            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_"
                    + resumeFile.getOriginalFilename();

            Path filePath = Paths.get(uploadDir, fileName);

            Files.copy(resumeFile.getInputStream(), filePath);

            existingProfile.setResumeName(fileName);
        }

        profileRepo.save(existingProfile);

        return "redirect:/candidate/profile?success";
    }
}

