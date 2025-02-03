package org.scopevisio.insurancecalc.domain.model;

/**
 * Enum representing the vehicle type.
 * <p>
 * Each vehicle type has a factor that is used to calculate the premium amount.
 * </p>
 */
public enum VehicleType {
    STANDARD(1.0),
    LUXURY(1.5),
    SPORTS(1.8),
    SUV(1.3);

    private final double factor;

    /**
     * Constructs a VehicleType with the specified factor.
     *
     * @param factor the factor associated with the vehicle type
     */
    VehicleType(double factor) {
        this.factor = factor;
    }

    /**
     * Returns the factor associated with the vehicle type.
     *
     * @return the factor
     */
    public double getFactor() {
        return factor;
    }

}
