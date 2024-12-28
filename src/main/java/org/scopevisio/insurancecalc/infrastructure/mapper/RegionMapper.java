package org.scopevisio.insurancecalc.infrastructure.mapper;

import org.scopevisio.insurancecalc.infrastructure.csv.RegionCsvRecord;
import org.scopevisio.insurancecalc.infrastructure.csv.RegionEntity;
import org.springframework.stereotype.Component;

@Component
public class RegionMapper {
    RegionEntity csvRecordToEntity(RegionCsvRecord csvRecord) {
        var regionEntity = new RegionEntity();
        regionEntity.setCity(csvRecord.getCity());
        regionEntity.setCountry(csvRecord.getCountry());
        regionEntity.setState(csvRecord.getState());
        regionEntity.setPostcode(csvRecord.getPostcode());
        regionEntity.setDistrict(csvRecord.getDistrict());

        return regionEntity;
    }

    RegionCsvRecord entityToCsvRecord(RegionEntity entity) {
        var csvRecord = new RegionCsvRecord();
        csvRecord.setCity(entity.getCity());
        csvRecord.setCountry(entity.getCountry());
        csvRecord.setState(entity.getState());
        csvRecord.setPostcode(entity.getPostcode());
        csvRecord.setDistrict(entity.getDistrict());

        return csvRecord;
    }
}
