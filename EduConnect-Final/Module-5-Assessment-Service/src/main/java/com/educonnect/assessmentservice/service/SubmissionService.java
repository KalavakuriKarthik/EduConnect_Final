package com.educonnect.assessmentservice.service;

import com.educonnect.assessmentservice.exception.ResourceNotFoundException;
import com.educonnect.assessmentservice.model.Submission;
import com.educonnect.assessmentservice.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssessmentService assessmentService;
    private final ProgressService progressService;

    @Transactional
    public Submission submitAssessment(Long assessmentId, Long studentId,
                                        String fileUri, String remarks) {
        log.info("Student {} submitting assessment {}", studentId, assessmentId);
        // Validate assessment exists
        assessmentService.getAssessmentById(assessmentId);

        Submission submission = new Submission();
        submission.setAssessmentId(assessmentId);
        submission.setStudentId(studentId);
        submission.setFileUri(fileUri);
        submission.setRemarks(remarks);
        submission.setStatus(Submission.SubmissionStatus.SUBMITTED);

        Submission saved = submissionRepository.save(submission);
        log.info("Submission created with ID: {}", saved.getSubmissionId());
        return saved;
    }

    @Transactional
    public Submission gradeSubmission(Long submissionId, Integer marksObtained,
                                       String remarks, Long gradedBy) {
        log.info("Grading submission: {}", submissionId);
        Submission submission = getSubmissionById(submissionId);
        submission.setMarksObtained(marksObtained);
        submission.setRemarks(remarks);
        submission.setGradedBy(gradedBy);
        submission.setStatus(Submission.SubmissionStatus.GRADED);

        Submission graded = submissionRepository.save(submission);

        // Update progress after grading
        var assessment = assessmentService.getAssessmentById(submission.getAssessmentId());
        progressService.recalculateProgress(submission.getStudentId(), assessment.getCourseId());

        return graded;
    }

    public Submission getSubmissionById(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found with ID: " + id));
    }

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    public List<Submission> getSubmissionsByAssessment(Long assessmentId) {
        return submissionRepository.findByAssessmentId(assessmentId);
    }

    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    public long getSubmissionCountForAssessment(Long assessmentId) {
        return submissionRepository.countByAssessmentId(assessmentId);
    }
}
