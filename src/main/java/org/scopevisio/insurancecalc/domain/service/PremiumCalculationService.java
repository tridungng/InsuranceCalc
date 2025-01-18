package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.scopevisio.insurancecalc.domain.port.MileageRangePort;
import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;
import org.scopevisio.insurancecalc.domain.repository.PremiumRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PremiumCalculationService {
    private final PostcodeStateRepository postcodeStateRepository;
    private final MileageRangePort mileageRangePort;
    private final PremiumRepository premiumRepository;

    public Premium calculatePremium(int mileage, VehicleType vehicleType, String postcode) {
        return null;
    }
}
