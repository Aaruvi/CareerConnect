
package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Job;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepo extends JpaRepository<Job, Long> {

    List<Job> findByStatus(String status);

    List<Job> findByLocationContainingIgnoreCase(String location);
    
    List<Job> findByRecruiter_RecruiterId(Long recruiterId); 
    

List<Job> findByJobTitleContainingIgnoreCaseAndStatus(
        String jobTitle, String status);

List<Job> findByLocationContainingIgnoreCaseAndStatus(
        String location, String status); 

Optional<Job> findByJobIdAndStatus(Long jobId, String status);


    Optional<Job> findByRecruiter_RecruiterIdAndJobId(
            Long recruiterId, Long jobId);

    List<Job> findByJobTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndStatus(
            String jobTitle, String location, String status);

}

