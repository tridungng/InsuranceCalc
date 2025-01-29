package org.scopevisio.insurancecalc.application.controller;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.application.PremiumCalculationApplicationService;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationRequest;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationResponse;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * CLI controller for handling premium calculation requests.
 */
@Component
@RequiredArgsConstructor
public class PremiumCliController {
    private static final Logger LOG = LoggerFactory.getLogger(PremiumCliController.class);

    private final PremiumCalculationApplicationService premiumCalculationApplicationService;

    @EventListener(ApplicationReadyEvent.class)
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Postcode:");
        String postcode = scanner.nextLine();

        String vehicleTypes = Arrays.stream(VehicleType.values())
                .map(Enum::name)
                .collect(Collectors.joining(", "));
        System.out.println("Enter Vehicle Type (Possible values: " + vehicleTypes + "): ");
        String vehicleType = scanner.nextLine();

        System.out.println("Enter Annual Mileage:");
        int annualMileage = scanner.nextInt();

        PremiumCalculationRequest request = new PremiumCalculationRequest(annualMileage, vehicleType, postcode);
        PremiumCalculationResponse response = premiumCalculationApplicationService.calculatePremium(request);

        System.out.println("Calculated Premium: " + response.amount().setScale(2, RoundingMode.HALF_UP));
    }
}
