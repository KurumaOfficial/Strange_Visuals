package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;

/**
 * The theme a fresh client starts with: the reference's dark palette and its default accent (the
 * "Solo" colour mode, first client colour). It applies until a theme feature provides the user's
 * choice.
 */
public final class DefaultTheme implements ClientTheme {

    /** Default of the reference's {@code Theme.colorSetting}, colour 1. */
    static final int ACCENT = 0xFFE91E63;
    /** The reference's {@code DarkPalette}. */
    static final Palette DARK = new Palette(0xFF1A1A20, 0xFF1E1E24, 0xFF22222A, 0xFF1C1C22, 0xFF181820,
        0xFFD4D4D8, 0xFF878894, 0xFF3A3A42, 0xFF4ADE80, true);

    @Override
    public int accent(int offset) {
        return ACCENT;
    }

    @Override
    public Palette palette() {
        return DARK;
    }
}
