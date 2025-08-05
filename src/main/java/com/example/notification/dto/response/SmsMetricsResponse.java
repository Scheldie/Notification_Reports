package com.example.notification.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class SmsMetricsResponse {

    @JsonProperty("total_sms")
    private long totalSms;

    @JsonProperty("sent_sms")
    private long sentSms;

    @JsonProperty("sent_at")
    private Instant sentAt;

    @JsonProperty("failed_sms")
    private long failedSms;

    @JsonProperty("success_rate")
    private double successRate;

    public static SmsMetricsResponse toDto(long total, long sent, long failed) {
        double successRate = total > 0 ? (double) sent / total * 100 : 0;
        return SmsMetricsResponse.builder()
                .totalSms(total)
                .sentSms(sent)
                .failedSms(failed)
                .successRate(successRate)
                .build();
    }
}
