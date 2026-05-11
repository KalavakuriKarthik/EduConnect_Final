package com.educonnect.identityservice.service;

import com.educonnect.identityservice.exception.DuplicateResourceException;
import com.educonnect.identityservice.exception.ResourceNotFoundException;
import com.educonnect.identityservice.model.AuditLog;
import com.educonnect.identityservice.model.User;
import com.educonnect.identityservice.repository.AuditLogRepository;
import com.educonnect.identityservice.repository.UserRepository;
import com.educonnect.identityservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final AuditLogRepository auditLogRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public User registerUser(String name, String email, String password,
                             User.Role role, String phone) {
        log.info("Registering new user with email: {}", email);

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("User already exists with email: " + email);
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setPhone(phone);
        user.setStatus(User.UserStatus.ACTIVE);

        User saved = userRepository.save(user);

        logAudit(saved.getUserId(), "REGISTER", "User", "New user registered: " + email);

        log.info("User registered successfully with ID: {}", saved.getUserId());
        return saved;
    }

    public Map<String, Object> login(String email, String password) {
        log.info("Login attempt for email: {}", email);

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getUserId());

        logAudit(user.getUserId(), "LOGIN", "Auth", "User logged in: " + email);

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("userId", user.getUserId());
        response.put("email", user.getEmail());
        response.put("name", user.getName());
        response.put("role", user.getRole());

        log.info("User logged in successfully: {}", email);
        return response;
    }

    private void logAudit(Long userId, String action, String resource, String details) {
        AuditLog log = new AuditLog();
        log.setUserId(userId);
        log.setAction(action);
        log.setResource(resource);
        log.setDetails(details);
        auditLogRepository.save(log);
    }
}
