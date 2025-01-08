package org.scopevisio.insurancecalc.domain.port;

import org.scopevisio.insurancecalc.domain.model.MileageRange;

import java.util.List;

public interface MileageRangePort {

    List<MileageRange> getMileageRanges();
}
