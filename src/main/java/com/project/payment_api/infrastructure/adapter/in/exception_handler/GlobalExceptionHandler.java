package com.project.payment_api.infrastructure.adapter.in.exception_handler;

import com.project.payment_api.domain.exception.InvalidPaymentAmountException;
import com.project.payment_api.domain.exception.PaymentAlreadyConfirmedException;
import com.project.payment_api.domain.exception.PaymentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * traductor de errores a HTTP
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidPaymentAmountException.class)
    public ResponseEntity<Map<String, String>> handleInvalidAmount (InvalidPaymentAmountException ex){
        return ResponseEntity
                .badRequest()
                .body(Map.of("Error", ex.getMessage()));
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<Map<String, Object >> handlePaymentNotFound (PaymentNotFoundException ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("Error", ex.getMessage()));
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<Map<String, String>> handleOptimisticLock() {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("error", "Payment was updated concurrently"));
    }

    @ExceptionHandler(PaymentAlreadyConfirmedException.class)
    public ResponseEntity<Map<String, String>> handleAlreadyConfirmed(
            PaymentAlreadyConfirmedException ex
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT) // 409
                .body(Map.of(
                        "error", ex.getMessage()
                ));
    }


}
