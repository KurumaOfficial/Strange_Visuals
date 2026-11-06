package dev.kuruma.api.setting;

/**
 * 64-bit floating point setting with inclusive bounds.
 */
final class DoubleSetting extends AbstractSetting<Double> {
    private final double minimum;
    private final double maximum;

    DoubleSetting(String id, double defaultValue, double minimum, double maximum) {
        super(id, SettingType.DOUBLE, Double.class, defaultValue);
        if (!Double.isFinite(minimum) || !Double.isFinite(maximum)) {
            throw new IllegalArgumentException("Bounds must be finite");
        }
        if (!Double.isFinite(defaultValue)) {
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
    protected Double validate(Double candidate) {
        if (!Double.isFinite(candidate)) {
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
