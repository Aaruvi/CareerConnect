package com.example.careerconnect.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Company;

@Repository

public interface CompanyRepo extends JpaRepository<Company, Long> {
}
