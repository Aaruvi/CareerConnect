package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Skill;

@Repository
public interface SkillRepo extends JpaRepository<Skill, Long> {
}
