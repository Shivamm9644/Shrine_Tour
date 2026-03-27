package com.shrinetours.api.dto.itinerary;

import java.util.List;

public record ItineraryDayResponse(Integer day_number, List<ActivityResponse> activities) {
}
