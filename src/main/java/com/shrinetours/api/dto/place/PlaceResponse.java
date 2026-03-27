package com.shrinetours.api.dto.place;

import java.math.BigDecimal;

public record PlaceResponse(String id, String name, String category, String image_url, String typical_duration,
		BigDecimal rating, Integer reviews_count, boolean verified) {
}
