package com.example.notification.service;


import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.response.ReportResponse;

import java.util.List;

public interface ReportService {
    public ReportResponse createReport(ReportRequest request);
    public List<ReportResponse> getAllReports(int page, int size);
    public List<ReportResponse> getReportsByStatus(ReportStatusEnum status, int page, int size);
    public ReportResponse updateReportStatus(Long reportId, ReportStatusEnum status, Long moderatorId);
    public ReportResponse getReportById(Long reportId);

    public List<ReportResponse> getReportsByAuthor(Long authorId, int page, int size);
}
