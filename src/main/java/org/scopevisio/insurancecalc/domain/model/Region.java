package org.scopevisio.insurancecalc.domain.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Region {
    String postcode;
    String country;
    String city;
    String district;
    String state;
}
