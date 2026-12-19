package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.RecruiterProfile;
import com.example.careerconnect.Entity.User;

import java.util.Optional;

@Repository
public interface RecruiterProfileRepo
        extends JpaRepository<RecruiterProfile, Long> {

    Optional<RecruiterProfile> findByUser(User user);
}

