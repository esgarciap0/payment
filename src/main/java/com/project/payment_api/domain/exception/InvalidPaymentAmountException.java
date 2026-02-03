package com.project.payment_api.domain.exception;

import java.math.BigDecimal;

public class InvalidPaymentAmountException extends RuntimeException{

    public InvalidPaymentAmountException(BigDecimal amount){
        super("Payment amount must be positive. Provided: " + amount);
    }
}
