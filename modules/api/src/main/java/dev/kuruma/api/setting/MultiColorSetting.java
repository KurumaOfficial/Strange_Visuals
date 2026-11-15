package dev.kuruma.api.setting;

import java.util.Objects;

/** Four colours edited together. */
public final class MultiColorSetting extends AbstractSetting<MultiColor> implements Setting<MultiColor> {

    private final MultiColor defaultValue;
    private MultiColor value;

    MultiColorSetting(SettingSpec spec, MultiColor defaultValue) {
        super(spec);
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    @Override
    public MultiColor value() {
        return value;
    }

    @Override
    public MultiColor defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(MultiColor value) {
        Objects.requireNonNull(value, "value");
        if (!value.equals(this.value)) {
            this.value = value;
            notifyListeners(value);
        }
    }

    /** Replaces one slot and keeps the other three. */
    public void set(int index, int argb) {
        set(value.with(index, argb));
    }
}
