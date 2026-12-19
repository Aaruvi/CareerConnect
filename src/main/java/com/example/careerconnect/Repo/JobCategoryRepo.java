package com.example.careerconnect.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.JobCategory;

@Repository
public interface JobCategoryRepo extends JpaRepository<JobCategory, Long> {
}
