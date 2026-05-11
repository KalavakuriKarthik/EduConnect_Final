package com.educonnect.complianceservice.service;

import com.educonnect.complianceservice.exception.ResourceNotFoundException;
import com.educonnect.complianceservice.model.ComplianceRecord;
import com.educonnect.complianceservice.repository.ComplianceRecordRepository;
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
public class ComplianceService {

    private final ComplianceRecordRepository complianceRecordRepository;

    @Transactional
    public ComplianceRecord createComplianceRecord(Long entityId,
                                                    ComplianceRecord.EntityType type,
                                                    ComplianceRecord.ComplianceResult result,
                                                    String notes, Long reviewedBy,
                                                    String policyReference) {
        log.info("Creating compliance record for entityId: {} type: {}", entityId, type);
        ComplianceRecord record = new ComplianceRecord();
        record.setEntityId(entityId);
        record.setType(type);
        record.setResult(result);
        record.setNotes(notes);
        record.setReviewedBy(reviewedBy);
        record.setPolicyReference(policyReference);
        record.setStatus(ComplianceRecord.ComplianceStatus.PENDING);
        record.setReviewDate(LocalDateTime.now());
        ComplianceRecord saved = complianceRecordRepository.save(record);
        log.info("Compliance record created with ID: {}", saved.getComplianceId());
        return saved;
    }

    public List<ComplianceRecord> getAllComplianceRecords() {
        return complianceRecordRepository.findAll();
    }

    public ComplianceRecord getComplianceRecordById(Long id) {
        return complianceRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Compliance record not found with ID: " + id));
    }

    public List<ComplianceRecord> getRecordsByEntityId(Long entityId) {
        return complianceRecordRepository.findByEntityId(entityId);
    }

    public List<ComplianceRecord> getRecordsByType(String type) {
        return complianceRecordRepository.findByType(
                ComplianceRecord.EntityType.valueOf(type));
    }

    public List<ComplianceRecord> getRecordsByResult(String result) {
        return complianceRecordRepository.findByResult(
                ComplianceRecord.ComplianceResult.valueOf(result));
    }

    public List<ComplianceRecord> getRecordsByStatus(String status) {
        return complianceRecordRepository.findByStatus(
                ComplianceRecord.ComplianceStatus.valueOf(status));
    }

    @Transactional
    public ComplianceRecord updateComplianceRecord(Long id,
                                                    ComplianceRecord.ComplianceResult result,
                                                    String notes,
                                                    ComplianceRecord.ComplianceStatus status,
                                                    String policyReference) {
        ComplianceRecord record = getComplianceRecordById(id);
        record.setResult(result);
        record.setNotes(notes);
        record.setStatus(status);
        record.setPolicyReference(policyReference);
        record.setReviewDate(LocalDateTime.now());
        log.info("Compliance record updated: {}", id);
        return complianceRecordRepository.save(record);
    }

    @Transactional
    public ComplianceRecord closeRecord(Long id, String notes) {
        ComplianceRecord record = getComplianceRecordById(id);
        record.setStatus(ComplianceRecord.ComplianceStatus.CLOSED);
        record.setNotes(notes);
        log.info("Compliance record closed: {}", id);
        return complianceRecordRepository.save(record);
    }

    public Map<String, Long> getComplianceSummary() {
        Map<String, Long> summary = new HashMap<>();
        for (ComplianceRecord.ComplianceResult result : ComplianceRecord.ComplianceResult.values()) {
            summary.put(result.name(), complianceRecordRepository.countByResult(result));
        }
        summary.put("TOTAL", complianceRecordRepository.count());
        return summary;
    }
}
