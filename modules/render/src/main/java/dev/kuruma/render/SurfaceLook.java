package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import net.minecraft.client.gui.GuiGraphics;

/** Shared drawing choices for layouts that can be styled independently. */
public enum SurfaceLook {

    SOUP(null, 0),
    STRANGE(new Palette(0xDD0E0F14, 0xFF202435, 0xFF272B3B, 0xD20E0F14, 0xEE0A0B0E,
        0xFFF5F6FC, 0xFFBEC4D6, 0x647C92C6, 0xFF84D0A5, true), 0xFFAFC6FF),
    SYSTEM(new Palette(0xFF0D0E10, 0xFF212226, 0xFF292A2D, 0xF40F1012, 0xFA07080A,
        0xFFFFFFFF, 0xFFB3B5BA, 0x706C7077, 0xFF87CAA0, true), 0xFFC4C9D1),
    LINKEN(new Palette(0xF0162024, 0xFF233439, 0xFF2E4449, 0xE919282C, 0xF0101A1D,
        0xFFEAF6F4, 0xFFB0C7C7, 0x80527A7A, 0xFFA8E6A1, true), 0xFFC0F494);

    private final Palette fixedPalette;
    private final int fixedAccent;

    SurfaceLook(Palette fixedPalette, int fixedAccent) {
        this.fixedPalette = fixedPalette;
        this.fixedAccent = fixedAccent;
    }

    public static SurfaceLook resolve(DesignPreset chosen, SurfaceLook nativeLook) {
        return switch (chosen) {
            case NATIVE -> nativeLook;
            case SOUP -> SOUP;
            case STRANGE -> STRANGE;
            case SYSTEM -> SYSTEM;
            case LINKEN -> LINKEN;
        };
    }

    public Palette palette(Palette clientPalette) {
        return fixedPalette == null ? clientPalette : fixedPalette;
    }

    public int accent(ClientTheme theme) {
        return accent(theme, 0);
    }

    public int accent(ClientTheme theme, int offset) {
        return fixedAccent == 0 ? theme.accent(offset) : fixedAccent;
    }

    public FontFamily font(FontFamily nativeFont) {
        return this == STRANGE && nativeFont == FontFamily.INTER ? FontFamily.INTER_MEDIUM : nativeFont;
    }

    public float width(FontFamily nativeFont, float size, CharSequence text) {
        return usesSystemFont(text) ? SystemLook.textWidth(size, text) : Fonts.width(font(nativeFont), size, text);
    }

    public void baselineText(GuiGraphics graphics, FontFamily nativeFont, float size, CharSequence text,
                             float x, float y, int color) {
        if (usesSystemFont(text)) {
            SystemLook.designText(graphics, size, text, x, y - SdfFont.UNBOUNDED_MEDIUM.ascender * size, color);
        } else {
            Draw.baselineText(graphics, font(nativeFont), size, text, x, y, color);
        }
    }

    public void text(GuiGraphics graphics, FontFamily nativeFont, float size, CharSequence text,
                     float x, float y, int color) {
        if (usesSystemFont(text)) {
            SystemLook.designText(graphics, size, text, x, y, color);
        } else {
            Draw.text(graphics, font(nativeFont), size, text, x, y, color);
        }
    }

    public boolean usesSystemFont(CharSequence text) {
        return this == SYSTEM && SystemLook.covers(text);
    }

    public void panel(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                      int fill, int outline) {
        panel(graphics, x, y, width, height, radius, radius, radius, radius, fill, outline);
    }

    public void panel(GuiGraphics graphics, float x, float y, float width, float height,
                      float topLeft, float topRight, float bottomRight, float bottomLeft, int fill, int outline) {
        surface(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill);
        Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
            0, 0.7f, outline, outline, outline, outline);
    }

    public void surface(GuiGraphics graphics, float x, float y, float width, float height,
                        float topLeft, float topRight, float bottomRight, float bottomLeft, int fill) {
        if (this == SYSTEM) {
            int upper = Argb.mix(fill, 0xFF4D4F54, 0.39f) & 0xFFFFFF | fill & 0xFF000000;
            int lower = Argb.mix(fill, 0xFF030405, 0.45f) & 0xFFFFFF | fill & 0xFF000000;
            Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                0, 0, upper, fill, lower, lower);
        } else {
            Draw.roundRect(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill);
        }
    }
}
