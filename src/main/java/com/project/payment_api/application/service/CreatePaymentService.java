package com.project.payment_api.application.service;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.in.CreatePaymentUseCase;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Caso de uso de aplicación.
 * Orquesta la creación de un pago sin contener reglas de negocio.
 * La lógica vive en el dominio, aquí solo se coordina el flujo.
 */

@Service
@RequiredArgsConstructor
public class CreatePaymentService implements CreatePaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;//DIP inversion de dependencias
    private final PaymentCachePort paymentCachePort;

    @Override
    @Transactional
    public Payment create(BigDecimal amount) {
        Payment payment = new Payment(amount);
        Payment saved =  paymentRepositoryPort.save(payment);
        paymentCachePort.save(saved); // cache write-through
        return saved;
    }
}

/*
solo orquesta el dominio
Interfaz = capa de aplicación
Implementación = servicio
La transacción vive en la capa de aplicación, no en el controller

*/
