package com.project.payment_api.application.service;

import com.project.payment_api.domain.exception.PaymentNotFoundException;
import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.in.ConfirmPaymentUseCase;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConfirmPaymentService implements ConfirmPaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;
    private final PaymentCachePort paymentCachePort;

    @Override
    @Transactional
    public Payment confirm(UUID paymentId) {

        Payment payment = paymentRepositoryPort.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));

        payment.confirm(); // regla de negocio (idempotente)

        Payment saved = paymentRepositoryPort.save(payment);
        paymentCachePort.save(saved); // write-through cache

        return saved;
    }
}
