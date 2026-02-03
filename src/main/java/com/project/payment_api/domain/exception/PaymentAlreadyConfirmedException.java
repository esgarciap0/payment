package com.project.payment_api.domain.exception;

import java.util.UUID;

public class PaymentAlreadyConfirmedException extends RuntimeException {
    public PaymentAlreadyConfirmedException(UUID id) {

        super("Payment already confirmed: " + id);
    }
}
