package org.scopevisio.insurancecalc.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "premiums")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class PremiumEntity {

    @Id
    private UUID id;

    private Integer mileage;

    private String vehicleType;

    private String postcode;

    private BigDecimal amount;

    private LocalDateTime calculatedAt;

}
