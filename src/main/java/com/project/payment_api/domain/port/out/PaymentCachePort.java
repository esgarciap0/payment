package com.project.payment_api.domain.port.out;

import com.project.payment_api.domain.model.Payment;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto de cache.
 * Redis es una optimización de performance, no fuente de verdad.
 */

public interface PaymentCachePort {

    void save(Payment payment);
    Optional<Payment> findById (UUID paymentId);

}
