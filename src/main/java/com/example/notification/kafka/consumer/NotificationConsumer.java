package com.example.notification.kafka.consumer;

import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.request.SmsRequest;
import com.example.notification.serviceImpl.EmailServiceImpl;
import com.example.notification.serviceImpl.SmsServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final EmailServiceImpl emailService;
    private final SmsServiceImpl smsService;
    private final ObjectMapper objectMapper;

    @Autowired
    public NotificationConsumer(EmailServiceImpl emailService,
                                SmsServiceImpl smsService,
                                ObjectMapper objectMapper) {
        this.emailService = emailService;
        this.smsService = smsService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "email-notifications")
    public void consumeEmailNotifications(String message) {
        try {
            EmailRequest notification = objectMapper.readValue(message, EmailRequest.class);
            emailService.sendAndSaveEmail(notification);
        } catch (Exception e) {
            System.err.println("Error processing email notification: " + e.getMessage());
        }
    }

    @KafkaListener(topics = "sms-notifications")
    public void consumeSmsNotifications(String message) {
        try {
            SmsRequest notification = objectMapper.readValue(message, SmsRequest.class);
            smsService.sendAndSaveSms(notification);
        } catch (Exception e) {
            System.err.println("Error processing SMS notification: {}" + e.getMessage());
        }
    }
}
