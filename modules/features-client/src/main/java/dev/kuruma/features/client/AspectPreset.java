package dev.kuruma.features.client;

/**
 * The aspect ratio presets: the reference's {@code AspectRatio} module's four in its order, then
 * the ones Strange Visuals adds, followed by the adjustable ranges from other clients.
 */
public enum AspectPreset {

    WIDE_16_9(16.0f / 9.0f),
    CLASSIC_5_4(5.0f / 4.0f),
    CLASSIC_4_3(4.0f / 3.0f),
    ULTRAWIDE_21_9(21.0f / 9.0f),
    SQUARE_1_1(1.0f),
    WIDE_16_10(16.0f / 10.0f),
    SUPER_32_9(32.0f / 9.0f),
    WIDE_2_1(2.0f),
    /** The ratio of the "custom ratio" setting. */
    CUSTOM(Float.NaN),
    /** The absolute ratio of the System stretch setting. */
    SYSTEM(Float.NaN),
    /** The absolute ratio of the Linken setting. */
    LINKEN(Float.NaN),
    /** The absolute ratio of the sixth style's setting. */
    STYLE6(Float.NaN);

    private final float ratio;

    AspectPreset(float ratio) {
        this.ratio = ratio;
    }

    /** Width divided by height. */
    public float ratio() {
        return ratio;
    }
}
