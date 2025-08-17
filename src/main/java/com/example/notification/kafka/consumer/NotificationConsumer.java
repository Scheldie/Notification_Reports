package com.example.notification.kafka.consumer;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.dto.events.ReportEvent;
import com.example.notification.dto.events.ReviewEvent;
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
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class NotificationConsumer {

    private final EmailServiceImpl emailService;
    private final SmsServiceImpl smsService;
    private final ObjectMapper objectMapper;
    private final ReportService reportService;
    private final ReviewService reviewService;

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

    @KafkaListener(topics = "report-events", groupId = "notification-group")
    public void handleReportEvent(ReportEvent event) {
        try {
            switch (event.getEventType()) {
                case "CREATE":
                    ReportRequest createRequest = event.getPayload();
                    reportService.createReport(createRequest);
                    log.info("Report created: {}", createRequest);
                    break;

                case "UPDATE_STATUS":
                    Long reportId = event.getReportId();
                    ReportStatusEnum status = event.getPayload().getStatus();
                    Long moderatorId = event.getModeratorId();
                    reportService.updateReportStatus(reportId, status, moderatorId);
                    log.info("Report {} updated to status: {}", reportId, status);
                    break;

                default:
                    log.warn("Unknown event type: {}", event.getEventType());
            }
        } catch (Exception e) {
            log.error("Failed to process ReportEvent: {}", event, e);
        }
    }

    @KafkaListener(topics = "review-events", groupId = "notification-group")
    public void handleReviewEvent(ReviewEvent event) {
        try {
            switch (event.getEventType()) {
                case "CREATE":
                    ReviewRequest request = event.getPayload();
                    if (request.getPersonId() != null) {
                        reviewService.createReviewToPerson(request);
                    } else if (request.getShopId() != null) {
                        reviewService.createReviewToShop(request);
                    }
                    log.info("Review created: {}", request);
                    break;

                case "DELETE":
                    reviewService.deleteReview(event.getReviewId());
                    log.info("Review deleted: id={}", event.getReviewId());
                    break;

                default:
                    log.warn("Unknown event type: {}", event.getEventType());
            }
        } catch (Exception e) {
            log.error("Failed to process ReviewEvent: {}", event, e);
        }
    }
}
