package org.scopevisio.insurancecalc.domain.port;

/**
 * Port interface for retrieving factors based on regions.
 */
public interface RegionMappingPort {

    /**
     * Retrieves the factor associated with the specified region.
     *
     * @param <T> the type of the region, which must be an enum
     * @param region the region for which the factor is to be retrieved
     * @return the factor associated with the specified region
     */
    <T extends Enum<T>> double getFactorForRegion(T region);
}
