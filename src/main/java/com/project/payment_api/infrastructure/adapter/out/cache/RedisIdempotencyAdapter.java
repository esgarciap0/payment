package com.project.payment_api.infrastructure.adapter.out.cache;

import com.project.payment_api.domain.model.Payment;
import com.project.payment_api.domain.port.out.IdempotencyPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class RedisIdempotencyAdapter  implements IdempotencyPort {

    private static final Duration TTL = Duration.ofMinutes(15);
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public Optional<Payment> get(String key) {
        try {
            Object value = redisTemplate.opsForValue().get(buildKey(key));
            return Optional.ofNullable((Payment) value);
        } catch (Exception ex) {
            log.warn("Idempotency cache unavailable | reason={}", ex.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public void save(String key, Payment payment) {
        try {
            redisTemplate.opsForValue()
                    .set(buildKey(key), payment, TTL);
        } catch (Exception ex) {
            log.warn("Failed to save idempotency key | reason={}", ex.getMessage());
        }
    }

    private String buildKey(String key) {
        return "idempotency:" + key;
    }

}

//TTL → evita basura infinita
//Try/catch → Redis NO tumba la app
//Prefijo → claves claras