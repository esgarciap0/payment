package com.project.payment_api.domain.model;

import com.project.payment_api.domain.exception.InvalidPaymentAmountException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    void shouldCreatePaymentWithValidAmount() {
        Payment payment = new Payment(BigDecimal.valueOf(100));

        assertNotNull(payment.getId());
        assertEquals(BigDecimal.valueOf(100), payment.getAmount());
        assertEquals(PaymentStatus.CREATED, payment.getPaymentStatus());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsNegative() {
        assertThrows(
                InvalidPaymentAmountException.class,
                () -> new Payment(BigDecimal.valueOf(-10))
        );
    }
}

//Tests de DOMINIO
//Aquí viven las reglas
//Es el corazón del sistema