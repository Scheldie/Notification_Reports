package com.example.notification.controller;

import com.example.notification.entity.NotificationStatus;
import com.example.notification.repository.EmailNotificationRepository;
import com.example.notification.repository.SmsNotificationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/metrics")
public class NotificationMetricsController {

    private final EmailNotificationRepository emailRepository;
    private final SmsNotificationRepository smsRepository;

    public NotificationMetricsController(EmailNotificationRepository emailRepository,
                                         SmsNotificationRepository smsRepository) {
        this.emailRepository = emailRepository;
        this.smsRepository = smsRepository;
    }

    @GetMapping("/email")
    public Map<String, Object> getEmailMetrics() {
        long total = emailRepository.count();
        long sent = emailRepository.countByStatus(NotificationStatus.valueOf("SENT"));
        long failed = emailRepository.countByStatus(NotificationStatus.valueOf("FAILED"));

        return Map.of(
                "totalEmails", total,
                "sentEmails", sent,
                "failedEmails", failed,
                "successRate", total > 0 ? (double) sent / total * 100 : 0
        );
    }

    @GetMapping("/sms")
    public Map<String, Object> getSmsMetrics() {
        long total = smsRepository.count();
        long sent = smsRepository.countByStatus(NotificationStatus.valueOf("SENT"));
        long failed = smsRepository.countByStatus(NotificationStatus.valueOf("FAILED"));

        return Map.of(
                "totalSms", total,
                "sentSms", sent,
                "failedSms", failed,
                "successRate", total > 0 ? (double) sent / total * 100 : 0
        );
    }
}
