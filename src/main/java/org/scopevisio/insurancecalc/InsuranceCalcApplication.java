package org.scopevisio.insurancecalc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import org.scopevisio.insurancecalc.infrastructure.mapper.RegionMappingProperties;

@SpringBootApplication
@EnableConfigurationProperties(RegionMappingProperties.class)
public class InsuranceCalcApplication {

    public static void main(String[] args) {
        SpringApplication.run(InsuranceCalcApplication.class, args);
    }

}
