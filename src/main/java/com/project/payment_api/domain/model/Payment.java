package com.project.payment_api.domain.model;

import com.project.payment_api.domain.exception.InvalidPaymentAmountException;
import com.project.payment_api.domain.exception.PaymentAlreadyConfirmedException;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Entidad de dominio.
 * Encapsula reglas de negocio y controla sus propios invariantes.
 * El estado solo puede cambiar mediante comportamiento.
 */

@Getter
public class Payment {

    private final UUID id; //encapsulacion
    private final BigDecimal amount; //Inmutabilidad, monto no cambia, evita errores financieros
    private PaymentStatus paymentStatus;//encapsulacion.  Nadie puede cambiar el estado directamente. Solo mediante métodos (confirm())

    public Payment(BigDecimal amount) {
        validateAmount(amount);
        this.id = UUID.randomUUID();
        this.amount = amount;
        this.paymentStatus = PaymentStatus.CREATED;
    }

    public Payment(UUID id, BigDecimal amount, PaymentStatus status) {//constructor db
        validateAmount(amount);
        this.id = id;
        this.amount = amount;
        this.paymentStatus = status;
    }

    public static void validateAmount (BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new InvalidPaymentAmountException(amount);
        }
    }


    public void confirm() {
        if (this.paymentStatus != PaymentStatus.CREATED) {
            throw new PaymentAlreadyConfirmedException(this.id);
        }
        this.paymentStatus = PaymentStatus.CONFIRMED;
    }

    public void cancel() {
        if (this.paymentStatus == PaymentStatus.CONFIRMED) {
            throw new IllegalStateException("Confirmed payments cannot be canceled");
        }
        this.paymentStatus = PaymentStatus.CANCELED;
    }

}

//No se usa setters en reglas de dominio
//Atributos privados
//El estado solo cambia a través de métodos
//Las reglas viven dentro del objeto
//Encapsulo el estado del dominio para proteger las reglas de negocio y evitar modificaciones externas incorrectas
//En el dominio tengo un constructor para crear nuevas entidades
// y otro para reconstruirlas desde persistencia.
// El adapter JPA se encarga de mapear el estado desde la base de datos para evitar recrear el objeto con valores por defecto.