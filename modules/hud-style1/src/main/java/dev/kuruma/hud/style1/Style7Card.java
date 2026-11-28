package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.render.Style7Anim;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.ItemStack;

/**
 * Style 7's HUD card ({@code HudModule.renderContainer}), shared by its key binds, potions and
 * cooldowns: a panel of style 7's colour blurred at its HUD mix (0.9) with radius 7.2, a header band
 * 26.64 high (white 25/255, its top corners 6.6, its bottom ones rounding only while the card is
 * empty) with the module's glyph and name and a white dot at the right, then one row 17.04 high per
 * entry: a leading glyph, effect or item 9.6 across, a hairline after it, the text and the value in a
 * bordered badge at the right. All at style 7's HUD size of 120 % ({@code HudStyle}, margin 6, header
 * 9, rows 7, each times 1.2).
 *
 * <p>Entries are kept by their text, as style 7 keeps them: a new one grows in over 80 ms (standard
 * accelerate) and shows its text from 72 % of that; a gone one shrinks out the same way and is
 * dropped below 10 %. The card's width and height ease to their targets over 80 ms, at least 118.8
 * wide.
 */
final class Style7Card {

    static final float SCALE = 1.2f;
    static final float MARGIN = 6.0f * SCALE;
    static final float HEADER_TEXT = 9.0f * SCALE;
    static final float ROW_TEXT = 7.0f * SCALE;
    static final float ROW = ROW_TEXT + MARGIN * 1.2f;
    static final float HEADER = HEADER_TEXT + MARGIN * 2.2f;
    static final float RADIUS = 6.0f * SCALE;
    static final float HEADER_RADIUS = 5.5f * SCALE;
    static final float LEADING = ROW_TEXT + 1.0f * SCALE;
    static final float LEADING_GAP = 6.0f * SCALE;
    static final float MIN_WIDTH = HEADER_TEXT * 11.0f;

    /** What leads a row: a glyph of an icon font, a potion effect's icon or an item. */
    sealed interface Leading permits Glyph, Effect, Item {
    }

    record Glyph(Style7Font font, String glyph) implements Leading {
    }

    record Effect(Holder<MobEffect> effect) implements Leading {
    }

    record Item(ItemStack stack) implements Leading {
    }

    /** One entry's data this frame; its text is its key. */
    record Data(String text, Leading leading, String value, int textColor, int valueColor, boolean named, float bar) {

        /** A row that writes its text and has no bar. */
        Data(String text, Leading leading, String value, int textColor, int valueColor) {
            this(text, leading, value, textColor, valueColor, true, -1);
        }
    }

    private static final class Entry {
        Data data;
        final Style7Anim animation = new Style7Anim(0.0f);
        float progress;
        boolean valid;
        int seen;
        float leadingWidth;
        float firstWidth;
        float secondWidth;

        Entry(Data data) {
            this.data = data;
        }

        void size() {
            Leading leading = data.leading();
            leadingWidth = leading instanceof Glyph glyph ? Style7Look.width(glyph.font(), glyph.glyph(), LEADING)
                : leading != null ? LEADING : 0.0f;
            firstWidth = leadingWidth + (leading != null ? LEADING_GAP : 0.0f)
                + (data.named() ? Style7Look.width(Style7Font.MEDIUM, data.text(), ROW_TEXT) : 0.0f);
            secondWidth = Style7Look.width(Style7Font.MEDIUM, data.value(), ROW_TEXT);
        }
    }

    private final ClientTheme theme;
    final Style7Tones tones = new Style7Tones();
    private final Map<String, Entry> lookup = new LinkedHashMap<>();
    private final List<Entry> entries = new ArrayList<>();
    private final Style7Anim show = new Style7Anim(0.0f);
    private final Style7Anim widthAnim = new Style7Anim(0.0f);
    private final Style7Anim heightAnim = new Style7Anim(0.0f);
    private final Style7Anim emptyAnim = new Style7Anim(0.0f);
    private int generation;
    private float shown;
    private float empty;
    private float width;
    private float height;

    Style7Card(ClientTheme theme) {
        this.theme = theme;
    }

