package com.example.notification.dto.events;


import com.example.notification.dto.request.ReportRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportMessage {
    private Long reportId;
    private ReportRequest payload;
    private UUID moderatorId;
    private Instant timestamp = Instant.now();

}
