package org.scopevisio.insurancecalc.infrastructure.persistence;

import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PremiumEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaInsurancePremiumRepository extends JpaRepository<PremiumEntity, String> {
}
