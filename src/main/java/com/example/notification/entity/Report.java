package com.example.notification.entity;

import com.example.notification.Enum.ReportReasonEnum;
import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
    name = "reports",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_reports_reporter_target_type",
        columnNames = {"reporter_id", "target_id", "type"}
    )
)
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Report reporter id cannot be null")
    @Column(name = "reporter_id")
    private UUID reporterId;       // UUID from oldlab_client

    @Column(name = "moderator_id", nullable = true)
    private UUID moderatorId;     // UUID from oldlab_client

    @NotNull(message = "Report reason cannot be null")
    @Column(name = "reason")
    @Enumerated(EnumType.STRING)
    private ReportReasonEnum reason;

    @Column(name = "details", nullable = true)
    private String details;

    @NotNull(message = "Report status cannot be null")
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ReportStatusEnum status;

    @NotNull(message = "Report time of create cannot be null")
    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at", nullable = true)
    private Instant updatedAt;

    @NotNull(message = "Report type cannot be null")
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private ReportTypeEnum type;

    @NotNull(message = "Report target id cannot be null")
    @Column(name = "target_id")
    private UUID targetId; // UUID from oldlab_client
}
