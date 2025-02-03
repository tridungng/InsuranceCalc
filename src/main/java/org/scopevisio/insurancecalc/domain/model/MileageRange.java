package org.scopevisio.insurancecalc.domain.model;

/**
 * Record representing a mileage range with a maximum kilometers limit and a factor.
 *
 * @param maxKilometers the maximum kilometers for the range, can be
 * @param factor        the factor associated with the mileage range, must be greater than zero
 */
public record MileageRange(Integer maxKilometers, double factor) {

    /**
     * Constructs a MileageRange instance.
     *
     * @throws IllegalArgumentException if maxKilometers is negative or factor is less than or equal to zero
     */
    public MileageRange {
        if (maxKilometers == null || maxKilometers < 0) {
            throw new IllegalArgumentException("Max kilometers cannot be negative");
        }

        if (factor <= 0) {
            throw new IllegalArgumentException("Factor must be greater than zero");
        }
    }

    /**
     * Checks if the given number of kilometers is within the range.
     *
     * @param kilometers the number of kilometers
     * @return {@code true} if the number of kilometers is within the range, {@code false} otherwise
     */
    public boolean contains(int kilometers) {
        return maxKilometers == null || kilometers <= maxKilometers;
    }
}
