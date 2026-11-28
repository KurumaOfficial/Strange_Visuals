package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Style6Effects;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's theme picker over its main menu ({@code ThemeOverlay}): a panel 251 by 158, radius 8, in
 * the middle, with a title and close cross, a wrapped note, the six backgrounds as previews 110.5 by
 * 21.5 in two columns, each with a check that turns green when chosen, the active name and a reset.
 * It opens over 0.18 s and closes over 0.15 s (out-quad); a click outside the panel closes it.
 *
 * <p>Departure: the reference fades the panel as one layer; here each part fades with it, which
 * differs only where parts overlap, and only while it fades.
 */
final class Style6ThemePicker {

    private static final float WIDTH = 251;
    private static final float HEIGHT = 158;
    private static final float CONTENT = 227;
    private static final int PANEL = 0xFF191921;
    private static final int TILE_VEIL = 0xFF22222C;
    private static final int GREEN = 0xFF57D76A;
    private static final int CHECK_IDLE = 0xFF262631;
    private static final Style6Background[] ORDER = Style6Background.values();
    /** How long the shine takes to run over a preview, ms. */
    private static final long SHINE_MILLIS = 700;

    private final UnitScreen screen;
    private final Supplier<Style6Background> chosen;
    private final Consumer<Style6Background> choose;
    private final Tween shown = new Tween(0);
    private final Style6Kit.Hover close = new Style6Kit.Hover();
    private final Style6Kit.Hover reset = new Style6Kit.Hover();
    private final Style6Kit.Hover[] tiles = new Style6Kit.Hover[ORDER.length];
    private final Style6Kit.Hover[] checks = new Style6Kit.Hover[ORDER.length];
    /** When the pointer came onto each preview: the shine runs over it from then on. */
    private final long[] shineFrom = new long[ORDER.length];
    private final boolean[] over = new boolean[ORDER.length];
    private final float[][] tileBoxes = new float[ORDER.length][4];
    private final float[] closeBox = new float[4];
    private final float[] resetBox = new float[4];
    private final List<String> lines = new ArrayList<>();
    private String wrapped;
    private boolean open;
    private float left;
    private float top;
    private String title = "";
    private String active = "";
    private String restore = "";

    Style6ThemePicker(UnitScreen screen, Supplier<Style6Background> chosen, Consumer<Style6Background> choose) {
        this.screen = screen;
        this.chosen = chosen;
        this.choose = choose;
        for (int i = 0; i < ORDER.length; i++) {
            tiles[i] = new Style6Kit.Hover();
            checks[i] = new Style6Kit.Hover();
        }
    }

    /** The texts in the player's language; {@code note} is wrapped again only when it changes. */
    void texts(String title, String note, String active, String restore) {
        this.title = title;
        this.active = active;
        this.restore = restore;
        if (!note.equals(wrapped)) {
            wrapped = note;
            wrap(note);
        }
    }

    void open(long now) {
        open = true;
        shown.set(0).to(1, 0.18000001641527136, Tween.OUT_QUAD, now);
    }

    void close(long now) {
        if (open) {
            open = false;
            shown.to(0, 0.15000007549922142, Tween.OUT_QUAD, now);
        }
    }

    boolean isOpen() {
        return open;
    }

    /** Whether any of the picker still shows. */
    boolean visible(long now) {
        return open || shown.value(now) > 0.010000000058677983;
    }

    float progress(long now) {
        return Math.max(0, Math.min(1, shown.value(now)));
    }

