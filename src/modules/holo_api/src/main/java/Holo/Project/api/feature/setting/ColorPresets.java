package Holo.Project.api.feature.setting;

/**
 * Дефолтные цветовые пресеты (1:1 из оригинала).
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class ColorPresets {

    public static final int[] DEFAULT_PRESETS = new int[]{
        -6969946,
        -1499549,
        -1618884,
        -1671646,
        -932849,
        -13710223,
        -15024996,
        -13273872,
        -13330213,
        -6596170,
        -5930259,
        -8943479,
        -4581296,
        -4571856,
        -4561637,
        -4088564,
        -14310566,
        -15362435,
        -13934912,
        -13993296,
        -8566895,
        -8034114,
        -10853018,
        -7597508,
        -7590364,
        -7582700,
        -7244278,
        -14910908,
        -15699618,
        -14661744,
        -14721915,
        -10602899,
        -10202993
    };

    private ColorPresets() {
        throw new AssertionError("No instances");
    }

    public static int[] copyDefault() {
        return DEFAULT_PRESETS.clone();
    }
}
