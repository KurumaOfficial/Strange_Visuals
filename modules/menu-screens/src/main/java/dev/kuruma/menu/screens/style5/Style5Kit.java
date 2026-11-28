package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 5's start screen material (ADR-0188): its green-grey text ramp on near-black, the mint
 * accent, buttons that lift a unit on hover, and the framed window of its pause menu. Sizes are in
 * its design units, 1080 to the screen's height.
 */
final class Style5Kit {

    /** The screens are laid out on a design 1080 units high. */
    static final float DESIGN_HEIGHT = 1080;
    static final int ACCENT = 0xFF7EDFB4;
    static final int TEXT = 0xFFEEF2EF;
    static final int TEXT2 = 0xFFDFE5E1;
    static final int TEXT3 = 0xFFC3CCC7;
    static final int TEXT4 = 0xFFA8B1AC;
    static final int MUTED = 0xFF8B968F;
    static final int MUTED2 = 0xFF78837D;
    static final int MUTED3 = 0xFF5D6862;
    static final int MUTED4 = 0xFF4C5651;
    /** Text on the accent. */
    static final int INK = 0xFF0B120E;
    static final int DANGER = 0xFFE08C8C;
    static final float BUTTON_RADIUS = 8;
    static final float WINDOW_RADIUS = 12;

    static final GuiTexture PLAYERS = icon("players");
    static final GuiTexture PERSON = icon("person");
    static final GuiTexture GEAR = icon("gear");
    static final GuiTexture POWER = icon("power");

    private Style5Kit() {
    }

    private static GuiTexture icon(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/start/style5/icons/" + name + ".png").mipmapped();
    }

    /** A hover that eases out over 130 ms either way and turns back from where it is. */
    static final class Hover {
        private final Tween tween = new Tween(0);

        float update(boolean on, long now) {
            double target = on ? 1 : 0;
            if (tween.target() != target) {
                tween.to(target, 0.13, Tween.OUT_CUBIC, now);
            }
            return tween.value(now);
        }
    }

    /**
     * A menu button: the primary one in the accent with a glow under it and a bright top line, the
     * others in the dark material; the label after an icon, or both centred.
     */
    static void button(GuiGraphics graphics, float x, float y, float w, float h, boolean primary, GuiTexture icon,
                       CharSequence label, int labelColor, float hover, boolean centred, boolean danger) {
        float top = y - hover;
        if (primary) {
            Draw.roundRect(graphics, x + 4, top + h - 6, w - 8, 12, 8, Argb.fade(ACCENT, (60 + 40 * hover) / 255f));
            Draw.roundRect(graphics, x, top, w, h, BUTTON_RADIUS, brighter(ACCENT, 0.07f * hover));
            Draw.roundRect(graphics, x + BUTTON_RADIUS, top + 1, w - 2 * BUTTON_RADIUS, 1, 0.5f, 0x5AFFFFFF);
        } else {
            material(graphics, x, top, w, h, BUTTON_RADIUS, hover, danger);
        }
        FontFamily face = primary ? FontFamily.INTER_BOLD : FontFamily.INTER_MEDIUM;
        float size = 12.5f;
        float iconSize = 15;
        float middle = top + h / 2;
        float textTop = middle - Fonts.lineHeight(face, size) / 2;
        if (centred) {
            float content = iconSize + 9 + Fonts.width(face, size, label);
            float left = x + (w - content) / 2;
            Draw.sprite(graphics, icon, left, middle - iconSize / 2, iconSize, iconSize, labelColor);
            Draw.text(graphics, face, size, label, left + iconSize + 9, textTop, labelColor);
        } else {
            Draw.sprite(graphics, icon, x + 16, middle - iconSize / 2, iconSize, iconSize, primary ? INK : MUTED);
            Draw.text(graphics, face, size, label, x + 16 + iconSize + 12, textTop, labelColor);
        }
    }

