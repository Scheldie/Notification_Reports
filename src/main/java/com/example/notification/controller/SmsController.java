package com.example.notification.controller;

import com.example.notification.dto.request.SmsRequest;
import com.example.notification.dto.response.EmailResponse;
import com.example.notification.dto.response.SmsMetricsResponse;
import com.example.notification.dto.response.SmsResponse;
import com.example.notification.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications/sms")
public class SmsController {

    private final SmsService smsService;

    @PostMapping("/sent")
    public void sendSms(@RequestBody SmsRequest notification) {
        System.out.println("Received: " + notification);
        smsService.sendAndSaveSms(notification);
    }
    @GetMapping("/metrics")
    public ResponseEntity<SmsMetricsResponse> getSmsMetrics() {
        return ResponseEntity.ok(smsService.getSmsMetrics());
    }
    @GetMapping
    public ResponseEntity<Page<SmsResponse>> getSmsNotificationsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(smsService.getSmsNotificationsPaginated(page, size));
    }
}
