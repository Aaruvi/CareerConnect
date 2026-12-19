package com.example.careerconnect.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careerconnect.Entity.Notification;

@Repository
public interface NotificationRepo extends JpaRepository<Notification, Long> {
}
