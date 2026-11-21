package dev.kuruma.api.setting;

import dev.kuruma.api.anim.StrangeShaderTheme;
import java.util.Objects;

/**
 * The shader theme one item is painted with in the hand (Strange Visuals' item shader profile),
 * with what it may change on top of the feature's own settings; {@code null} keeps the feature's.
 *
 * @param theme the theme
 * @param tint the colour the theme's colours are mixed towards (RGB, alpha ignored), or {@code null}
 * @param tintMix how far, 0-1, or {@code null}
 * @param pulseAlpha the strength of a pulse theme, at least 0, or {@code null}
 * @param pulseOnly whether a pulse theme shows only its effect, or {@code null}
 */
public record ItemTheme(StrangeShaderTheme theme, Integer tint, Float tintMix, Float pulseAlpha, Boolean pulseOnly) {

    public ItemTheme {
        Objects.requireNonNull(theme, "theme");
        if (tint != null) {
            tint = tint | 0xFF000000;
        }
        if (tintMix != null) {
            if (!Float.isFinite(tintMix)) {
                throw new IllegalArgumentException("tintMix must be finite");
            }
            tintMix = Math.clamp(tintMix, 0f, 1f);
        }
        if (pulseAlpha != null) {
            if (!Float.isFinite(pulseAlpha)) {
                throw new IllegalArgumentException("pulseAlpha must be finite");
            }
            pulseAlpha = Math.max(0f, pulseAlpha);
        }
    }

    /** Only a theme: everything else as the feature has it. */
    public static ItemTheme of(StrangeShaderTheme theme) {
        return new ItemTheme(theme, null, null, null, null);
    }

    /** This with another theme and the rest kept, as the reference's editor changes a profile. */
    public ItemTheme withTheme(StrangeShaderTheme other) {
        return new ItemTheme(other, tint, tintMix, pulseAlpha, pulseOnly);
    }
}
