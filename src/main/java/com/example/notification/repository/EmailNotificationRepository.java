package com.example.notification.repository;

import com.example.notification.entity.EmailNotificationEntity;
import com.example.notification.entity.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailNotificationRepository extends JpaRepository<EmailNotificationEntity, Long> {
    long countByStatus(NotificationStatus status);
}
