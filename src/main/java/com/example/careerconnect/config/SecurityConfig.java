
package com.example.careerconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UserDetailsService userDetailsService) throws Exception {

        http
            .userDetailsService(userDetailsService)

            .authorizeHttpRequests(auth -> auth 
            		.requestMatchers("/candidate/**").hasRole("CANDIDATE")
            		
            		.requestMatchers("/my-applications").hasRole("CANDIDATE")

                .requestMatchers(
                    "/login",
                    "/register",
                    "/test-email",
                    "/css/**",
                    "/js/**",
                    "/images/**" 
                ).permitAll()

                // Browse jobs and view job details
                .requestMatchers(HttpMethod.GET, "/jobs", "/jobs/*")
                .permitAll()

                // Only job seekers can apply
                .requestMatchers(HttpMethod.POST, "/jobs/apply/**")
                .hasRole("CANDIDATE")

                // Recruiter access
                .requestMatchers("/recruiter/**")
                .hasRole("RECRUITER")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
            	    .loginPage("/login")
            	    .usernameParameter("username")
            	    .passwordParameter("password")
            	    .successHandler((request, response, authentication) -> {

            	        boolean isRecruiter = authentication.getAuthorities()
            	                .stream()
            	                .anyMatch(authority ->
            	                    authority.getAuthority().equals("ROLE_RECRUITER"));

            	        if (isRecruiter) {
            	            response.sendRedirect("/dashboard");
            	        } else {
            	            response.sendRedirect("/candidate/dashboard");
            	        }
            	    })
            	    .permitAll()
            	)

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}




