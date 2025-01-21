package org.scopevisio.insurancecalc.domain.port.input;

import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.model.VehicleType;

public interface CalculatePremiumUseCase {

    Premium calculateAndSavePremium(AnnualMileage mileage, VehicleType vehicleType, String postalCode);

}