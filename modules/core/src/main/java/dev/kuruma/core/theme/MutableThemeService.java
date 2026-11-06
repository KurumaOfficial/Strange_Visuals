package dev.kuruma.core.theme;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;

import java.util.Objects;

/**
 * Mutable theme state owned by the core composition root.
 */
public final class MutableThemeService implements ThemeService {
    private volatile ThemePalette palette = ThemePalettes.DARK;
    private volatile int[] clientColors = {0xFFE91E63};
    private volatile float fadeSpeed = 1.0f;

    @Override
    public ThemePalette palette() {
        return palette;
    }

    @Override
    public int[] clientColors() {
        return clientColors.clone();
    }

    @Override
    public int primaryClientColor() {
        return clientColors[0];
    }

    @Override
    public float fadeSpeed() {
        return fadeSpeed;
    }

    @Override
    public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        Objects.requireNonNull(palette, "palette");
        Objects.requireNonNull(clientColors, "clientColors");
        if (clientColors.length < 1 || clientColors.length > 4) {
            throw new IllegalArgumentException("clientColors must contain 1..4 colors");
        }
        if (!Float.isFinite(fadeSpeed) || fadeSpeed < 0.1f || fadeSpeed > 5.0f) {
            throw new IllegalArgumentException("fadeSpeed must be in [0.1, 5.0]");
        }
        this.palette = palette;
        this.clientColors = clientColors.clone();
        this.fadeSpeed = fadeSpeed;
    }
}
