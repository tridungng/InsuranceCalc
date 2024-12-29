package org.scopevisio.insurancecalc.domain.repository;

import org.scopevisio.insurancecalc.domain.model.Region;

public interface RegionRepository {

    void save(Region region);

    String findStateByPostcode(String postcode);
}
