package com.example.notification.dto.response;

import com.example.notification.Enum.ReportReasonEnum;
import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.entity.Report;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.util.UUID;

@Accessors(chain = true)
@Data
public class ReportResponse {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("reporter_id")
    private UUID reporterId;

    @JsonProperty("reporter_name")
    private String reporterName;

    @JsonProperty("reason")
    private ReportReasonEnum reason;

    @JsonProperty("details")
    private String details;

    @JsonProperty("status")
    private ReportStatusEnum status;

    @JsonProperty("moderator_id")
    private UUID moderatorId;

    @JsonProperty("moderator_name")
    private String moderatorName;

    @JsonProperty("created_at")
    private Instant createdAt;

    @JsonProperty("updated_at")
    private Instant updatedAt;

    @JsonProperty("type")
    private ReportTypeEnum type;

    @JsonProperty("target_id")
    private UUID targetId;

    public static ReportResponse fromEntityToDto(Report report) {
        return new ReportResponse()
        .setId(report.getId())
        .setReporterId(report.getReporterId())
        .setReason(report.getReason())
        .setDetails(report.getDetails())
        .setStatus(report.getStatus())
        .setModeratorId(report.getModeratorId() != null ? report.getModeratorId() : null)
        .setCreatedAt(report.getCreatedAt())
        .setUpdatedAt(report.getUpdatedAt())
        .setType(report.getType())
        .setTargetId(report.getTargetId());
    }
}
