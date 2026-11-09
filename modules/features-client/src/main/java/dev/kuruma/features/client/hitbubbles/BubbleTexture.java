package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Hit-bubble texture styles.
 */
enum BubbleTexture implements Translatable {
    DEFAULT("default", "default"),
    BOLD("bold", "bold"),
    PORTAL("portal", "portal"),
    AURA("aura", "aura");

    private final String translationKey;
    private final Identifier texture;

    BubbleTexture(String id, String fileName) {
        this.translationKey = "setting.hitbubbles.bubblestyle." + id + ".name";
        this.texture = Identifier.fromNamespaceAndPath(
            "kuruma_features_client",
            "textures/circles/" + fileName + ".png"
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
