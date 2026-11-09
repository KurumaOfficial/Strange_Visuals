package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Soup legacy target textures.
 */
enum TargetLegacyTexture implements Translatable {
    AMOGUS("amogus", "amongus"),
    BO("bo", "bo"),
    CAPTURE("capture", "capture"),
    JEKA("jeka", "jeka"),
    MARKER("marker", "marker"),
    SCIFI("scifi", "scifi"),
    SIMPLE("simple", "simple"),
    SKULL("skull", "skull"),
    VEGAS("vegas", "vegas"),
    ROCKFLY("rockfly", "rockfly");

    private final String translationKey;
    private final Identifier texture;

    TargetLegacyTexture(String id, String fileName) {
        this.translationKey = "setting.targetrender.legacytexture." + id + ".name";
        this.texture = Identifier.fromNamespaceAndPath(
            "kuruma_features_client",
            "textures/targetrender/legacy/" + fileName + ".png"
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
