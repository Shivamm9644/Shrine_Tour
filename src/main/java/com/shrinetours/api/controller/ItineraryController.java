package com.shrinetours.api.controller;

import com.shrinetours.api.dto.common.ApiResponse;
import com.shrinetours.api.dto.itinerary.ItineraryResponse;
import com.shrinetours.api.service.ItineraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/itineraries")
@RequiredArgsConstructor
public class ItineraryController {

    private final ItineraryService itineraryService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ItineraryResponse>> getById(@PathVariable String id) {
        ItineraryResponse response = itineraryService.getById(id);
        return ResponseEntity.ok(
                ApiResponse.<ItineraryResponse>builder()
                        .success(true)
                        .message("Itinerary fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/itineraries/" + id)
                        .build()
        );
    }
}
