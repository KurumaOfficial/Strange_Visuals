package dev.kuruma.api.setting;

/**
 * 32-bit floating point setting with inclusive bounds.
 */
final class FloatSetting extends AbstractSetting<Float> {
    private final float minimum;
    private final float maximum;

    FloatSetting(String id, float defaultValue, float minimum, float maximum) {
        super(id, SettingType.FLOAT, Float.class, defaultValue);
        if (!Float.isFinite(minimum) || !Float.isFinite(maximum)) {
            throw new IllegalArgumentException("Bounds must be finite");
        }
        if (!Float.isFinite(defaultValue)) {
            throw new IllegalArgumentException("defaultValue must be finite");
        }
        if (minimum > maximum) {
            throw new IllegalArgumentException("minimum must not exceed maximum");
        }
        if (defaultValue < minimum || defaultValue > maximum) {
            throw new IllegalArgumentException("defaultValue is outside the allowed range");
        }
        this.minimum = minimum;
        this.maximum = maximum;
    }

    @Override
    protected Float validate(Float candidate) {
        if (!Float.isFinite(candidate)) {
            throw new IllegalArgumentException("value must be finite");
        }
        if (candidate < minimum || candidate > maximum) {
            throw new IllegalArgumentException(
                "value " + candidate + " is outside [" + minimum + ", " + maximum + "]"
            );
        }
        return candidate;
    }

    @Override
    public double minimum() {
        return minimum;
    }

    @Override
    public double maximum() {
        return maximum;
    }
}
