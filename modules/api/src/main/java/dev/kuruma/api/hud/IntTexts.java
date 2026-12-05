package dev.kuruma.api.hud;

import java.util.function.IntFunction;

/**
 * Texts for small whole numbers - seconds or ticks left - made once by the element's own function and kept in a
 * table filled as numbers turn up (P-10). Several rows of a list each show their own number every frame; the table
 * serves all of them, where one remembered string would not. Numbers outside the table are made afresh each time.
 * The text is the function's, so nothing on screen changes.
 */
public final class IntTexts {

    private final IntFunction<String> make;
    private final String[] made;

    public IntTexts(int size, IntFunction<String> make) {
        this.make = make;
        this.made = new String[size];
    }

    public String of(int value) {
        if (value < 0 || value >= made.length) {
            return make.apply(value);
        }
        String text = made[value];
        if (text == null) {
            text = make.apply(value);
            made[value] = text;
        }
        return text;
    }
}
