package com.educonnect.contentservice.repository;

import com.educonnect.contentservice.model.ContentAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentAccessRepository extends JpaRepository<ContentAccess, Long> {
    List<ContentAccess> findByStudentId(Long studentId);
    List<ContentAccess> findByContentId(Long contentId);
    List<ContentAccess> findByStudentIdAndContentId(Long studentId, Long contentId);
    long countByContentId(Long contentId);
    List<ContentAccess> findByStatus(ContentAccess.AccessStatus status);
}
