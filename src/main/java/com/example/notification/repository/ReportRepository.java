package com.example.notification.repository;

import com.example.notification.Enum.ReportStatusEnum;
import com.example.notification.Enum.ReportTypeEnum;
import com.example.notification.entity.Report;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findAllByStatus(ReportStatusEnum status, PageRequest pageRequest);

    List<Report> findAllByReporterId(UUID authorId, PageRequest pageRequest);

    boolean existsByReporterIdAndTargetIdAndType(UUID reporterId, UUID targetId, ReportTypeEnum type);
    
    Optional<Report> findByReporterIdAndTargetIdAndType(UUID reporterId, UUID targetId, ReportTypeEnum type);

    void deleteByReporterId(UUID reporterId);
}
