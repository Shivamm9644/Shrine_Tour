package com.shrinetours.api.service;

import com.shrinetours.api.dto.trip.*;
import java.util.List;

public interface TripService {
	List<TripSummaryResponse> getTrips();

	TripSummaryResponse getTripById(String id);

	TripSummaryResponse createTrip(CreateTripRequest request);

	GeneratedTripResponse generateTrip(GenerateTripRequest request);
}
