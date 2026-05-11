package com.educonnect.reportingservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportScope scope;

    // JSON: flexible metrics payload
    @Column(columnDefinition = "TEXT", nullable = false)
    private String metrics;

    private String title;
    private String description;
    private Long generatedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportStatus status = ReportStatus.GENERATED;

    // Optional: filter reference (courseId, programId, etc.)
    private Long referenceId;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime generatedDate;

    public enum ReportScope {
        COURSE, ASSESSMENT, PROGRAM, COMPLIANCE, STUDENT, CONTENT, OVERALL
    }

    public enum ReportStatus {
        GENERATED, ARCHIVED, DRAFT
    }
}
