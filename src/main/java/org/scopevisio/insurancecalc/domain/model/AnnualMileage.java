package org.scopevisio.insurancecalc.domain.model;

public record AnnualMileage(int value) {
    public AnnualMileage {
        if (value < 0) throw new IllegalArgumentException("Mileage can not be negative");
    }
}
