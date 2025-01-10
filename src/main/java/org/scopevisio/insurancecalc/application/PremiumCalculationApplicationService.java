package org.scopevisio.insurancecalc.application;

import lombok.RequiredArgsConstructor;

import org.scopevisio.insurancecalc.application.dto.PremiumCalculationRequest;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationResponse;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.scopevisio.insurancecalc.domain.service.PremiumCalculationService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PremiumCalculationApplicationService {
    private final PremiumCalculationService premiumCalculationService;

    public PremiumCalculationResponse calculatePremium(PremiumCalculationRequest request) {
        var premium = premiumCalculationService.calculatePremium(request.annualMileage(), VehicleType.valueOf(request.vehicleType()), request.postcode());
        return new PremiumCalculationResponse(premium.id(), premium.amount(), premium.calculatedAt());
    }

}
