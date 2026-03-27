package com.shrinetours.api.controller;

import com.shrinetours.api.dto.common.ApiResponse;
import com.shrinetours.api.dto.place.PlaceResponse;
import com.shrinetours.api.service.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PlaceController {

    private final PlaceService placeService;

    @GetMapping("places")
    public ResponseEntity<ApiResponse<List<PlaceResponse>>> getPlaces(@RequestParam String city) {
        List<PlaceResponse> response = placeService.getPlaces(city);
        return ResponseEntity.ok(
                ApiResponse.<List<PlaceResponse>>builder()
                        .success(true)
                        .message("Places fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .path("/api/v1/places")
                        .build()
        );
    }
}
