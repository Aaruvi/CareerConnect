package com.example.careerconnect.Repo;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.JobApplication;
import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.Job;

@Repository
public interface JobApplicationRepo
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUser(User user);

    List<JobApplication> findByJob(Job job);

    Optional<JobApplication> findByUserAndJob(User user, Job job); 
    
    Optional<JobApplication> findByApplicationIdAndJob(
            Long applicationId, Job job);
}

