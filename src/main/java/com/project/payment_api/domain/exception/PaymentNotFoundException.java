package com.project.payment_api.domain.exception;

import java.util.UUID;

public class PaymentNotFoundException extends RuntimeException {

    public PaymentNotFoundException(UUID id) {

        super("Payment not fuound with id: " + id);
    }

}

//Excepción expresa
//Dominio comunica errores de negocio
//No depende de Spring
