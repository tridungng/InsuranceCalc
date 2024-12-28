package org.scopevisio.insurancecalc.infrastructure.csv;

import com.opencsv.bean.CsvToBeanBuilder;
import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.infrastructure.mapper.GermanRegion;
import org.scopevisio.insurancecalc.infrastructure.mapper.RegionMapper;
import org.scopevisio.insurancecalc.infrastructure.mapper.RegionMappingProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PostcodesCsvLoader {

    private final RegionMapper regionMapper;
    private final RegionMappingProperties regionMappingProperties;

    @Value("classpath:mapping/postcodes.csv")
    private Resource postcodesFile;

    @EventListener(ApplicationStartedEvent.class)
    void loadPostcodes() {
        try(InputStreamReader reader = new InputStreamReader(postcodesFile.getInputStream(), StandardCharsets.UTF_8)) {
            List<RegionCsvRecord> records = new CsvToBeanBuilder<RegionCsvRecord>(reader)
                    .withType(RegionCsvRecord.class)
                    .withSeparator(',')
                    .withQuoteChar('"')
                    .build()
                    .parse();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
