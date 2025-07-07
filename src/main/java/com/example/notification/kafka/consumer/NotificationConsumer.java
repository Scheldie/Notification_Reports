package com.example.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j // Lombok
public class NotificationConsumer {

    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void listen(String message) {
        log.info("Received Message: {}", message);
        // логика обработки уведомления
    }
}
