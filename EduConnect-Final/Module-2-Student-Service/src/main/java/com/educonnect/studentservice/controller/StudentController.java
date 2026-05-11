package com.educonnect.studentservice.controller;

import com.educonnect.studentservice.model.Student;
import com.educonnect.studentservice.model.StudentDocument;
import com.educonnect.studentservice.service.StudentService;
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
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<Student> registerStudent(@Valid @RequestBody StudentRequest req) {
        Student student = studentService.registerStudent(
                req.getName(), req.getDob(), Student.Gender.valueOf(req.getGender()),
                req.getAddress(), req.getEmail(), req.getPhone(), req.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER', 'GOVERNMENT_AUDITOR')")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'PROGRAM_MANAGER', 'STUDENT')")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    public ResponseEntity<Student> getStudentByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(studentService.getStudentByUserId(userId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROGRAM_MANAGER')")
    public ResponseEntity<List<Student>> getStudentsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(studentService.getStudentsByStatus(status));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                  @Valid @RequestBody UpdateStudentRequest req) {
        return ResponseEntity.ok(studentService.updateStudent(
                id, req.getName(), req.getAddress(), req.getPhone(),
                Student.StudentStatus.valueOf(req.getStatus())));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deactivated successfully");
    }

    // Document endpoints
    @PostMapping("/{id}/documents")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    public ResponseEntity<StudentDocument> uploadDocument(@PathVariable Long id,
                                                           @Valid @RequestBody DocumentRequest req) {
        StudentDocument doc = studentService.uploadDocument(
                id, StudentDocument.DocType.valueOf(req.getDocType()),
                req.getFileUri(), req.getRemarks());
        return ResponseEntity.status(HttpStatus.CREATED).body(doc);
    }

    @GetMapping("/{id}/documents")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<List<StudentDocument>> getDocumentsByStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getDocumentsByStudent(id));
    }

    @GetMapping("/documents/pending")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<List<StudentDocument>> getPendingDocuments() {
        return ResponseEntity.ok(studentService.getPendingDocuments());
    }

    @PutMapping("/documents/{docId}/verify")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'COMPLIANCE_OFFICER')")
    public ResponseEntity<StudentDocument> verifyDocument(@PathVariable Long docId,
                                                           @Valid @RequestBody VerifyRequest req) {
        return ResponseEntity.ok(studentService.verifyDocument(
                docId, StudentDocument.VerificationStatus.valueOf(req.getStatus()),
                req.getVerifiedBy(), req.getRemarks()));
    }

    @Data public static class StudentRequest {
        @NotBlank private String name;
        @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate dob;
        private String gender;
        private String address;
        private String email;
        private String phone;
        private Long userId;
    }
    @Data public static class UpdateStudentRequest {
        @NotBlank private String name;
        private String address;
        private String phone;
        @NotBlank private String status;
    }
    @Data public static class DocumentRequest {
        @NotBlank private String docType;
        @NotBlank private String fileUri;
        private String remarks;
    }
    @Data public static class VerifyRequest {
        @NotBlank private String status;
        private Long verifiedBy;
        private String remarks;
    }
}
