package dev.kuruma.api.setting;

import java.util.Objects;

/** Free text limited to a number of characters. Control characters are never stored. */
public final class StringSetting extends AbstractSetting<String> implements Setting<String> {

    private final int maxLength;
    private final String defaultValue;
    private String value;

    StringSetting(SettingSpec spec, String defaultValue, int maxLength) {
        super(spec);
        if (maxLength < 1) {
            throw new IllegalArgumentException("Setting '" + spec.id() + "': maxLength must be positive");
        }
        this.maxLength = maxLength;
        if (!normalise(defaultValue).equals(defaultValue)) {
            throw new IllegalArgumentException("Setting '" + spec.id() + "': default is not a storable value");
        }
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    /** Maximum length in Unicode code points. */
    public int maxLength() {
        return maxLength;
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public String defaultValue() {
        return defaultValue;
    }

    /** Stores {@code value} without control characters, cut to {@link #maxLength()} code points. */
    @Override
    public void set(String value) {
        String normalised = normalise(value);
        if (!normalised.equals(this.value)) {
            this.value = normalised;
            notifyListeners(normalised);
        }
    }

    private String normalise(String raw) {
        Objects.requireNonNull(raw, "value");
        StringBuilder kept = new StringBuilder(Math.min(raw.length(), maxLength));
        int count = 0;
        for (int index = 0; index < raw.length() && count < maxLength; ) {
            int codePoint = raw.codePointAt(index);
            index += Character.charCount(codePoint);
            if (!Character.isISOControl(codePoint)) {
                kept.appendCodePoint(codePoint);
                count++;
            }
        }
        return kept.toString();
    }
}
