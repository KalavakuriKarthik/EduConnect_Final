package com.educonnect.identityservice.service;

import com.educonnect.identityservice.exception.ResourceNotFoundException;
import com.educonnect.identityservice.model.AuditLog;
import com.educonnect.identityservice.model.User;
import com.educonnect.identityservice.repository.AuditLogRepository;
import com.educonnect.identityservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final AuditLogRepository auditLogRepository;

    public List<User> getAllUsers() {
        log.debug("Fetching all users");
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        log.debug("Fetching user by ID: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    public List<User> getUsersByRole(User.Role role) {
        return userRepository.findByRole(role);
    }

    @Transactional
    public User updateUser(Long id, String name, String phone, User.UserStatus status) {
        User user = getUserById(id);
        user.setName(name);
        user.setPhone(phone);
        user.setStatus(status);
        User updated = userRepository.save(user);

        logAudit(id, "UPDATE", "User", "User updated: " + id);
        log.info("User updated: {}", id);
        return updated;
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        user.setStatus(User.UserStatus.INACTIVE);
        userRepository.save(user);
        logAudit(id, "DELETE", "User", "User deactivated: " + id);
        log.info("User deactivated: {}", id);
    }

    public List<AuditLog> getAuditLogsByUser(Long userId) {
        return auditLogRepository.findByUserId(userId);
    }

    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }

    private void logAudit(Long userId, String action, String resource, String details) {
        AuditLog auditLog = new AuditLog();
        auditLog.setUserId(userId);
        auditLog.setAction(action);
        auditLog.setResource(resource);
        auditLog.setDetails(details);
        auditLogRepository.save(auditLog);
    }
}
