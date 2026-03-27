package com.shrinetours.api.dto.auth;

public record AuthResponse(
		String access_token,
		String refresh_token, 
		long expires_in,
		AuthUserResponse user) {
	
}
