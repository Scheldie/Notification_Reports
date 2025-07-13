package com.example.notification.repository;

import com.example.notification.entity.NotificationStatus;
import com.example.notification.entity.SmsNotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SmsNotificationRepository
        extends JpaRepository<SmsNotificationEntity, Long> {

    long countByStatus(NotificationStatus status);
}