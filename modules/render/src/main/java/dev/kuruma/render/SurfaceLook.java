package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import net.minecraft.client.gui.GuiGraphics;

/** Shared drawing choices for layouts that can be styled independently. */
public enum SurfaceLook {

    STYLE1(null, 0),
    STYLE2(new Palette(0xDD0E0F14, 0xFF202435, 0xFF272B3B, 0xD20E0F14, 0xEE0A0B0E,
        0xFFF5F6FC, 0xFFBEC4D6, 0x647C92C6, 0xFF84D0A5, true), 0xFFAFC6FF),
    STYLE4(new Palette(0xFF0D0E10, 0xFF212226, 0xFF292A2D, 0xF40F1012, 0xFA07080A,
        0xFFFFFFFF, 0xFFB3B5BA, 0x706C7077, 0xFF87CAA0, true), 0xFFC4C9D1),
    STYLE5(new Palette(0xF0162024, 0xFF233439, 0xFF2E4449, 0xE919282C, 0xF0101A1D,
        0xFFEAF6F4, 0xFFB0C7C7, 0x80527A7A, 0xFFA8E6A1, true), 0xFFC0F494),
    /**
     * Style 6's click menu: near-black violet surfaces that darken downwards, a hairline
     * edge brightening downwards, lavender-white text and its violet accent (ClickGuiColors).
     */
    STYLE6(new Palette(0xFF111117, 0xFF18181F, 0xFF1E1E28, 0xF0111117, 0xF50D0D11,
        0xFFDFDFF3, 0xFF646482, 0xFF1A1A23, 0xFF28A745, true), 0xFF7353FF),
    /**
     * Style 7's click menu in its default theme ("Классика"): a near-black panel (8, 8, 8),
     * white surfaces at 30 of 255 over it, light grey-blue text (236, 236, 240), grey values
     * (128, 128, 128), hairlines of the text at 0.055 and a white accent ({@code paletteFor}).
     */
    STYLE7(Style7Tones.CLASSIC, 0xFFFFFFFF),
    /**
     * Style 9's click menu with its default colours (ADR-0227): square boxes, lavender (199, 148,
     * 244) at the alphas of the reference's UI colours over a deep violet tint, its light grey text
     * (225, 225, 225) and its lavender theme colour as the accent; text in Liberation Sans, the
     * metric twin of the reference's Arial.
     */
    STYLE9(new Palette(0xE0140E1B, 0x73C794F4, 0x82C794F4, 0xC8140E1B, 0xDC0D0911,
        0xFFE1E1E1, 0xFFA59DB2, 0x82C794F4, 0xFF00FFFF, true), 0xFFC794F4);

    private final Palette fixedPalette;
    private final int fixedAccent;

    SurfaceLook(Palette fixedPalette, int fixedAccent) {
        this.fixedPalette = fixedPalette;
        this.fixedAccent = fixedAccent;
    }

    public static SurfaceLook resolve(DesignPreset chosen, SurfaceLook nativeLook) {
        return switch (chosen) {
            case NATIVE -> nativeLook;
            case STYLE1 -> STYLE1;
            case STYLE2 -> STYLE2;
            case STYLE4 -> STYLE4;
            case STYLE5 -> STYLE5;
            case STYLE6 -> STYLE6;
            case STYLE7 -> STYLE7;
            case STYLE9 -> STYLE9;
        };
    }

    public Palette palette(Palette clientPalette) {
        return fixedPalette == null ? clientPalette : fixedPalette;
    }

    public Palette paletteFor(ClientTheme theme) {
        if (this == STYLE9) {
            return Style9Tones.palette(theme.style9Colors());
        }
        return this == STYLE7 ? Style7Tones.frame(theme).palette() : palette(theme.palette());
    }

    public int accent(ClientTheme theme) {
        return accent(theme, 0);
    }

    public int glowLevel(ClientTheme theme) {
        return this == STYLE7 ? theme.style7GlowLevel() : 0;
    }

    public int accent(ClientTheme theme, int offset) {
        if (this == STYLE7) {
            return Style7Tones.frame(theme).color();
        }
        if (this == STYLE9) {
            return theme.style9Colors().accent();
        }
        return fixedAccent == 0 ? theme.accent(offset) : fixedAccent;
    }

