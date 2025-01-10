package org.scopevisio.insurancecalc.infrastructure.importer.csv.model;

import com.opencsv.bean.CsvToBeanBuilder;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;
import org.scopevisio.insurancecalc.infrastructure.importer.csv.RegionCsvRecord;
import org.scopevisio.insurancecalc.infrastructure.persistence.mapper.PersistencePostcodeStateMapper;

import org.scopevisio.insurancecalc.infrastructure.persistence.entity.PostcodeStateEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PostcodesDataImporter {

    private final PostcodeStateRepository postcodeStateRepository;
    private final PersistencePostcodeStateMapper persistencePostcodeStateMapper;

    @Value("classpath:mapping/postcodes.csv")
    private Resource postcodesFile;

    @EventListener(ApplicationStartedEvent.class)
    void importPostcodes() {
        try (InputStreamReader reader = new InputStreamReader(postcodesFile.getInputStream(), StandardCharsets.UTF_8)) {
            List<RegionCsvRecord> records = new CsvToBeanBuilder<RegionCsvRecord>(reader)
                    .withType(RegionCsvRecord.class)
                    .withSeparator(',')
                    .withQuoteChar('"')
                    .build()
                    .parse();

            Map<String, String> unique = records.stream()
                    .filter(r -> StringUtils.isNotBlank(r.getPostcode()) && StringUtils.isNotBlank(r.getState()))
                    .collect(Collectors.toMap(RegionCsvRecord::getPostcode, RegionCsvRecord::getState, (existing, replacement) -> existing));

            List<PostcodeStateEntity> postcodeStateEntityList = unique.entrySet().stream()
                    .map(entry -> new PostcodeStateEntity(entry.getKey(), entry.getValue()))
                    .toList();

            postcodeStateRepository.saveAll(postcodeStateEntityList.stream()
                    .map(persistencePostcodeStateMapper::entityToDom)
                    .toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
