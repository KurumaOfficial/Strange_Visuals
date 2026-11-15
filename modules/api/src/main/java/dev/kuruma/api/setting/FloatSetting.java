package dev.kuruma.api.setting;

import java.util.Objects;

/** A finite decimal number clamped to an inclusive range. */
public final class FloatSetting extends AbstractSetting<Float> implements Setting<Float> {

    private final float min;
    private final float max;
    private final Float defaultValue;
    private float value;
    private Float boxedValue;

    FloatSetting(SettingSpec spec, float defaultValue, float min, float max) {
        super(spec);
        if (!Float.isFinite(min) || !Float.isFinite(max) || min > max) {
            throw new IllegalArgumentException("Setting '" + spec.id() + "': invalid range " + min + ".." + max);
        }
        if (!(defaultValue >= min && defaultValue <= max)) {
            throw new IllegalArgumentException(
                "Setting '" + spec.id() + "': default " + defaultValue + " is outside " + min + ".." + max);
        }
        this.min = min;
        this.max = max;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
        this.boxedValue = this.defaultValue;
    }

    public float get() {
        return value;
    }

    public float min() {
        return min;
    }

    public float max() {
        return max;
    }

    /**
     * Stores {@code value} clamped to {@code min()..max()}.
     *
     * @throws IllegalArgumentException if {@code value} is NaN or infinite
     */
    public void set(float value) {
        if (!Float.isFinite(value)) {
            throw new IllegalArgumentException("Setting '" + id() + "' rejects non-finite value " + value);
        }
        float clamped = Math.max(min, Math.min(max, value));
        if (clamped != this.value) {
            this.value = clamped;
            this.boxedValue = clamped;
            notifyListeners(boxedValue);
        }
    }

    @Override
    public Float value() {
        return boxedValue;
    }

    @Override
    public Float defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(Float value) {
        set(Objects.requireNonNull(value, "value").floatValue());
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue.floatValue();
    }
}
