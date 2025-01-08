package org.scopevisio.insurancecalc.infrastructure.adapter;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.MileageRange;
import org.scopevisio.insurancecalc.domain.port.MileageRangePort;
import org.scopevisio.insurancecalc.infrastructure.properties.MileageRangeFactorsYamlProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MileageRangeConfigurationAdapter implements MileageRangePort {

    private final MileageRangeFactorsYamlProperties yamlProperties;

    @Override
    public List<MileageRange> getMileageRanges() {
        return yamlProperties.getRanges().stream()
                .map(r -> new MileageRange(r.getMax(), BigDecimal.valueOf(r.getFactor())))
                .toList();
    }
}
