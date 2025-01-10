package org.scopevisio.insurancecalc.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PremiumCalculationResponse(
        UUID id,
        BigDecimal amount,
        LocalDateTime calculatedAt) {
}
