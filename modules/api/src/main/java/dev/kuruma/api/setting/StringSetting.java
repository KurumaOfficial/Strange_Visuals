package dev.kuruma.api.setting;

/**
 * UTF-8 string setting.
 */
final class StringSetting extends AbstractSetting<String> {
    StringSetting(String id, String defaultValue) {
        super(id, SettingType.STRING, String.class, defaultValue);
    }

    @Override
    protected String validate(String candidate) {
        return candidate;
    }
}
