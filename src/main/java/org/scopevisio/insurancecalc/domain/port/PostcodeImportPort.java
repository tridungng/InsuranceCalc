package org.scopevisio.insurancecalc.domain.port;

import org.scopevisio.insurancecalc.domain.model.PostcodeState;

import java.util.List;

public interface PostcodeImportPort {

    List<PostcodeState> importPostcodes();
}
