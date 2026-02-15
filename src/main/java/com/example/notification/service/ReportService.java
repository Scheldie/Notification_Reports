package com.example.notification.service;


import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.response.ReportResponse;

import java.util.List;
import java.util.UUID;

public interface ReportService {
    public void createReport(ReportRequest request);
    public List<ReportResponse> getAllReports(int page, int size);
    public List<ReportResponse> getReportsByStatus(ReportStatusEnum status, int page, int size);
    public ReportResponse updateReportStatus(Long reportId, ReportStatusEnum status, UUID moderatorId);
    public ReportResponse getReportById(Long reportId);

    public List<ReportResponse> getReportsByAuthor(UUID authorId, int page, int size);

    boolean hasReportByReporter(UUID reporterId, UUID targetId, ReportTypeEnum type);
    public void deleteReportsByReporter(UUID authorId);
}
