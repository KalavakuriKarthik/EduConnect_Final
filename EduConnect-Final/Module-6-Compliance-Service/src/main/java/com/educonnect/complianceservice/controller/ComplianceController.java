package com.educonnect.complianceservice.controller;

import com.educonnect.complianceservice.model.ComplianceRecord;
import com.educonnect.complianceservice.service.ComplianceService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/compliance")
@RequiredArgsConstructor
@Slf4j
public class ComplianceController {

    private final ComplianceService complianceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<ComplianceRecord> createRecord(
            @Valid @RequestBody ComplianceRequest request) {
        ComplianceRecord record = complianceService.createComplianceRecord(
                request.getEntityId(),
                ComplianceRecord.EntityType.valueOf(request.getType()),
                ComplianceRecord.ComplianceResult.valueOf(request.getResult()),
                request.getNotes(), request.getReviewedBy(), request.getPolicyReference());
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<ComplianceRecord>> getAllRecords() {
        return ResponseEntity.ok(complianceService.getAllComplianceRecords());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<ComplianceRecord> getRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(complianceService.getComplianceRecordById(id));
    }

    @GetMapping("/entity/{entityId}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<ComplianceRecord>> getRecordsByEntity(@PathVariable Long entityId) {
        return ResponseEntity.ok(complianceService.getRecordsByEntityId(entityId));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<ComplianceRecord>> getRecordsByType(@PathVariable String type) {
        return ResponseEntity.ok(complianceService.getRecordsByType(type));
    }

    @GetMapping("/result/{result}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<ComplianceRecord>> getRecordsByResult(@PathVariable String result) {
        return ResponseEntity.ok(complianceService.getRecordsByResult(result));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<ComplianceRecord>> getRecordsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(complianceService.getRecordsByStatus(status));
    }

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR', 'PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getComplianceSummary() {
        return ResponseEntity.ok(complianceService.getComplianceSummary());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<ComplianceRecord> updateRecord(
            @PathVariable Long id,
            @Valid @RequestBody UpdateComplianceRequest request) {
        ComplianceRecord updated = complianceService.updateComplianceRecord(
                id,
                ComplianceRecord.ComplianceResult.valueOf(request.getResult()),
                request.getNotes(),
                ComplianceRecord.ComplianceStatus.valueOf(request.getStatus()),
                request.getPolicyReference());
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/close")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<ComplianceRecord> closeRecord(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
                complianceService.closeRecord(id, body.get("notes")));
    }

    @Data
    public static class ComplianceRequest {
        @NotNull  private Long entityId;
        @NotBlank private String type;
        @NotBlank private String result;
        private String notes;
        private Long reviewedBy;
        private String policyReference;
    }

    @Data
    public static class UpdateComplianceRequest {
        @NotBlank private String result;
        private String notes;
        @NotBlank private String status;
        private String policyReference;
    }
}
