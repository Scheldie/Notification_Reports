package com.example.notification.kafka.consumer;

import com.example.notification.dto.EmailNotification;
import com.example.notification.dto.SmsNotification;
import com.example.notification.service.EmailService;
import com.example.notification.service.SmsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final EmailService emailService;
    private final SmsService smsService;
    private final ObjectMapper objectMapper;

    @Autowired
    public NotificationConsumer(EmailService emailService,
                                SmsService smsService,
                                ObjectMapper objectMapper) {
        this.emailService = emailService;
        this.smsService = smsService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "email-notifications")
    public void consumeEmailNotifications(String message) {
        try {
            EmailNotification notification = objectMapper.readValue(message, EmailNotification.class);
            emailService.sendAndSaveEmail(notification);
        } catch (Exception e) {
            System.err.println("Error processing email notification: " + e.getMessage());
        }
    }

    @KafkaListener(topics = "sms-notifications")
    public void consumeSmsNotifications(String message) {
        try {
            SmsNotification notification = objectMapper.readValue(message, SmsNotification.class);
            smsService.sendAndSaveSms(notification);
        } catch (Exception e) {
            System.err.println("Error processing SMS notification: {}" + e.getMessage());
        }
    }
}
