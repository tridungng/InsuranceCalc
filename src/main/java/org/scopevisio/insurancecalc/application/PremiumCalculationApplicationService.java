package org.scopevisio.insurancecalc.application;

import lombok.RequiredArgsConstructor;

import org.scopevisio.insurancecalc.application.dto.PremiumCalculationRequest;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationResponse;
import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.scopevisio.insurancecalc.domain.port.input.CalculatePremiumUseCase;
import org.springframework.stereotype.Service;

/**
 * Application-level service for handling premium calculation.
 */
@Service
@RequiredArgsConstructor
public class PremiumCalculationApplicationService {
    private final CalculatePremiumUseCase calculatePremiumUseCase;

    public PremiumCalculationResponse calculatePremium(PremiumCalculationRequest request) {
        var premium = calculatePremiumUseCase.calculateAndSavePremium(
                new AnnualMileage(request.annualMileage()),
                VehicleType.valueOf(request.vehicleType()),
                request.postcode());

        return new PremiumCalculationResponse(premium.id(), premium.amount(), premium.calculatedAt());
    }

}
