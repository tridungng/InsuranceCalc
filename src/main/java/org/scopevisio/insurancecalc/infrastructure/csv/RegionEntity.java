package org.scopevisio.insurancecalc.infrastructure.csv;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegionEntity {

    @Id
    private String postcode;

    private String state;

    private String country;

    private String city;

    private String district;

    @Column(name = "region_factor")
    private String regionFactor;

}
