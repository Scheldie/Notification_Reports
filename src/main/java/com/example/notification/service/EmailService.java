package com.example.notification.service;

import com.example.notification.dto.request.EmailRequest;

public interface EmailService {
    public void sendEmail(EmailRequest notification);
}
