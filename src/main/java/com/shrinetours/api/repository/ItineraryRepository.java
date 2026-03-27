package com.shrinetours.api.repository;

import com.shrinetours.api.entity.Itinerary;
import com.shrinetours.api.entity.Trip;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ItineraryRepository extends JpaRepository<Itinerary, String> {
	@EntityGraph(attributePaths = { "days", "days.activities", "trip" })
	Optional<Itinerary> findByTrip(Trip trip);

	@Override
	@EntityGraph(attributePaths = { "days", "days.activities", "trip" })
	Optional<Itinerary> findById(String id);
}
