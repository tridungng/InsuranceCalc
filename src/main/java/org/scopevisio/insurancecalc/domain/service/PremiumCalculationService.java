package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.GermanRegion;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.scopevisio.insurancecalc.domain.port.RegionMappingPort;
import org.scopevisio.insurancecalc.domain.port.input.CalculatePremiumUseCase;
import org.scopevisio.insurancecalc.domain.repository.PremiumRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Service class for calculating and saving Premium entities.
 */
@Service
@RequiredArgsConstructor
public class PremiumCalculationService implements CalculatePremiumUseCase {
    private final BigDecimal BASE_PREMIUM = BigDecimal.valueOf(1000);
    private final MileageFactorService mileageFactorService;
    private final PremiumRepository premiumRepository;
    private final PostcodeStateService postcodeStateService;
    private final RegionMappingPort regionMappingPort;

    /**
     * Calculates and saves a Premium entity based on the given parameters.
     *
     * @param mileage the annual mileage
     * @param vehicleType the type of the vehicle
     * @param postcode the postcode to determine the state
     * @return the saved Premium entity
     *
     * @throws RuntimeException if the postcode is not found
     */
    public Premium calculateAndSavePremium(AnnualMileage mileage, VehicleType vehicleType, String postcode) {
        var state = postcodeStateService.findStateByPostcode(postcode)
                .orElseThrow(() -> new RuntimeException("Postcode not found"));
        var mileageFactor = BigDecimal.valueOf(mileageFactorService.calculateFactor(mileage));
        var stateFactor = BigDecimal.valueOf(regionMappingPort.getFactorForRegion(GermanRegion.fromDisplayName(state)));
        var vehicleFactor = BigDecimal.valueOf(vehicleType.getFactor());
        var amount = BASE_PREMIUM.multiply(mileageFactor).multiply(stateFactor).multiply(vehicleFactor);

        Premium premium = new Premium(null, mileage, vehicleType, postcode, amount, LocalDateTime.now());

        return premiumRepository.save(premium);
    }

}
