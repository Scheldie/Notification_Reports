package com.example.notification.serviceImpl;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.dto.request.ReportRequest;
import com.example.notification.dto.response.ReportResponse;
import com.example.notification.entity.Report;
import com.example.notification.repository.ReportRepository;
import com.example.notification.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportServiceImpl implements ReportService {

    private final ReportRepository repository;

    @Transactional
    @Override
    public void createReport(ReportRequest request) {
        Report report = request.toEntity();
        repository.save(report);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportResponse> getAllReports(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent().stream()
                .map(ReportResponse::fromEntityToDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportResponse> getReportsByStatus(ReportStatusEnum status, int page, int size) {
        return repository.findAllByStatus(status, PageRequest.of(page, size)).stream()
                .map(ReportResponse::fromEntityToDto)
                .toList();
    }
    @Transactional(readOnly = true)
    @Override
    public ReportResponse getReportById(Long reportId) {
        Report report = getReferenceById(reportId);
        return ReportResponse.fromEntityToDto(report);
    }
    private Report getReferenceById(Long id) {
        log.info("getting reference for person with id: {}", id);
        return repository.getReferenceById(id);
    }


    @Transactional
    @Override
    public ReportResponse updateReportStatus(Long reportId, ReportStatusEnum status, UUID moderatorId) {

        Report report = repository.getReferenceById(reportId);
            report.setStatus(status);
            report.setModeratorId(moderatorId);
            report.setUpdatedAt(Instant.now());

        report = repository.save(report);

        return ReportResponse.fromEntityToDto(report);
    }

    @Override
    public List<ReportResponse> getReportsByAuthor(UUID authorId, int page, int size) {
        return repository.findAllByReporterId(authorId, PageRequest.of(page, size)).stream()
                .map(ReportResponse::fromEntityToDto)
                .toList();
    }

    @Override
    public boolean hasReportByReporter(UUID reporterId, UUID targetId, ReportTypeEnum type) {
        return repository.existsByReporterIdAndTargetIdAndType(reporterId, targetId, type);
    }

    @Override
    public void deleteReportsByReporter(UUID reporterId){
        repository.deleteByReporterId(reporterId);
    }

}
