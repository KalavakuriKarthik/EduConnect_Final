package com.educonnect.complianceservice.repository;

import com.educonnect.complianceservice.model.Audit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditRepository extends JpaRepository<Audit, Long> {
    List<Audit> findByOfficerId(Long officerId);
    List<Audit> findByStatus(Audit.AuditStatus status);
    List<Audit> findByAuditType(Audit.AuditType auditType);
    List<Audit> findByScopeContaining(String scope);
}
