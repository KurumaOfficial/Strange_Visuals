package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import net.minecraft.client.gui.GuiGraphics;

/** Drawing conventions the reference's HUD elements share. */
final class HudKit {

    /** The reference draws a string's line top three units above the given {@code y}. */
    private static final float TEXT_RISE = 3;

    private HudKit() {
    }

    /**
     * The reference's blurred panel: the scene behind blurred and tinted with {@code tint}, with
     * a two-pixel border band.
     */
    static void panel(GuiGraphics graphics, float x, float y, float width, float height,
                      float topLeft, float topRight, float bottomRight, float bottomLeft, int tint, float opacity) {
        Draw.frosted(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, Argb.fade(tint, opacity));
        Draw.bordered(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, 2, 1,
            0, 0, 0, 0, Argb.fade(SoupPalette.outline(1, 1), opacity));
    }

    /** Text in the reference's font size {@code size} (twice the GUI size), regular weight. */
    static void text(GuiGraphics graphics, float size, String text, float x, float y, int color) {
        Draw.text(graphics, FontFamily.INTER, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    /** Bold text in the reference's font size {@code size}. */
    static void boldText(GuiGraphics graphics, float size, String text, float x, float y, int color) {
        Draw.text(graphics, FontFamily.INTER_BOLD, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    static float boldWidth(float size, String text) {
        return dev.kuruma.render.Fonts.width(FontFamily.INTER_BOLD, size * 0.5f, text);
    }

    /** Styled bold text: runs take their style's colour, the rest {@code color}. */
    static void styled(GuiGraphics graphics, float size, net.minecraft.network.chat.Component text,
                       float x, float y, int color) {
        Draw.text(graphics, FontFamily.INTER_BOLD, size * 0.5f, text.getVisualOrderText(), x, y - TEXT_RISE, color);
    }

    static float styledWidth(float size, net.minecraft.network.chat.Component text) {
        return dev.kuruma.render.Fonts.width(FontFamily.INTER_BOLD, size * 0.5f, text.getVisualOrderText());
    }

    /** Height of one line of the reference's font size {@code size}, in the reference's half pixels. */
    static float cell(float size) {
        return dev.kuruma.render.Fonts.lineHeight(FontFamily.INTER_BOLD, size * 0.5f) * 2;
    }

    static float width(float size, String text) {
        return dev.kuruma.render.Fonts.width(FontFamily.INTER, size * 0.5f, text);
    }

    /**
     * Colour of an element icon: the text colour, the accent, or the accent pulsing between a
     * lighter and a darker shade every 2.9 seconds, as the reference's {@code fade(8)}.
     */
    static int iconColor(HudIconStyle icons, ClientTheme theme, long nowMillis) {
        if (!icons.colored()) {
            return SoupPalette.text(1);
        }
        int accent = theme.accent();
        if (!icons.gradient()) {
            return accent;
        }
        return fade(accent, nowMillis, 8);
    }

    /**
     * The reference's {@code fade(8, offset, brighter, darker)}: the accent swinging between its
     * lighter and darker shade over 2.88 seconds, {@code offset} degrees along the swing.
     */
    static int fade(int accent, long nowMillis, int offset) {
        int angle = (int) ((nowMillis / 8 + offset) % 360);
        if (angle >= 180) {
            angle = 360 - angle;
        }
        return mix(brighter(accent), darker(accent), angle / 180.0f);
    }

    /** {@code java.awt.Color.brighter()}: divide by 0.7, lifting near-black channels to 3 first. */
    static int brighter(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        int floor = 3;
        if (r == 0 && g == 0 && b == 0) {
            return argb & 0xFF000000 | floor << 16 | floor << 8 | floor;
        }
        r = r > 0 && r < floor ? floor : r;
        g = g > 0 && g < floor ? floor : g;
        b = b > 0 && b < floor ? floor : b;
        return argb & 0xFF000000 | Math.min((int) (r / 0.7), 255) << 16 | Math.min((int) (g / 0.7), 255) << 8
            | Math.min((int) (b / 0.7), 255);
    }

    /** {@code java.awt.Color.darker()}: times 0.7. */
    static int darker(int argb) {
        return argb & 0xFF000000 | (int) ((argb >> 16 & 0xFF) * 0.7) << 16 | (int) ((argb >> 8 & 0xFF) * 0.7) << 8
            | (int) ((argb & 0xFF) * 0.7);
    }

    /** Blend with every channel truncated towards {@code from}; {@code progress} clamped to 0..1. */
    static int mix(int from, int to, float progress) {
        float t = Math.clamp(progress, 0.0f, 1.0f);
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (a + (int) Math.floor(t * (b - a))) << shift;
        }
        return result;
    }

    /** The reference's blink: a triangle wave of {@code peak} over {@code period} ms, clamped later. */
    static float blink(long nowMillis, double period, float peak) {
        float value = (float) (nowMillis % period / (period / peak));
        return value > peak / 2 ? peak - value : value;
    }

    /**
     * The reference's titled list panel: a header with the title and an icon over a body, or one
     * panel when the header is off. Returns the y of the first line.
     */
    static float headerPanel(GuiGraphics graphics, float x, float y, float width, float height,
                             boolean showHeader, boolean darken, String title, dev.kuruma.render.GuiTexture icon,
                             HudIconStyle icons, ClientTheme theme, float opacity, long nowMillis) {
        if (!showHeader) {
            panel(graphics, x, y, width, height, 4, 4, 4, 4, SoupPalette.rect(0.7f), opacity);
            return y + 7;
        }
        float header = 16;
        int tint = darken ? SoupPalette.rectDarker(0.9f) : SoupPalette.rect(0.7f);
        panel(graphics, x, y, width, header, 4, 4, 0, 0, tint, opacity);
        panel(graphics, x, y + header, width, height - header, 0, 0, 4, 4, SoupPalette.rect(0.7f), opacity);
        text(graphics, 15, title, (int) (x + 5), (int) (y + 6.5f), Argb.fade(SoupPalette.text(1), opacity));
        if (icons.visible()) {
            Draw.sprite(graphics, icon, x + width - 12, y + 4, 8, 8, Argb.fade(iconColor(icons, theme, nowMillis), opacity));
        }
        return y + header + 7;
    }

    /** An item scaled down, its top left at ({@code x + 1}, {@code y + 1}) as the reference offsets it. */
    static void item(GuiGraphics graphics, net.minecraft.world.item.ItemStack stack, float x, float y, float scale,
                     boolean decorations) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + 1, y + 1);
        graphics.pose().scale(scale, scale);
        graphics.renderItem(stack, 0, 0);
        if (decorations) {
            graphics.renderItemDecorations(net.minecraft.client.Minecraft.getInstance().font, stack, 0, 0);
        }
        graphics.pose().popMatrix();
    }

    /**
     * The reference's progress arc: a band from {@code inner} to {@code outer} round the centre,
     * filled from the left edge down through the bottom for {@code progress} of a turn, its colour
     * going from {@code from} to {@code to} and back over the turn.
     */
    static void arc(GuiGraphics graphics, float cx, float cy, float inner, float outer, float progress, int from, int to) {
        int segments = 64;
        int filled = Math.round(segments * Math.clamp(progress, 0, 1));
        float radius = (inner + outer) / 2;
        float thickness = outer - inner;
        for (int i = 0; i < filled; i++) {
            double a0 = Math.PI + 2 * Math.PI * i / segments;
            double a1 = Math.PI + 2 * Math.PI * (i + 1) / segments;
            float degrees = (float) (360.0 * (i + 0.5) / segments);
            float swing = degrees >= 180 ? (360 - degrees) * 2 : degrees * 2;
            Draw.line(graphics, cx + (float) Math.cos(a0) * radius, cy - (float) Math.sin(a0) * radius,
                cx + (float) Math.cos(a1) * radius, cy - (float) Math.sin(a1) * radius, thickness, mix(from, to, swing / 360));
        }
    }
}
