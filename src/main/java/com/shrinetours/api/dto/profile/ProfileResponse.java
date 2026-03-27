package com.shrinetours.api.dto.profile;


import java.time.LocalDate;

public record ProfileResponse(
		String id, 
		String name,
		String email,
		String phone, 
		LocalDate dob, 
		String level,
		double level_progress, 
		Integer trips_completed,
		boolean is_premium) {
}
