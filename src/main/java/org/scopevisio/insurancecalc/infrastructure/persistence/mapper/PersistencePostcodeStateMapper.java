package org.scopevisio.insurancecalc.infrastructure.persistence.mapper;

import org.scopevisio.insurancecalc.domain.model.PostcodeState;
import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PostcodeStateEntity;
import org.springframework.stereotype.Component;

@Component
public class PersistencePostcodeStateMapper {

    public PostcodeStateEntity domToEntity(PostcodeState postcodeState) {
        return new PostcodeStateEntity(postcodeState.getPostcode(), postcodeState.getState());
    }

    public PostcodeState entityToDom(PostcodeStateEntity entity) {
        return new PostcodeState(entity.getPostcode(), entity.getState());
    }
}
