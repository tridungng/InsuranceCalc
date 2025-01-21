package org.scopevisio.insurancecalc.domain.model;

public enum VehicleType {
    STANDARD(1.0),
    LUXURY(1.5),
    SPORTS(1.8),
    SUV(1.3);

    private final double factor;

    VehicleType(double factor) {
        this.factor = factor;
    }

    public double getFactor() {
        return factor;
    }

}
