package com.educonnect.complianceservice.controller;

import com.educonnect.complianceservice.model.Audit;
import com.educonnect.complianceservice.service.AuditService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@RequestMapping("/api/audits")
@RequiredArgsConstructor
@Slf4j
public class AuditController {

    private final AuditService auditService;

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Audit> createAudit(@Valid @RequestBody AuditRequest request) {
        Audit audit = auditService.createAudit(
                request.getOfficerId(), request.getScope(),
                Audit.AuditType.valueOf(request.getAuditType()),
                request.getScheduledDate());
        return ResponseEntity.status(HttpStatus.CREATED).body(audit);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Audit>> getAllAudits() {
        return ResponseEntity.ok(auditService.getAllAudits());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<Audit> getAuditById(@PathVariable Long id) {
        return ResponseEntity.ok(auditService.getAuditById(id));
    }

    @GetMapping("/officer/{officerId}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Audit>> getAuditsByOfficer(@PathVariable Long officerId) {
        return ResponseEntity.ok(auditService.getAuditsByOfficer(officerId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Audit>> getAuditsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(auditService.getAuditsByStatus(status));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Audit>> getAuditsByType(@PathVariable String type) {
        return ResponseEntity.ok(auditService.getAuditsByType(type));
    }

    @PutMapping("/{id}/start")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Audit> startAudit(@PathVariable Long id) {
        return ResponseEntity.ok(auditService.startAudit(id));
    }

    @PutMapping("/{id}/complete")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Audit> completeAudit(@PathVariable Long id,
                                                @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(auditService.completeAudit(
                id, body.get("findings"), body.get("recommendations")));
    }

    @PutMapping("/{id}/escalate")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Audit> escalateAudit(@PathVariable Long id,
                                                @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(auditService.escalateAudit(id, body.get("findings")));
    }

    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<String> cancelAudit(@PathVariable Long id) {
        auditService.cancelAudit(id);
        return ResponseEntity.ok("Audit cancelled successfully");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Audit> updateAudit(@PathVariable Long id,
                                              @Valid @RequestBody UpdateAuditRequest request) {
        Audit updated = auditService.updateAudit(id, request.getScope(),
                request.getFindings(), request.getRecommendations(),
                Audit.AuditStatus.valueOf(request.getStatus()));
        return ResponseEntity.ok(updated);
    }

    @Data
    public static class AuditRequest {
        @NotNull  private Long officerId;
        @NotBlank private String scope;
        @NotBlank private String auditType;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        private LocalDateTime scheduledDate;
    }

    @Data
    public static class UpdateAuditRequest {
        @NotBlank private String scope;
        private String findings;
        private String recommendations;
        @NotBlank private String status;
    }
}
