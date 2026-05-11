package com.educonnect.courseservice.repository;

import com.educonnect.courseservice.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacherId(Long teacherId);
    List<Course> findByStatus(Course.CourseStatus status);
    List<Course> findByCategory(String category);
    List<Course> findByTitleContainingIgnoreCase(String keyword);
}
