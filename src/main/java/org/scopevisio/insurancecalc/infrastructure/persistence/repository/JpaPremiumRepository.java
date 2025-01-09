package org.scopevisio.insurancecalc.infrastructure.persistence.repository;

import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PremiumEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaPremiumRepository extends JpaRepository<PremiumEntity, String> {
}
