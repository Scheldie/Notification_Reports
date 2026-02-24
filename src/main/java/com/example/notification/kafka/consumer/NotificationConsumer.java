package com.example.notification.kafka.consumer;

import com.example.notification.dto.events.NotificationMessage;
import com.example.notification.dto.events.RegistrationCompensateMessage;
import com.example.notification.dto.events.ReportMessage;
import com.example.notification.dto.events.ReviewMessage;
import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.request.ReviewRequest;
import com.example.notification.dto.request.SmsRequest;
import com.example.notification.service.ReportService;
import com.example.notification.service.ReviewService;
import com.example.notification.serviceImpl.EmailServiceImpl;
import com.example.notification.serviceImpl.SmsServiceImpl;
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
    public void listenMessages(@Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key, NotificationMessage message) {
        if (key == null) {
            log.warn("No message key provided");
            return;
        }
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
    public void listenReview(ReviewMessage message) {
        handleReviewCreate(message);
    }

    @KafkaListener(
            topics = "${kafka.topic.report}",
            groupId = "report-group",
            containerFactory = "reportMessageListenerContainerFactory"
    )
    public void listenReport(ReportMessage message) {
        handleReportCreate(message);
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
            emailService.sendEmail(email);
        } catch (Exception e) {
            log.error("Failed to process Email message: {}", message.getRecipient(), e);
        }
    }

    private void handleReviewCreate(ReviewMessage msg) {
        try {
            log.info("Received ReportMessage from partition {}", msg);

            if (msg.getPayload() != null) {
                ReviewRequest request = msg.getPayload();
                if (request.getPersonId() != null) {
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

    @KafkaListener(
            topics = "${kafka.topic.registration-compensate}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "registrationCompensateListenerContainerFactory"
    )
    public void listenRegistrationCompensate(@Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key,RegistrationCompensateMessage message) {
        try {
            log.info("Processing registration compensation for idempotency key: {}", message.getIdempotencyKey());
            reportService.deleteReportsByReporter(message.getIdempotencyKey());
            reviewService.deleteByAuthorId(message.getIdempotencyKey());
            log.info("Successfully completed registration compensation for idempotency key: {}", message.getIdempotencyKey());
        } catch (Exception e) {
            log.error("Failed to process registration compensation for idempotency key: {}", message.getIdempotencyKey(), e);
        }
    }
}
