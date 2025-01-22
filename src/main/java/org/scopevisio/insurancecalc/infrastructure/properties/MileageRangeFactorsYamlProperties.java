package org.scopevisio.insurancecalc.infrastructure.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@ConfigurationProperties(prefix = "mileage-mapping")
public class MileageRangeFactorsYamlProperties {
    private List<MileageRange> ranges;

    @Data
    public static class MileageRange {
        private Integer max;
        private double factor;
    }
}
