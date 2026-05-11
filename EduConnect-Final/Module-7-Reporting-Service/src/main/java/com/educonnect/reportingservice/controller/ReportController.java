package com.educonnect.reportingservice.controller;

import com.educonnect.reportingservice.model.Report;
import com.educonnect.reportingservice.service.ReportingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final ReportingService reportingService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<Report> generateReport(@Valid @RequestBody ReportRequest req) {
        Report report = reportingService.generateReport(
                Report.ReportScope.valueOf(req.getScope()),
                req.getTitle(), req.getDescription(),
                req.getMetrics(), req.getGeneratedBy(), req.getReferenceId());
        return ResponseEntity.status(HttpStatus.CREATED).body(report);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reportingService.getAllReports());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<Report> getReportById(@PathVariable Long id) {
        return ResponseEntity.ok(reportingService.getReportById(id));
    }

    @GetMapping("/scope/{scope}")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Report>> getReportsByScope(@PathVariable String scope) {
        return ResponseEntity.ok(reportingService.getReportsByScope(scope));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Report>> getReportsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reportingService.getReportsByUser(userId));
    }

    @GetMapping("/date-range")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Report>> getReportsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(reportingService.getReportsByDateRange(start, end));
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        return ResponseEntity.ok(reportingService.getDashboardSummary());
    }

    @GetMapping("/kpi")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<Map<String, Object>> getKpi(
            @RequestParam String scope,
            @RequestParam(required = false) Long referenceId) {
        return ResponseEntity.ok(reportingService.getKpiMetrics(scope, referenceId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<Report> updateReport(@PathVariable Long id,
                                                @Valid @RequestBody UpdateReportRequest req) {
        return ResponseEntity.ok(reportingService.updateReport(
                id, req.getTitle(), req.getMetrics(), Report.ReportStatus.valueOf(req.getStatus())));
    }

    @PutMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<String> archiveReport(@PathVariable Long id) {
        reportingService.archiveReport(id);
        return ResponseEntity.ok("Report archived successfully");
    }

    @Data public static class ReportRequest {
        @NotBlank private String scope;
        @NotBlank private String title;
        private String description;
        @NotBlank private String metrics;
        private Long generatedBy;
        private Long referenceId;
    }

    @Data public static class UpdateReportRequest {
        @NotBlank private String title;
        @NotBlank private String metrics;
        @NotBlank private String status;
    }
}
