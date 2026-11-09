package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.localization.Translatable;

/**
 * Hit-bubble animation channels.
 */
enum BubbleAnimationType implements Translatable {
    FADE("fade", true, false),
    SCALE("scale", false, true),
    BOTH("both", true, true);

    private final String translationKey;
    private final boolean fade;
    private final boolean scale;

    BubbleAnimationType(String id, boolean fade, boolean scale) {
        this.translationKey = "setting.hitbubbles.animationtype." + id + ".name";
        this.fade = fade;
        this.scale = scale;
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    boolean fade() {
        return fade;
    }

    boolean scale() {
        return scale;
    }
}
