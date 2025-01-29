package org.scopevisio.insurancecalc.application.controller;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.application.PremiumCalculationApplicationService;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationRequest;
import org.scopevisio.insurancecalc.application.dto.PremiumCalculationResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for handling premium calculation requests from the frontend.
 */
@RestController
@RequestMapping("api/v1/premiums")
@RequiredArgsConstructor
public class PremiumWebController {

    private final PremiumCalculationApplicationService premiumCalculationApplicationService;

    /**
     * Endpoint to calculate insurance premium.
     *
     * @param request the premium calculation request
     * @return the calculated premium response
     */
    @PostMapping("/calculate")
    public ResponseEntity<PremiumCalculationResponse> calculatePremium(@RequestBody PremiumCalculationRequest request) {
        return ResponseEntity.ok(premiumCalculationApplicationService.calculatePremium(request));
    }
}
