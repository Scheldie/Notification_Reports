package com.example.notification.service;

import com.example.notification.dto.SmsNotification;
import com.example.notification.entity.SmsNotificationEntity;
import com.example.notification.entity.NotificationStatus;
import com.example.notification.repository.SmsNotificationRepository;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SmsService {
    private final SmsNotificationRepository repository;
    private final String fromNumber;

    @Transactional
    public void sendAndSaveSms(SmsNotification notification) {
        SmsNotificationEntity entity = new SmsNotificationEntity();
        entity.setPhoneNumber(notification.getTo());
        entity.setMessage(notification.getMessage());
        entity.setStatus(NotificationStatus.PENDING);

        try {
            Message message = Message.creator(
                    new PhoneNumber(notification.getTo()),
                    new PhoneNumber(fromNumber),
                    notification.getMessage()
            ).create();

            entity.setStatus(NotificationStatus.SENT);
            entity.setSentAt(LocalDateTime.now());
        } catch (Exception e) {
            entity.setStatus(NotificationStatus.FAILED);
            entity.setErrorMessage(e.getMessage());
            throw new RuntimeException("Failed to send SMS to " + notification.getTo(), e);
        } finally {
            repository.save(entity);
        }
    }
}
