package com.example.notification.controller;

import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.dto.response.ReportResponse;
import com.example.notification.security.AuthenticatedUser;
import com.example.notification.security.CurrentUser;
import com.example.notification.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notifications/reports")
public class ReportController {

    private final ReportService service;

    @GetMapping("/exists")
    public Boolean hasReportByReporter(
            @RequestParam UUID reporterId,
            @RequestParam UUID targetId,
            @RequestParam ReportTypeEnum type) {
        return service.hasReportByReporter(reporterId, targetId, type);
    }

    @GetMapping("/me")
    public List<ReportResponse> getMyReports(
            @CurrentUser AuthenticatedUser user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return service.getReportsByAuthor(user.userId(), page, size);
    }
}