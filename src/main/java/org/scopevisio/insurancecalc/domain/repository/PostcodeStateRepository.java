package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.PostcodeState;

import java.util.List;
import java.util.Optional;

public interface PostcodeStateRepository {

    void saveAll(List<PostcodeState> postcodeStateList);

    Optional<String> findStateByPostcode(String postcode);
}
