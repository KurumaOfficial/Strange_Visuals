package dev.kuruma.api.setting;

/**
 * Boolean toggle setting.
 */
final class BooleanSetting extends AbstractSetting<Boolean> {
    BooleanSetting(String id, boolean defaultValue) {
        super(id, SettingType.BOOLEAN, Boolean.class, defaultValue);
    }

    @Override
    protected Boolean validate(Boolean candidate) {
        return candidate;
    }
}
