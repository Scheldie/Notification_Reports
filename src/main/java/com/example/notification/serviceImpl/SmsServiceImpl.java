package com.example.notification.serviceImpl;

import com.example.notification.dto.request.SmsRequest;
import com.example.notification.dto.response.SmsMetricsResponse;
import com.example.notification.dto.response.SmsResponse;
import com.example.notification.entity.Sms;
import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.repository.SmsRepository;
import com.example.notification.service.SmsService;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class SmsServiceImpl implements SmsService {
    private final SmsRepository repository;
    private final String fromNumber;

    public SmsServiceImpl(SmsRepository repository) {
        this.repository = repository;
        this.fromNumber = System.getenv("TWILIO_PHONE_NUMBER");
    }

    @Transactional
    public void sendAndSaveSms(SmsRequest notification) {
        Sms entity = new Sms();
        entity.setPhoneNumber(notification.getTo());
        entity.setMessage(notification.getMessage());
        entity.setStatus(NotificationStatusEnum.PENDING);

        try {
            Message message = Message.creator(
                    new PhoneNumber(notification.getTo()),
                    new PhoneNumber(fromNumber),
                    notification.getMessage()
            ).create();

            entity.setStatus(NotificationStatusEnum.SENT);
            entity.setSentAt(Instant.now());
        } catch (Exception e) {
            entity.setStatus(NotificationStatusEnum.FAILED);
            entity.setErrorMessage(e.getMessage());
            throw new RuntimeException("Failed to send SMS to " + notification.getTo(), e);
        } finally {
            repository.save(entity);
        }
    }
    @Override
    public SmsMetricsResponse getSmsMetrics() {
        long total = repository.count();
        long sent = repository.countByStatus(NotificationStatusEnum.SENT);
        long failed = repository.countByStatus(NotificationStatusEnum.FAILED);

        return SmsMetricsResponse.toDto(total, sent, failed);
    }
    @Override
    public Page<SmsResponse> getSmsNotificationsPaginated(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .map(SmsResponse::toDto);
    }
}
