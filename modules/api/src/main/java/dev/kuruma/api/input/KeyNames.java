package dev.kuruma.api.input;

import com.mojang.blaze3d.platform.InputConstants;

import java.util.Locale;

/**
 * Soup-compatible display names for module keybinds.
 */
public final class KeyNames {
    /** Name shown for an unbound feature. */
    public static final String UNBOUND = "N/A";

    private KeyNames() {
    }

    /**
     * Returns the Soup-style uppercase key name.
     *
     * <p>Mouse buttons {@code 0..7} use Soup's mouse naming convention; all other codes are treated
     * as GLFW keyboard keys.</p>
     *
     * @param key GLFW key or mouse button code
     * @return readable key name, or {@link #UNBOUND} for a negative code
     */
    public static String name(int key) {
        if (key < 0) {
            return UNBOUND;
        }
        InputConstants.Type type = key < 8
            ? InputConstants.Type.MOUSE
            : InputConstants.Type.KEYSYM;
        String translationKey = type.getOrCreate(key).getName();
        return translationKey
            .replace("key.keyboard.", "")
            .replace("key.mouse.", "mouse ")
            .replace(".", " ")
            .toUpperCase(Locale.ROOT);
    }
}
