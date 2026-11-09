package dev.kuruma.api.setting;

import java.util.List;

/**
 * Factory for the Kuruma settings DSL.
 *
 * <p>Feature modules create settings through this class; configuration persistence and GUI
 * rendering consume the resulting {@link Setting} contracts.</p>
 */
public final class Settings {
    private Settings() {
    }

    /**
     * Creates a boolean setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @return setting
     */
    public static Setting<Boolean> bool(String id, boolean defaultValue) {
        return new BooleanSetting(id, defaultValue);
    }

    /**
     * Creates an unbounded 32-bit integer setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @return setting
     */
    public static Setting<Integer> integer(String id, int defaultValue) {
        return new IntegerSetting(id, defaultValue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /**
     * Creates a bounded 32-bit integer setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @param minimum      inclusive lower bound
     * @param maximum      inclusive upper bound
     * @return setting
     */
    public static Setting<Integer> integer(String id, int defaultValue, int minimum, int maximum) {
        return new IntegerSetting(id, defaultValue, minimum, maximum);
    }

    /**
     * Creates an unbounded 32-bit floating point setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @return setting
     */
    public static Setting<Float> floating(String id, float defaultValue) {
        return new FloatSetting(id, defaultValue, -Float.MAX_VALUE, Float.MAX_VALUE);
    }

    /**
     * Creates a bounded 32-bit floating point setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @param minimum      inclusive lower bound
     * @param maximum      inclusive upper bound
     * @return setting
     */
    public static Setting<Float> floating(String id, float defaultValue, float minimum, float maximum) {
        return new FloatSetting(id, defaultValue, minimum, maximum);
    }

    /**
     * Creates an unbounded 64-bit floating point setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @return setting
     */
    public static Setting<Double> decimal(String id, double defaultValue) {
        return new DoubleSetting(id, defaultValue, -Double.MAX_VALUE, Double.MAX_VALUE);
    }

    /**
     * Creates a bounded 64-bit floating point setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @param minimum      inclusive lower bound
     * @param maximum      inclusive upper bound
     * @return setting
     */
    public static Setting<Double> decimal(String id, double defaultValue, double minimum, double maximum) {
        return new DoubleSetting(id, defaultValue, minimum, maximum);
    }

    /**
     * Creates a string setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @return setting
     */
    public static Setting<String> string(String id, String defaultValue) {
        return new StringSetting(id, defaultValue);
    }

    /**
     * Creates a length-limited string setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param defaultValue default value
     * @param maxLength    maximum stored length, positive
     * @return setting
     */
    public static Setting<String> string(String id, String defaultValue, int maxLength) {
        return new StringSetting(id, defaultValue, maxLength);
    }

    /**
     * Creates an enum setting.
     *
     * @param id           stable identifier, unique within the owning feature
     * @param enumType     enum class
     * @param defaultValue default constant
     * @param <E>          enum type
     * @return setting
     */
    public static <E extends Enum<E>> Setting<E> enumValue(String id, Class<E> enumType, E defaultValue) {
        return new EnumSetting<>(id, enumType, defaultValue);
    }

    /**
     * Creates a GLFW key-code setting.
     *
     * @param id         stable identifier, unique within the owning feature
     * @param defaultKey default GLFW key code
     * @return setting
     */
    public static Setting<Integer> keyBind(String id, int defaultKey) {
        return new KeyBindSetting(id, defaultKey);
    }

    /**
     * Creates an ARGB color setting.
     *
     * @param id          stable identifier, unique within the owning feature
     * @param defaultArgb default ARGB value
     * @return setting
     */
    public static Setting<Integer> color(String id, int defaultArgb) {
        return new ColorSetting(id, defaultArgb);
    }

    /**
     * Creates an ordered multi-select setting over an enum.
     *
     * @param id              stable identifier, unique within the owning feature
     * @param enumType        enum type of the options
     * @param options         selectable options in display order
     * @param defaultSelected options selected by default
     * @param <E>             enum option type
     * @return setting
     * @throws IllegalArgumentException when the option list is empty, duplicated or the defaults
     *                                  are not selectable
     */
    public static <E extends Enum<E>> Setting<MultiSelect<E>> multiSelect(
        String id,
        Class<E> enumType,
        List<E> options,
        List<E> defaultSelected
    ) {
        return new MultiSelectSetting<>(id, enumType, options, defaultSelected);
    }

    /**
     * Creates a four-color setting.
     *
     * @param id      stable identifier, unique within the owning feature
     * @param color1  first default ARGB color
     * @param color2  second default ARGB color
     * @param color3  third default ARGB color
     * @param color4  fourth default ARGB color
     * @return setting
     */
    public static Setting<MultiColor> multiColor(
        String id,
        int color1,
        int color2,
        int color3,
        int color4
    ) {
        return new MultiColorSetting(id, new MultiColor(color1, color2, color3, color4));
    }
}