    void draw(GuiGraphics graphics, float wide, float high, long now) {
        float alpha = progress(now);
        left = wide / 2 - WIDTH / 2;
        top = high / 2 - HEIGHT / 2;
        Draw.roundRect(graphics, left, top, WIDTH, HEIGHT, 8, Style6Kit.fade(PANEL, alpha));
        float x = left + 12;
        float iconHeight = Style6Kit.height(Style6Kit.face(Style6Kit.THEMES), 12);
        float titleHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 10);
        float row = Math.max(iconHeight, titleHeight);
        float y = top + 12;
        float iconWidth = Style6Kit.width(Style6Kit.face(Style6Kit.THEMES), 12, Style6Kit.THEMES);
        Style6Kit.glyph(graphics, 12, Style6Kit.THEMES, x, y + (row - iconHeight) / 2, Style6Kit.fade(Style6Kit.DIM, alpha));
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 10, title, x + iconWidth + 6, y + (row - titleHeight) / 2,
            Style6Kit.fade(Style6Kit.WHITE, alpha));
        drawClose(graphics, x, y, row, alpha, now);
        float noteHeight = drawNote(graphics, x, y + row + 4, alpha);
        float grid = top + 12 + row + 4 + noteHeight + 12;
        drawTiles(graphics, x, grid, alpha, now);
        drawFooter(graphics, x, grid + 76.5f + 12, alpha, now);
    }

    private void drawClose(GuiGraphics graphics, float x, float y, float row, float alpha, long now) {
        float w = Style6Kit.width(FontFamily.STYLE6_ICONS, 8, Style6Kit.PLUS);
        float h = Style6Kit.height(FontFamily.STYLE6_ICONS, 8);
        float cx = x + CONTENT - w;
        float cy = y + (row - h) / 2;
        set(closeBox, cx - 2, cy - 2, w + 4, h + 4);
        boolean hovered = open && screen.over(closeBox[0], closeBox[1], closeBox[2], closeBox[3]);
        float hover = close.update(hovered, now);
        if (hovered) {
            screen.point();
        }
        Style6Kit.cross(graphics, cx + w / 2, cy + h / 2, h, Style6Kit.fade(Style6Kit.mix(Style6Kit.DIM, Style6Kit.WHITE, hover), alpha));
    }

    private float drawNote(GuiGraphics graphics, float x, float y, float alpha) {
        float line = Style6Kit.height(FontFamily.SF_PRO_REGULAR, 8);
        float at = y;
        for (String text : lines) {
            Style6Kit.text(graphics, FontFamily.SF_PRO_REGULAR, 8, text, x, at, Style6Kit.fade(Style6Kit.DIM, alpha));
            at += line + 1;
        }
        return lines.isEmpty() ? 0 : lines.size() * line + (lines.size() - 1);
    }

    private void drawTiles(GuiGraphics graphics, float x, float grid, float alpha, long now) {
        Style6Background current = chosen.get();
        float nameHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 8);
        for (int i = 0; i < ORDER.length; i++) {
            float tx = Math.round(x + i % 2 * 116.5f);
            float ty = Math.round(grid + i / 2 * 27.5f);
            float tw = Math.round(110.5f);
            float th = Math.round(21.5f);
            set(tileBoxes[i], tx, ty, tw, th);
            boolean hovered = open && screen.over(tx, ty, tw, th);
            float hover = tiles[i].update(hovered, now);
            if (hovered) {
                screen.point();
            }
            Draw.roundSprite(graphics, ORDER[i].preview(), tx, ty, tw, th, 8, Style6Kit.fade(Style6Kit.WHITE, alpha));
            float veil = 0.9f + (0.6f - 0.9f) * hover;
            Draw.roundRect(graphics, tx - 0.5f, ty - 0.5f, tw + 1, th + 1, 8, Style6Kit.fade(Style6Kit.at(TILE_VEIL, veil), alpha));
            if (hovered && !over[i]) {
                shineFrom[i] = now;
            }
            over[i] = hovered;
            float travel = (now - shineFrom[i]) / (float) SHINE_MILLIS;
            if (shineFrom[i] != 0 && travel > 0 && travel < 1) {
                // The reference's hero-image shine over the preview and its border-shine along the edge.
                Style6Effects.shine(graphics, tx, ty, tw, th, 8, 0, travel, Style6Kit.fade(Style6Kit.at(Style6Kit.WHITE, 0.12f), alpha));
                Style6Effects.shine(graphics, tx, ty, tw, th, 8, 1, travel, Style6Kit.fade(Style6Kit.at(Style6Kit.WHITE, 0.5f), alpha));
            }
            Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 8, ORDER[i].label(), tx + 6, Math.round(ty + (th - nameHeight) / 2),
                Style6Kit.fade(Style6Kit.WHITE, alpha));
            float picked = checks[i].update(ORDER[i] == current, now);
            float cx = Math.round(tx + tw - 6 - 8);
            float cy = Math.round(ty + (th - 8) / 2);
            Draw.roundRect(graphics, cx, cy, 8, 8, 8,
                Style6Kit.fade(Style6Kit.mix(TILE_VEIL, Style6Kit.at(GREEN, 0.2f), picked), alpha));
            Draw.roundRect(graphics, cx + 1.5f, cy + 1.5f, 5, 5, 5,
                Style6Kit.fade(Style6Kit.mix(CHECK_IDLE, GREEN, picked), alpha));
        }
    }

    private void drawFooter(GuiGraphics graphics, float x, float y, float alpha, long now) {
        float small = Style6Kit.height(FontFamily.SF_PRO_REGULAR, 6);
        float textTop = y + (16 - small) / 2;
        float label = Style6Kit.width(FontFamily.SF_PRO_REGULAR, 6, active);
        Style6Kit.text(graphics, FontFamily.SF_PRO_REGULAR, 6, active, x, textTop, Style6Kit.fade(Style6Kit.DIM, alpha));
        Style6Kit.text(graphics, FontFamily.SF_PRO_REGULAR, 6, chosen.get().label(), x + label, textTop,
            Style6Kit.fade(Style6Kit.LIGHT, alpha));
        float iconWidth = Style6Kit.width(Style6Kit.face(Style6Kit.VANILLA), 8, Style6Kit.VANILLA);
        float width = iconWidth + 4 + Style6Kit.width(FontFamily.SF_PRO_REGULAR, 6, restore);
        set(resetBox, x + CONTENT - width, y, width, 16);
        boolean hovered = open && screen.over(resetBox[0], resetBox[1], resetBox[2], resetBox[3]);
        float hover = reset.update(hovered, now);
        if (hovered) {
            screen.point();
        }
        int ink = Style6Kit.fade(Style6Kit.mix(Style6Kit.DIM, Style6Kit.LIGHT, hover), alpha);
        Style6Kit.glyph(graphics, 8, Style6Kit.VANILLA, resetBox[0], y + (16 - Style6Kit.height(Style6Kit.face(Style6Kit.VANILLA), 8)) / 2, ink);
        Style6Kit.text(graphics, FontFamily.SF_PRO_REGULAR, 6, restore, resetBox[0] + iconWidth + 4, textTop, ink);
    }

    /** Handles a click while the picker is open; every click is taken. */
    void click(float x, float y, long now) {
        if (inside(closeBox, x, y)) {
            close(now);
            return;
        }
        for (int i = 0; i < ORDER.length; i++) {
            if (inside(tileBoxes[i], x, y)) {
                choose.accept(ORDER[i]);
                return;
            }
        }
        if (inside(resetBox, x, y)) {
            choose.accept(Style6Background.DEFAULT);
        } else if (!(x >= left && y >= top && x <= left + WIDTH && y <= top + HEIGHT)) {
            close(now);
        }
    }

    private static boolean inside(float[] box, float x, float y) {
        return x >= box[0] && y >= box[1] && x <= box[0] + box[2] && y <= box[1] + box[3];
    }

    private static void set(float[] box, float x, float y, float w, float h) {
        box[0] = x;
        box[1] = y;
        box[2] = w;
        box[3] = h;
    }

    /** The reference's wrap: words joined while the line fits {@value #CONTENT} units, a word never split. */
    private void wrap(String note) {
        lines.clear();
        StringBuilder line = new StringBuilder();
        for (String word : note.split(" ")) {
            String joined = line.isEmpty() ? word : line + " " + word;
            if (Style6Kit.width(FontFamily.SF_PRO_REGULAR, 8, joined) > CONTENT && !line.isEmpty()) {
                lines.add(line.toString());
                line.setLength(0);
                line.append(word);
            } else {
                line.setLength(0);
                line.append(joined);
            }
        }
        if (!line.isEmpty()) {
            lines.add(line.toString());
        }
    }
}
