package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.Style5HudPanel;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.Style4Paint;
import dev.kuruma.render.hud.SlotHighlight;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;

/**
 * The drawing of the style 4 HUD in its units: the reference lays its HUD out for a window 1920
 * pixels wide, so one unit is a 1920th of the window's width. Panels and text are those of
 * {@link Style4Paint}; the HUD keeps the same layout in every design.
 */
final class Look {

    static final int WHITE = 0xFFFFFFFF;
    /** The reference's secondary text: grey 126 at alpha 100. */
    static final int GREY = 0x647E7E7E;
    /** The reference's effect names: grey 160. */
    static final int NAME = 0xFFA0A0A0;
    /** The reference's list panel: a header 29 high, rows 20 high 5 apart from 34 down, 10 below. */
    static final float HEADER = 29;
    static final float ROW = 20;
    static final float ROW_GAP = 5;
    static final float CONTENT_TOP = 34;
    static final float BOTTOM = 10;
    /** The reference's list panels are 245 wide. */
    static final float LIST_WIDTH = 245;
    private static final Map<String, GuiTexture> ICONS = new HashMap<>();

    final ClientTheme theme;
    private final LocalizationService lang;
    private final Style4Paint paint = new Style4Paint();
    GuiGraphics graphics;
    float opacity;

    Look(ClientTheme theme, LocalizationService lang) {
        this.theme = theme;
        this.lang = lang;
    }

    static GuiTexture icon(String name) {
        return ICONS.computeIfAbsent(name,
            key -> GuiTexture.classpath("/assets/kuruma/textures/hud/style4/icons/" + key + ".png").mipmapped());
    }

    String tr(String key) {
        return lang.get("hud.style4." + key);
    }

    void prepare() {
        paint.prepare(theme, theme.hudDesign());
    }

    int accent() {
        return paint.accent(theme.accent());
    }

    int ink(int original) {
        return paint.ink(original);
    }

    /** GUI units per unit of the reference's layout. */
    static float scale() {
        Minecraft client = Minecraft.getInstance();
        return (float) (client.getWindow().getWidth() / 1920.0 / client.getWindow().getGuiScale());
    }

    /** Sizes {@code box} to a layout of {@code width} by {@code height} units. */
    static void size(HudBox box, float width, float height) {
        float scale = scale();
        box.size(width * scale, height * scale);
    }

