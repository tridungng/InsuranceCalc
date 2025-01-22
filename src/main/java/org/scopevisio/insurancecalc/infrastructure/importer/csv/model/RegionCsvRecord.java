package org.scopevisio.insurancecalc.infrastructure.importer.csv.model;

import com.opencsv.bean.CsvBindByName;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RegionCsvRecord {

    @CsvBindByName(column = "REGION1")
    private String state;

    @CsvBindByName(column = "REGION3")
    private String country;

    @CsvBindByName(column = "REGION4")
    private String city;

    @CsvBindByName(column = "POSTLEITZAHL")
    private String postcode;

    @CsvBindByName(column = "LOCATION")
    private String district;

}
