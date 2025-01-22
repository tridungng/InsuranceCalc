package org.scopevisio.insurancecalc.infrastructure.properties;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import org.scopevisio.insurancecalc.domain.model.GermanRegion;
import org.scopevisio.insurancecalc.domain.port.RegionMappingPort;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.EnumMap;
import java.util.Map;

@Validated
@ConfigurationProperties(prefix = "region-mapping")
public record RegionMappingProperties(
        @NotEmpty(message = "Region factors mapping must not be empty")
        Map<GermanRegion, @NotNull @Positive(message = "Factor must be positive") Double> regionFactors
) implements RegionMappingPort {

    public RegionMappingProperties {
        if (regionFactors == null) {
            throw new IllegalArgumentException("Region factors map cannot be null");
        }

        EnumMap<GermanRegion, Double> enumMap = new EnumMap<>(GermanRegion.class);
        enumMap.putAll(regionFactors);
        regionFactors = Map.copyOf(enumMap);
    }

    public double getFactorForRegion(GermanRegion region) {
        Double factor = regionFactors.get(region);
        if (factor.isNaN()) {
            throw new IllegalArgumentException("No factor found for region: " + region.name());
        }

        return factor;
    }

    @Override
    public <T extends Enum<T>> double getFactorForRegion(T region) {
        if (!(region instanceof GermanRegion germanRegion)) {
            throw new IllegalArgumentException("Region must be of type GermanRegion");
        }

        Double factor = regionFactors.get(germanRegion);
        if (factor == null || factor.isNaN()) {
            throw new IllegalArgumentException("No factor found for region: " + region.name());
        }

        return factor;
    }
}