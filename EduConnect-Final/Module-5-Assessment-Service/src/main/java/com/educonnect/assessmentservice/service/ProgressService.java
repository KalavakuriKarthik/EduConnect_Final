package com.educonnect.assessmentservice.service;

import com.educonnect.assessmentservice.exception.ResourceNotFoundException;
import com.educonnect.assessmentservice.model.Assessment;
import com.educonnect.assessmentservice.model.Progress;
import com.educonnect.assessmentservice.model.Submission;
import com.educonnect.assessmentservice.repository.AssessmentRepository;
import com.educonnect.assessmentservice.repository.ProgressRepository;
import com.educonnect.assessmentservice.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final AssessmentRepository assessmentRepository;
    private final SubmissionRepository submissionRepository;

    @Transactional
    public Progress initializeProgress(Long studentId, Long courseId) {
        log.info("Initializing progress for student {} in course {}", studentId, courseId);
        return progressRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseGet(() -> {
                    Progress p = new Progress();
                    p.setStudentId(studentId);
                    p.setCourseId(courseId);
                    p.setCompletionPercentage(0.0);
                    p.setTotalAssessments(0);
                    p.setAssessmentsPassed(0);
                    p.setAssessmentsFailed(0);
                    p.setAverageScore(0.0);
                    p.setStatus(Progress.ProgressStatus.IN_PROGRESS);
                    return progressRepository.save(p);
                });
    }

    @Transactional
    public void recalculateProgress(Long studentId, Long courseId) {
        log.info("Recalculating progress for student {} in course {}", studentId, courseId);

        List<Assessment> courseAssessments = assessmentRepository.findByCourseIdAndStatus(
                courseId, Assessment.AssessmentStatus.ACTIVE);

        List<Submission> studentSubmissions = submissionRepository.findByStudentId(studentId)
                .stream()
                .filter(s -> courseAssessments.stream()
                        .anyMatch(a -> a.getAssessmentId().equals(s.getAssessmentId())))
                .toList();

        List<Submission> gradedSubmissions = studentSubmissions.stream()
                .filter(s -> s.getStatus() == Submission.SubmissionStatus.GRADED)
                .toList();

        int total = courseAssessments.size();
        int passed = 0;
        int failed = 0;
        double totalScore = 0;

        for (Submission sub : gradedSubmissions) {
            Assessment assessment = courseAssessments.stream()
                    .filter(a -> a.getAssessmentId().equals(sub.getAssessmentId()))
                    .findFirst().orElse(null);
            if (assessment != null && sub.getMarksObtained() != null) {
                totalScore += sub.getMarksObtained();
                if (assessment.getPassingMarks() != null &&
                    sub.getMarksObtained() >= assessment.getPassingMarks()) {
                    passed++;
                } else {
                    failed++;
                }
            }
        }

        double avgScore = gradedSubmissions.isEmpty() ? 0 :
                totalScore / gradedSubmissions.size();
        double completion = total == 0 ? 0 :
                ((double) gradedSubmissions.size() / total) * 100;

        Progress progress = progressRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseGet(() -> {
                    Progress p = new Progress();
                    p.setStudentId(studentId);
                    p.setCourseId(courseId);
                    return p;
                });

        progress.setTotalAssessments(total);
        progress.setAssessmentsPassed(passed);
        progress.setAssessmentsFailed(failed);
        progress.setAverageScore(avgScore);
        progress.setCompletionPercentage(completion);
        progress.setMetricsJson(String.format(
                "{\"total\":%d,\"passed\":%d,\"failed\":%d,\"avgScore\":%.2f,\"completion\":%.2f}",
                total, passed, failed, avgScore, completion));

        if (completion >= 100) {
            progress.setStatus(Progress.ProgressStatus.COMPLETED);
        } else {
            progress.setStatus(Progress.ProgressStatus.IN_PROGRESS);
        }

        progressRepository.save(progress);
        log.info("Progress updated for student {} in course {}: {}%", studentId, courseId, completion);
    }

    public Progress getProgressById(Long id) {
        return progressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progress not found with ID: " + id));
    }

    public Progress getProgressByStudentAndCourse(Long studentId, Long courseId) {
        return progressRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Progress not found for student " + studentId + " in course " + courseId));
    }

    public List<Progress> getProgressByStudent(Long studentId) {
        return progressRepository.findByStudentId(studentId);
    }

    public List<Progress> getProgressByCourse(Long courseId) {
        return progressRepository.findByCourseId(courseId);
    }

    public List<Progress> getAllProgress() {
        return progressRepository.findAll();
    }

    @Transactional
    public Progress updateProgressStatus(Long id, Progress.ProgressStatus status) {
        Progress progress = getProgressById(id);
        progress.setStatus(status);
        return progressRepository.save(progress);
    }
}
