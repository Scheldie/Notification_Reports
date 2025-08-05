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
@Table(name = "sms_notifications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sms {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Sms Phone number cannot be null")
    @Column(name = "phone_number")
    private String phoneNumber;

    @NotNull(message = "Sms message cannot be null")
    @Column(name = "message")
    private String message;

    @NotNull(message = "Sms status cannot be null")
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private NotificationStatusEnum status;

    @NotNull(message = "Sms Time of create cannot be null")
    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "sent_at", nullable = true)
    private Instant sentAt;

    @Column(name = "error_message", nullable = true)
    private String errorMessage;


}