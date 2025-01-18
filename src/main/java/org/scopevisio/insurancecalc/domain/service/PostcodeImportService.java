package org.scopevisio.insurancecalc.domain.service;

import lombok.RequiredArgsConstructor;
import org.scopevisio.insurancecalc.domain.model.PostcodeState;
import org.scopevisio.insurancecalc.domain.port.PostcodeImportPort;
import org.scopevisio.insurancecalc.domain.repository.PostcodeStateRepository;

import java.util.List;

@RequiredArgsConstructor
public class PostcodeImportService {

    private final PostcodeImportPort postcodeImportPort;

    private final PostcodeStateRepository postcodeStateRepository;

    public void importPostcodes() {
        List<PostcodeState> postcodeStates = postcodeImportPort.importPostcodes();
        postcodeStateRepository.saveAll(postcodeStates);
    }
}
