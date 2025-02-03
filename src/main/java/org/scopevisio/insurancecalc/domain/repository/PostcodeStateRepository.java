package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.PostcodeState;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing PostcodeState entities.
 */
public interface PostcodeStateRepository {

    /**
     * Saves a list of PostcodeState entities.
     *
     * @param postcodeStateList the list of PostcodeState entities to save
     */
    void saveAll(List<PostcodeState> postcodeStateList);

    /**
     * Finds the state associated with a given postcode.
     *
     * @param postcode the postcode to search for
     * @return an Optional containing the state if found, or an empty Optional if not found
     */
    Optional<String> findStateByPostcode(String postcode);
}
