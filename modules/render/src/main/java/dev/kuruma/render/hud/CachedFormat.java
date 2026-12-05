package dev.kuruma.render.hud;

import java.util.Locale;
import java.util.function.UnaryOperator;

/**
 * One number shown by a HUD element, formatted with {@link String#format} only when the number changes (P-10). The
 * text is exactly what the format gives - the same rounding, the same locale - so caching changes nothing on
 * screen; a number that stays put (health, armour, saturation) costs one comparison a frame instead of a formatter.
 * A finishing step (a prefix, a swapped separator) runs with the format and is cached with it.
 *
 * <p>For the render thread: one instance per place it is shown, read and written there only.
 */
public final class CachedFormat {

    private final Locale locale;
    private final String pattern;
    private final UnaryOperator<String> finish;
    private double last;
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
        if (text == null || Double.compare(value, last) != 0) {
            last = value;
            String formatted = String.format(locale, pattern, value);
            text = finish == null ? formatted : finish.apply(formatted);
        }
        return text;
    }
}
