package com.project.payment_api.infrastructure.adapter.out.persistence;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.out.PaymentRepositoryPort;
import com.project.payment_api.infrastructure.adapter.out.persistence.entity.PaymentEntity;
import com.project.payment_api.infrastructure.adapter.out.persistence.repository.SpringDataPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador JPA.
 * Traduce entidades de dominio a entidades persistentes y viceversa.
 */

@Component
@RequiredArgsConstructor
public class PaymentJpaAdapter implements PaymentRepositoryPort {

    private final SpringDataPaymentRepository repository;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = repository.findById(payment.getId().toString())
                .orElseGet(() -> new PaymentEntity(
                        payment.getId(),
                        payment.getAmount(),
                        payment.getPaymentStatus()
                ));

        // actualizar el estado
        entity.setPaymentStatus(payment.getPaymentStatus());

        PaymentEntity saved = repository.save(entity);

        return new Payment(
                saved.getId(),
                saved.getAmount(),
                saved.getPaymentStatus()
        );
    }

    @Override
    public Optional<Payment> findById(UUID id) {
        return repository.findById(id.toString())
                .map(entity -> new Payment(
                        entity.getId(),
                        entity.getAmount(),
                        entity.getPaymentStatus()
                        )
                );
    }
}

//Uso polimorfismo para cambiar implementaciones sin afectar los casos de uso
//El caso de uso no sabe qué implementación usa
//Puede cambiar sin tocar el core