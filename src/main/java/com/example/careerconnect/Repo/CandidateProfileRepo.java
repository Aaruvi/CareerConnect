
package com.example.careerconnect.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.CandidateProfile;
import com.example.careerconnect.Entity.User;

@Repository
public interface CandidateProfileRepo extends JpaRepository<CandidateProfile, Long> {

    Optional<CandidateProfile> findByUser(User user);

    Optional<CandidateProfile> findByUser_UserId(Long userId);
}

