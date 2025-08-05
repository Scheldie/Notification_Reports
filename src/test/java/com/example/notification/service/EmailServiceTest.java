package com.example.notification.service;

import com.example.notification.dto.request.EmailRequest;
import com.example.notification.entity.Email;
import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.repository.EmailRepository;
import com.example.notification.serviceImpl.EmailServiceImpl;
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
    private EmailRepository repository;

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage mimeMessage;

    @InjectMocks
    private EmailServiceImpl emailService;

    @Test
    void sendAndSaveEmail_Success() throws Exception {
        EmailRequest notification = new EmailRequest();
        notification.setTo("test@example.com");
        notification.setSubject("Test Subject");
        notification.setBody("Test Body");

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        emailService.sendAndSaveEmail(notification);

        verify(repository, times(1)).saveAndFlush(any(Email.class));
        verify(mailSender, times(1)).send(any(MimeMessage.class));
    }

    @Test
    void sendAndSaveEmail_Failure() throws Exception {
        EmailRequest notification = new EmailRequest();
        notification.setTo("test@example.com");
        notification.setSubject("Test Subject");
        notification.setBody("Test Body");

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
        doThrow(new RuntimeException("SMTP error")).when(mailSender).send(any(MimeMessage.class));

        emailService.sendAndSaveEmail(notification);

        verify(repository, times(1)).saveAndFlush(argThat(entity ->
                entity.getStatus() == NotificationStatusEnum.FAILED));
    }
}
