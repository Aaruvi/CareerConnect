package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.SavedJob;

@Repository
public interface SavedJobRepo extends JpaRepository<SavedJob, Long> {
}
