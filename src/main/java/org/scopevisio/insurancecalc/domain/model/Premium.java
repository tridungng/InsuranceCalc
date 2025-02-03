package org.scopevisio.insurancecalc.domain.model;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Record representing an insurance premium. Throws exception if any required field is null or invalid.
 *
 * @param id the unique identifier of the premium
 * @param mileage the annual mileage of the vehicle
 * @param vehicleType the type of the vehicle
 * @param postcode the postcode of the vehicle's location
 * @param amount the calculated premium amount
 * @param calculatedAt the timestamp when the premium was calculated
 */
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

}
