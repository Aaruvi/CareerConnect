package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.JobSkill;

@Repository
public interface JobSkillRepo extends JpaRepository<JobSkill, Long> {
}
