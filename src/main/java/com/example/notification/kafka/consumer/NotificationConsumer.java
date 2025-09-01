package com.example.notification.kafka.consumer;

import com.example.notification.dto.events.NotificationMessage;
import com.example.notification.dto.events.ReportMessage;
import com.example.notification.dto.events.ReviewMessage;
import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.request.SmsRequest;
import com.example.notification.service.ReportService;
import com.example.notification.service.ReviewService;
import com.example.notification.serviceImpl.EmailServiceImpl;
import com.example.notification.serviceImpl.SmsServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.time.Instant;


@RequiredArgsConstructor
@Slf4j
@Service
public class NotificationConsumer {

    private final EmailServiceImpl emailService;
    private final SmsServiceImpl smsService;
    private final ReportService reportService;
    private final ReviewService reviewService;

    @KafkaListener(
            topics = "${kafka.topic.message}",
            groupId = "notification-group",
            containerFactory = "notificationListenerContainerFactory"
    )
    public void listenMessages(@Header(KafkaHeaders.RECEIVED_KEY) String key, NotificationMessage message) {
        switch (key) {
            case "message-sms" -> handleSms(message);
            case "message-email" -> handleEmail(message);
            default -> log.warn("Unknown message event key: {}", key);
        }
    }

    @KafkaListener(
            topics = "${kafka.topic.review}",
            groupId = "review-group",
            containerFactory = "reviewMessageListenerContainerFactory"
    )
    public void listenReview(@Header(KafkaHeaders.RECEIVED_KEY) String key, ReviewMessage message) {
        switch (key) {
            case "review-create" -> handleReviewCreate(message);
            case "review-delete" -> handleReviewDelete(message);
            default -> log.warn("Unknown review event key: {}", key);
        }
    }

    @KafkaListener(
            topics = "${kafka.topic.report}",
            groupId = "report-group",
            containerFactory = "reportMessageListenerContainerFactory"
    )
    public void listenReport(@Header(KafkaHeaders.RECEIVED_KEY) String key, ReportMessage message) {
        switch (key) {
            case "report-create" -> handleReportCreate(message);
            case "report-update" -> handleReportUpdate(message);
            default -> log.warn("Unknown report event key: {}", key);
        }
    }

    private void handleSms(NotificationMessage message) {
        try {
            SmsRequest sms = new SmsRequest();
            sms.setTo(message.getRecipient());
            sms.setMessage(message.getText());
            sms.setTime(Instant.now());
            smsService.sendAndSaveSms(sms);
            log.info("Processed SMS: {}", sms);
        } catch (Exception e) {
            log.error("Failed to process SMS message: {}", message, e);
        }
    }

    private void handleEmail(NotificationMessage message) {
        try {
            EmailRequest email = new EmailRequest();
            email.setTo(message.getRecipient());
            email.setBody(message.getText());
            email.setSubject(message.getSubject());
            email.setIsHtml(message.isHtml());
            emailService.sendAndSaveEmail(email);
            log.info("Processed Email: {}", email);
        } catch (Exception e) {
            log.error("Failed to process Email message: {}", message, e);
        }
    }

    private void handleReviewCreate(ReviewMessage msg) {
        try {
            log.info("Received ReportMessage from partition {}", msg);

            if (msg.getPayload() != null) {
                ReviewRequest request = msg.getPayload();
                if(msg.getPayload().getShopId() != null) {
                    reviewService.createReviewToShop(request);
                    log.info("Successfully created review to Shop: {}", request);
                }
                else if (msg.getPayload().getShopId() == null
                        && msg.getPayload().getPersonId() != null) {
                    reviewService.createReviewToPerson(request);
                    log.info("Successfully created review to Person: {}", request);
                }
                else {
                    log.warn("Unknown operation for create review");
                }
            }
        } catch (Exception e) {
            log.error("Failed to process ReviewMessage: {}",
                    msg, e);
        }
    }

    private void handleReviewDelete(ReviewMessage msg) {
        try {
            log.info("Received ReportMessage: {}", msg);
            if (msg.getReviewId() != null) {
                reviewService.deleteReview(msg.getReviewId());
            }
            else {
                log.warn("Review not found for delete review");
            }
        } catch (Exception e) {
            log.error("Failed to process ReviewMessage: {}",
                    msg, e);
        }
    }

    private void handleReportCreate(ReportMessage msg) {
        try {
            log.info("Received ReportMessage: {}", msg);
            if (msg.getPayload() != null) {
                reportService.createReport(msg.getPayload());
            }
            else {
                log.warn("Report message body was empty");
            }
        } catch (Exception e) {
            log.error("Failed to process ReportMessage: {}",
                    msg, e);
        }
    }

    private void handleReportUpdate(ReportMessage msg) {
        try {
            log.info("Received ReportMessage: {}", msg);
            if (msg.getPayload() != null) {
                reportService.updateReportStatus(msg.getReportId(),
                        msg.getPayload().getStatus(), msg.getModeratorId());
            }
            else {
                log.warn("Report message new status was empty");
            }
        } catch (Exception e) {
            log.error("Failed to process ReportMessage: {}",
                    msg, e);
        }
    }
}
