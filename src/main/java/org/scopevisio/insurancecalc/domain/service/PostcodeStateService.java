package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.PostcodeState;
import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostcodeStateService {
    private final PostcodeStateRepository postcodeStateRepository;

    public Optional<String> findStateByPostcode(String postcode) {
        return postcodeStateRepository.findStateByPostcode(postcode);
    }

    public void saveAll(List<PostcodeState> postcodeStateList) {
        postcodeStateRepository.saveAll(postcodeStateList);
    }

}
