package com.example.notification.service;

import com.example.notification.dto.request.SmsRequest;
import com.example.notification.dto.response.SmsMetricsResponse;
import com.example.notification.dto.response.SmsResponse;
import org.springframework.data.domain.Page;

public interface SmsService {

    public void sendAndSaveSms(SmsRequest notification);

    public SmsMetricsResponse getSmsMetrics();

    public Page<SmsResponse> getSmsNotificationsPaginated(int page, int size);
}
