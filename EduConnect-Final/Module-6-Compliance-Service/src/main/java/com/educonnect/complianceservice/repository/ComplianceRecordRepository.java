package com.educonnect.complianceservice.repository;

import com.educonnect.complianceservice.model.ComplianceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord, Long> {
    List<ComplianceRecord> findByEntityId(Long entityId);
    List<ComplianceRecord> findByType(ComplianceRecord.EntityType type);
    List<ComplianceRecord> findByResult(ComplianceRecord.ComplianceResult result);
    List<ComplianceRecord> findByStatus(ComplianceRecord.ComplianceStatus status);
    List<ComplianceRecord> findByReviewedBy(Long reviewedBy);
    List<ComplianceRecord> findByTypeAndResult(ComplianceRecord.EntityType type,
                                                ComplianceRecord.ComplianceResult result);
    long countByResult(ComplianceRecord.ComplianceResult result);
}