    /** Style 7's design tones for this card: style 7's own in its design, from the design's accent otherwise. */
    void use() {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE7);
        tones.update(look, theme);
    }

    /** Style 7's {@code syncData}: entries matched by text, grown in, shrunk out and dropped. */
    void sync(List<Data> data) {
        generation = generation == Integer.MAX_VALUE ? 1 : generation + 1;
        for (Data item : data) {
            Entry entry = lookup.get(item.text());
            if (entry == null) {
                entry = new Entry(item);
                entry.valid = true;
                entry.seen = generation;
                entries.add(entry);
                lookup.put(item.text(), entry);
                continue;
            }
            entry.data = item;
            entry.seen = generation;
            entry.valid = true;
        }
        for (int i = 0; i < entries.size(); ) {
            Entry entry = entries.get(i);
            if (entry.seen != generation) {
                entry.valid = false;
            }
            entry.progress = entry.animation.animate(entry.valid ? 1.0f : 0.0f, 80.0f, Style7Anim.STANDARD_ACCELERATE);
            if (!entry.valid && entry.progress <= 0.1f) {
                entries.remove(i);
                lookup.remove(entry.data.text());
                continue;
            }
            i++;
        }
    }

    /** The card's size this frame (its width and height easing to their targets), {@code header} shown or not. */
    float[] measure(boolean editing, boolean header) {
        boolean visible = editing;
        for (Entry entry : entries) {
            if (entry.progress > 0.5f) {
                visible = true;
                break;
            }
        }
        shown = show.animate(visible ? 1.0f : 0.0f, 80.0f, Style7Anim.STANDARD_ACCELERATE);
        empty = emptyAnim.animate(entries.isEmpty() ? 1.0f : 0.0f, 80.0f, Style7Anim.STANDARD_ACCELERATE);
        float widest = 0.0f;
        float rows = 0.0f;
        for (Entry entry : entries) {
            entry.size();
            widest = Math.max(widest, entry.firstWidth + MARGIN * 3.0f + entry.secondWidth);
            if (entry.valid) {
                rows += ROW * entry.progress;
            }
        }
        if (rows > 0.1f) {
            rows += MARGIN;
        }
        float top = header ? HEADER : MARGIN * 0.5f;
        float targetWidth = Math.max(MIN_WIDTH, widest + MARGIN);
        width = Math.max(widthAnim.animate(targetWidth, 80.0f, Style7Anim.STANDARD_ACCELERATE), MIN_WIDTH);
        height = Math.max(heightAnim.animate(top + rows, 80.0f, Style7Anim.STANDARD_ACCELERATE), top);
        return new float[] {width, height};
    }

    float shown() {
        return shown;
    }

    /**
     * The card at ({@code x}, {@code y}); {@code opacity} is the HUD's fade of the element. The header's
     * band sets it apart from the rows, as the reference draws it; with {@code darken} off (the shared
     * "darken header" setting) the band is left out and the header keeps the panel's colour.
     */
    void draw(GuiGraphics graphics, float x, float y, boolean header, boolean darken, String title, String icon,
              HudIconStyle icons, float opacity) {
        float alpha = shown * opacity;
        if (alpha <= 0.001f) {
            return;
        }
        int panel = Style7Tones.withAlpha(tones.panel, (tones.panel >>> 24) / 255.0f * alpha);
        int band = Style7Tones.withAlpha(tones.header, (tones.header >>> 24) / 255.0f * alpha);
        int text = Style7Tones.withAlpha(tones.title, (tones.title >>> 24) / 255.0f * alpha);
        tones.panelGlow(graphics, x, y, width, height, RADIUS, SCALE, alpha,
            SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE7).glowLevel(theme));
        Style7Look.hudBlurred(graphics, x, y, width, height, RADIUS, panel);
        float rowsTop;
        if (header) {
            if (darken) {
                Style7Look.hudBlurred(graphics, x, y, width, HEADER, HEADER_RADIUS, RADIUS * empty, band);
            }
            float titleSize = HEADER_TEXT - 1.5f * SCALE;
            float titleY = y + (HEADER - titleSize) / 2.0f;
            float inset = MARGIN * 1.2f;
            // Without the glyph the name starts where the rows do.
            float iconWidth = icons.visible() ? Style7Look.width(Style7Font.ICON, icon, HEADER_TEXT) : -inset * 0.3f;
            Style7Look.text(graphics, Style7Font.MEDIUM, title, x + iconWidth + inset * 1.3f, titleY - MARGIN / 6.0f,
                titleSize, text);
            if (icons.visible()) {
                Style7Look.text(graphics, Style7Font.ICON, icon, x + inset, titleY, titleSize, iconColor(icons, alpha, text));
            }
            Style7Look.fullBlurred(graphics, x + width - MARGIN * 1.5f, y + MARGIN, 2.5f * SCALE, 2.5f * SCALE,
                0.75f * SCALE, Style7Tones.withAlpha(0xFFFFFFFF, alpha));
            rowsTop = y + HEADER + MARGIN / 4.0f;
        } else {
            rowsTop = y + MARGIN * 0.5f;
        }
        drawRows(graphics, x + MARGIN * 1.2f, x + width - MARGIN, rowsTop, alpha, icons);
    }

    /** The glyph's colour: style 7's title colour, or the client's icon colour when icons are coloured. */
    private int iconColor(HudIconStyle icons, float alpha, int plain) {
        if (!icons.colored() && !icons.gradient()) {
            return plain;
        }
        int color = HudKit.iconColor(icons, theme, System.currentTimeMillis());
        return Style7Tones.withAlpha(color, (color >>> 24) / 255.0f * alpha);
    }

    /** A glyph's full colour for the other style 7 elements: {@code plain}, or the client's icon colour. */
    static int glyphColor(HudIconStyle icons, ClientTheme theme, int plain) {
        return icons.colored() || icons.gradient() ? HudKit.iconColor(icons, theme, System.currentTimeMillis()) : plain;
    }

    /** Style 7's {@code drawElements}. */
    private void drawRows(GuiGraphics graphics, float left, float right, float top, float alpha, HudIconStyle icons) {
        float rowY = top;
        for (Entry entry : entries) {
            float progress = entry.progress;
            if (progress < 0.01f) {
                continue;
            }
            float textY = rowY + (ROW - ROW_TEXT) / 2.0f;
            float appear = entry.valid ? Math.clamp((progress - 0.72f) / 0.27999997f, 0.0f, 1.0f)
                : Math.clamp(progress, 0.0f, 1.0f);
            float a = Math.clamp(appear * alpha, 0.0f, 1.0f);
            if (a > 0.01f) {
                Data data = entry.data;
                Leading leading = icons.visible() ? data.leading() : null;
                float textX = leading != null ? left + entry.leadingWidth + LEADING_GAP : left;
                if (leading != null) {
                    drawLeading(graphics, leading, left, rowY + SCALE, a, icons);
                    float divider = 1.2f * SCALE;
                    float dividerHeight = ROW / 2.5f;
                    Style7Look.hudBlurred(graphics, left + entry.leadingWidth + (LEADING_GAP - 0.5f * SCALE - divider) / 2.0f,
                        rowY + SCALE + ROW / 2.0f - dividerHeight / 2.0f, divider, dividerHeight, 0.0f,
                        Style7Tones.withAlpha(0xFFFFFFFF, 0.39f * a));
                }
                if (data.named()) {
                    Style7Look.text(graphics, Style7Font.MEDIUM, data.text(), textX, textY, ROW_TEXT,
                        Style7Tones.withAlpha(data.textColor(), a));
                }
                float pad = 3.0f * SCALE;
                float valueWidth = entry.secondWidth;
                float badgeWidth = Math.max(valueWidth + pad * 2.0f, valueWidth + pad * 2.5f);
                float badgeHeight = ROW_TEXT + pad * 2.0f;
                float badgeX = right - valueWidth - pad * 2.0f;
                float badgeY = textY - pad / 1.5f;
                Style7Look.hudBlurred(graphics, badgeX, badgeY, badgeWidth, badgeHeight, 3.0f * SCALE,
                    Style7Tones.withAlpha(tones.header, a * 0.2f), 1.0f * SCALE, Style7Tones.withAlpha(tones.header, a * 0.1f));
                Style7Look.text(graphics, Style7Font.MEDIUM, data.value(), badgeX + badgeWidth / 2.0f - valueWidth / 2.0f, textY,
                    ROW_TEXT, Style7Tones.withAlpha(data.valueColor(), a));
                if (data.bar() >= 0.0f) {
                    drawBar(graphics, left, right, rowY + ROW - 1.5f * SCALE, data, a);
                }
            }
            rowY += ROW * progress;
        }
    }

    /** The thin bar of the time left under a row: a faint track and the row's text colour over it. */
    private void drawBar(GuiGraphics graphics, float left, float right, float y, Data data, float a) {
        float height = 0.8f * SCALE;
        float width = right - left;
        Style7Look.hudBlurred(graphics, left, y, width, height, height / 2.0f, Style7Tones.withAlpha(0xFFFFFFFF, 0.14f * a));
        float filled = width * Math.clamp(data.bar(), 0.0f, 1.0f);
        if (filled > height) {
            Style7Look.hudBlurred(graphics, left, y, filled, height, height / 2.0f, Style7Tones.withAlpha(data.textColor(), a));
        }
    }

    /** Style 7's {@code drawLeading}: centred in the row, {@link #LEADING} across. */
    private void drawLeading(GuiGraphics graphics, Leading leading, float x, float y, float a, HudIconStyle icons) {
        float top = y + (ROW - LEADING) / 2.0f;
        switch (leading) {
            case Glyph glyph -> Style7Look.text(graphics, glyph.font(), glyph.glyph(), x, top, LEADING,
                iconColor(icons, a, Style7Tones.withAlpha(tones.title, a)));
            case Effect effect -> {
                // Style 7 draws the effect's 18-pixel icon pixel for pixel at the leading's size.
                graphics.pose().pushMatrix();
                graphics.pose().translate(x, top).scale(LEADING / 18.0f, LEADING / 18.0f);
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(effect.effect()), 0, 0, 18, 18,
                    Style7Tones.withAlpha(0xFFFFFFFF, a));
                graphics.pose().popMatrix();
            }
            case Item item -> {
                if (!item.stack().isEmpty()) {
                    float scale = LEADING / 16.0f;
                    graphics.pose().pushMatrix();
                    graphics.pose().translate(x, top).scale(scale, scale);
                    graphics.renderItem(item.stack(), 0, 0);
                    graphics.pose().popMatrix();
                }
            }
        }
    }
}
