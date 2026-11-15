package dev.kuruma.api.setting;

import java.util.Objects;

/** An on/off switch. */
public final class BooleanSetting extends AbstractSetting<Boolean> implements Setting<Boolean> {

    private final boolean defaultValue;
    private boolean value;

    BooleanSetting(SettingSpec spec, boolean defaultValue) {
        super(spec);
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public boolean get() {
        return value;
    }

    public void set(boolean value) {
        if (this.value != value) {
            this.value = value;
            notifyListeners(value);
        }
    }

    public void toggle() {
        set(!value);
    }

    @Override
    public Boolean value() {
        return value;
    }

    @Override
    public Boolean defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(Boolean value) {
        set(Objects.requireNonNull(value, "value").booleanValue());
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue;
    }
}
