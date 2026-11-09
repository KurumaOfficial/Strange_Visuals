package dev.kuruma.features.client.hitparticles;

import dev.kuruma.api.localization.Translatable;

/**
 * Hit-particle spawn positions.
 */
enum HitSpawnLocation implements Translatable {
    CENTER("center"),
    HIT_LOC("hitloc");

    private final String translationKey;

    HitSpawnLocation(String id) {
        this.translationKey = "setting.hitparticles.spawnloc." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
