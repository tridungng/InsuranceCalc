package org.scopevisio.insurancecalc.domain.model;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record Premium(
        UUID id,
        AnnualMileage mileage,
        VehicleType vehicleType,
        String postcode,
        BigDecimal amount,
        LocalDateTime calculatedAt) {

    public Premium {
        if (mileage == null || vehicleType == null || amount == null || StringUtils.isEmpty(postcode) || StringUtils.isBlank(postcode)) {
            throw new IllegalArgumentException("All required fields must be set");
        }

        if (id == null) {
            id = UUID.randomUUID();
        }

        if (calculatedAt == null) {
            calculatedAt = LocalDateTime.now();
        }
    }
//
//    public static Premium of(AnnualMileage mileage, VehicleType vehicleType, String postcode, double amount) {
//        return new Premium(UUID.randomUUID(), mileage, vehicleType, postcode, amount, LocalDateTime.now());
//    }
}
