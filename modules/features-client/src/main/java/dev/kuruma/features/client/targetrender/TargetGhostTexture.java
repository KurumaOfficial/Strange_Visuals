package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Ghost billboard textures.
 */
enum TargetGhostTexture implements Translatable {
    BLOOM("bloom", "bloom"),
    SOFT("soft", "bloom_soft");

    private final String translationKey;
    private final Identifier texture;

    TargetGhostTexture(String id, String fileName) {
        this.translationKey = "setting.targetrender.ghoststexture." + id + ".name";
        this.texture = Identifier.fromNamespaceAndPath(
            "kuruma_features_client",
            "textures/targetrender/ghost/" + fileName + ".png"
        );
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    Identifier texture() {
        return texture;
    }
}
