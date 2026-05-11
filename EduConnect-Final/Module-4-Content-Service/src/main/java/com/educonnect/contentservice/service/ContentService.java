package com.educonnect.contentservice.service;

import com.educonnect.contentservice.exception.ResourceNotFoundException;
import com.educonnect.contentservice.model.Content;
import com.educonnect.contentservice.model.ContentAccess;
import com.educonnect.contentservice.repository.ContentAccessRepository;
import com.educonnect.contentservice.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContentService {

    private final ContentRepository contentRepository;
    private final ContentAccessRepository contentAccessRepository;

    @Transactional
    public Content uploadContent(Long courseId, String title, Content.ContentType type,
                                  String fileUri, String description, Long uploadedBy) {
        log.info("Uploading content for courseId: {}", courseId);
        Content content = new Content();
        content.setCourseId(courseId);
        content.setTitle(title);
        content.setType(type);
        content.setFileUri(fileUri);
        content.setDescription(description);
        content.setUploadedBy(uploadedBy);
        content.setStatus(Content.ContentStatus.ACTIVE);
        Content saved = contentRepository.save(content);
        log.info("Content uploaded with ID: {}", saved.getContentId());
        return saved;
    }

    public List<Content> getAllContent() {
        return contentRepository.findAll();
    }

    public Content getContentById(Long id) {
        return contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with ID: " + id));
    }

    public List<Content> getContentByCourse(Long courseId) {
        return contentRepository.findByCourseIdAndStatus(courseId, Content.ContentStatus.ACTIVE);
    }

    public List<Content> getContentByType(String type) {
        return contentRepository.findByType(Content.ContentType.valueOf(type));
    }

    @Transactional
    public Content updateContent(Long id, String title, String description,
                                  String fileUri, Content.ContentStatus status) {
        Content content = getContentById(id);
        content.setTitle(title);
        content.setDescription(description);
        content.setFileUri(fileUri);
        content.setStatus(status);
        log.info("Content updated: {}", id);
        return contentRepository.save(content);
    }

    @Transactional
    public void deleteContent(Long id) {
        Content content = getContentById(id);
        content.setStatus(Content.ContentStatus.ARCHIVED);
        contentRepository.save(content);
        log.info("Content archived: {}", id);
    }

    // Content Access Tracking
    @Transactional
    public ContentAccess recordAccess(Long studentId, Long contentId,
                                       ContentAccess.AccessStatus status,
                                       Integer durationSeconds) {
        log.info("Recording content access - student: {}, content: {}", studentId, contentId);
        // Verify content exists
        getContentById(contentId);

        ContentAccess access = new ContentAccess();
        access.setStudentId(studentId);
        access.setContentId(contentId);
        access.setStatus(status);
        access.setDurationSeconds(durationSeconds);
        return contentAccessRepository.save(access);
    }

    public List<ContentAccess> getAccessByStudent(Long studentId) {
        return contentAccessRepository.findByStudentId(studentId);
    }

    public List<ContentAccess> getAccessByContent(Long contentId) {
        return contentAccessRepository.findByContentId(contentId);
    }

    public long getAccessCount(Long contentId) {
        return contentAccessRepository.countByContentId(contentId);
    }

    public List<ContentAccess> getAllAccessLogs() {
        return contentAccessRepository.findAll();
    }
}
