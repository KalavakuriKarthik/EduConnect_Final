package com.educonnect.assessmentservice.controller;

import com.educonnect.assessmentservice.model.Submission;
import com.educonnect.assessmentservice.service.SubmissionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@Slf4j
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    public ResponseEntity<Submission> submitAssessment(@Valid @RequestBody SubmitRequest request) {
        Submission submission = submissionService.submitAssessment(
                request.getAssessmentId(), request.getStudentId(),
                request.getFileUri(), request.getRemarks());
        return ResponseEntity.status(HttpStatus.CREATED).body(submission);
    }

    @PutMapping("/{id}/grade")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Submission> gradeSubmission(@PathVariable Long id,
                                                       @Valid @RequestBody GradeRequest request) {
        Submission graded = submissionService.gradeSubmission(
                id, request.getMarksObtained(), request.getRemarks(), request.getGradedBy());
        return ResponseEntity.ok(graded);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<List<Submission>> getAllSubmissions() {
        return ResponseEntity.ok(submissionService.getAllSubmissions());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT')")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    @GetMapping("/assessment/{assessmentId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Submission>> getSubmissionsByAssessment(@PathVariable Long assessmentId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByAssessment(assessmentId));
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Submission>> getSubmissionsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByStudent(studentId));
    }

    @GetMapping("/assessment/{assessmentId}/count")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getSubmissionCount(@PathVariable Long assessmentId) {
        return ResponseEntity.ok(Map.of("count",
                submissionService.getSubmissionCountForAssessment(assessmentId)));
    }

    @Data
    public static class SubmitRequest {
        @NotNull private Long assessmentId;
        @NotNull private Long studentId;
        private String fileUri;
        private String remarks;
    }

    @Data
    public static class GradeRequest {
        @NotNull private Integer marksObtained;
        private String remarks;
        private Long gradedBy;
    }
}
