package dev.kuruma.api.setting;

import java.util.function.Consumer;

/**
 * A value a feature exposes to the user.
 *
 * <p>{@link #set(Object)} never stores an invalid value: depending on the type it clamps, normalises
 * or rejects. Listeners run on the calling thread after the stored value changed; a listener that
 * throws is logged and does not affect the others.
 *
 * @param <T> the value type; primitive-backed settings also offer an unboxed {@code get()}
 */
public sealed interface Setting<T>
    permits ActionSetting, BooleanSetting, ColorSetting, DynamicSelectSetting, EnumSetting, FloatSetting, GroupSetting, IntSetting,
        ItemThemesSetting, KeyBindSetting, MultiColorSetting, MultiSelectSetting, StringSetting {

    /** Stable machine id, unique within the owning feature. It is the config key. */
    String id();

    /** Localisation key of the display name: {@code setting.<owner>.<id>.name}. */
    String nameKey();

    /** Localisation key of the description: {@code setting.<owner>.<id>.desc}. */
    String descriptionKey();

    T value();

    T defaultValue();

    void set(T value);

    default void reset() {
        set(defaultValue());
    }

    default boolean isDefault() {
        return value().equals(defaultValue());
    }

    /** Whether the setting currently applies; a GUI hides rows that do not. */
    boolean isVisible();

    /** Whether the config stores this setting. Views over state persisted elsewhere are not stored. */
    boolean isPersistent();

    /** The group the setting belongs to; empty for a setting shown directly on its feature. */
    java.util.Optional<GroupSetting> group();

    void addListener(Consumer<? super T> listener);

    void removeListener(Consumer<? super T> listener);
}
