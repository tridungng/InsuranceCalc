package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.Premium;

import java.util.List;
import java.util.Optional;

public interface InsurancePremiumRepository {
    //return ID
    String save(Premium premium);

    Optional<Premium> findById(String id);

    List<Premium> findByPostcode(String postcode);

}
