package com.project.payment_api.domain.port.out;

import com.project.payment_api.domain.model.Payment;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto de salida del dominio.
 * Define las operaciones de persistencia requeridas por el negocio.
 * No depende de JPA, SQL ni frameworks.
 */

public interface PaymentRepositoryPort {

    Payment save (Payment payment);

    Optional <Payment>findById (UUID id);

}

//Puerto de salida del dominio
//Contrato para persistencia
//Optional - evita null
