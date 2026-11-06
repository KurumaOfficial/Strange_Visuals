package dev.kuruma.api.setting;

/**
 * Four-color setting used by themes and gradient features.
 */
final class MultiColorSetting extends AbstractSetting<MultiColor> {
    MultiColorSetting(String id, MultiColor defaultValue) {
        super(id, SettingType.MULTI_COLOR, MultiColor.class, defaultValue);
    }

    @Override
    protected MultiColor validate(MultiColor candidate) {
        return candidate;
    }
}
