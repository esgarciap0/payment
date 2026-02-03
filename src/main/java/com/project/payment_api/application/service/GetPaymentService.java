package com.project.payment_api.application.service;

import com.project.payment_api.domain.exception.PaymentNotFoundException;
import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.in.GetPaymentUseCase;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Caso de uso de lectura optimizado.
 * Implementa estrategia cache-first con fallback a base de datos.
 * Redis es una optimización, no fuente de verdad.
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class GetPaymentService implements GetPaymentUseCase {

    private final PaymentCachePort cachePort;
    private final PaymentRepositoryPort repositoryPort;

    @Override
    public Payment getById(UUID id) {
        // 1) Cache first
        try {
            return cachePort.findById(id)
                    .map(payment -> {
                        log.debug("Cache HIT | paymentId={}", id);
                        return payment;
                    })
                    .orElseGet(() -> {
                        log.debug("Cache MISS | paymentId={}", id);
                        return loadFromDbAndCache(id);
                    });
        } catch (Exception ex) {
            // Redis nunca tumba el flujo
            log.warn("Cache unavailable, fallback to DB | reason={}", ex.getMessage());
            return loadFromDb(id);
        }
    }

    private Payment loadFromDbAndCache(UUID id) {
        Payment payment = loadFromDb(id);
        cachePort.save(payment); // read-through
        return payment;
    }

    private Payment loadFromDb(UUID id) {
        return repositoryPort.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException(id));
    }
}
