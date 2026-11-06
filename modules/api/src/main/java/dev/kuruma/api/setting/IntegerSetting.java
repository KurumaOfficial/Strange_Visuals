package dev.kuruma.api.setting;

/**
 * 32-bit integer setting with inclusive bounds.
 */
final class IntegerSetting extends AbstractSetting<Integer> {
    private final int minimum;
    private final int maximum;

    IntegerSetting(String id, int defaultValue, int minimum, int maximum) {
        super(id, SettingType.INTEGER, Integer.class, defaultValue);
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
    protected Integer validate(Integer candidate) {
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
