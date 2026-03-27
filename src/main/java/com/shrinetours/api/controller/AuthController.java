package com.shrinetours.api.controller;

import com.shrinetours.api.dto.auth.AuthResponse;
import com.shrinetours.api.dto.auth.GoogleAuthRequest;
import com.shrinetours.api.dto.auth.LoginRequest;
import com.shrinetours.api.dto.auth.RegisterRequest;
import com.shrinetours.api.dto.common.ApiResponse;
import com.shrinetours.api.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(
                ApiResponse.<AuthResponse>builder()
                        .success(true)
                        .message("Login successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/auth/login")
                        .build()
        );
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<AuthResponse>builder()
                        .success(true)
                        .message("Registration successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/auth/register")
                        .build()
        );
    }

    @PostMapping("/google")
    public ResponseEntity<ApiResponse<AuthResponse>> google(@Valid @RequestBody GoogleAuthRequest request) {
        AuthResponse response = authService.googleLogin(request);
        return ResponseEntity.ok(
                ApiResponse.<AuthResponse>builder()
                        .success(true)
                        .message("Google sign-in successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/auth/google")
                        .build()
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Map<String, Object>>> logout() {
        Map<String, Object> response = authService.logout();
        return ResponseEntity.ok(
                ApiResponse.<Map<String, Object>>builder()
                        .success(true)
                        .message("Logout successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/auth/logout")
                        .build()
        );
    }
}
