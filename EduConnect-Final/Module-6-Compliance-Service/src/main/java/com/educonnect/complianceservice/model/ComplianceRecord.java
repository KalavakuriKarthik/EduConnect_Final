package com.educonnect.complianceservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long complianceId;

    @NotNull(message = "Entity ID is required")
    @Column(nullable = false)
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntityType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceResult result;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private Long reviewedBy;

    private String policyReference;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceStatus status = ComplianceStatus.PENDING;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDateTime reviewDate;

    public enum EntityType {
        COURSE, ASSESSMENT, PROGRAM, CONTENT, USER
    }

    public enum ComplianceResult {
        COMPLIANT, NON_COMPLIANT, PARTIALLY_COMPLIANT, UNDER_REVIEW
    }

    public enum ComplianceStatus {
        PENDING, REVIEWED, CLOSED, ESCALATED
    }
}
