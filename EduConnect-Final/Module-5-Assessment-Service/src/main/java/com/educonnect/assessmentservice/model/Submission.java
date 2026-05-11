package com.educonnect.assessmentservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long submissionId;

    @NotNull(message = "Assessment ID is required")
    @Column(nullable = false)
    private Long assessmentId;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Long studentId;

    private String fileUri;

    private String remarks;

    private Integer marksObtained;

    private Long gradedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubmissionStatus status = SubmissionStatus.SUBMITTED;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime submittedDate;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum SubmissionStatus {
        SUBMITTED, GRADED, RETURNED, LATE
    }
}
