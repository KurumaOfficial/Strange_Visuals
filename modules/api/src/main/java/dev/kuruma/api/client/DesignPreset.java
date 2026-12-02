package dev.kuruma.api.client;

import java.util.Locale;

/**
 * Appearance of a surface, independent of the selected layout. Each constant but {@link #NATIVE} paints the
 * surface in the palette of one style; a build that offers only some styles offers only those designs
 * (ADR-0378).
 */
public enum DesignPreset {
    NATIVE, STYLE1, STYLE2, STYLE4, STYLE5, STYLE6, STYLE7, STYLE9;

    /** The id of the style whose palette this design paints ({@code style6}), or {@code null} for {@link #NATIVE}. */
    public String styleId() {
        return this == NATIVE ? null : name().toLowerCase(Locale.ROOT);
    }
}
