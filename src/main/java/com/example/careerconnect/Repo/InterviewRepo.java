package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Interview;

@Repository
public interface InterviewRepo extends JpaRepository<Interview, Long> {
}
