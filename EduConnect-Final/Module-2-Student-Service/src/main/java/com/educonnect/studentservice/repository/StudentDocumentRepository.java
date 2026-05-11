package com.educonnect.studentservice.repository;

import com.educonnect.studentservice.model.StudentDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentDocumentRepository extends JpaRepository<StudentDocument, Long> {
    List<StudentDocument> findByStudentId(Long studentId);
    List<StudentDocument> findByStudentIdAndDocType(Long studentId, StudentDocument.DocType docType);
    List<StudentDocument> findByVerificationStatus(StudentDocument.VerificationStatus status);
}
