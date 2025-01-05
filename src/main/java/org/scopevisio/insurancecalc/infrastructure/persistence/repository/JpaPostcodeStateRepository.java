package org.scopevisio.insurancecalc.infrastructure.persistence.repository;

import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PostcodeStateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaPostcodeStateRepository extends JpaRepository<PostcodeStateEntity, String> {

    @Query("SELECT ps.state FROM PostcodeStateEntity ps WHERE ps.postcode = :postcode")
    Optional<String> findStateByPostcode(@Param("postcode") String postcode);
}
