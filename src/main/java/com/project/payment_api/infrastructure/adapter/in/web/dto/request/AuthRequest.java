package com.project.payment_api.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank
        String Username
)
{ }