    /**
     * Starts drawing in {@code box}: units from its top-left corner; the panel theme of this frame.
     * While the element appears it grows from 0.92 with the reference's slight overshoot.
     */
    void begin(GuiGraphics graphics, HudBox box) {
        this.graphics = graphics;
        this.opacity = box.opacity();
        float scale = scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y()).scale(scale);
        if (opacity < 1) {
            float grow = 0.92f + 0.08f * Style4Curves.easeOutBack(opacity);
            float cx = box.width() / scale / 2;
            float cy = box.height() / scale / 2;
            graphics.pose().translate(cx, cy).scale(grow).translate(-cx, -cy);
        }
    }

    /** Starts drawing with units from the GUI point ({@code x}, {@code y}), for elements set where vanilla's are. */
    void beginAt(GuiGraphics graphics, float x, float y, float opacity) {
        this.graphics = graphics;
        this.opacity = opacity;
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y).scale(scale());
    }

    void end() {
        graphics.pose().popMatrix();
    }

    void panel(float x, float y, float width, float height, float radius, float alpha) {
        if (paint.look() == SurfaceLook.STYLE5) {
            style5Panel(x, y, width, height, radius, alpha);
            return;
        }
        paint.panel(graphics, x, y, width, height, radius, alpha * opacity);
    }

    /**
     * A panel in the style 5 design and the style 5 HUD style picked in the theme, drawn in GUI units
     * as that style is sized. Full panels are element panels; the faint ones (the reference's 0.3)
     * are the slots inside an element, style 5's cells.
     */
    private void style5Panel(float x, float y, float width, float height, float radius, float alpha) {
        float s = scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y).scale(1 / s);
        float w = width * s;
        float h = height * s;
        int accent = paint.accent(0);
        if (alpha >= 0.99f) {
            float r = Style5HudPanel.radius(theme.style5HudShape(), w, h);
            Style5HudPanel.panel(graphics, theme.style5HudVariant(), 0, 0, w, h, r, r, r, r, paint.fill(), accent,
                alpha * opacity);
        } else {
            Style5HudPanel.cell(graphics, theme.style5HudVariant(), 0, 0, w, h, Math.min(radius * s, 4), paint.fill(),
                accent, opacity);
        }
        graphics.pose().popMatrix();
    }

    void outline(float x, float y, float width, float height, float radius, float alpha) {
        paint.outline(graphics, x, y, width, height, radius, alpha * opacity);
    }

    void control(float x, float y, float width, float height, float radius, float alpha) {
        paint.control(graphics, x, y, width, height, radius, alpha * opacity);
    }

    void text(float size, CharSequence text, float x, float y, int color, float alpha) {
        paint.text(graphics, size, text, x, y, color, alpha * opacity);
    }

    float width(float size, CharSequence text) {
        return paint.width(size, text);
    }

    /**
     * What decides how {@link #width} measures, apart from the text filter: the design the frame is painted in
     * (it picks the font). The same object, the same measure.
     */
    Object measureKey() {
        return paint.look();
    }

    /** The width of a styled text: its parts' advances. */
    float width(float size, Component text) {
        return width(size, text.getString());
    }

    /**
     * A styled text (a scoreboard line, a boss's name, a message) part by part, each in its own
     * colour, or in {@code fallback} where it has none; the pen runs on from part to part.
     */
    void text(float size, Component text, float x, float y, int fallback, float alpha) {
        float[] pen = {x};
        text.visit((style, part) -> {
            TextColor color = style.getColor();
            int argb = color == null ? fallback : fallback & 0xFF000000 | color.getValue() & 0xFFFFFF;
            text(size, part, pen[0], y, argb, alpha);
            pen[0] += paint.drawnWidth(size, part);
            return Optional.empty();
        }, Style.EMPTY);
    }

    /** A length in GUI units in this style's units. */
    static float units(float gui) {
        return gui / scale();
    }

    /** The top of a line of {@code size} centred on {@code centerY}. */
    static float centered(float size, float centerY) {
        return centerY - size * 0.995f / 2.0f;
    }

    /** An icon filling {@code size} units, as the reference's icon glyphs fill their em. */
    void icon(GuiTexture icon, float x, float y, float size, int color, float alpha) {
        float box = size * 1.2f;
        float inset = size * 0.1f;
        Draw.sprite(graphics, icon, x - inset, y - inset, box, box, Argb.fade(paint.ink(color), alpha * opacity));
    }

    /** The colour of an icon: plain, or the accent, still or pulsing, as the HUD's icon choice says. */
    int iconColor(HudIconStyle icons, int plain, long nowMillis) {
        if (icons == null || !icons.colored()) {
            return plain;
        }
        int accent = accent();
        int color = icons.gradient() ? dev.kuruma.api.anim.ColorCycles.accentFade(accent, 8, nowMillis) : accent;
        return plain & 0xFF000000 | color & 0xFFFFFF;
    }

    /** A flat fill (bars, a separator), faded with the element. */
    void fill(float x, float y, float width, float height, float radius, int color) {
        Draw.roundRect(graphics, x, y, width, height, radius, Argb.fade(paint.ink(color), opacity));
    }

    /** An item {@code size} units tall with its top-left at the point, as the reference draws them. */
    void item(ItemStack stack, float x, float y, float size) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(size / 16f, size / 16f);
        graphics.renderItem(stack, 0, 0);
        graphics.pose().popMatrix();
    }

    /** The item highlight's tint under an item placed as {@link #item} places it; call before the item. */
    void highlight(ItemHighlightView highlights, ItemStack stack, float x, float y, float size, long millis) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(size / 16f, size / 16f);
        SlotHighlight.under(graphics, highlights, stack, 0, 0, opacity, millis);
        graphics.pose().popMatrix();
    }

    /** An item's count (11, white) with its right bottom corner at the point, when there is more than one. */
    void count(ItemStack stack, float right, float bottom) {
        if (stack.getCount() > 1) {
            String count = Integer.toString(stack.getCount());
            text(11, count, right - width(11, count), bottom - 11, WHITE, 1);
        }
    }

    /**
     * The reference's durability bar: black under a fill from red through yellow to green by what
     * is left, {@code width} by {@code height}.
     */
    void durability(ItemStack stack, float x, float y, float width, float height) {
        durability(stack, x, y, width, height, 1);
    }

    /** {@link #durability(ItemStack, float, float, float, float)} at {@code alpha}. */
    void durability(ItemStack stack, float x, float y, float width, float height, float alpha) {
        int max = stack.getMaxDamage();
        if (max == 0) {
            return;
        }
        float left = (float) (max - stack.getDamageValue()) / max;
        Draw.rect(graphics, x, y, width, height, Argb.fade(0xFF000000, opacity * alpha));
        if (left > 0) {
            int red;
            int green;
            if (left > 0.5f) {
                red = (int) ((1.0f - (left - 0.5f) * 2.0f) * 255.0f);
                green = 255;
            } else {
                red = 255;
                green = (int) (left * 2.0f * 255.0f);
            }
            Draw.rect(graphics, x, y, left * width, height, Argb.fade(0xFF000000 | red << 16 | green << 8, opacity * alpha));
        }
    }

    /**
     * The reference's list panel: the panel, then (when the header is darkened) the header's own
     * panel on it, and the title centred at 5 from the top. Returns where the rows start.
     */
    float listPanel(float width, float height, String title, boolean header, boolean darken) {
        panel(0, 0, width, height, 8, 1);
        if (!header) {
            return ROW_GAP;
        }
        if (darken) {
            panel(0, 0, width, HEADER, 8, 1);
        }
        text(16, title, (width - width(16, title)) / 2, 5, WHITE, 1);
        return CONTENT_TOP;
    }

    /** A list panel's height for rows of the given heights' sum: header, the rows, the space below. */
    static float listHeight(float rows, boolean header) {
        return header ? HEADER + ROW_GAP + rows + BOTTOM : ROW_GAP + rows + ROW_GAP;
    }





    String trim(String text, float size, float room) {
        if (width(size, text) <= room) {
            return text;
        }
        for (int end = text.length(); end > 0; end--) {
            String cut = text.substring(0, end) + "...";
            if (width(size, cut) <= room) {
                return cut;
            }
        }
        return "";
    }
}
