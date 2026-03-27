package com.shrinetours.api.service.impl;

import com.shrinetours.api.dto.itinerary.ActivityResponse;
import com.shrinetours.api.dto.itinerary.ItineraryDayResponse;
import com.shrinetours.api.dto.itinerary.ItineraryResponse;
import com.shrinetours.api.entity.Itinerary;
import com.shrinetours.api.exception.ResourceNotFoundException;
import com.shrinetours.api.repository.ItineraryRepository;
import com.shrinetours.api.service.ItineraryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItineraryServiceImpl implements ItineraryService {

    private final ItineraryRepository itineraryRepository;

    @Override
    public ItineraryResponse getById(String id) {
        log.info("Fetching itinerary by id={}", id);
        Itinerary itinerary = itineraryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Itinerary not found"));

        return new ItineraryResponse(
                itinerary.getId(),
                itinerary.getTrip().getId(),
                itinerary.getCity(),
                itinerary.getTitle(),
                itinerary.getDays().stream()
                        .map(day -> new ItineraryDayResponse(
                                day.getDayNumber(),
                                day.getActivities().stream()
                                        .map(activity -> new ActivityResponse(
                                                activity.getId(),
                                                activity.getActivityTime(),
                                                activity.getTitle(),
                                                activity.getDuration(),
                                                activity.getCost(),
                                                activity.getIcon()
                                        ))
                                        .toList()
                        ))
                        .toList()
        );
    }
}
