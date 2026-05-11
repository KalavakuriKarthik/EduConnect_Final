package com.educonnect.assessmentservice.repository;

import com.educonnect.assessmentservice.model.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssessmentRepository extends JpaRepository<Assessment, Long> {
    List<Assessment> findByCourseId(Long courseId);
    List<Assessment> findByType(Assessment.AssessmentType type);
    List<Assessment> findByStatus(Assessment.AssessmentStatus status);
    List<Assessment> findByCourseIdAndStatus(Long courseId, Assessment.AssessmentStatus status);
    List<Assessment> findByCreatedBy(Long createdBy);
}
