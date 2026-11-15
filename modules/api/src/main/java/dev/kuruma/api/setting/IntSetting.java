package dev.kuruma.api.setting;

import java.util.Objects;

/** A whole number clamped to an inclusive range. */
public final class IntSetting extends AbstractSetting<Integer> implements Setting<Integer> {

    private final int min;
    private final int max;
    private final Integer defaultValue;
    private int value;
    private Integer boxedValue;

    IntSetting(SettingSpec spec, int defaultValue, int min, int max) {
        super(spec);
        if (min > max) {
            throw new IllegalArgumentException("Setting '" + spec.id() + "': min " + min + " exceeds max " + max);
        }
        if (defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException(
                "Setting '" + spec.id() + "': default " + defaultValue + " is outside " + min + ".." + max);
        }
        this.min = min;
        this.max = max;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
        this.boxedValue = this.defaultValue;
    }

    public int get() {
        return value;
    }

    public int min() {
        return min;
    }

    public int max() {
        return max;
    }

    /** Stores {@code value} clamped to {@code min()..max()}. */
    public void set(int value) {
        int clamped = Math.max(min, Math.min(max, value));
        if (clamped != this.value) {
            this.value = clamped;
            this.boxedValue = clamped;
            notifyListeners(boxedValue);
        }
    }

    @Override
    public Integer value() {
        return boxedValue;
    }

    @Override
    public Integer defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(Integer value) {
        set(Objects.requireNonNull(value, "value").intValue());
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue.intValue();
    }
}
