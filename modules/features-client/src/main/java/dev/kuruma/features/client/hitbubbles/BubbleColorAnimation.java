package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.localization.Translatable;

/**
 * Hit-bubble color animation.
 */
enum BubbleColorAnimation implements Translatable {
    WAVE("wave"),
    VERTEX("vertex");

    private final String translationKey;

    BubbleColorAnimation(String id) {
        this.translationKey = "setting.hitbubbles.coloranimation." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
