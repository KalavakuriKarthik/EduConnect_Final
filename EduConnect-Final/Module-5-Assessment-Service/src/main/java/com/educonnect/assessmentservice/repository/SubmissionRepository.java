package com.educonnect.assessmentservice.repository;

import com.educonnect.assessmentservice.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByAssessmentId(Long assessmentId);
    List<Submission> findByStudentId(Long studentId);
    List<Submission> findByStudentIdAndAssessmentId(Long studentId, Long assessmentId);
    List<Submission> findByStatus(Submission.SubmissionStatus status);
    long countByAssessmentId(Long assessmentId);
    Optional<Submission> findFirstByStudentIdAndAssessmentId(Long studentId, Long assessmentId);
}
