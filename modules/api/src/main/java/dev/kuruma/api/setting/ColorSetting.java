package dev.kuruma.api.setting;

/**
 * ARGB color setting stored as a 32-bit signed integer.
 */
final class ColorSetting extends AbstractSetting<Integer> {
    ColorSetting(String id, int defaultArgb) {
        super(id, SettingType.COLOR, Integer.class, defaultArgb);
    }

    @Override
    protected Integer validate(Integer candidate) {
        return candidate;
    }
}
