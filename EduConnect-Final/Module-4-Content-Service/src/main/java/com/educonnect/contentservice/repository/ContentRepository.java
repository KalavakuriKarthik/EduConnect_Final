package com.educonnect.contentservice.repository;

import com.educonnect.contentservice.model.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRepository extends JpaRepository<Content, Long> {
    List<Content> findByCourseId(Long courseId);
    List<Content> findByType(Content.ContentType type);
    List<Content> findByStatus(Content.ContentStatus status);
    List<Content> findByCourseIdAndStatus(Long courseId, Content.ContentStatus status);
    List<Content> findByUploadedBy(Long uploadedBy);
}
