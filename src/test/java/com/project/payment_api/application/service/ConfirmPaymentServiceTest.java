package com.project.payment_api.application.service;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.model.PaymentStatus;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ConfirmPaymentServiceTest {

    @Mock
    private PaymentRepositoryPort paymentRepositoryPort;

    @Mock
    private PaymentCachePort paymentCachePort;

    @InjectMocks
    private ConfirmPaymentService confirmPaymentService;

    @Test
    public void shouldConfirmPaymentOnlyOnce() {
        Payment payment = new Payment(BigDecimal.valueOf(100));

        when(paymentRepositoryPort.findById(any(UUID.class)))
                .thenReturn(Optional.of(payment));


        Payment confirmed = confirmPaymentService.confirm(payment.getId());

        assertEquals(PaymentStatus.CONFIRMED, confirmed.getPaymentStatus());

        assertThrows(
                IllegalStateException.class,
                () -> confirmPaymentService.confirm(payment.getId())
        );
    }
}
