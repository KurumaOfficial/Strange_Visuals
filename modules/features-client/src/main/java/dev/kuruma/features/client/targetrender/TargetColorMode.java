package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Target-render color sources.
 */
enum TargetColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String translationKey;

    TargetColorMode(String id) {
        this.translationKey = "setting.targetrender.colormode." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
