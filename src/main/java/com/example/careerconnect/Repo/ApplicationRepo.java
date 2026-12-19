
package com.example.careerconnect.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Application;

@Repository
public interface ApplicationRepo extends JpaRepository<Application, Long> {

    List<Application> findByCandidate_ProfileId(Long profileId);

    List<Application> findByJob_JobId(Long jobId);

}


