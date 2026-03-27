package com.shrinetours.api.dto.trip;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record TripSummaryResponse(
        String id,
        String city,
        @JsonProperty("image_url")
        String imageUrl,
        @JsonProperty("start_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate startDate,
        @JsonProperty("end_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate endDate,
        @JsonProperty("places_count") 
        Integer placesCount,
        Integer days,
        Integer adults,
        Integer kids
) {
}