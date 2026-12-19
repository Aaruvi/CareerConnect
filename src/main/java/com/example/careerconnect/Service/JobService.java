package com.example.careerconnect.Service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.careerconnect.Entity.Job;
import com.example.careerconnect.Repo.JobRepo;



@Service
public class JobService {

    private final JobRepo jobRepo;

    public JobService(JobRepo jobRepository) {
        this.jobRepo = jobRepository;
    }

    // Display all jobs
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    // Display only open jobs
    public List<Job> getOpenJobs() {
        return jobRepo.findByStatus("OPEN");
    }

    // Search jobs by location
    public List<Job> searchJobsByLocation(String location) {
        return jobRepo.findByLocationContainingIgnoreCase(location);
    }

    // Add new job
    public Job saveJob(Job job) {
        return jobRepo.save(job);
    }

    // Find job by ID
    public Job getJobById(Long id) {
        return jobRepo.findById(id).orElse(null);
    }
}

