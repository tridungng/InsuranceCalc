package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.Premium;

import java.util.Optional;

public interface PremiumRepository {

    String save(Premium premium);

    Optional<Premium> findPremiumById(String id);
}
