package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Jump-circle texture styles.
 */
enum JumpCircleTexture implements Translatable {
    DEFAULT("default", "default"),
    BOLD("bold", "bold"),
    PORTAL("portal", "portal"),
    AURA("aura", "aura");

    private final String translationKey;
    private final Identifier texture;

    JumpCircleTexture(String id, String fileName) {
        this.translationKey = "setting.jumpcircles.circlestyle." + id + ".name";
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
