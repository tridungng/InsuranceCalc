package org.scopevisio.insurancecalc.domain.port;

import org.scopevisio.insurancecalc.domain.model.MileageRange;

import java.util.List;

/**
 * Port for retrieving mileage ranges.
 */
public interface MileageRangePort {

    /**
     * Retrieves a list of mileage ranges.
     *
     * @return a list of MileageRange objects
     */
    List<MileageRange> getMileageRanges();
}
