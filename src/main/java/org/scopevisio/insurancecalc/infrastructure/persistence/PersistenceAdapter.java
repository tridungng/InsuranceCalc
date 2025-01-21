package org.scopevisio.insurancecalc.infrastructure.persistence;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.PostcodeState;
import org.scopevisio.insurancecalc.domain.model.Premium;
import org.scopevisio.insurancecalc.domain.repository.PremiumRepository;
import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;
import org.scopevisio.insurancecalc.infrastructure.persistence.mapper.PersistencePostcodeStateMapper;
import org.scopevisio.insurancecalc.infrastructure.persistence.mapper.PersistencePremiumMapper;
import org.scopevisio.insurancecalc.infrastructure.persistence.repository.JpaPostcodeStateRepository;
import org.scopevisio.insurancecalc.infrastructure.persistence.repository.JpaPremiumRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PersistenceAdapter implements PremiumRepository, PostcodeStateRepository {
    private final JpaPostcodeStateRepository jpaPostcodeStateRepository;
    private final JpaPremiumRepository jpaPremiumRepository;
    private final PersistencePostcodeStateMapper persistencePostcodeStateMapper;
    private final PersistencePremiumMapper persistencePremiumMapper;

    @Override
    public Premium save(Premium premium) {
        var entity = jpaPremiumRepository.save(persistencePremiumMapper.domToEntity(premium));
        return persistencePremiumMapper.entityToDom(entity);
    }

    @Override
    public Optional<Premium> findPremiumById(String id) {
        return jpaPremiumRepository.findById(id).map(persistencePremiumMapper::entityToDom);
    }

    @Override
    public void saveAll(List<PostcodeState> postcodeStateList) {
        var entities = postcodeStateList.stream()
                .map(persistencePostcodeStateMapper::domToEntity)
                .toList();
        jpaPostcodeStateRepository.saveAll(entities);
    }

    @Override
    public Optional<String> findStateByPostcode(String postcode) {
        return jpaPostcodeStateRepository.findStateByPostcode(postcode);
    }

}
