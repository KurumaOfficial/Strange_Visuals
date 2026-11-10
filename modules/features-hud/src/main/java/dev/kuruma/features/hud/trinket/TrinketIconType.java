package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;

/**
 * Soup trinket icon palette.
 */
enum TrinketIconType implements Translatable {
    ATOM("atom", 64),
    BALL("ball", 64),
    BANANA("banana", 64),
    CAT("cat", 64),
    DONUT("donut", 64),
    FLAME("flame", 64),
    FLOWER("flower", 64),
    GEM("gem", 64),
    GHOST("ghost", 64),
    MCTIERS("mctiers", 32);

    private static final String NAMESPACE = "kuruma_features_hud";
    private final String id;
    private final int sourceSize;
    private final Identifier texture;

    TrinketIconType(String id, int sourceSize) {
        this.id = id;
        this.sourceSize = sourceSize;
        this.texture = Identifier.fromNamespaceAndPath(
            NAMESPACE,
            "textures/hud/trinket/" + id + ".png"
        );
    }

    int sourceSize() {
        return sourceSize;
    }

    Identifier texture() {
        return texture;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.icontype." + id + ".name";
    }
}
