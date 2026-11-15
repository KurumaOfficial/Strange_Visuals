package dev.kuruma.features.client;

/** The aspect ratio presets of the reference's {@code AspectRatio} module, in its order. */
public enum AspectPreset {

    WIDE_16_9(16.0f / 9.0f),
    CLASSIC_5_4(5.0f / 4.0f),
    CLASSIC_4_3(4.0f / 3.0f),
    ULTRAWIDE_21_9(21.0f / 9.0f);

    private final float ratio;

    AspectPreset(float ratio) {
        this.ratio = ratio;
    }

    /** Width divided by height. */
    public float ratio() {
        return ratio;
    }
}
