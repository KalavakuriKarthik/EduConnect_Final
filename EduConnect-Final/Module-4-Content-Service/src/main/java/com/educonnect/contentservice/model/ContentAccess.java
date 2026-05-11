package com.educonnect.contentservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "content_access")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContentAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accessId;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Long studentId;

    @NotNull(message = "Content ID is required")
    @Column(nullable = false)
    private Long contentId;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime accessDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessStatus status = AccessStatus.ACCESSED;

    private Integer durationSeconds;

    public enum AccessStatus {
        ACCESSED, COMPLETED, IN_PROGRESS
    }
}
