package com.shrinetours.api.controller;

import com.shrinetours.api.dto.common.ApiResponse;
import com.shrinetours.api.dto.trip.CreateTripRequest;
import com.shrinetours.api.dto.trip.GenerateTripRequest;
import com.shrinetours.api.dto.trip.GeneratedTripResponse;
import com.shrinetours.api.dto.trip.TripSummaryResponse;
import com.shrinetours.api.service.TripService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<TripSummaryResponse>>> getTrips() {
        List<TripSummaryResponse> response = tripService.getTrips();
        return ResponseEntity.ok(
                ApiResponse.<List<TripSummaryResponse>>builder()
                        .success(true)
                        .message("Trips fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/trips")
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TripSummaryResponse>> getTripById(@PathVariable String id) {
        TripSummaryResponse response = tripService.getTripById(id);
        return ResponseEntity.ok(
                ApiResponse.<TripSummaryResponse>builder()
                        .success(true)
                        .message("Trip fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/trips/" + id)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TripSummaryResponse>> createTrip(@Valid @RequestBody CreateTripRequest request) {
        TripSummaryResponse response = tripService.createTrip(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<TripSummaryResponse>builder()
                        .success(true)
                        .message("Trip created successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/trips")
                        .build()
        );
    }

    @PostMapping("/generate")
    public ResponseEntity<ApiResponse<GeneratedTripResponse>> generateTrip(@Valid @RequestBody GenerateTripRequest request) {
        GeneratedTripResponse response = tripService.generateTrip(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<GeneratedTripResponse>builder()
                        .success(true)
                        .message("Itinerary generated successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/trips/generate")
                        .build()
        );
    }
}
