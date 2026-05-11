package com.educonnect.notificationservice.controller;

import com.educonnect.notificationservice.model.Notification;
import com.educonnect.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','PROGRAM_MANAGER','COMPLIANCE_OFFICER')")
    public ResponseEntity<Notification> sendNotification(@Valid @RequestBody NotificationRequest req) {
        Notification n = notificationService.sendNotification(
                req.getUserId(), req.getEntityId(), req.getTitle(), req.getMessage(),
                Notification.NotificationCategory.valueOf(req.getCategory()),
                Notification.DeliveryChannel.valueOf(req.getDeliveryChannel()));
        return ResponseEntity.status(HttpStatus.CREATED).body(n);
    }

    @PostMapping("/bulk")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Notification>> sendBulk(@Valid @RequestBody BulkNotificationRequest req) {
        List<Notification> notifications = notificationService.sendBulkNotifications(
                req.getUserIds(), req.getEntityId(), req.getTitle(), req.getMessage(),
                Notification.NotificationCategory.valueOf(req.getCategory()),
                Notification.DeliveryChannel.valueOf(req.getDeliveryChannel()));
        return ResponseEntity.status(HttpStatus.CREATED).body(notifications);
    }

    @PostMapping("/email")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','TEACHER')")
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailRequest req) {
        notificationService.sendEmailNotification(req.getToEmail(), req.getSubject(), req.getBody());
        return ResponseEntity.ok("Email notification sent successfully");
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER')")
    public ResponseEntity<List<Notification>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Notification> getById(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.getNotificationById(id));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<List<Notification>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getNotificationsByUser(userId));
    }

    @GetMapping("/user/{userId}/unread")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<List<Notification>> getUnread(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getUnreadByUser(userId));
    }

    @GetMapping("/user/{userId}/unread/count")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getUnreadCount(@PathVariable Long userId) {
        return ResponseEntity.ok(Map.of("unreadCount", notificationService.getUnreadCount(userId)));
    }

    @GetMapping("/user/{userId}/summary")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Long>> getSummary(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getNotificationSummary(userId));
    }

    @GetMapping("/category/{category}")
    @PreAuthorize("hasAnyRole('ADMIN','PROGRAM_MANAGER')")
    public ResponseEntity<List<Notification>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(notificationService.getByCategory(category));
    }

    @PutMapping("/{id}/read")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Notification> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    @PutMapping("/user/{userId}/read-all")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT','PROGRAM_MANAGER')")
    public ResponseEntity<Map<String, Integer>> markAllRead(@PathVariable Long userId) {
        int count = notificationService.markAllReadForUser(userId);
        return ResponseEntity.ok(Map.of("markedRead", count));
    }

    @PutMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('ADMIN','STUDENT','TEACHER')")
    public ResponseEntity<Notification> archive(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.archiveNotification(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.ok("Notification deleted successfully");
    }

    @Data public static class NotificationRequest {
        @NotNull  private Long userId;
        private Long entityId;
        @NotBlank private String title;
        @NotBlank private String message;
        @NotBlank private String category;
        @NotBlank private String deliveryChannel;
    }

    @Data public static class BulkNotificationRequest {
        @NotNull  private List<Long> userIds;
        private Long entityId;
        @NotBlank private String title;
        @NotBlank private String message;
        @NotBlank private String category;
        @NotBlank private String deliveryChannel;
    }

    @Data public static class EmailRequest {
        @NotBlank private String toEmail;
        @NotBlank private String subject;
        @NotBlank private String body;
    }
}
