package com.educonnect.studentservice.service;

import com.educonnect.studentservice.exception.DuplicateResourceException;
import com.educonnect.studentservice.exception.ResourceNotFoundException;
import com.educonnect.studentservice.model.Student;
import com.educonnect.studentservice.model.StudentDocument;
import com.educonnect.studentservice.repository.StudentDocumentRepository;
import com.educonnect.studentservice.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentDocumentRepository documentRepository;

    @Transactional
    public Student registerStudent(String name, LocalDate dob, Student.Gender gender,
                                    String address, String email, String phone, Long userId) {
        log.info("Registering student: {}", name);
        if (email != null && studentRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Student already registered with email: " + email);
        }
        Student student = new Student();
        student.setName(name);
        student.setDob(dob);
        student.setGender(gender);
        student.setAddress(address);
        student.setEmail(email);
        student.setPhone(phone);
        student.setUserId(userId);
        student.setStatus(Student.StudentStatus.ACTIVE);
        Student saved = studentRepository.save(student);
        log.info("Student registered with ID: {}", saved.getStudentId());
        return saved;
    }

    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
    }

    public Student getStudentByUserId(Long userId) {
        return studentRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found for userId: " + userId));
    }

    public List<Student> getStudentsByStatus(String status) {
        return studentRepository.findByStatus(Student.StudentStatus.valueOf(status));
    }

    @Transactional
    public Student updateStudent(Long id, String name, String address,
                                  String phone, Student.StudentStatus status) {
        Student student = getStudentById(id);
        student.setName(name);
        student.setAddress(address);
        student.setPhone(phone);
        student.setStatus(status);
        log.info("Student updated: {}", id);
        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        student.setStatus(Student.StudentStatus.INACTIVE);
        studentRepository.save(student);
        log.info("Student deactivated: {}", id);
    }

    // Document management
    @Transactional
    public StudentDocument uploadDocument(Long studentId, StudentDocument.DocType docType,
                                           String fileUri, String remarks) {
        getStudentById(studentId); // validate student exists
        StudentDocument doc = new StudentDocument();
        doc.setStudentId(studentId);
        doc.setDocType(docType);
        doc.setFileUri(fileUri);
        doc.setRemarks(remarks);
        doc.setVerificationStatus(StudentDocument.VerificationStatus.PENDING);
        log.info("Document uploaded for studentId: {}", studentId);
        return documentRepository.save(doc);
    }

    public List<StudentDocument> getDocumentsByStudent(Long studentId) {
        return documentRepository.findByStudentId(studentId);
    }

    public StudentDocument getDocumentById(Long docId) {
        return documentRepository.findById(docId)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found with ID: " + docId));
    }

    @Transactional
    public StudentDocument verifyDocument(Long docId, StudentDocument.VerificationStatus status,
                                           Long verifiedBy, String remarks) {
        StudentDocument doc = getDocumentById(docId);
        doc.setVerificationStatus(status);
        doc.setVerifiedBy(verifiedBy);
        doc.setRemarks(remarks);
        log.info("Document {} verification status set to: {}", docId, status);
        return documentRepository.save(doc);
    }

    public List<StudentDocument> getPendingDocuments() {
        return documentRepository.findByVerificationStatus(StudentDocument.VerificationStatus.PENDING);
    }
}
