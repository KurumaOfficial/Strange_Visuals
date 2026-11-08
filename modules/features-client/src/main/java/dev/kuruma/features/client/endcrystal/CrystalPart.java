package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.localization.Translatable;

/**
 * Selectable end-crystal model parts.
 */
enum CrystalPart implements Translatable {
    OUTER_GLASS("outer_glass"),
    INNER_GLASS("inner_glass"),
    CUBE("cube");

    private final String translationKey;

    CrystalPart(String id) {
        this.translationKey = "setting.endcrystal.modelparts." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
