package com.educonnect.notificationservice.service;

import com.educonnect.notificationservice.exception.ResourceNotFoundException;
import com.educonnect.notificationservice.model.Notification;
import com.educonnect.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;

    // ── CREATE ───────────────────────────────────────────────
    @Transactional
    public Notification sendNotification(Long userId, Long entityId, String title,
                                          String message,
                                          Notification.NotificationCategory category,
                                          Notification.DeliveryChannel channel) {
        log.info("Sending {} notification to userId: {}", channel, userId);
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setEntityId(entityId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setCategory(category);
        notification.setDeliveryChannel(channel);
        notification.setStatus(Notification.NotificationStatus.UNREAD);
        Notification saved = notificationRepository.save(notification);
        log.info("Notification saved with ID: {}", saved.getNotificationId());
        return saved;
    }

    /** Send bulk notifications to multiple users */
    @Transactional
    public List<Notification> sendBulkNotifications(List<Long> userIds, Long entityId,
                                                      String title, String message,
                                                      Notification.NotificationCategory category,
                                                      Notification.DeliveryChannel channel) {
        log.info("Sending bulk notifications to {} users", userIds.size());
        return userIds.stream()
                .map(uid -> sendNotification(uid, entityId, title, message, category, channel))
                .toList();
    }

    /** Send email notification */
    public void sendEmailNotification(String toEmail, String subject, String body) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(toEmail);
            mail.setSubject(subject);
            mail.setText(body);
            mailSender.send(mail);
            log.info("Email sent to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send email to {}: {}", toEmail, e.getMessage());
        }
    }

    // ── READ ─────────────────────────────────────────────────
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found: " + id));
    }

    public List<Notification> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    public List<Notification> getUnreadByUser(Long userId) {
        return notificationRepository.findByUserIdAndStatus(
                userId, Notification.NotificationStatus.UNREAD);
    }

    public long getUnreadCount(Long userId) {
        return notificationRepository.countByUserIdAndStatus(
                userId, Notification.NotificationStatus.UNREAD);
    }

    public List<Notification> getByCategory(String category) {
        return notificationRepository.findByCategory(
                Notification.NotificationCategory.valueOf(category));
    }

    // ── UPDATE ───────────────────────────────────────────────
    @Transactional
    public Notification markAsRead(Long id) {
        Notification n = getNotificationById(id);
        n.setStatus(Notification.NotificationStatus.READ);
        n.setReadAt(LocalDateTime.now());
        log.debug("Notification {} marked as read", id);
        return notificationRepository.save(n);
    }

    @Transactional
    public int markAllReadForUser(Long userId) {
        List<Notification> unread = notificationRepository.findByUserIdAndStatus(
                userId, Notification.NotificationStatus.UNREAD);
        unread.forEach(n -> {
            n.setStatus(Notification.NotificationStatus.READ);
            n.setReadAt(LocalDateTime.now());
        });
        notificationRepository.saveAll(unread);
        log.info("Marked {} notifications as read for userId: {}", unread.size(), userId);
        return unread.size();
    }

    @Transactional
    public Notification archiveNotification(Long id) {
        Notification n = getNotificationById(id);
        n.setStatus(Notification.NotificationStatus.ARCHIVED);
        return notificationRepository.save(n);
    }

    @Transactional
    public void deleteNotification(Long id) {
        getNotificationById(id);
        notificationRepository.deleteById(id);
        log.info("Notification deleted: {}", id);
    }

    public Map<String, Long> getNotificationSummary(Long userId) {
        long total   = notificationRepository.findByUserId(userId).size();
        long unread  = notificationRepository.countByUserIdAndStatus(userId, Notification.NotificationStatus.UNREAD);
        long read    = total - unread;
        return Map.of("total", total, "unread", unread, "read", read);
    }
}
