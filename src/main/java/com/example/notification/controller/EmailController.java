package com.example.notification.controller;

import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.response.EmailMetricsResponse;
import com.example.notification.dto.response.EmailResponse;
import com.example.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications/email")
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/sent")
    public void sendEmail(@RequestBody EmailRequest notification) {
        System.out.println("Received: " + notification);
        emailService.sendAndSaveEmail(notification);
    }
    @GetMapping
    public ResponseEntity<Page<EmailResponse>> getEmailNotificationsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(emailService.getEmailNotificationsPaginated(page, size));
    }

    @GetMapping("/metrics")
    public ResponseEntity<EmailMetricsResponse> getEmailMetrics() {
        return ResponseEntity.ok(emailService.getEmailMetrics());
    }
}
