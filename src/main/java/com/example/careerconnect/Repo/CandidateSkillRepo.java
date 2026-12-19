package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.CandidateSkill;

@Repository
public interface CandidateSkillRepo extends JpaRepository<CandidateSkill, Long> {
}
