package com.shrinetours.api.service.impl;

import com.shrinetours.api.dto.profile.ProfileResponse;
import com.shrinetours.api.entity.User;
import com.shrinetours.api.exception.ResourceNotFoundException;
import com.shrinetours.api.repository.UserRepository;
import com.shrinetours.api.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;

    @Override
    public ProfileResponse getProfile() {
        log.info("Fetching demo profile");
        User user = userRepository.findByEmailIgnoreCase("demo@shrinetours.com")
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        return new ProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getDob(),
                user.getLevel(),
                user.getLevelProgress(),
                user.getTripsCompleted(),
                user.getPremium()
        );
    }
}
