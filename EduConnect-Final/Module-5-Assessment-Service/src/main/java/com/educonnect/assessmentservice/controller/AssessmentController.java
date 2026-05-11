package com.educonnect.assessmentservice.controller;

import com.educonnect.assessmentservice.model.Assessment;
import com.educonnect.assessmentservice.service.AssessmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/assessments")
@RequiredArgsConstructor
@Slf4j
public class AssessmentController {

    private final AssessmentService assessmentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Assessment> createAssessment(@Valid @RequestBody AssessmentRequest request) {
        Assessment assessment = assessmentService.createAssessment(
                request.getCourseId(), request.getTitle(),
                Assessment.AssessmentType.valueOf(request.getType()),
                request.getDueDate(), request.getTotalMarks(),
                request.getPassingMarks(), request.getDescription(), request.getCreatedBy());
        return ResponseEntity.status(HttpStatus.CREATED).body(assessment);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<List<Assessment>> getAllAssessments() {
        return ResponseEntity.ok(assessmentService.getAllAssessments());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<Assessment> getAssessmentById(@PathVariable Long id) {
        return ResponseEntity.ok(assessmentService.getAssessmentById(id));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Assessment>> getAssessmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(assessmentService.getAssessmentsByCourse(courseId));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Assessment>> getAssessmentsByType(@PathVariable String type) {
        return ResponseEntity.ok(assessmentService.getAssessmentsByType(type));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Assessment>> getAssessmentsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(assessmentService.getAssessmentsByStatus(status));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Assessment> updateAssessment(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateAssessmentRequest req) {
        Assessment updated = assessmentService.updateAssessment(
                id, req.getTitle(), req.getDueDate(), req.getTotalMarks(),
                req.getPassingMarks(), req.getDescription(),
                Assessment.AssessmentStatus.valueOf(req.getStatus()));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteAssessment(@PathVariable Long id) {
        assessmentService.deleteAssessment(id);
        return ResponseEntity.ok("Assessment archived successfully");
    }

    @Data
    public static class AssessmentRequest {
        @NotNull private Long courseId;
        @NotBlank private String title;
        @NotBlank private String type;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate dueDate;
        private Integer totalMarks;
        private Integer passingMarks;
        private String description;
        private Long createdBy;
    }

    @Data
    public static class UpdateAssessmentRequest {
        @NotBlank private String title;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate dueDate;
        private Integer totalMarks;
        private Integer passingMarks;
        private String description;
        @NotBlank private String status;
    }
}
