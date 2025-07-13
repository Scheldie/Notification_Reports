package com.example.notification.service;

import com.example.notification.dto.EmailNotification;
import com.example.notification.entity.EmailNotificationEntity;
import com.example.notification.entity.NotificationStatus;
import com.example.notification.repository.EmailNotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import jakarta.mail.internet.MimeMessage;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private EmailNotificationRepository repository;

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage mimeMessage;

    @InjectMocks
    private EmailService emailService;

    @Test
    void sendAndSaveEmail_Success() throws Exception {
        EmailNotification notification = new EmailNotification();
        notification.setTo("test@example.com");
        notification.setSubject("Test Subject");
        notification.setBody("Test Body");

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        emailService.sendAndSaveEmail(notification);

        verify(repository, times(1)).saveAndFlush(any(EmailNotificationEntity.class));
        verify(mailSender, times(1)).send(any(MimeMessage.class));
    }

    @Test
    void sendAndSaveEmail_Failure() throws Exception {
        EmailNotification notification = new EmailNotification();
        notification.setTo("test@example.com");
        notification.setSubject("Test Subject");
        notification.setBody("Test Body");

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
        doThrow(new RuntimeException("SMTP error")).when(mailSender).send(any(MimeMessage.class));

        emailService.sendAndSaveEmail(notification);

        verify(repository, times(1)).saveAndFlush(argThat(entity ->
                entity.getStatus() == NotificationStatus.FAILED));
    }
}
