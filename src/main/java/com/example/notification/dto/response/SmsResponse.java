package com.example.notification.dto.response;

import com.example.notification.entity.Sms;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class SmsResponse {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("phone_number")
    private String phoneNumber;

    @JsonProperty("status")
    private String status;

    @JsonProperty("sent_at")
    private Instant sentAt;

    @JsonProperty("message")
    private String message;

    public static SmsResponse toDto(Sms notification) {
        return SmsResponse.builder()
                .id(notification.getId())
                .phoneNumber(notification.getPhoneNumber())
                .status(notification.getStatus().name())
                .sentAt(notification.getSentAt())
                .message(notification.getMessage())
                .build();
    }
}
