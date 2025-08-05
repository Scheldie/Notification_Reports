package com.example.notification.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmailMetricsResponse {

    @JsonProperty("total_emails")
    private long totalEmails;

    @JsonProperty("sent_emails")
    private long sentEmails;

    @JsonProperty("failed_emails")
    private long failedEmails;

    @JsonProperty("success_rate")
    private double successRate;

    public static EmailMetricsResponse toDto(long total, long sent, long failed) {
        double successRate = total > 0 ? (double) sent / total * 100 : 0;
        return EmailMetricsResponse.builder()
                .totalEmails(total)
                .sentEmails(sent)
                .failedEmails(failed)
                .successRate(successRate)
                .build();
    }
}
