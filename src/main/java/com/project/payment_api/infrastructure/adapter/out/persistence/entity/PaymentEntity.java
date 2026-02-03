package com.project.payment_api.infrastructure.adapter.out.persistence.entity;

import com.project.payment_api.domain.model.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Entidad JPA.
 * Representa la estructura de la tabla en la base de datos.
 * No contiene lógica de negocio.
 */

@Getter
@Setter
@Entity//sin esto la clase no existe para JPA
@Table(name = "PAYMENTS")
public class PaymentEntity {

    @Id//primary key, es inmutable
    @Column(nullable = false, updatable = false)
    private String id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private PaymentStatus paymentStatus;

    @Version
    private Long version; //control de concurrencia

    protected PaymentEntity () {} //JPA lo necesita para crear la entidad por reflexión.

    public PaymentEntity (UUID id, BigDecimal amount, PaymentStatus paymentStatus){
        this.id = id.toString();
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public UUID getId() {
        return UUID.fromString(this.id);
    }
}
