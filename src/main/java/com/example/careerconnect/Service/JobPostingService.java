package com.example.careerconnect.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Entity.Company;
import com.example.careerconnect.Repo.JobRepo;
import com.example.careerconnect.Repo.RecruiterProfileRepo;

@Service
public class JobPostingService {

    @Autowired
    private JobRepo jobRepository;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    public Job postJob(Job job, Long recruiterId) {

        RecruiterProfile recruiter = recruiterProfileRepo
                .findById(recruiterId)
                .orElseThrow(() ->
                    new RuntimeException("Recruiter profile not found"));

        Company company = recruiter.getCompany();

        if (company == null) {
            throw new RuntimeException(
                "Please create your company profile first");
        }

        job.setRecruiter(recruiter);
        job.setCompany(company);
        job.setStatus("OPEN");
        job.setPostedAt(LocalDateTime.now());

        return jobRepository.save(job);
    }
}

