package dev.kuruma.api.setting;

/**
 * UTF-8 string setting.
 */
final class StringSetting extends AbstractSetting<String> {
    private final int maxLength;

    StringSetting(String id, String defaultValue) {
        this(id, defaultValue, Integer.MAX_VALUE);
    }

    StringSetting(String id, String defaultValue, int maxLength) {
        super(id, SettingType.STRING, String.class, defaultValue);
        if (maxLength <= 0) {
            throw new IllegalArgumentException("String setting max length must be positive");
        }
        this.maxLength = maxLength;
    }

    @Override
    public int maxLength() {
        return maxLength;
    }

    @Override
    protected String validate(String candidate) {
        if (candidate.length() <= maxLength) {
            return candidate;
        }
        return candidate.substring(0, maxLength);
    }
}
