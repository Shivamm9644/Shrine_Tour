package com.shrinetours.api.dto.trip;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record GeneratedTripResponse(
        @JsonProperty("trip_id") String tripId,
        @JsonProperty("itinerary_id") String itineraryId,
        String city,
        @JsonProperty("start_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate startDate,
        @JsonProperty("end_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate endDate,
        Integer days,
        @JsonProperty("trip_style") String tripStyle
) {
}