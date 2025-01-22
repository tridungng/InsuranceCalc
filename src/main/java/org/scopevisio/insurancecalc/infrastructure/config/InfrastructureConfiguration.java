package org.scopevisio.insurancecalc.infrastructure.config;

import org.scopevisio.insurancecalc.infrastructure.properties.MileageRangeFactorsYamlProperties;
import org.scopevisio.insurancecalc.infrastructure.properties.RegionMappingProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({RegionMappingProperties.class, MileageRangeFactorsYamlProperties.class})
public class InfrastructureConfiguration {
}
