package com.project.payment_api.domain.port.in;

import com.project.payment_api.domain.model.Payment;

import java.math.BigDecimal;

public interface CreatePaymentUseCase {

    Payment create (BigDecimal amount);

}

//El dominio define QUÉ necesita
//No sabe CÓMO se implementa
//Oracle, Redis son detalles
//Uso abstracción a través de puertos para desacoplar el dominio de la infraestructura
//Clean Architectur
//SRP
//DIP (Dependency Inversion Principle)
