package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import net.minecraft.client.gui.GuiGraphics;

/** Paints a style 4 layout with its original shaders or with the selected shared design. */
public final class Style4Paint {

    private SurfaceLook look = SurfaceLook.STYLE4;
    private FontFamily font = FontFamily.INTER;
    private Palette palette;
    private int accent;

    public void prepare(ClientTheme theme, DesignPreset design) {
        look = SurfaceLook.resolve(design, SurfaceLook.STYLE4);
        if (nativeDesign()) {
            Style4Look.theme(theme.panel());
        } else {
            palette = look.palette(theme.palette());
            font = look == SurfaceLook.STYLE1 ? FontFamily.INTER_BOLD : FontFamily.INTER_MEDIUM;
            accent = look.accent(theme);
        }
    }

    private boolean nativeDesign() {
        return look == SurfaceLook.STYLE4;
    }

    /** The design this frame paints in. */
    public SurfaceLook look() {
        return look;
    }

    /** The panel fill of a shared design, as {@link #panel} paints it; unused in style 4's own design. */
    public int fill() {
        return palette.rect();
    }

    public int ink(int original) {
        if (nativeDesign()) {
            return original;
        }
        int rgb = original & 0xFFFFFF;
        int replacement = switch (rgb) {
            case 0xFFFFFF -> palette.text();
            case 0x696969, 0x7E7E7E, 0xA0A0A0, 0xB5B5BB -> palette.description();
            default -> original;
        };
        // Style 4's dim label already bakes in a second fade; alternatives use readable caption ink.
        int opacity = original == 0x647E7E7E ? 0xD9000000 : original & 0xFF000000;
        return opacity | replacement & 0xFFFFFF;
    }

    public int accent(int original) {
        return nativeDesign() ? original : accent;
    }

    public void panel(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        if (nativeDesign()) {
            Style4Look.panel(graphics, x, y, width, height, radius, alpha);
        } else if (width > 0 && height > 0 && alpha > 0) {
            look.panel(graphics, x, y, width, height, radius, Argb.fade(palette.rect(), alpha),
                Argb.fade(palette.outline(), alpha));
        }
    }

    public void control(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        if (nativeDesign()) {
            Style4Look.control(graphics, x, y, width, height, radius, alpha);
        } else if (width > 0 && height > 0 && alpha > 0) {
            int fill = Argb.mix(palette.guiRect2(), accent, 0.28f);
            look.panel(graphics, x, y, width, height, radius, Argb.fade(fill, alpha), Argb.fade(accent, 0.55f * alpha));
        }
    }

    public void outline(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        if (nativeDesign()) {
            Style4Look.outline(graphics, x, y, width, height, radius, alpha);
        } else if (width > 0 && height > 0 && alpha > 0) {
            int stroke = Argb.fade(palette.outline(), alpha);
            Draw.shape(graphics, x, y, width, height, radius, radius, radius, radius, 0, 0.7f, stroke, stroke, stroke, stroke);
        }
    }

    public void veil(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        if (nativeDesign()) {
            Style4Look.veil(graphics, x, y, width, height, radius, alpha);
        } else {
            Draw.roundRect(graphics, x, y, width, height, radius, Argb.fade(palette.rectDarker(), alpha));
        }
    }

    public void flat(GuiGraphics graphics, float x, float y, float width, float height, int color, float alpha) {
        if (nativeDesign()) {
            Style4Look.flat(graphics, x, y, width, height, color, alpha);
        } else {
            Draw.rect(graphics, x, y, width, height, Argb.fade(ink(color), alpha));
        }
    }

    public void bracket(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        if (nativeDesign()) {
            Style4Look.bracket(graphics, x, y, width, height, radius, alpha);
        } else {
            int color = Argb.fade(accent, alpha);
            Draw.line(graphics, x, y, x, y + height - radius, 1, color);
            Draw.line(graphics, x, y + height - radius, x + radius, y + height, 1, color);
            Draw.line(graphics, x + radius, y + height, x + width, y + height, 1, color);
        }
    }

    public float width(float size, CharSequence text) {
        return nativeDesign() ? Style4Look.textWidth(size, text) : look.width(font, size, text);
    }

    public float drawnWidth(float size, CharSequence text) {
        return nativeDesign() ? Style4Look.drawnWidth(size, text) : look.width(font, size, text);
    }

    public boolean covers(CharSequence text) {
        return nativeDesign() ? Style4Look.covers(text) : Fonts.covers(font, text);
    }

    public void text(GuiGraphics graphics, float size, CharSequence text, float x, float y, int color, float alpha) {
        if (nativeDesign()) {
            Style4Look.text(graphics, size, text, x, y, color, alpha);
        } else {
            look.text(graphics, font, size, text, x, y, Argb.fade(ink(color), alpha));
        }
    }
}
