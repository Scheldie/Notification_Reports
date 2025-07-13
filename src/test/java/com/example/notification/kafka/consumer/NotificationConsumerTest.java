package com.example.notification.kafka.consumer;

import com.example.notification.NotificationApplication;
import com.example.notification.dto.EmailNotification;
import com.example.notification.dto.SmsNotification;
import com.example.notification.repository.EmailNotificationRepository;
import com.example.notification.repository.SmsNotificationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.util.concurrent.TimeUnit;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = NotificationApplication.class)
@Testcontainers
@ActiveProfiles("test")
class NotificationConsumerTest {

    @Container
    private static final KafkaContainer kafka = new KafkaContainer(
            DockerImageName.parse("confluentinc/cp-kafka:latest"));

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmailNotificationRepository emailRepository;

    @Autowired
    private SmsNotificationRepository smsRepository;

    @Test
    void consumeEmailNotification_Success() throws Exception {
        EmailNotification notification = new EmailNotification();
        notification.setTo("test@example.com");
        notification.setSubject("Test Subject");
        notification.setBody("Test Body");

        kafkaTemplate.send("email-notifications", objectMapper.writeValueAsString(notification));

        await().atMost(10, TimeUnit.SECONDS).untilAsserted(() -> {
            assertEquals(1, emailRepository.count());
        });
    }

    @Test
    void consumeSmsNotification_Success() throws Exception {
        SmsNotification notification = new SmsNotification();
        notification.setTo("+79123456789");
        notification.setMessage("Test SMS");

        kafkaTemplate.send("sms-notifications", objectMapper.writeValueAsString(notification));

        await().atMost(10, TimeUnit.SECONDS).untilAsserted(() -> {
            assertEquals(1, smsRepository.count());
        });
    }
}
