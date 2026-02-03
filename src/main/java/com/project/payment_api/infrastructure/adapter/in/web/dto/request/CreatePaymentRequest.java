package com.project.payment_api.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreatePaymentRequest(//record DTO simple e inmutable - solo transporta datos

         @NotNull(message = "Amount is required")
         BigDecimal amount

)

{ }
