package com.educonnect.complianceservice.service;

import com.educonnect.complianceservice.exception.ResourceNotFoundException;
import com.educonnect.complianceservice.model.Audit;
import com.educonnect.complianceservice.repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditService {

    private final AuditRepository auditRepository;

    @Transactional
    public Audit createAudit(Long officerId, String scope, Audit.AuditType auditType,
                              LocalDateTime scheduledDate) {
        log.info("Creating audit by officerId: {} scope: {}", officerId, scope);
        Audit audit = new Audit();
        audit.setOfficerId(officerId);
        audit.setScope(scope);
        audit.setAuditType(auditType);
        audit.setScheduledDate(scheduledDate);
        audit.setStatus(Audit.AuditStatus.PLANNED);
        Audit saved = auditRepository.save(audit);
        log.info("Audit created with ID: {}", saved.getAuditId());
        return saved;
    }

    public List<Audit> getAllAudits() {
        return auditRepository.findAll();
    }

    public Audit getAuditById(Long id) {
        return auditRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Audit not found with ID: " + id));
    }

    public List<Audit> getAuditsByOfficer(Long officerId) {
        return auditRepository.findByOfficerId(officerId);
    }

    public List<Audit> getAuditsByStatus(String status) {
        return auditRepository.findByStatus(Audit.AuditStatus.valueOf(status));
    }

    public List<Audit> getAuditsByType(String type) {
        return auditRepository.findByAuditType(Audit.AuditType.valueOf(type));
    }

    @Transactional
    public Audit startAudit(Long id) {
        Audit audit = getAuditById(id);
        audit.setStatus(Audit.AuditStatus.IN_PROGRESS);
        log.info("Audit started: {}", id);
        return auditRepository.save(audit);
    }

    @Transactional
    public Audit completeAudit(Long id, String findings, String recommendations) {
        Audit audit = getAuditById(id);
        audit.setFindings(findings);
        audit.setRecommendations(recommendations);
        audit.setStatus(Audit.AuditStatus.COMPLETED);
        audit.setCompletedDate(LocalDateTime.now());
        log.info("Audit completed: {}", id);
        return auditRepository.save(audit);
    }

    @Transactional
    public Audit updateAudit(Long id, String scope, String findings,
                              String recommendations, Audit.AuditStatus status) {
        Audit audit = getAuditById(id);
        audit.setScope(scope);
        audit.setFindings(findings);
        audit.setRecommendations(recommendations);
        audit.setStatus(status);
        if (status == Audit.AuditStatus.COMPLETED) {
            audit.setCompletedDate(LocalDateTime.now());
        }
        log.info("Audit updated: {}", id);
        return auditRepository.save(audit);
    }

    @Transactional
    public Audit escalateAudit(Long id, String findings) {
        Audit audit = getAuditById(id);
        audit.setStatus(Audit.AuditStatus.ESCALATED);
        audit.setFindings(findings);
        log.info("Audit escalated: {}", id);
        return auditRepository.save(audit);
    }

    @Transactional
    public void cancelAudit(Long id) {
        Audit audit = getAuditById(id);
        audit.setStatus(Audit.AuditStatus.CANCELLED);
        auditRepository.save(audit);
        log.info("Audit cancelled: {}", id);
    }
}
