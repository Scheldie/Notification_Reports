package com.example.notification.dto.response;

import com.example.notification.entity.Email;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class EmailResponse {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("recipient")
    private String recipient;

    @JsonProperty("status")
    private String status;

    @JsonProperty("sent_at")
    private Instant sentAt;

    @JsonProperty("body")
    private String body;

    @JsonProperty("subject")
    private String subject;

    public static EmailResponse toDto(Email notification) {
        return EmailResponse.builder()
                .id(notification.getId())
                .recipient(notification.getRecipient())
                .status(notification.getStatus().name())
                .sentAt(notification.getSentAt())
                .body(notification.getBody())
                .subject(notification.getSubject())
                .build();
    }
}
