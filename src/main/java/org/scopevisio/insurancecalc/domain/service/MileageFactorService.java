package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.MileageRange;
import org.scopevisio.insurancecalc.domain.port.MileageRangePort;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MileageFactorService {

    private final MileageRangePort mileageRangePort;

    public BigDecimal calculateFactor(AnnualMileage mileage) {
        return mileageRangePort.getMileageRanges().stream()
                .filter(r -> r.contains(mileage.value()))
                .findFirst()
                .map(MileageRange::factor)
                .orElseThrow(() -> new IllegalStateException("No matching mileage range found"));
    }

}