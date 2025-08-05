package com.example.notification.dto.request;

import com.example.notification.Enum.NotificationStatusEnum;
import com.example.notification.entity.Email;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class EmailRequest {

    @NotNull(message = "Email Request recipient cannot be null")
    @Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
            "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$",
            message = "Invalid email format")
    private String to;

    @NotNull(message = "Email Request subject cannot be null")
    private String subject;

    @NotNull(message = "Email Request body cannot be null")
    private String body;

    private Boolean isHtml = false;

    public Email toEntity() {
        Email entity = new Email();
        entity.setRecipient(to);
        entity.setSubject(subject);
        entity.setBody(body);
        entity.setIsHtml(isHtml);
        entity.setStatus(NotificationStatusEnum.PENDING);
        entity.setCreatedAt(Instant.now());
        return entity;
    }
}
