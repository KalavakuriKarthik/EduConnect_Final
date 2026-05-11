package com.educonnect.courseservice.repository;

import com.educonnect.courseservice.model.Curriculum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CurriculumRepository extends JpaRepository<Curriculum, Long> {
    Optional<Curriculum> findByCourseId(Long courseId);
    List<Curriculum> findByStatus(Curriculum.CurriculumStatus status);
}
