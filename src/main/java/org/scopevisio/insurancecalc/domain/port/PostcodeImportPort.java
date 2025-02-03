package org.scopevisio.insurancecalc.domain.port;

import org.scopevisio.insurancecalc.domain.model.PostcodeState;

import java.util.List;

/**
 * Port interface for importing postcodes.
 */
public interface PostcodeImportPort {

    /**
     * Imports postcodes and returns them as a list of PostcodeState objects.
     *
     * @return a list of PostcodeState objects representing the imported postcodes
     */
    List<PostcodeState> importPostcodes();
}
