package com.example.notification.serviceImpl;

import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.response.EmailMetricsResponse;
import com.example.notification.dto.response.EmailResponse;
import com.example.notification.entity.Email;
import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.repository.EmailRepository;
import com.example.notification.service.EmailService;

import jakarta.mail.Message;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final EmailRepository repository;
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String email;

    @Transactional
    public void sendAndSaveEmail(EmailRequest notification) {
        Email entity = notification.toEntity();

        try {
            MimeMessage message = mailSender.createMimeMessage();
            message.setFrom(new InternetAddress(email));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(notification.getTo()));
            message.setSubject(notification.getSubject());

            if (notification.getIsHtml()) {
                message.setContent(notification.getBody(), "text/html; charset=utf-8");
            } else {
                message.setText(notification.getBody());
            }

            mailSender.send(message);
            entity.setStatus(NotificationStatusEnum.SENT);
            entity.setSentAt(Instant.now());
        } catch (Exception e) {
            entity.setStatus(NotificationStatusEnum.FAILED);
            entity.setErrorMessage(e.getMessage());
        } finally {
            repository.saveAndFlush(entity);
        }
    }
    @Override
    public EmailMetricsResponse getEmailMetrics() {
        long total = repository.count();
        long sent = repository.countByStatus(NotificationStatusEnum.SENT);
        long failed = repository.countByStatus(NotificationStatusEnum.FAILED);

        return EmailMetricsResponse.toDto(total, sent, failed);
    }
    @Override
    public Page<EmailResponse> getEmailNotificationsPaginated(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .map(EmailResponse::toDto);
    }
}
