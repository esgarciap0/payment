package com.project.payment_api.infrastructure.adapter.in.web.dto.response;

import com.project.payment_api.domain.model.Payment;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponse(UUID id, BigDecimal amount, String status) {

    public static PaymentResponse from (Payment payment){
        return new PaymentResponse(payment.getId(), payment.getAmount(), payment.getPaymentStatus().name());
    }

}

//record DTO simple e inmutable - solo transporta datos
