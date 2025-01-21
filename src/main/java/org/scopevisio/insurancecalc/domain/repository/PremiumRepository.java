package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.Premium;

import javax.swing.text.html.parser.Entity;
import java.util.Optional;

public interface PremiumRepository {

    Premium save(Premium premium);

    Optional<Premium> findPremiumById(String id);
}
