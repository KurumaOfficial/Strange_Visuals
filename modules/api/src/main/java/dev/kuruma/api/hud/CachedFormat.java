package dev.kuruma.api.hud;

import java.util.Locale;
import java.util.function.UnaryOperator;

/**
 * One number shown by a HUD element or a feature's card, formatted with {@link String#format} only when its inputs
 * change (P-10, P-16). The text is exactly what the format gives - the same rounding, the same locale - so caching
 * changes nothing on screen; a number that stays put (health, saturation, ticks per second) costs one comparison
 * instead of a formatter. A finishing step (a prefix, a swapped separator) runs with the format and is cached with it.
 *
 * <p>For one thread: one instance per place a number is shown, read and written there only.
 */
public final class CachedFormat {

    private final Locale locale;
    private final String pattern;
    private final UnaryOperator<String> finish;
    private long first;
    private long second;
    private Object extra;
    private String text;

    public CachedFormat(Locale locale, String pattern) {
        this(locale, pattern, null);
    }

    public CachedFormat(Locale locale, String pattern, UnaryOperator<String> finish) {
        this.locale = locale;
        this.pattern = pattern;
        this.finish = finish;
    }

    /**
     * The text for {@code value}. A float passed here is widened to double, as {@link String#format} itself widens a
     * boxed float, so the text matches formatting the float directly.
     */
    public String of(double value) {
        long bits = Double.doubleToLongBits(value);
        if (text == null || bits != first) {
            first = bits;
            text = finish(String.format(locale, pattern, value));
        }
        return text;
    }

    /**
     * The text for {@code value} and a second argument, such as a unit from the language file; the second counts as
     * changed when it is another object (the language service hands out the same string until the language changes).
     */
    public String of(double value, Object with) {
        long bits = Double.doubleToLongBits(value);
        if (text == null || bits != first || with != extra) {
            first = bits;
            extra = with;
            text = finish(String.format(locale, pattern, value, with));
        }
        return text;
    }

    /** The text for a whole number ({@code %d} and its kin). */
    public String of(long value) {
        if (text == null || value != first) {
            first = value;
            text = finish(String.format(locale, pattern, value));
        }
        return text;
    }

    /** The text for two whole numbers, such as {@code left/max}. */
    public String of(long value, long other) {
        if (text == null || value != first || other != second) {
            first = value;
            second = other;
            text = finish(String.format(locale, pattern, value, other));
        }
        return text;
    }

    private String finish(String formatted) {
        return finish == null ? formatted : finish.apply(formatted);
    }
}
