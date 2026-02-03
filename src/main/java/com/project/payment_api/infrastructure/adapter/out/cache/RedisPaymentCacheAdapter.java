package com.project.payment_api.infrastructure.adapter.out.cache;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.out.PaymentCachePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador Redis.
 * Cachea pagos para mejorar performance.
 * Si Redis falla, el sistema sigue operando.
 */

@Slf4j
@Component
@RequiredArgsConstructor
public class RedisPaymentCacheAdapter implements PaymentCachePort {

    private static final Duration TTL = Duration.ofMinutes(10);
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void save(Payment payment) {
        try {
            String key = buildKey(payment.getId());
            redisTemplate.opsForValue().set(key, payment, TTL);
            log.info("Saved payment in Redis | Key={}", key);
        }catch (Exception ex){
            log.warn("Redis unavailable, skipping cache write. Reason{}", ex.getMessage());
        }
    }

    @Override
    public Optional<Payment> findById(UUID paymentId) {
        try {
            Object value = redisTemplate.opsForValue().get(buildKey(paymentId));
            return Optional.ofNullable((Payment) value);
        }catch (Exception ex){
            log.warn("Redis unavailable, skipping cache read. Reason={}", ex.getMessage());
        }
        return Optional.empty();
    }

    private String buildKey(UUID id) {
        return "payment:" + id;
    }//evitar logs en metodos utilitarios

}

//Redis es cache, no source of truth / Redis es un optimización, no un punto crítico.
//Objectt, redis guarda datos serializados
