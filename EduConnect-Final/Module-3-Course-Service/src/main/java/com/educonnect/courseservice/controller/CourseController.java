package com.educonnect.courseservice.controller;

import com.educonnect.courseservice.model.Course;
import com.educonnect.courseservice.model.Curriculum;
import com.educonnect.courseservice.model.Enrollment;
import com.educonnect.courseservice.service.CourseService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseService courseService;

    // ── COURSE ───────────────────────────────────────────────
    @PostMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Course> createCourse(@Valid @RequestBody CourseRequest req) {
        Course course = courseService.createCourse(req.getTitle(), req.getDescription(),
                req.getTeacherId(), req.getStartDate(), req.getEndDate(),
                req.getCategory(), req.getMaxStudents(), req.getCreditHours());
        return ResponseEntity.status(HttpStatus.CREATED).body(course);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','STUDENT','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping("/teacher/{teacherId}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Course>> getCoursesByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(courseService.getCoursesByTeacher(teacherId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Course>> getCoursesByStatus(@PathVariable String status) {
        return ResponseEntity.ok(courseService.getCoursesByStatus(status));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<List<Course>> searchCourses(@RequestParam String keyword) {
        return ResponseEntity.ok(courseService.searchCourses(keyword));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN')")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id,
                                                @Valid @RequestBody UpdateCourseRequest req) {
        Course updated = courseService.updateCourse(id, req.getTitle(), req.getDescription(),
                req.getStartDate(), req.getEndDate(), req.getCategory(),
                Course.CourseStatus.valueOf(req.getStatus()));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Course archived successfully");
    }

    // ── CURRICULUM ───────────────────────────────────────────
    @PostMapping("/{courseId}/curriculum")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN')")
    public ResponseEntity<Curriculum> createCurriculum(@PathVariable Long courseId,
                                                        @Valid @RequestBody CurriculumRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCurriculum(courseId, req.getTopicsJson(), req.getDescription()));
    }

    @GetMapping("/{courseId}/curriculum")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Curriculum> getCurriculumByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getCurriculumByCourse(courseId));
    }

    @PutMapping("/curriculum/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN')")
    public ResponseEntity<Curriculum> updateCurriculum(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateCurriculumRequest req) {
        return ResponseEntity.ok(courseService.updateCurriculum(id, req.getTopicsJson(),
                req.getDescription(), Curriculum.CurriculumStatus.valueOf(req.getStatus())));
    }

    // ── ENROLLMENT ───────────────────────────────────────────
    @PostMapping("/enroll")
    @PreAuthorize("hasAnyRole('STUDENT','ADMIN','TEACHER')")
    public ResponseEntity<Enrollment> enrollStudent(@Valid @RequestBody EnrollRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.enrollStudent(req.getStudentId(), req.getCourseId()));
    }

    @GetMapping("/enrollments")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Enrollment>> getAllEnrollments() {
        return ResponseEntity.ok(courseService.getAllEnrollments());
    }

    @GetMapping("/enrollments/student/{studentId}")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(courseService.getEnrollmentsByStudent(studentId));
    }

    @GetMapping("/{courseId}/enrollments")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getEnrollmentsByCourse(courseId));
    }

    @GetMapping("/{courseId}/enrollments/count")
    @PreAuthorize("hasAnyRole('TEACHER','ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getEnrollmentCount(@PathVariable Long courseId) {
        return ResponseEntity.ok(Map.of("count", courseService.getEnrollmentCount(courseId)));
    }

    @PutMapping("/enrollments/{enrollmentId}/status")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<Enrollment> updateEnrollmentStatus(@PathVariable Long enrollmentId,
                                                              @RequestBody EnrollStatusRequest req) {
        return ResponseEntity.ok(courseService.updateEnrollmentStatus(enrollmentId,
                Enrollment.EnrollmentStatus.valueOf(req.getStatus()), req.getRemarks()));
    }

    // ── REQUEST DTOs ─────────────────────────────────────────
    @Data public static class CourseRequest {
        @NotBlank private String title;
        private String description;
        @NotNull  private Long teacherId;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate startDate;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate endDate;
        private String category;
        private Integer maxStudents;
        private Integer creditHours;
    }

    @Data public static class UpdateCourseRequest {
        @NotBlank private String title;
        private String description;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate startDate;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate endDate;
        private String category;
        @NotBlank private String status;
    }

    @Data public static class CurriculumRequest {
        @NotBlank private String topicsJson;
        private String description;
    }

    @Data public static class UpdateCurriculumRequest {
        @NotBlank private String topicsJson;
        private String description;
        @NotBlank private String status;
    }

    @Data public static class EnrollRequest {
        @NotNull private Long studentId;
        @NotNull private Long courseId;
    }

    @Data public static class EnrollStatusRequest {
        @NotBlank private String status;
        private String remarks;
    }
}
