package dev.kuruma.features.client.hitparticles;

import dev.kuruma.api.localization.Translatable;

/**
 * Color sources offered by the HitParticles feature.
 *
 * <p>Soup exposes only {@code Sync} and {@code Custom} for this module, unlike the shared
 * TotemParticles color mode which also includes {@code Vanilla}.</p>
 */
enum HitColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    HitColorMode(String id) {
        this.translationKey = "setting.hitparticles.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
