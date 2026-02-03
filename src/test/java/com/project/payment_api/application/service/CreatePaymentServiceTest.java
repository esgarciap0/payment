package com.project.payment_api.application.service;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreatePaymentServiceTest {

    @Mock
    private PaymentRepositoryPort paymentRepositoryPort;

    @Mock
    private PaymentCachePort paymentCachePort;

    @InjectMocks
    private CreatePaymentService createPaymentService;

    @Test
    void shouldCreatePaymentAndStoreInRepositoryAndCache() {
        // Arrange
        BigDecimal amount = BigDecimal.valueOf(100);

        when(paymentRepositoryPort.save(any(Payment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Payment result = createPaymentService.create(amount);

        // Assert
        assertNotNull(result);
        assertEquals(amount, result.getAmount());

        verify(paymentRepositoryPort, times(1))
                .save(any(Payment.class));

        verify(paymentCachePort, times(1))
                .save(result);

        verifyNoMoreInteractions(paymentRepositoryPort, paymentCachePort);
    }
}