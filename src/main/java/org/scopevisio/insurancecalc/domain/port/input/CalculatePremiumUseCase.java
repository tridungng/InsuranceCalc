package org.scopevisio.insurancecalc.domain.port.input;

import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.model.VehicleType;

/**
 * Use case interface for calculating and saving an insurance premium.
 */
public interface CalculatePremiumUseCase {

    /**
     * Calculates and saves the insurance premium based on the provided parameters.
     *
     * @param mileage the annual mileage of the vehicle
     * @param vehicleType the type of the vehicle
     * @param postalCode the postal code of the vehicle's location
     * @return the calculated and saved premium
     */
    Premium calculateAndSavePremium(AnnualMileage mileage, VehicleType vehicleType, String postalCode);

}