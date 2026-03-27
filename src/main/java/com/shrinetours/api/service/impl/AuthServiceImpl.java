package com.shrinetours.api.service.impl;

import com.shrinetours.api.dto.auth.*;
import com.shrinetours.api.entity.User;
import com.shrinetours.api.exception.BadRequestException;
import com.shrinetours.api.repository.UserRepository;
import com.shrinetours.api.service.AnalyticsService;
import com.shrinetours.api.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AnalyticsService analyticsService;

    @Override
    public AuthResponse login(LoginRequest request) {
        log.info("Processing login for email={}", request.email());
        User user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new BadRequestException("Invalid email or password");
        }

        analyticsService.track("login", Map.of("email", user.getEmail()));
        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        log.info("Processing registration for email={}", request.email());
        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new BadRequestException("Email already registered");
        }

        User user = userRepository.save(
                User.builder()
                        .name(request.name())
                        .email(request.email())
                        .phone(request.phone())
                        .password(passwordEncoder.encode(request.password()))
                        .dob(LocalDate.of(1995, 1, 1))
                        .level("Explorer")
                        .levelProgress(new Double("0.10"))
                        .tripsCompleted(0)
                        .premium(false)
                        .build()
        );

        analyticsService.track("register", Map.of("email", user.getEmail()));
        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse googleLogin(GoogleAuthRequest request) {
        log.info("Processing google sign-in for email={}", request.email());
        User user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .name(request.name())
                                .email(request.email())
                                .phone("")
                                .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                                .dob(LocalDate.of(1995, 1, 1))
                                .level("Explorer")
                                .levelProgress(new Double("0.10"))
                                .tripsCompleted(0)
                                .premium(false)
                                .build()
                ));

        analyticsService.track("google_login", Map.of("email", user.getEmail()));
        return buildAuthResponse(user);
    }

    @Override
    public Map<String, Object> logout() {
        log.info("Processing logout");
        return Map.of("ok", true, "message", "Session cleared successfully");
    }

    private AuthResponse buildAuthResponse(User user) {
        return new AuthResponse(
                "demo-access-token-" + user.getId(),
                "demo-refresh-token-" + user.getId(),
                3600L,
                new AuthUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPhone(),
                        user.getPremium()
                )
        );
    }
}
