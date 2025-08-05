package com.example.notification.service;

import com.example.notification.dto.request.SmsRequest;
import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.repository.SmsRepository;
import com.example.notification.serviceImpl.SmsServiceImpl;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.rest.api.v2010.account.MessageCreator;
import com.twilio.type.PhoneNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmsServiceTest {

    @Mock
    private SmsRepository repository;

    @Mock
    private MessageCreator messageCreator;

    @Mock
    private Message message;

    @InjectMocks
    private SmsServiceImpl smsService;

    @BeforeEach
    void setUp() {
        // Мокируем
        try (MockedStatic<Message> mockedMessage = mockStatic(Message.class)) {
            mockedMessage.when(() -> Message.creator(
                    any(PhoneNumber.class),
                    any(PhoneNumber.class),
                    any(String.class))
            ).thenReturn(messageCreator);

            when(messageCreator.create()).thenReturn(message);
        }
    }

    @Test
    void sendAndSaveSms_Success() {
        SmsRequest notification = new SmsRequest();
        notification.setTo("+79123456789");
        notification.setMessage("Test SMS");

        smsService.sendAndSaveSms(notification);

        verify(repository).save(argThat(entity ->
                entity.getStatus() == NotificationStatusEnum.SENT));
    }

    @Test
    void sendAndSaveSms_Failure() {
        SmsRequest notification = new SmsRequest();
        notification.setTo("+79123456789");
        notification.setMessage("Test SMS");

        try (MockedStatic<Message> mockedMessage = mockStatic(Message.class)) {
            mockedMessage.when(() -> Message.creator(
                    any(PhoneNumber.class),
                    any(PhoneNumber.class),
                    any(String.class))
            ).thenThrow(new RuntimeException("Twilio error"));

            smsService.sendAndSaveSms(notification);

            verify(repository).save(argThat(entity ->
                    entity.getStatus() == NotificationStatusEnum.FAILED));
        }
    }
}
