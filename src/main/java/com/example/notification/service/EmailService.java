package com.example.notification.service;

import com.example.notification.dto.request.EmailRequest;
import com.example.notification.dto.response.EmailMetricsResponse;
import com.example.notification.dto.response.EmailResponse;
import org.springframework.data.domain.Page;

public interface EmailService {
    public void sendAndSaveEmail(EmailRequest notification);

    public EmailMetricsResponse getEmailMetrics();

    public Page<EmailResponse> getEmailNotificationsPaginated(int page, int size);
}
