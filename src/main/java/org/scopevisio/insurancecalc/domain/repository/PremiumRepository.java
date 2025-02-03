package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.Premium;

import javax.swing.text.html.parser.Entity;
import java.util.Optional;

/**
 * Repository interface for managing Premium entities.
 */
public interface PremiumRepository {

    /**
     * Saves a Premium entity.
     *
     * @param premium the Premium entity to save
     * @return the saved Premium entity
     */
    Premium save(Premium premium);

    /**
     * Finds a Premium entity by its ID.
     *
     * @param id the ID of the Premium entity to find
     * @return an Optional containing the Premium entity if found, or an empty Optional if not found
     */
    Optional<Premium> findPremiumById(String id);
}
