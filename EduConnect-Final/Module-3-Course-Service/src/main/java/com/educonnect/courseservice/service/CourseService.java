package com.educonnect.courseservice.service;

import com.educonnect.courseservice.exception.DuplicateResourceException;
import com.educonnect.courseservice.exception.ResourceNotFoundException;
import com.educonnect.courseservice.model.Course;
import com.educonnect.courseservice.model.Curriculum;
import com.educonnect.courseservice.model.Enrollment;
import com.educonnect.courseservice.repository.CourseRepository;
import com.educonnect.courseservice.repository.CurriculumRepository;
import com.educonnect.courseservice.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseService {

    private final CourseRepository courseRepository;
    private final CurriculumRepository curriculumRepository;
    private final EnrollmentRepository enrollmentRepository;

    // ── COURSE ───────────────────────────────────────────────
    @Transactional
    public Course createCourse(String title, String description, Long teacherId,
                                LocalDate startDate, LocalDate endDate,
                                String category, Integer maxStudents, Integer creditHours) {
        log.info("Creating course: {}", title);
        Course course = new Course();
        course.setTitle(title);
        course.setDescription(description);
        course.setTeacherId(teacherId);
        course.setStartDate(startDate);
        course.setEndDate(endDate);
        course.setCategory(category);
        course.setMaxStudents(maxStudents);
        course.setCreditHours(creditHours);
        course.setStatus(Course.CourseStatus.ACTIVE);
        Course saved = courseRepository.save(course);
        log.info("Course created with ID: {}", saved.getCourseId());
        return saved;
    }

    public List<Course> getAllCourses() { return courseRepository.findAll(); }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + id));
    }

    public List<Course> getCoursesByTeacher(Long teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    public List<Course> getCoursesByStatus(String status) {
        return courseRepository.findByStatus(Course.CourseStatus.valueOf(status));
    }

    public List<Course> searchCourses(String keyword) {
        return courseRepository.findByTitleContainingIgnoreCase(keyword);
    }

    @Transactional
    public Course updateCourse(Long id, String title, String description,
                                LocalDate startDate, LocalDate endDate,
                                String category, Course.CourseStatus status) {
        Course course = getCourseById(id);
        course.setTitle(title);
        course.setDescription(description);
        course.setStartDate(startDate);
        course.setEndDate(endDate);
        course.setCategory(category);
        course.setStatus(status);
        log.info("Course updated: {}", id);
        return courseRepository.save(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        course.setStatus(Course.CourseStatus.ARCHIVED);
        courseRepository.save(course);
        log.info("Course archived: {}", id);
    }

    // ── CURRICULUM ───────────────────────────────────────────
    @Transactional
    public Curriculum createCurriculum(Long courseId, String topicsJson, String description) {
        getCourseById(courseId); // validate course exists
        Curriculum curriculum = new Curriculum();
        curriculum.setCourseId(courseId);
        curriculum.setTopicsJson(topicsJson);
        curriculum.setDescription(description);
        curriculum.setStatus(Curriculum.CurriculumStatus.ACTIVE);
        log.info("Curriculum created for courseId: {}", courseId);
        return curriculumRepository.save(curriculum);
    }

    public Curriculum getCurriculumByCourse(Long courseId) {
        return curriculumRepository.findByCourseId(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found for courseId: " + courseId));
    }

    public Curriculum getCurriculumById(Long id) {
        return curriculumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + id));
    }

    @Transactional
    public Curriculum updateCurriculum(Long id, String topicsJson, String description,
                                        Curriculum.CurriculumStatus status) {
        Curriculum curriculum = getCurriculumById(id);
        curriculum.setTopicsJson(topicsJson);
        curriculum.setDescription(description);
        curriculum.setStatus(status);
        log.info("Curriculum updated: {}", id);
        return curriculumRepository.save(curriculum);
    }

    // ── ENROLLMENT ───────────────────────────────────────────
    @Transactional
    public Enrollment enrollStudent(Long studentId, Long courseId) {
        getCourseById(courseId); // validate course
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new DuplicateResourceException(
                    "Student " + studentId + " already enrolled in course " + courseId);
        }
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollment.setStatus(Enrollment.EnrollmentStatus.ENROLLED);
        Enrollment saved = enrollmentRepository.save(enrollment);
        log.info("Student {} enrolled in course {}", studentId, courseId);
        return saved;
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public List<Enrollment> getAllEnrollments() { return enrollmentRepository.findAll(); }

    public long getEnrollmentCount(Long courseId) {
        return enrollmentRepository.countByCourseId(courseId);
    }

    @Transactional
    public Enrollment updateEnrollmentStatus(Long enrollmentId, Enrollment.EnrollmentStatus status,
                                              String remarks) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + enrollmentId));
        enrollment.setStatus(status);
        enrollment.setRemarks(remarks);
        if (status == Enrollment.EnrollmentStatus.COMPLETED) {
            enrollment.setCompletedDate(LocalDateTime.now());
        }
        log.info("Enrollment {} status updated to: {}", enrollmentId, status);
        return enrollmentRepository.save(enrollment);
    }
}
