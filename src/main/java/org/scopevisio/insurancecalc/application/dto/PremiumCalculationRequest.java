package org.scopevisio.insurancecalc.application.dto;

/**
 * Represents a premium calculation request.
 *
 * @param annualMileage the annual mileage of the vehicle
 * @param vehicleType the type of the vehicle
 * @param postcode the postcode of the vehicle's location
 */
public record PremiumCalculationRequest(
        int annualMileage,
        String vehicleType,
        String postcode) {
}
