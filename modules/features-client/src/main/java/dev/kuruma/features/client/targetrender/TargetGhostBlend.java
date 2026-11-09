package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Ghost blend style.
 */
enum TargetGhostBlend implements Translatable {
    SMOKE("smoke"),
    PLASMA("plasma");

    private final String translationKey;

    TargetGhostBlend(String id) {
        this.translationKey = "setting.targetrender.ghostsblend." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
