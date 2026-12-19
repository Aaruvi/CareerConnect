package com.example.careerconnect.Repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Role;



@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {
	
	   Optional<Role> findByRoleName(String roleName);
}
