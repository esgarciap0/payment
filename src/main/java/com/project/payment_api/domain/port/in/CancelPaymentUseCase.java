package com.project.payment_api.domain.port.in;

import com.project.payment_api.domain.model.Payment;

import java.util.UUID;

public interface CancelPaymentUseCase {
    Payment cancel(UUID paymentId);
}
