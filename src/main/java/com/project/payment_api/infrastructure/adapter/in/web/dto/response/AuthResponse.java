package com.project.payment_api.infrastructure.adapter.in.web.dto.response;

public record AuthResponse(
        String accessToken,
        String tokenType,
        int expiresIn
)
{ }
