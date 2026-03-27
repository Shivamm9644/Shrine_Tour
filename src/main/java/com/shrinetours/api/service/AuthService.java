package com.shrinetours.api.service;

import com.shrinetours.api.dto.auth.*;
import java.util.Map;

public interface AuthService {
	AuthResponse login(LoginRequest request);

	AuthResponse register(RegisterRequest request);

	AuthResponse googleLogin(GoogleAuthRequest request);

	Map<String, Object> logout();
}
