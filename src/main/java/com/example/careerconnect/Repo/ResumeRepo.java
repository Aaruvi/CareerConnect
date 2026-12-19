package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Resume;

@Repository
public interface ResumeRepo extends JpaRepository<Resume, Long> {
}
