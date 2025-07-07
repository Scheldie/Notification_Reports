package com.example.notification.service;

import com.example.notification.kafka.producer.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationProducer producer;

    public void processAndSendNotification(String message) {
        // Логика обработки
        producer.sendMessage("notifications", "Processed: " + message);
    }
}
