package com.project.payment_api.infrastructure.security.properties;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

/**
 * Propiedades de configuración para JWT.
 * Se cargan desde application.yml bajo el prefijo "security.jwt".
 */
@Data
@Validated
@Configuration
@ConfigurationProperties(prefix = "security.jwt")
public class JwtProperties {

    /**
     * Secreto usado para firmar y validar JWT (HS256).
     * Debe tener al menos 256 bits.
     */
    @NotBlank
    private String secret;

    @NotBlank
    private String issuer;

    @Min(1)
    private int expirationMinutes;

    @Min(0)
    private int clockSkewSeconds;

    @NotBlank
    private String algorithm;

}
