package org.scopevisio.insurancecalc.domain.model;

import lombok.Getter;

import java.util.Arrays;

/**
 * Enum representing the regions in Germany.
 * <p>
 * Each region enum has a display name associated with it.
 * </p>
 */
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

    /**
     * Returns the GermanRegion enum constant corresponding to the given display name.
     *
     * @param displayName the display name of the region
     * @return the GermanRegion enum constant
     * @throws IllegalArgumentException if the display name does not correspond to any region
     */
    public static GermanRegion fromDisplayName(String displayName) {
        return Arrays.stream(GermanRegion.values())
                .filter(region -> region.getDisplayName().equals(displayName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown region: " + displayName));
    }

}
