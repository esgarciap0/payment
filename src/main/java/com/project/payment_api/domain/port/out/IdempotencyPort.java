package com.project.payment_api.domain.port.out;

import com.project.payment_api.domain.model.Payment;

import java.util.Optional;

public interface IdempotencyPort {

    Optional<Payment> get(String key);

    void save(String key, Payment payment);

}

//El dominio define qué necesita
//No sabe si es Redis, memoria, etc.
