package com.educonnect.reportingservice.repository;

import com.educonnect.reportingservice.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByScope(Report.ReportScope scope);
    List<Report> findByGeneratedBy(Long generatedBy);
    List<Report> findByStatus(Report.ReportStatus status);
    List<Report> findByReferenceId(Long referenceId);
    List<Report> findByGeneratedDateBetween(LocalDateTime start, LocalDateTime end);
}
