package dev.kuruma.api.setting;

import java.util.Objects;

/** A colour as 32-bit ARGB. Every bit pattern is a valid colour; alpha is preserved. */
public final class ColorSetting extends AbstractSetting<Integer> implements Setting<Integer> {

    private final Integer defaultValue;
    private int value;
    private Integer boxedValue;

    ColorSetting(SettingSpec spec, int defaultArgb) {
        super(spec);
        this.defaultValue = defaultArgb;
        this.value = defaultArgb;
        this.boxedValue = this.defaultValue;
    }

    public int get() {
        return value;
    }

    public void set(int argb) {
        if (argb != this.value) {
            this.value = argb;
            this.boxedValue = argb;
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
