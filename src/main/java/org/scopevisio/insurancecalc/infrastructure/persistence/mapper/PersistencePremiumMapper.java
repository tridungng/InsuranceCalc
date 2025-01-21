package org.scopevisio.insurancecalc.infrastructure.persistence.mapper;

import org.scopevisio.insurancecalc.domain.model.AnnualMileage;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.model.VehicleType;
import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PremiumEntity;
import org.springframework.stereotype.Component;

@Component
public class PersistencePremiumMapper {

    public PremiumEntity domToEntity(Premium premium) {
        return PremiumEntity.builder()
                .id(premium.id())
                .mileage(premium.mileage().value())
                .postcode(premium.postcode())
                .amount(premium.amount())
                .vehicleType(premium.vehicleType().name())
                .calculatedAt(premium.calculatedAt())
                .build();
    }

    public Premium entityToDom(PremiumEntity entity) {
        return new Premium(
                entity.getId(),
                new AnnualMileage(entity.getMileage()),
                VehicleType.valueOf(entity.getVehicleType()),
                entity.getPostcode(),
                entity.getAmount(),
                entity.getCalculatedAt());
    }

}
