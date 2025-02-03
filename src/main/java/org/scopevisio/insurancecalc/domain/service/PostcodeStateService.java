package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.PostcodeState;
import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for calculating mileage factors.
 */
@Service
@RequiredArgsConstructor
public class PostcodeStateService {
    private final PostcodeStateRepository postcodeStateRepository;

    /**
     * Finds the state associated with a given postcode.
     *
     * @param postcode the postcode to search for
     * @return an Optional containing the state if found, or an empty Optional if not found
     */
    public Optional<String> findStateByPostcode(String postcode) {
        return postcodeStateRepository.findStateByPostcode(postcode);
    }

    public void saveAll(List<PostcodeState> postcodeStateList) {
        postcodeStateRepository.saveAll(postcodeStateList);
    }

}
