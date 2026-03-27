package com.shrinetours.api.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AuthUserResponse(
        String id,
        String name,
        String email,
        String phone,
        @JsonProperty("is_premium") boolean isPremium
) {
}