package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTheme;

/**
 * The theme a fresh client starts with: the reference's default accent (its "Solo" colour mode,
 * first client colour). It stays in effect until a theme feature provides the user's choice.
 */
public final class DefaultTheme implements ClientTheme {

    /** Default of the reference's {@code Theme.colorSetting}, colour 1. */
    static final int ACCENT = 0xFFE91E63;

    @Override
    public int accent() {
        return ACCENT;
    }
}
