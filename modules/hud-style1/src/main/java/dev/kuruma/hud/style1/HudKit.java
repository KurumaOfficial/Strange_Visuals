package dev.kuruma.hud.style1;

import dev.kuruma.api.anim.ColorCycles;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.Style5HudPanel;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.SlotHighlight;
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
        SurfaceLook look = Style1Palette.look();
        if (look == SurfaceLook.STYLE5) {
            float radius = Style5HudPanel.radius(Style1Palette.style5Shape(), width, height);
            Style5HudPanel.panel(graphics, Style1Palette.style5Variant(), x, y, width, height,
                topLeft > 0 ? radius : 0, topRight > 0 ? radius : 0, bottomRight > 0 ? radius : 0,
                bottomLeft > 0 ? radius : 0, tint, Style1Palette.lookAccent(), opacity);
            return;
        }
        if (look == SurfaceLook.STYLE7) {
            // Style 7's HUD panels: its colour over the blurred scene at its HUD mix, no border.
            Style7Look.blurred(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                Argb.fade(tint, opacity), 0, 0, true);
            return;
        }
        if (look != SurfaceLook.STYLE1) {
            if (look == SurfaceLook.STYLE2) {
                Draw.frosted(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                    Argb.fade(0x287A99EE, opacity));
            }
            look.panel(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft,
                Argb.fade(tint, opacity), Style1Palette.outline(opacity, 1));
            return;
        }
        Draw.frosted(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, Argb.fade(tint, opacity));
        Draw.bordered(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, 2, 1,
            0, 0, 0, 0, Argb.fade(Style1Palette.outline(1, 1), opacity));
    }

    /**
     * A panel with a header band {@code header} high over the body, as the reference's titled
     * lists: two panels, the header darker when {@code darken}. The style 5 and style 6 designs draw one
     * panel with a line under the header instead, as those clients draw their titled cards.
     */
    static void headed(GuiGraphics graphics, float x, float y, float width, float header, float height,
                       boolean darken, float opacity) {
        if (Style1Palette.look() == SurfaceLook.STYLE5 || Style1Palette.look() == SurfaceLook.STYLE6) {
            panel(graphics, x, y, width, height, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
            Draw.rect(graphics, x + 4, y + header - 0.5f, width - 8, 0.5f,
                Argb.fade(Style1Palette.outline(1, 1), opacity * 0.6f));
            return;
        }
        int tint = darken ? Style1Palette.rectDarker(0.9f) : Style1Palette.rect(0.7f);
        panel(graphics, x, y, width, header, 4, 4, 0, 0, tint, opacity);
        panel(graphics, x, y + header, width, height - header, 0, 0, 4, 4, Style1Palette.rect(0.7f), opacity);
    }

    /** Text in the reference's font size {@code size} (twice the GUI size), regular weight. */
    static void text(GuiGraphics graphics, float size, String text, float x, float y, int color) {
        Style1Palette.look().text(graphics, FontFamily.INTER, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    /** Bold text in the reference's font size {@code size}. */
    static void boldText(GuiGraphics graphics, float size, String text, float x, float y, int color) {
        Style1Palette.look().text(graphics, FontFamily.INTER_BOLD, size * 0.5f, text, x, y - TEXT_RISE, color);
    }

    static float boldWidth(float size, String text) {
        return Style1Palette.look().width(FontFamily.INTER_BOLD, size * 0.5f, text);
    }

    /** Styled bold text: runs take their style's colour, the rest {@code color}. */
    static void styled(GuiGraphics graphics, float size, net.minecraft.network.chat.Component text,
                       float x, float y, int color) {
        Draw.text(graphics, Style1Palette.look().font(FontFamily.INTER_BOLD), size * 0.5f,
            text.getVisualOrderText(), x, y - TEXT_RISE, color);
    }

    static float styledWidth(float size, net.minecraft.network.chat.Component text) {
        return Fonts.width(Style1Palette.look().font(FontFamily.INTER_BOLD), size * 0.5f, text.getVisualOrderText());
    }

    /** Height of one line of the reference's font size {@code size}, in the reference's half pixels. */
    static float cell(float size) {
        return Fonts.lineHeight(Style1Palette.look().font(FontFamily.INTER_BOLD), size * 0.5f) * 2;
    }

    static float width(float size, String text) {
        return Style1Palette.look().width(FontFamily.INTER, size * 0.5f, text);
    }

    /**
     * Colour of an element icon: the text colour, the accent, or the accent pulsing between a
     * lighter and a darker shade every 2.9 seconds, as the reference's {@code fade(8)}.
     */
    static int iconColor(HudIconStyle icons, ClientTheme theme, long nowMillis) {
        if (!icons.colored()) {
            return Style1Palette.text(1);
        }
        int accent = Style1Palette.accent(theme);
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
        return ColorCycles.accentFade(accent, offset, nowMillis);
    }

    static int brighter(int argb) {
        return ColorCycles.brighter(argb);
    }

    static int darker(int argb) {
        return ColorCycles.darker(argb);
    }

    /** Blend with every channel truncated towards {@code from}; {@code progress} clamped to 0..1. */
    static int mix(int from, int to, float progress) {
        return Argb.mixFloor(from, to, progress);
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
            panel(graphics, x, y, width, height, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
            return y + 7;
        }
        float header = 16;
        headed(graphics, x, y, width, header, height, darken, opacity);
        text(graphics, 15, title, (int) (x + 5), (int) (y + 6.5f), Argb.fade(Style1Palette.text(1), opacity));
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
     * A slot's item as {@link #item} places it, with the item highlights in their layers: the tint
     * under the item, the hot bar's pulse over it, then the count, durability and cooldown.
     */
    static void highlightedItem(GuiGraphics graphics, ItemHighlightView highlights,
                                net.minecraft.world.item.ItemStack stack, float x, float y, float scale, boolean pulse,
                                float opacity, long millis) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + 1, y + 1);
        graphics.pose().scale(scale, scale);
        SlotHighlight.under(graphics, highlights, stack, 0, 0, opacity, millis);
        graphics.renderItem(stack, 0, 0);
        if (pulse) {
            SlotHighlight.over(graphics, highlights, stack, 0, 0, millis);
        }
        graphics.renderItemDecorations(net.minecraft.client.Minecraft.getInstance().font, stack, 0, 0);
        graphics.pose().popMatrix();
    }

    /**
     * The reference's progress arc: a band from {@code inner} to {@code outer} round the centre,
     * filled from the left edge down through the bottom for {@code progress} of a turn, its colour
     * going from {@code from} to {@code to} and back over the turn.
     */
    static void arc(GuiGraphics graphics, float cx, float cy, float inner, float outer, float progress, int from, int to) {
        Draw.progressArc(graphics, cx, cy, inner, outer, progress, from, to);
    }
}
