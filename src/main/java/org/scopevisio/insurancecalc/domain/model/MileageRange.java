package org.scopevisio.insurancecalc.domain.model;

import java.math.BigDecimal;

public record MileageRange(Integer maxKilometers, BigDecimal factor) {

    public MileageRange {
        if (maxKilometers != null && maxKilometers < 0) {
            throw new IllegalArgumentException("Max kilometers cannot be negative");
        }
        if (factor == null || factor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Factor must be non-negative");
        }
    }

    public boolean contains(int kilometers) {
        return maxKilometers == null || kilometers <= maxKilometers;
    }
}
