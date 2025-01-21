package org.scopevisio.insurancecalc.domain.port;

public interface RegionMappingPort {
    <T extends Enum<T>> double getFactorForRegion(T region);
}
