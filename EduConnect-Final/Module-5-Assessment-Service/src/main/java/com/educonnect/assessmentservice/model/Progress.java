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
@Table(name = "progress")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long progressId;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Long studentId;

    @NotNull(message = "Course ID is required")
    @Column(nullable = false)
    private Long courseId;

    // JSON metrics: completionPercentage, totalAssessments, passed, failed, avgScore
    @Column(columnDefinition = "TEXT")
    private String metricsJson;

    private Double completionPercentage;

    private Integer totalAssessments;

    private Integer assessmentsPassed;

    private Integer assessmentsFailed;

    private Double averageScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProgressStatus status = ProgressStatus.IN_PROGRESS;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum ProgressStatus {
        IN_PROGRESS, COMPLETED, DROPPED
    }
}