    /** The dark material: a falling gradient, a faint top line and a border that brightens on hover. */
    static void material(GuiGraphics graphics, float x, float y, float w, float h, float r, float hover, boolean danger) {
        int upper = 0xD9181E1B;
        int lower = 0xD90F1311;
        Draw.shape(graphics, x, y, w, h, r, r, r, r, 0, 0, upper, upper, lower, lower);
        Draw.roundRect(graphics, x + r, y + 1, w - 2 * r, 1, 0.5f, 0x0DFFFFFF);
        int edge = Argb.mix(0x17FFFFFF, danger ? 0x8CE06E6E : 0x3DFFFFFF, hover);
        Draw.shape(graphics, x, y, w, h, r, r, r, r, 0, 1, edge, edge, edge, edge);
    }

    /**
     * The pause menu's window: a soft shadow below, a faint accent halo, a gradient from green-black
     * to black, the accent fading down from its top, a faint top line and border; the corner brackets
     * come after the content ({@link #brackets}).
     */
    static void window(GuiGraphics graphics, float x, float y, float w, float h) {
        float r = WINDOW_RADIUS;
        Draw.outerShadow(graphics, x, y + 10, w, h, r, 16, 0x30000000);
        Draw.glow(graphics, x, y, w, h, r, 16, 0x29_7EDFB4, 0x29_7EDFB4, 0x29_7EDFB4, 0x29_7EDFB4);
        Draw.blurred(graphics, x, y, w, h, r);
        int top = 0xE6111A15;
        int bottom = 0xE6050807;
        Draw.shape(graphics, x, y, w, h, r, r, r, r, 0, 0, top, top, bottom, bottom);
        float glowHeight = Math.min(240, h);
        int tint = Argb.fade(ACCENT, 0.07f);
        Draw.shape(graphics, x, y, w, glowHeight, r, r, r, r, 0, 0, tint, tint, tint & 0xFFFFFF, tint & 0xFFFFFF);
        Draw.roundRect(graphics, x + r, y + 1, w - 2 * r, 1, 0.5f, 0x0DFFFFFF);
        Draw.shape(graphics, x, y, w, h, r, r, r, r, 0, 1, 0x17FFFFFF, 0x17FFFFFF, 0x17FFFFFF, 0x17FFFFFF);
    }

    /** The window's accent brackets: 20 long, 2 thick, 14 in from the top left and bottom right. */
    static void brackets(GuiGraphics graphics, float x, float y, float w, float h) {
        int color = Argb.fade(ACCENT, 0.93f);
        float length = 20;
        float thick = 2;
        float left = x + 14;
        float top = y + 14;
        Draw.roundRect(graphics, left, top, length, thick, 1, color);
        Draw.roundRect(graphics, left, top, thick, length, 1, color);
        float right = x + w - 12;
        float bottom = y + h - 12;
        Draw.roundRect(graphics, right - length, bottom - thick, length, thick, 1, color);
        Draw.roundRect(graphics, right - thick, bottom - length, thick, length, 1, color);
    }

    /** {@code color} with its channels raised by {@code share}, capped at 255. */
    static int brighter(int color, float share) {
        int r = Math.min(255, Math.round((color >> 16 & 0xFF) * (1 + share)));
        int g = Math.min(255, Math.round((color >> 8 & 0xFF) * (1 + share)));
        int b = Math.min(255, Math.round((color & 0xFF) * (1 + share)));
        return color & 0xFF000000 | r << 16 | g << 8 | b;
    }

    /** Text with extra space after each character but the last; returns its width. */
    static float spaced(GuiGraphics graphics, FontFamily face, float size, CharSequence text, float x, float y, int color,
                        float spacing, OneChar glyph) {
        float pen = x;
        for (int i = 0; i < text.length(); i++) {
            glyph.set(text.charAt(i));
            Draw.text(graphics, face, size, glyph, pen, y, color);
            pen += Fonts.width(face, size, glyph) + (i < text.length() - 1 ? spacing : 0);
        }
        return pen - x;
    }

    /** One character as a text, reused so drawing letter by letter makes no strings. */
    static final class OneChar implements CharSequence {

        private char value;

        void set(char c) {
            value = c;
        }

        @Override
        public int length() {
            return 1;
        }

        @Override
        public char charAt(int index) {
            return value;
        }

        @Override
        public CharSequence subSequence(int start, int end) {
            return start == end ? "" : String.valueOf(value);
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }
}
