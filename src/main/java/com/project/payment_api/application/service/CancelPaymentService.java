package com.project.payment_api.application.service;

import com.project.payment_api.domain.exception.PaymentNotFoundException;
import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.in.CancelPaymentUseCase;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CancelPaymentService implements CancelPaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;
    private final PaymentCachePort paymentCachePort;

    @Override
    @Transactional
    public Payment cancel(UUID paymentId) {

        Payment payment = paymentRepositoryPort.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));

        payment.cancel(); // regla de negocio

        Payment saved = paymentRepositoryPort.save(payment);
        paymentCachePort.save(saved);

        return saved;
    }
}

