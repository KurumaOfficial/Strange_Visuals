package dev.kuruma.api.feature;

import java.util.Locale;

/** The group a feature is listed under. Declaration order is display order. */
public enum FeatureCategory {
    VISUALS,
    WORLD,
    PARTICLES,
    CLIENT,
    OTHER,
    HUD,
    MCTIERS;

    private final String nameKey = "category." + name().toLowerCase(Locale.ROOT);

    /** Localisation key of the category name, for example {@code category.visuals}. */
    public String nameKey() {
        return nameKey;
    }
}
