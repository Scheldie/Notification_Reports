package com.example.notification.kafka.consumer;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.dto.events.ReportMessage;
import com.example.notification.dto.events.ReviewMessage;
import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.request.SmsRequest;
import com.example.notification.service.ReportService;
import com.example.notification.service.ReviewService;
import com.example.notification.serviceImpl.EmailServiceImpl;
import com.example.notification.serviceImpl.SmsServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@RequiredArgsConstructor
@Slf4j
@Service
public class NotificationConsumer {

    @Value("${kafka.partition.report.create}")
    private int reportPartitionCreate;

    @Value("${kafka.partition.report.update}")
    private int reportPartitionUpdate;

    @Value("${kafka.partition.review.create}")
    private int reviewPartitionCreate;

    @Value("${kafka.partition.review.delete}")
    private int reviewPartitionDelete;

    private final EmailServiceImpl emailService;
    private final SmsServiceImpl smsService;
    private final ObjectMapper objectMapper;
    private final ReportService reportService;
    private final ReviewService reviewService;
    private final Map<String, String> kafkaPartitionMap;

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

    // Consumer для ReportMessage
    @KafkaListener(
            topics = "${kafka.topic.report}",
            groupId = "notification-group",
            containerFactory = "reportMessageListenerContainerFactory"
    )
    public void handleReportMessage(ConsumerRecord<String, ReportMessage> record, ReportMessage message) {
        try {
            log.info("Received ReportMessage from partition {}: {}", record.partition(), message);

            if (message.getPayload() != null) {
                ReportRequest request = message.getPayload();

                // Получаем имя партиции по номеру
                String partitionName = getPartitionName("report", record.partition());

                // Определяем операцию по имени партиции
                if (partitionName.contains("create")) {
                    reportService.createReport(request);
                    log.info("Successfully created report: {}", request);
                }
                else if (partitionName.contains("update")) {
                    reportService.updateReportStatus(
                            message.getReportId(),
                            request.getStatus(),
                            message.getModeratorId()
                    );
                    log.info("Successfully updated report status: {}", request);
                }
                else {
                    log.warn("Unknown partition for report: {}", partitionName);
                }
            }
        } catch (Exception e) {
            log.error("Failed to process ReportMessage from partition {}: {}",
                    record.partition(), message, e);
        }
    }

    // Consumer для ReviewMessage
    @KafkaListener(
            topics = "${kafka.topic.review}",
            groupId = "notification-group",
            containerFactory = "reviewMessageListenerContainerFactory"
    )
    public void handleReviewMessage(ConsumerRecord<String, ReviewMessage> record, ReviewMessage message) {
        try {
            log.info("Received ReviewMessage from partition {}: {}", record.partition(), message);

            if (message.getPayload() != null) {
                ReviewRequest request = message.getPayload();

                // Получаем имя партиции по номеру
                String partitionName = getPartitionName("review", record.partition());

                // Определяем операцию по имени партиции
                if (partitionName.contains("create")) {
                    if (request.getShopId() != null) {
                        reviewService.createReviewToShop(request);
                    } else if (request.getPersonId() != null) {
                        reviewService.createReviewToPerson(request);
                    }
                    log.info("Successfully created review: {}", request);
                }

                else if (partitionName.contains("delete")) {
                    reviewService.deleteReview(message.getReviewId());
                    log.info("Successfully deleted review with id: {}", message.getReviewId());
                }
                else {
                    log.warn("Unknown partition for review: {}", partitionName);
                }
            }
        } catch (Exception e) {
            log.error("Failed to process ReviewMessage from partition {}: {}",
                    record.partition(), message, e);
        }
    }

    // Дебаг consumer для просмотра raw сообщений
    @KafkaListener(
            topics = {"${kafka.topic.review}", "${kafka.topic.report}"},
            groupId = "notification-group-debug",
            containerFactory = "stringListenerContainerFactory"
    )
    public void handleRawMessage(String message) {
        log.debug("Raw message received: {}", message);
    }

    private String getPartitionName(String type, int partitionNumber) {
        // Ищем соответствующее имя партиции в мапе
        for (Map.Entry<String, String> entry : kafkaPartitionMap.entrySet()) {
            if (entry.getKey().startsWith(type) && entry.getValue().equals(String.valueOf(partitionNumber))) {
                return entry.getKey();
            }
        }
        return "unknown";
    }
}
