package org.scopevisio.insurancecalc.domain.model;

/**
 * Domain model representing the annual mileage of a vehicle.
 * <p>
 * Ensures that the mileage value is non-negative. If a negative value is provided,
 * an {@link IllegalArgumentException} is thrown.
 * </p>
 *
 * @param value the annual mileage of the vehicle (must be non-negative)
 */
public record AnnualMileage(int value) {
    public AnnualMileage {
        if (value < 0) throw new IllegalArgumentException("Mileage can not be negative");
    }
}