    public FontFamily font(FontFamily nativeFont) {
        if (this == STYLE9) {
            // Style 9 sets all text in one regular face; icon faces stay what they are.
            return nativeFont == FontFamily.STYLE6_ICONS ? nativeFont : FontFamily.STYLE9_SANS;
        }
        if (this == STYLE6) {
            // Style 6 sets everything in SF Pro Display: its regular face for regular text, medium otherwise.
            boolean icons = nativeFont == FontFamily.STYLE6_ICONS || nativeFont == FontFamily.STYLE6_GUI_ICONS;
            return nativeFont == FontFamily.INTER ? FontFamily.SF_PRO_REGULAR
                : icons ? nativeFont : FontFamily.SF_PRO_MEDIUM;
        }
        return this == STYLE2 && nativeFont == FontFamily.INTER ? FontFamily.INTER_MEDIUM : nativeFont;
    }

    public float width(FontFamily nativeFont, float size, CharSequence text) {
        return usesStyle4Font(text) ? Style4Look.textWidth(size, text) : Fonts.width(font(nativeFont), size, text);
    }

    public void baselineText(GuiGraphics graphics, FontFamily nativeFont, float size, CharSequence text,
                             float x, float y, int color) {
        if (usesStyle4Font(text)) {
            Style4Look.designText(graphics, size, text, x, y - SdfFont.UNBOUNDED_MEDIUM.ascender * size, color);
        } else {
            Draw.baselineText(graphics, font(nativeFont), size, text, x, y, color);
        }
    }

    public void text(GuiGraphics graphics, FontFamily nativeFont, float size, CharSequence text,
                     float x, float y, int color) {
        if (usesStyle4Font(text)) {
            Style4Look.designText(graphics, size, text, x, y, color);
        } else {
            Draw.text(graphics, font(nativeFont), size, text, x, y, color);
        }
    }

    public boolean usesStyle4Font(CharSequence text) {
        return this == STYLE4 && Style4Look.covers(text);
    }

    public void panel(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                      int fill, int outline) {
        panel(graphics, x, y, width, height, radius, radius, radius, radius, fill, outline);
    }

    public void panel(GuiGraphics graphics, float x, float y, float width, float height,
                      float topLeft, float topRight, float bottomRight, float bottomLeft, int fill, int outline) {
        if (this == STYLE7) {
            // Style 7's boxes: the blurred scene under the colour, a band of the outline inside the edge.
            Style7Look.blurred(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill, 1.0f,
                outline, false);
            return;
        }
        if (this == STYLE9) {
            // Style 9's boxes are square; its edge is a one-unit line round the box, as its "Line".
            Draw.rect(graphics, x, y, width, height, fill);
            Draw.outline(graphics, x - 0.5f, y - 0.5f, width + 1, height + 1, 0, 0.5f, outline);
            return;
        }
        if (this == STYLE6) {
            // Style 6's edge is a half-unit band just outside the box, darker at the top.
            int upper = Argb.mix(outline, 0xFF000000, 0.2f) & 0xFFFFFF | outline & 0xFF000000;
            Draw.shape(graphics, x - 0.5f, y - 0.5f, width + 1, height + 1, grow(topLeft), grow(topRight),
                grow(bottomRight), grow(bottomLeft), 0, 0.5f, upper, upper, outline, outline);
            surface(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill);
            return;
        }
        surface(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill);
        Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
            0, 0.7f, outline, outline, outline, outline);
    }

    public void surface(GuiGraphics graphics, float x, float y, float width, float height,
                        float topLeft, float topRight, float bottomRight, float bottomLeft, int fill) {
        if (this == STYLE9) {
            // Style 9's boxes are square and flat.
            Draw.rect(graphics, x, y, width, height, fill);
        } else if (this == STYLE6) {
            // Style 6's surfaces fall from (17, 17, 23) at the top to (13, 13, 17) at the bottom.
            int lower = Argb.mix(fill, 0xFF000000, 0.235f) & 0xFFFFFF | fill & 0xFF000000;
            Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                0, 0, fill, fill, lower, lower);
        } else if (this == STYLE7) {
            Style7Look.blurred(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill, 0, 0,
                false);
        } else if (this == STYLE4) {
            int upper = Argb.mix(fill, 0xFF4D4F54, 0.39f) & 0xFFFFFF | fill & 0xFF000000;
            int lower = Argb.mix(fill, 0xFF030405, 0.45f) & 0xFFFFFF | fill & 0xFF000000;
            Draw.shape(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                0, 0, upper, fill, lower, lower);
        } else {
            Draw.roundRect(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, fill);
        }
    }

    private static float grow(float radius) {
        return radius > 0 ? radius + 0.5f : 0;
    }
}
