package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup hitbox render modes.
 */
enum HitboxRenderMode implements Translatable {
    FILL("fill", true, false),
    OUTLINE("outline", false, true),
    BOTH("both", true, true);

    private final String translationKey;
    private final boolean fill;
    private final boolean outline;

    HitboxRenderMode(String id, boolean fill, boolean outline) {
        this.translationKey = "setting.hitboxes.rendermode." + id + ".name";
        this.fill = fill;
        this.outline = outline;
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    boolean fill() {
        return fill;
    }

    boolean outline() {
        return outline;
    }
}
