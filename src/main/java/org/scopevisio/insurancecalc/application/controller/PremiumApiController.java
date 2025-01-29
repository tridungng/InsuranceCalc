package org.scopevisio.insurancecalc.application.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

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
 * REST controller for handling premium calculation requests from third parties.
 */
@RestController
@RequestMapping("/api/ext/v1/premiums")
@Tag(name = "Premium Calculation API", description = "API for third-party premium calculations")
@RequiredArgsConstructor
public class PremiumApiController {

    private final PremiumCalculationApplicationService premiumCalculationApplicationService;

    /**
     * Endpoint to calculate insurance premium.
     *
     * @param request the premium calculation request
     * @return the calculated premium response
     */
    @PostMapping("/calculate")
    @Operation(summary = "Calculate insurance premium")
    @ApiResponse(responseCode = "200", description = "Premium calculated successfully")
    public ResponseEntity<PremiumCalculationResponse> calculatePremium(@RequestBody PremiumCalculationRequest request) {
        return ResponseEntity.ok(premiumCalculationApplicationService.calculatePremium(request));
    }
}
