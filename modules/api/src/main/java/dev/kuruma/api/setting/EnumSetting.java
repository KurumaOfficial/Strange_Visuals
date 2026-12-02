package dev.kuruma.api.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * One constant of an enum.
 *
 * <p>A setting whose constants name interface styles (the "Design" of a surface: one constant per style
 * palette) says so with {@link #styleVariants}; a build that offers only some styles then limits the options
 * with {@link #limitStyles} (ADR-0378). The limited setting lists only the allowed constants, never takes a
 * disallowed one, and falls back to {@link #fallback()} when it holds one.
 */
public final class EnumSetting<E extends Enum<E>> extends AbstractSetting<E> implements Setting<E> {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/settings");

    private final Class<E> enumType;
    private final List<E> allOptions;
    private final E defaultValue;
    private List<E> options;
    private E value;
    private String styleSurface;
    private Function<E, String> styleOf;
    private Predicate<String> styleAllowed;

    EnumSetting(SettingSpec spec, Class<E> enumType, E defaultValue) {
        super(spec);
        this.enumType = Objects.requireNonNull(enumType, "enumType");
        this.allOptions = List.of(enumType.getEnumConstants());
        this.options = allOptions;
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    public Class<E> enumType() {
        return enumType;
    }

    /** The constants the setting offers, in declaration order: every one, or the allowed ones when limited. */
    public List<E> options() {
        return options;
    }

    /** Localisation key of the label of {@code option}: {@code setting.<owner>.<id>.option.<constant>}. */
    public String optionKey(E option) {
        return optionKey(option.name());
    }

    @Override
    public E value() {
        return value;
    }

    @Override
    public E defaultValue() {
        return defaultValue;
    }

    /**
     * Takes {@code value}. A constant the limit does not allow is refused with a note in the log and the
     * setting keeps what it had.
     */
    @Override
    public void set(E value) {
        Objects.requireNonNull(value, "value");
        if (!isAllowed(value)) {
            LOGGER.warn("The option {} of '{}' is not part of this build; keeping {}", value, nameKey(), this.value);
            return;
        }
        if (value != this.value) {
            this.value = value;
            notifyListeners(value);
        }
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue;
    }

    // --- options that are interface styles (ADR-0378) ----------------------------------------

    /**
     * Declares that the constants of this setting are interface styles of {@code surface}: the setting is
     * limited by the styles the build offers on that surface.
     *
     * @param surface {@link StyleVariants#GUI}, {@link StyleVariants#HUD} or {@link StyleVariants#START}
     * @param styleOf the style id a constant paints in ({@code style6}), or {@code null} for a constant that is
     *     not a style (the surface's own design), which every build allows
     * @return this setting, for use in a declaration
     * @throws IllegalStateException if called twice
     */
    public EnumSetting<E> styleVariants(String surface, Function<E, String> styleOf) {
        Objects.requireNonNull(surface, "surface");
        Objects.requireNonNull(styleOf, "styleOf");
        if (this.styleSurface != null) {
            throw new IllegalStateException("The style variants of '" + nameKey() + "' are already declared");
        }
        this.styleSurface = surface;
        this.styleOf = styleOf;
        return this;
    }

    /** The surface whose styles the constants name, or {@code null} when they are not styles. */
    public String styleSurface() {
        return styleSurface;
    }

    /**
     * Limits the setting to the constants whose style {@code allowed} accepts; the runtime does this once, before
     * the config is read, for a build that offers only some styles. A value held at that moment that is not
     * allowed is replaced by {@link #fallback()}.
     *
     * @throws IllegalStateException if the constants were not declared as styles
     */
    public void limitStyles(Predicate<String> allowed) {
        Objects.requireNonNull(allowed, "allowed");
        if (styleSurface == null) {
            throw new IllegalStateException("'" + nameKey() + "' does not offer styles");
        }
        this.styleAllowed = allowed;
        List<E> kept = new ArrayList<>(allOptions.size());
        for (E option : allOptions) {
            if (isAllowed(option)) {
                kept.add(option);
            }
        }
        if (kept.isEmpty()) {
            throw new IllegalStateException("No option of '" + nameKey() + "' is allowed");
        }
        this.options = List.copyOf(kept);
        if (!isAllowed(value)) {
            E replacement = fallback();
            LOGGER.warn("The option {} of '{}' is not part of this build; using {}", value, nameKey(), replacement);
            this.value = replacement;
            notifyListeners(replacement);
        }
    }

    /** Whether the setting may hold {@code option}: always, unless a limit refuses its style. */
    public boolean isAllowed(E option) {
        if (styleAllowed == null) {
            return true;
        }
        String style = styleOf.apply(option);
        return style == null || styleAllowed.test(style);
    }

    /**
     * What a disallowed stored value turns into: the declared default when it is allowed (the surface's own
     * design), otherwise the first allowed constant.
     */
    public E fallback() {
        return isAllowed(defaultValue) ? defaultValue : options.get(0);
    }
}
