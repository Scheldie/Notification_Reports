package com.example.notification.repository;

import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.entity.Sms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmsRepository
        extends JpaRepository<Sms, Long> {

    long countByStatus(NotificationStatusEnum status);
}