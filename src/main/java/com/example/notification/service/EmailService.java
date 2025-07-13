package com.example.notification.service;

import com.example.notification.dto.EmailNotification;
import com.example.notification.entity.EmailNotificationEntity;
import com.example.notification.entity.NotificationStatus;
import com.example.notification.repository.EmailNotificationRepository;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailNotificationRepository repository;
    private final JavaMailSender mailSender;

    @Transactional
    public void sendAndSaveEmail(EmailNotification notification) {
        EmailNotificationEntity entity = new EmailNotificationEntity();
        entity.setRecipient(notification.getTo());
        entity.setSubject(notification.getSubject());
        entity.setBody(notification.getBody());
        entity.setIsHtml(notification.getIsHtml());
        entity.setStatus(NotificationStatus.PENDING);
        entity.setCreatedAt(LocalDateTime.now()); // Установите createdAt вручную

        try {
            MimeMessage message = mailSender.createMimeMessage();
            message.setFrom(new InternetAddress("oldlab123@mail.ru"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(notification.getTo()));
            message.setSubject(notification.getSubject());

            if (notification.getIsHtml()) {
                message.setContent(notification.getBody(), "text/html; charset=utf-8");
            } else {
                message.setText(notification.getBody());
            }

            mailSender.send(message);
            entity.setStatus(NotificationStatus.SENT);
            entity.setSentAt(LocalDateTime.now());
        } catch (Exception e) {
            entity.setStatus(NotificationStatus.FAILED);
            entity.setErrorMessage(e.getMessage());
        } finally {
            repository.saveAndFlush(entity); // Используйте saveAndFlush для немедленного сохранения
        }
    }
}
