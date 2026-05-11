package com.educonnect.contentservice.controller;

import com.educonnect.contentservice.model.Content;
import com.educonnect.contentservice.model.ContentAccess;
import com.educonnect.contentservice.service.ContentService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/contents")
@RequiredArgsConstructor
@Slf4j
public class ContentController {

    private final ContentService contentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Content> uploadContent(@Valid @RequestBody ContentRequest request) {
        Content content = contentService.uploadContent(
                request.getCourseId(), request.getTitle(),
                Content.ContentType.valueOf(request.getType()),
                request.getFileUri(), request.getDescription(), request.getUploadedBy());
        return ResponseEntity.status(HttpStatus.CREATED).body(content);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Content>> getAllContent() {
        return ResponseEntity.ok(contentService.getAllContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<Content> getContentById(@PathVariable Long id) {
        return ResponseEntity.ok(contentService.getContentById(id));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Content>> getContentByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(contentService.getContentByCourse(courseId));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'STUDENT')")
    public ResponseEntity<List<Content>> getContentByType(@PathVariable String type) {
        return ResponseEntity.ok(contentService.getContentByType(type));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Content> updateContent(@PathVariable Long id,
                                                  @Valid @RequestBody UpdateContentRequest request) {
        Content updated = contentService.updateContent(id, request.getTitle(),
                request.getDescription(), request.getFileUri(),
                Content.ContentStatus.valueOf(request.getStatus()));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<String> deleteContent(@PathVariable Long id) {
        contentService.deleteContent(id);
        return ResponseEntity.ok("Content archived successfully");
    }

    // Content Access Endpoints
    @PostMapping("/access")
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    public ResponseEntity<ContentAccess> recordAccess(@Valid @RequestBody AccessRequest request) {
        ContentAccess access = contentService.recordAccess(
                request.getStudentId(), request.getContentId(),
                ContentAccess.AccessStatus.valueOf(request.getStatus()),
                request.getDurationSeconds());
        return ResponseEntity.status(HttpStatus.CREATED).body(access);
    }

    @GetMapping("/access/student/{studentId}")
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<ContentAccess>> getAccessByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(contentService.getAccessByStudent(studentId));
    }

    @GetMapping("/access/content/{contentId}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<ContentAccess>> getAccessByContent(@PathVariable Long contentId) {
        return ResponseEntity.ok(contentService.getAccessByContent(contentId));
    }

    @GetMapping("/access/content/{contentId}/count")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getAccessCount(@PathVariable Long contentId) {
        return ResponseEntity.ok(Map.of("accessCount", contentService.getAccessCount(contentId)));
    }

    @GetMapping("/access")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<List<ContentAccess>> getAllAccessLogs() {
        return ResponseEntity.ok(contentService.getAllAccessLogs());
    }

    @Data
    public static class ContentRequest {
        @NotNull private Long courseId;
        @NotBlank private String title;
        @NotBlank private String type;
        @NotBlank private String fileUri;
        private String description;
        private Long uploadedBy;
    }

    @Data
    public static class UpdateContentRequest {
        @NotBlank private String title;
        private String description;
        @NotBlank private String fileUri;
        @NotBlank private String status;
    }

    @Data
    public static class AccessRequest {
        @NotNull private Long studentId;
        @NotNull private Long contentId;
        @NotBlank private String status;
        private Integer durationSeconds;
    }
}
