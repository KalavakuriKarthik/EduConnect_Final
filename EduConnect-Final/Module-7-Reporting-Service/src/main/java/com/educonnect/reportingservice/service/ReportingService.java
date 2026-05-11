package com.educonnect.reportingservice.service;

import com.educonnect.reportingservice.exception.ResourceNotFoundException;
import com.educonnect.reportingservice.model.Report;
import com.educonnect.reportingservice.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportingService {

    private final ReportRepository reportRepository;

    @Transactional
    public Report generateReport(Report.ReportScope scope, String title, String description,
                                  String metrics, Long generatedBy, Long referenceId) {
        log.info("Generating {} report: {}", scope, title);
        Report report = new Report();
        report.setScope(scope);
        report.setTitle(title);
        report.setDescription(description);
        report.setMetrics(metrics);
        report.setGeneratedBy(generatedBy);
        report.setReferenceId(referenceId);
        report.setStatus(Report.ReportStatus.GENERATED);
        Report saved = reportRepository.save(report);
        log.info("Report generated with ID: {}", saved.getReportId());
        return saved;
    }

    public List<Report> getAllReports() { return reportRepository.findAll(); }

    public Report getReportById(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with ID: " + id));
    }

    public List<Report> getReportsByScope(String scope) {
        return reportRepository.findByScope(Report.ReportScope.valueOf(scope));
    }

    public List<Report> getReportsByUser(Long userId) {
        return reportRepository.findByGeneratedBy(userId);
    }

    public List<Report> getReportsByDateRange(LocalDateTime start, LocalDateTime end) {
        return reportRepository.findByGeneratedDateBetween(start, end);
    }

    @Transactional
    public Report updateReport(Long id, String title, String metrics, Report.ReportStatus status) {
        Report report = getReportById(id);
        report.setTitle(title);
        report.setMetrics(metrics);
        report.setStatus(status);
        return reportRepository.save(report);
    }

    @Transactional
    public void archiveReport(Long id) {
        Report report = getReportById(id);
        report.setStatus(Report.ReportStatus.ARCHIVED);
        reportRepository.save(report);
        log.info("Report archived: {}", id);
    }

    /** Dashboard analytics summary */
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> summary = new HashMap<>();
        long total = reportRepository.count();
        summary.put("totalReports", total);

        Map<String, Long> byScope = new HashMap<>();
        for (Report.ReportScope scope : Report.ReportScope.values()) {
            byScope.put(scope.name(), (long) reportRepository.findByScope(scope).size());
        }
        summary.put("reportsByScope", byScope);

        Map<String, Long> byStatus = new HashMap<>();
        for (Report.ReportStatus status : Report.ReportStatus.values()) {
            byStatus.put(status.name(), (long) reportRepository.findByStatus(status).size());
        }
        summary.put("reportsByStatus", byStatus);
        summary.put("generatedAt", LocalDateTime.now().toString());
        return summary;
    }

    /** KPI metrics for a given scope/referenceId */
    public Map<String, Object> getKpiMetrics(String scope, Long referenceId) {
        List<Report> reports = referenceId != null
                ? reportRepository.findByReferenceId(referenceId)
                : reportRepository.findByScope(Report.ReportScope.valueOf(scope));

        Map<String, Object> kpi = new HashMap<>();
        kpi.put("scope", scope);
        kpi.put("referenceId", referenceId);
        kpi.put("totalReports", reports.size());
        kpi.put("latestReport", reports.isEmpty() ? null
                : reports.get(reports.size() - 1).getGeneratedDate());
        return kpi;
    }
}
