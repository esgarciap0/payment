package com.project.payment_api.infrastructure.adapter.in.web.controller;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.in.CancelPaymentUseCase;
import com.project.payment_api.domain.port.in.ConfirmPaymentUseCase;
import com.project.payment_api.domain.port.in.CreatePaymentUseCase;
import com.project.payment_api.domain.port.in.GetPaymentUseCase;
import com.project.payment_api.infrastructure.adapter.in.web.dto.request.CreatePaymentRequest;
import com.project.payment_api.infrastructure.adapter.in.web.dto.response.PaymentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Adaptador de entrada (inbound adapter). Infraestructura.
 * Recibe HTTP, valida, delega al caso de uso y transforma la respuesta.
 * Evidencia Hexagonal/Clean Architecture (separación de capas).
 * Nunca exponer el dominio directamente al exterior (Usa DTO no modelo de dominio)
 * El controller depende de abstracciones, no de implementaciones. DIP permite desacoplar la lógica de negocio de los detalles técnicos, haciendo el sistema más flexible, testeable y mantenible
 */

@Slf4j
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final CreatePaymentUseCase createPaymentUseCase;
    private final GetPaymentUseCase getPaymentUseCase;
    private final ConfirmPaymentUseCase confirmPaymentUseCase;
    private final CancelPaymentUseCase cancelPaymentUseCase;

    @PostMapping("/create")
    public ResponseEntity<PaymentResponse> create (@RequestBody @Valid CreatePaymentRequest request, @AuthenticationPrincipal Jwt jwt){
        log.info("--- Start create payment | amount={} | user={} ---", request.amount(), jwt.getSubject());
        Payment payment = createPaymentUseCase.create(request.amount());
        log.info("--- End create payment ---");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(PaymentResponse.from(payment));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<PaymentResponse> getById (@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt){
        log.info("--- Start get payment by id ---");
        log.info("User={}", jwt.getSubject());
        Payment payment = getPaymentUseCase.getById(id);
        log.info("--- End get payment by id ---");
        return ResponseEntity.ok(PaymentResponse.from(payment));
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<PaymentResponse> confirm(
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt
    ) {
        log.info("Confirm payment | id={} | user={}", id, jwt.getSubject());
        Payment payment = confirmPaymentUseCase.confirm(id);
        return ResponseEntity.ok(PaymentResponse.from(payment));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<PaymentResponse> cancel(
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt
    ) {
        log.info("Cancel payment | id={} | user={}", id, jwt.getSubject());
        Payment payment = cancelPaymentUseCase.cancel(id);
        return ResponseEntity.ok(PaymentResponse.from(payment));
    }
}

/**
 * Clean Architecture / Hexagonal
 * El controller vive en infrastructure.adapter.in.
 * Depende de puertos (CreatePaymentUseCase, GetPaymentUseCase) → desacople.
 *
 * Clean Code
 * Nombres claros.
 * Métodos cortos.
 * Sin lógica de negocio.
 *
 * Seguridad JWT
 * @AuthenticationPrincipal Jwt muestra integración real con Spring Security.
 *
 * REST bien hecho
 * 201 Created, 200 OK.
 * DTOs de request/response
 *
 * Testabilidad
 * Constructor injection (Lombok) facilita tests con mocks.
 */