package org.scopevisio.insurancecalc.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents the response of a premium calculation request.
 *
 * @param id the unique identifier of the premium calculation
 * @param amount the calculated premium amount
 * @param calculatedAt the timestamp when the premium was calculated
 */
public record PremiumCalculationResponse(
        UUID id,
        BigDecimal amount,
        LocalDateTime calculatedAt) {
}
