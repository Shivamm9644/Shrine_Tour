package com.shrinetours.api.service.impl;

import com.shrinetours.api.dto.place.PlaceResponse;
import com.shrinetours.api.repository.PlaceRepository;
import com.shrinetours.api.service.PlaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaceServiceImpl implements PlaceService {

    private final PlaceRepository placeRepository;

    @Override
    public List<PlaceResponse> getPlaces(String city) {
        log.info("Fetching places for city={}", city);
        return placeRepository.findByCityIgnoreCaseOrderByNameAsc(city)
                .stream()
                .map(place -> new PlaceResponse(
                        place.getId(),
                        place.getName(),
                        place.getCategory(),
                        place.getImageUrl(),
                        place.getTypicalDuration(),
                        place.getRating(),
                        place.getReviewsCount(),
                        place.isVerified()
                ))
                .toList();
    }
}
