package com.example.notification.dto.request;

import com.example.notification.Enum.ReportReasonEnum;
import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.entity.Report;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class ReportRequest {

    @NotNull(message = "Reporter id cannot be null")
    private UUID reporterId;

    @NotNull(message = "Report type cannot be null")
    private ReportTypeEnum type;

    @NotNull(message = "Target id cannot be null")
    private UUID targetId;

    private ReportStatusEnum status;

    @NotNull(message = "Report reason cannot be null")
    private ReportReasonEnum reason;

    private String details; // Must be if reason == OTHER

    public Report toEntity() {
        Report entity = new Report();
        entity.setReporterId(this.reporterId);
        entity.setReason(this.reason);
        entity.setDetails(this.details);
        entity.setStatus(ReportStatusEnum.PENDING);
        entity.setType(this.type);
        entity.setTargetId(this.targetId);
        entity.setCreatedAt(Instant.now());
        return entity;
    }
}
