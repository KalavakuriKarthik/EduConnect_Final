package com.educonnect.studentservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "student_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Long studentId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocType docType;

    @NotBlank(message = "File URI is required")
    @Column(nullable = false)
    private String fileUri;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime uploadedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;

    private Long verifiedBy;
    private String remarks;

    public enum DocType { ID_PROOF, TRANSCRIPT, CERTIFICATE, PHOTO, OTHER }
    public enum VerificationStatus { PENDING, VERIFIED, REJECTED }
}
