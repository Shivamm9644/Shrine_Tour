package com.shrinetours.api.service.impl;

import com.shrinetours.api.dto.trip.*;
import com.shrinetours.api.entity.Activity;
import com.shrinetours.api.entity.Itinerary;
import com.shrinetours.api.entity.ItineraryDay;
import com.shrinetours.api.entity.Trip;
import com.shrinetours.api.entity.User;
import com.shrinetours.api.exception.BadRequestException;
import com.shrinetours.api.exception.ResourceNotFoundException;
import com.shrinetours.api.repository.ItineraryRepository;
import com.shrinetours.api.repository.TripRepository;
import com.shrinetours.api.repository.UserRepository;
import com.shrinetours.api.service.AnalyticsService;
import com.shrinetours.api.service.TripService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final ItineraryRepository itineraryRepository;
    private final AnalyticsService analyticsService;

    @Override
    @Transactional(readOnly = true)
    public List<TripSummaryResponse> getTrips() {
        log.info("Fetching all trips for demo user");
        User user = getDemoUser();
        return tripRepository.findByUserOrderByStartDateDesc(user)
                .stream()
                .map(this::mapTrip)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TripSummaryResponse getTripById(String id) {
        log.info("Fetching trip by id={}", id);
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found"));
        return mapTrip(trip);
    }

    @Override
    public TripSummaryResponse createTrip(CreateTripRequest request) {
        log.info("Creating trip for city={}", request.city());
        validateDates(request.start_date(), request.end_date());

        Trip savedTrip = tripRepository.save(
                Trip.builder()
                        .user(getDemoUser())
                        .city(request.city())
                        .imageUrl(defaultImage())
                        .startDate(request.start_date())
                        .endDate(request.end_date())
                        .placesCount(0)
                        .days(calculateDays(request.start_date(), request.end_date()))
                        .adults(request.adults())
                        .kids(request.kids())
                        .build()
        );

        analyticsService.track("trip_created", Map.of("tripId", savedTrip.getId(), "city", savedTrip.getCity()));
        return mapTrip(savedTrip);
    }

    @Override
    public GeneratedTripResponse generateTrip(GenerateTripRequest request) {
        log.info("Generating smart trip for city={}", request.city());
        validateDates(request.start_date(), request.end_date());

        Trip trip = tripRepository.save(
                Trip.builder()
                        .user(getDemoUser())
                        .city(request.city())
                        .imageUrl(defaultImage())
                        .startDate(request.start_date())
                        .endDate(request.end_date())
                        .placesCount(request.selected_places() == null ? 0 : request.selected_places().size())
                        .days(calculateDays(request.start_date(), request.end_date()))
                        .adults(request.adults())
                        .kids(request.kids())
                        .build()
        );

        Itinerary itinerary = Itinerary.builder()
                .trip(trip)
                .city(trip.getCity())
                .title(trip.getCity() + " Smart Itinerary")
                .days(List.of(
                        ItineraryDay.builder()
                                .dayNumber(1)
                                .activities(List.of(
                                        Activity.builder().activityTime("08:30 AM").title("Start from hotel").duration("30 min").cost(BigDecimal.ZERO).icon("car").build(),
                                        Activity.builder().activityTime("10:00 AM").title("Temple visit and local sightseeing").duration("3 hr").cost(new BigDecimal("500")).icon("temple").build()
                                ))
                                .build(),
                        ItineraryDay.builder()
                                .dayNumber(2)
                                .activities(List.of(
                                        Activity.builder().activityTime("09:00 AM").title("Breakfast and travel").duration("1 hr").cost(new BigDecimal("250")).icon("coffee").build(),
                                        Activity.builder().activityTime("11:00 AM").title("Scenic spot visit").duration("2 hr").cost(new BigDecimal("300")).icon("camera").build()
                                ))
                                .build()
                ))
                .build();

        Itinerary savedItinerary = itineraryRepository.save(itinerary);
        analyticsService.track("trip_generated", Map.of("tripId", trip.getId(), "itineraryId", savedItinerary.getId()));

        return new GeneratedTripResponse(
                trip.getId(),
                savedItinerary.getId(),
                trip.getCity(),
                trip.getStartDate(),
                trip.getEndDate(),
                trip.getDays(),
                request.trip_style() == null || request.trip_style().isBlank() ? "balanced" : request.trip_style()
        );
    }

    private void validateDates(java.time.LocalDate startDate, java.time.LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new BadRequestException("End date cannot be before start date");
        }
    }

    private int calculateDays(java.time.LocalDate startDate, java.time.LocalDate endDate) {
        return (int) ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    private User getDemoUser() {
        return userRepository.findByEmailIgnoreCase("demo@shrinetours.com")
                .orElseThrow(() -> new ResourceNotFoundException("Demo user not found"));
    }

    private TripSummaryResponse mapTrip(Trip trip) {
        return new TripSummaryResponse(
                trip.getId(),
                trip.getCity(),
                trip.getImageUrl(),
                trip.getStartDate(),
                trip.getEndDate(),
                trip.getPlacesCount(),
                trip.getDays(),
                trip.getAdults(),
                trip.getKids()
        );
    }

    private String defaultImage() {
        return "https://images.unsplash.com/photo-1599661046289-e31897846e41?q=80&w=1200&auto=format&fit=crop";
    }
}
