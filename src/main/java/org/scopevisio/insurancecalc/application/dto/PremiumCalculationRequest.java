package org.scopevisio.insurancecalc.application.dto;

public record PremiumCalculationRequest(
        int annualMileage,
        String vehicleType,
        String postcode) {
}
