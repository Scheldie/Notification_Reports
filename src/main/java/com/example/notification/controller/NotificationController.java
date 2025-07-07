package com.example.notification.controller;

import com.example.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService service;

    @PostMapping
    public String sendNotification(@RequestBody String message) {
        service.processAndSendNotification(message);
        return "Notification sent!";
    }
}
