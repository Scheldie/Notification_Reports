package com.example.notification.controller;

import com.example.notification.dto.EmailNotification;
import com.example.notification.dto.SmsNotification;
import com.example.notification.service.EmailService;
import com.example.notification.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final EmailService emailService;
    private final SmsService smsService;

    public NotificationController(EmailService emailService, SmsService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;
    }

    @PostMapping("/email")
    public void sendEmail(@RequestBody EmailNotification notification) {
        System.out.println("Received: " + notification);
        emailService.sendAndSaveEmail(notification);
    }

    @PostMapping("/sms")
    public void sendSms(@RequestBody SmsNotification notification) {
        System.out.println("Received: " + notification);
        smsService.sendAndSaveSms(notification);
    }
}
