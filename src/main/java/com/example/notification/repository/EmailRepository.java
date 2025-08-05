package com.example.notification.repository;

import com.example.notification.entity.Email;
import com.example.notification.Enum.NotificationStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository
        extends JpaRepository<Email, Long> {

    long countByStatus(NotificationStatusEnum status);
}
