package com.educonnect.assessmentservice.service;

import com.educonnect.assessmentservice.exception.ResourceNotFoundException;
import com.educonnect.assessmentservice.model.Assessment;
import com.educonnect.assessmentservice.repository.AssessmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AssessmentService {

    private final AssessmentRepository assessmentRepository;

    @Transactional
    public Assessment createAssessment(Long courseId, String title, Assessment.AssessmentType type,
                                        LocalDate dueDate, Integer totalMarks, Integer passingMarks,
                                        String description, Long createdBy) {
        log.info("Creating assessment for courseId: {}", courseId);
        Assessment assessment = new Assessment();
        assessment.setCourseId(courseId);
        assessment.setTitle(title);
        assessment.setType(type);
        assessment.setDueDate(dueDate);
        assessment.setTotalMarks(totalMarks);
        assessment.setPassingMarks(passingMarks);
        assessment.setDescription(description);
        assessment.setCreatedBy(createdBy);
        assessment.setStatus(Assessment.AssessmentStatus.ACTIVE);
        Assessment saved = assessmentRepository.save(assessment);
        log.info("Assessment created with ID: {}", saved.getAssessmentId());
        return saved;
    }

    public List<Assessment> getAllAssessments() {
        return assessmentRepository.findAll();
    }

    public Assessment getAssessmentById(Long id) {
        return assessmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found with ID: " + id));
    }

    public List<Assessment> getAssessmentsByCourse(Long courseId) {
        return assessmentRepository.findByCourseId(courseId);
    }

    public List<Assessment> getAssessmentsByType(String type) {
        return assessmentRepository.findByType(Assessment.AssessmentType.valueOf(type));
    }

    public List<Assessment> getAssessmentsByStatus(String status) {
        return assessmentRepository.findByStatus(Assessment.AssessmentStatus.valueOf(status));
    }

    @Transactional
    public Assessment updateAssessment(Long id, String title, LocalDate dueDate,
                                        Integer totalMarks, Integer passingMarks,
                                        String description, Assessment.AssessmentStatus status) {
        Assessment assessment = getAssessmentById(id);
        assessment.setTitle(title);
        assessment.setDueDate(dueDate);
        assessment.setTotalMarks(totalMarks);
        assessment.setPassingMarks(passingMarks);
        assessment.setDescription(description);
        assessment.setStatus(status);
        log.info("Assessment updated: {}", id);
        return assessmentRepository.save(assessment);
    }

    @Transactional
    public void deleteAssessment(Long id) {
        Assessment assessment = getAssessmentById(id);
        assessment.setStatus(Assessment.AssessmentStatus.ARCHIVED);
        assessmentRepository.save(assessment);
        log.info("Assessment archived: {}", id);
    }
}
