package org.scopevisio.insurancecalc.domain.model;

/**
 * Record representing a postcode and the corresponding state.
 *
 * @param postcode the postcode
 * @param state the state corresponding to the postcode
 */
public record PostcodeState(String postcode, String state) {
}
