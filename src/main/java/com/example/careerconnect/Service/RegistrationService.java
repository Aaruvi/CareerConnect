
package com.example.careerconnect.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.careerconnect.Entity.User;
import com.example.careerconnect.Entity.Role;
import com.example.careerconnect.Entity.Company;
import com.example.careerconnect.Entity.RecruiterProfile;

import com.example.careerconnect.Repo.UserRepo;
import com.example.careerconnect.Repo.RoleRepo;
import com.example.careerconnect.Repo.CompanyRepo;
import com.example.careerconnect.Repo.RecruiterProfileRepo;

@Service
public class RegistrationService {

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private RecruiterProfileRepo recruiterProfileRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public String registerUser(
            String fullName,
            String email,
            String password,
            String roleName,
            String companyName,
            String industry,
            String website,
            String companyLocation,
            String designation) {

        if (userRepository.findByEmail(email).isPresent()) {
            return "Email already registered!";
        }

        Role role = roleRepo.findByRoleName(roleName)
                .orElseThrow(() ->
                    new RuntimeException("Role not found: " + roleName));

        // Create user
        User user = new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        // Create company and recruiter profile
        if ("RECRUITER".equals(roleName)) {

            if (companyName == null || companyName.trim().isEmpty()
                    || designation == null || designation.trim().isEmpty()) {
                throw new RuntimeException(
                    "Company name and designation are required for recruiters.");
            }

            Company company = new Company();

            company.setCompanyName(companyName);
            company.setIndustry(industry);
            company.setWebsite(website);
            company.setLocation(companyLocation);

            companyRepo.save(company);

            RecruiterProfile recruiter = new RecruiterProfile();

            recruiter.setUser(user);
            recruiter.setCompany(company);
            recruiter.setDesignation(designation);

            recruiterProfileRepo.save(recruiter);
        }

        return "Registration successful!";
    }

    // Temporary compatibility method for the existing controller
    public String registerUser(
            String fullName,
            String email,
            String password,
            String roleName) {

        return registerUser(
                fullName, email, password, roleName,
                null, null, null, null, null);
    }
}
