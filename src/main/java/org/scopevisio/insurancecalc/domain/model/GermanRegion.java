package org.scopevisio.insurancecalc.domain.model;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum GermanRegion {
    BADEN_WUERTTEMBERG("Baden-Württemberg"),
    BAYERN("Bayern"),
    BERLIN("Berlin"),
    BRANDENBURG("Brandenburg"),
    BREMEN("Bremen"),
    HAMBURG("Hamburg"),
    HESSEN("Hessen"),
    MECKLENBURG_VORPOMMERN("Mecklenburg-Vorpommern"),
    NIEDERSACHSEN("Niedersachsen"),
    NORDRHEIN_WESTFALEN("Nordrhein-Westfalen"),
    RHEINLAND_PFALZ("Rheinland-Pfalz"),
    SAARLAND("Saarland"),
    SACHSEN("Sachsen"),
    SACHSEN_ANHALT("Sachsen-Anhalt"),
    SCHLESWIG_HOLSTEIN("Schleswig-Holstein"),
    THUERINGEN("Thüringen"),
    ;

    private final String displayName;

    GermanRegion(String displayName) {
        this.displayName = displayName;
    }

    public static GermanRegion fromDisplayName(String displayName) {
        return Arrays.stream(GermanRegion.values())
                .filter(region -> region.getDisplayName().equals(displayName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown region: " + displayName));
    }

}
