package com.shrinetours.api.service;

import com.shrinetours.api.dto.itinerary.ItineraryResponse;

public interface ItineraryService {
	ItineraryResponse getById(String id);
}
