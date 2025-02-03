package org.scopevisio.insurancecalc.domain.model;

public record MileageRange(Integer maxKilometers, double factor) {

    /**
     * Constructs a MileageRange instance.
     *null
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

    public boolean contains(int kilometers) {
        return maxKilometers == null || kilometers <= maxKilometers;
    }
}
