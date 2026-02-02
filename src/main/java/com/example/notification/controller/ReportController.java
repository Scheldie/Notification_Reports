package com.example.notification.controller;


import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.response.ReportResponse;
import com.example.notification.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notifications/reports")
public class ReportController {

    private final ReportService service;

    @PostMapping("/create")
    public ResponseEntity<Void> createReport(
            @RequestBody ReportRequest request) {
        service.createReport(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ReportResponse>> getAllReports(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReportResponse> responses = service.getAllReports(page, size);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/report/{reportId}")
    public ResponseEntity<ReportResponse> getReportById(
            @PathVariable Long reportId) {
        ReportResponse response = service.getReportById(reportId);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReportResponse>> getReportsByStatus(
            @PathVariable ReportStatusEnum status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReportResponse> responses = service.getReportsByStatus(status, page, size);
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{reportId}/status")
    public ResponseEntity<Void> updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam ReportStatusEnum status,
            @RequestHeader("X-Moderator-Id") UUID moderatorId) {
        service.updateReportStatus(reportId, status, moderatorId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<ReportResponse>> getReportsByAuthor(
            @PathVariable UUID authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<ReportResponse> responses = service.getReportsByAuthor(authorId, page, size);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/exists")
    public Boolean hasReportByReporter(
            @RequestParam UUID reporterId,
            @RequestParam UUID targetId,
            @RequestParam ReportTypeEnum type) {
        return service.hasReportByReporter(reporterId, targetId, type);
    }
}