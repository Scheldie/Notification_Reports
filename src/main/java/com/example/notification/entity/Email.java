package com.example.notification.entity;

import com.example.notification.Enum.NotificationStatusEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.Instant;

@Entity
@Table(name = "email_notifications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Email {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Email Recipient cannot be null")
    @Column(name = "recipient")
    private String recipient;

    @NotNull(message = "Email Subject cannot be null")
    @Column(name = "subject")
    private String subject;

    @NotNull(message = "Email Body cannot be null")
    @Column(name = "body")
    private String body;

    @NotNull(message = "Email Status cannot be null")
    @Enumerated(EnumType.STRING)
    private NotificationStatusEnum status;

    @Column(name = "is_html")
    private Boolean isHtml = false;

    @NotNull(message = "Email Time of create cannot be null")
    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    private Instant sentAt;

    @Column(name="error_message")
    private String errorMessage;


}
