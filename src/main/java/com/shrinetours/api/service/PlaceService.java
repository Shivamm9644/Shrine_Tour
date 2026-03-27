package com.shrinetours.api.service;

import com.shrinetours.api.dto.place.PlaceResponse;
import java.util.List;

public interface PlaceService {
	List<PlaceResponse> getPlaces(String city);
}
