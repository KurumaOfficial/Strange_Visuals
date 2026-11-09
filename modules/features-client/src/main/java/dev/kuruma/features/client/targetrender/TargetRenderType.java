package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Target-render visual mode.
 */
enum TargetRenderType implements Translatable {
    LEGACY("legacy"),
    CIRCLE("circle"),
    GHOSTS("ghosts");

    private final String translationKey;

    TargetRenderType(String id) {
        this.translationKey = "setting.targetrender.rendertype." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
