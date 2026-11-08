package dev.kuruma.features.client.aspectratio;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup aspect-ratio presets with their exact projection ratios.
 */
enum AspectPreset implements Translatable {
    RATIO_16_9("16_9", 1.7777778f),
    RATIO_5_4("5_4", 1.25f),
    RATIO_4_3("4_3", 1.3333334f),
    RATIO_21_9("21_9", 2.3333333f);

    private final String translationKey;
    private final float ratio;

    AspectPreset(String id, float ratio) {
        this.translationKey = "setting.aspectratio.preset." + id + ".name";
        this.ratio = ratio;
    }

    float ratio() {
        return ratio;
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
