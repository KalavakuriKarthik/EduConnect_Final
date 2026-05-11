package com.educonnect.assessmentservice.controller;

import com.educonnect.assessmentservice.model.Progress;
import com.educonnect.assessmentservice.service.ProgressService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
@Slf4j
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping("/initialize")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT')")
    public ResponseEntity<Progress> initializeProgress(@Valid @RequestBody InitProgressRequest req) {
        Progress progress = progressService.initializeProgress(req.getStudentId(), req.getCourseId());
        return ResponseEntity.status(HttpStatus.CREATED).body(progress);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Progress>> getAllProgress() {
        return ResponseEntity.ok(progressService.getAllProgress());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<Progress> getProgressById(@PathVariable Long id) {
        return ResponseEntity.ok(progressService.getProgressById(id));
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Progress>> getProgressByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(progressService.getProgressByStudent(studentId));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Progress>> getProgressByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(progressService.getProgressByCourse(courseId));
    }

    @GetMapping("/student/{studentId}/course/{courseId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<Progress> getProgressByStudentAndCourse(
            @PathVariable Long studentId, @PathVariable Long courseId) {
        return ResponseEntity.ok(progressService.getProgressByStudentAndCourse(studentId, courseId));
    }

    @PostMapping("/recalculate/student/{studentId}/course/{courseId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<String> recalculateProgress(
            @PathVariable Long studentId, @PathVariable Long courseId) {
        progressService.recalculateProgress(studentId, courseId);
        return ResponseEntity.ok("Progress recalculated successfully");
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Progress> updateStatus(@PathVariable Long id,
                                                  @Valid @RequestBody StatusRequest req) {
        Progress updated = progressService.updateProgressStatus(
                id, Progress.ProgressStatus.valueOf(req.getStatus()));
        return ResponseEntity.ok(updated);
    }

    @Data
    public static class InitProgressRequest {
        @NotNull private Long studentId;
        @NotNull private Long courseId;
    }

    @Data
    public static class StatusRequest {
        @NotBlank private String status;
    }
}
