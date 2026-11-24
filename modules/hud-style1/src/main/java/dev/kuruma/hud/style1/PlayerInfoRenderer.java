package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;

/**
 * The reference's PlayerInfo: the readings at the bottom of the screen, side by side (one panel
 * with thin separators, or a panel each, wrapping past 300 units) or stacked. The row lifts above
 * the chat input when it opens; the stack fades out instead.
 */
final class PlayerInfoRenderer implements HudRenderer<PlayerInfoView> {

    private static final float SIZE = 15;
    private static final float PADDING = 5;
    private static final float LINE = 16;
    private static final float WRAP = 300;
    private static final float SEPARATOR_GAP = 10;
    private static final float PANEL_GAP = 4;
    private static final float ROW_GAP = 4;
    private static final GuiTexture[] ICONS = {
        GuiTexture.classpath("/assets/kuruma/textures/hud/bps.png"),
        GuiTexture.classpath("/assets/kuruma/textures/hud/tps.png"),
        GuiTexture.classpath("/assets/kuruma/textures/hud/xyz.png"),
    };

    private final ClientTheme theme;
    private final float[] widths = new float[PlayerInfoView.Reading.values().length];
    private long lastFrame;
    private float shown = 1;

    PlayerInfoRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static boolean chatOpen() {
        return Minecraft.getInstance().screen instanceof ChatScreen;
    }

    private static float iconSpace(PlayerInfoView view) {
        return view.icons().visible() ? 10 : 0;
    }

    private static float targetWidth(PlayerInfoView view, int index) {
        return iconSpace(view) + HudKit.width(SIZE, view.text(index));
    }

    private float width(PlayerInfoView view, int index) {
        return widths[view.reading(index).ordinal()];
    }

    /** Rows of reading indices, each at most {@link #WRAP} wide with {@code gap} between readings. */
    private List<List<Integer>> rows(PlayerInfoView view, float gap) {
        List<List<Integer>> rows = new ArrayList<>();
        List<Integer> row = new ArrayList<>();
        float used = 0;
        for (int i = 0; i < view.size(); i++) {
            float full = width(view, i) + PADDING * 2;
            float needed = full + (row.isEmpty() ? 0 : gap);
            if (!row.isEmpty() && used + needed > WRAP) {
                rows.add(row);
                row = new ArrayList<>();
                used = 0;
                needed = full;
            }
            row.add(i);
            used += needed;
        }
        if (!row.isEmpty()) {
            rows.add(row);
        }
        return rows;
    }

    private float verticalGap(PlayerInfoView view) {
        return view.showBackground() && view.style() == PlayerInfoView.Style.MONO ? -6 : 2;
    }

    @Override
    public void measure(PlayerInfoView view, HudBox box) {
        long now = System.nanoTime();
        float frameTicks = lastFrame == 0 ? 20 : Math.min(20, (now - lastFrame) / 50_000_000f);
        float step = 1 - (float) Math.pow(0.125, frameTicks);
        for (int i = 0; i < view.size(); i++) {
            int slot = view.reading(i).ordinal();
            widths[slot] += (targetWidth(view, i) - widths[slot]) * step;
        }
        float frameMillis = lastFrame == 0 ? 0 : (now - lastFrame) / 1_000_000f;
        lastFrame = now;
        int screenHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        int lift = chatOpen() ? -13 : 0;
        int count = view.size();
        if (view.layout() == PlayerInfoView.Layout.VERTICAL) {
            float target = chatOpen() ? 0 : 1;
            shown = target > shown ? Math.min(1, shown + frameMillis / 250) : Math.max(0, shown - frameMillis / 250);
            float gap = verticalGap(view);
            float height = count * LINE + (count - 1) * gap;
            float widest = 0;
            for (int i = 0; i < count; i++) {
                widest = Math.max(widest, width(view, i));
            }
            box.size(widest + PADDING * 2, height);
            box.pinY((int) (screenHeight + lift - height - 5));
            return;
        }
        shown = 1;
        float gap = view.style() == PlayerInfoView.Style.SPLIT ? PANEL_GAP : SEPARATOR_GAP;
        List<List<Integer>> rows = rows(view, gap);
        float widest = 0;
        for (List<Integer> row : rows) {
            float rowWidth = PADDING * 2;
            for (int k = 0; k < row.size(); k++) {
                rowWidth += width(view, row.get(k)) + (k > 0 ? gap : 0);
                if (view.style() == PlayerInfoView.Style.SPLIT && k > 0) {
                    rowWidth += PADDING * 2;
                }
            }
            widest = Math.max(widest, rowWidth);
        }
        box.size(widest, rows.size() * LINE + (rows.size() - 1) * ROW_GAP);
        box.pinY(screenHeight + lift - 24);
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerInfoView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        float eased = 1 - (1 - shown) * (1 - shown);
        float opacity = box.opacity() * eased;
        if (opacity < 0.01f) {
            return;
        }
        float x = box.x();
        float y = box.y();
        if (view.layout() == PlayerInfoView.Layout.VERTICAL) {
            float gap = verticalGap(view);
            boolean split = view.style() == PlayerInfoView.Style.SPLIT;
            if (!split && view.showBackground()) {
                panel(graphics, x, y, box.width(), box.height(), opacity);
            }
            for (int i = 0; i < view.size(); i++) {
                if (split && view.showBackground()) {
                    panel(graphics, x, y, width(view, i) + PADDING * 2, LINE, opacity);
                }
                reading(graphics, view, i, x + PADDING, y, opacity, now);
                y += LINE + gap;
            }
            return;
        }
        if (view.style() == PlayerInfoView.Style.SPLIT) {
            for (List<Integer> row : rows(view, PANEL_GAP)) {
                float cursor = x;
                for (int index : row) {
                    float full = width(view, index) + PADDING * 2;
                    if (view.showBackground()) {
                        panel(graphics, cursor, y, full, LINE, opacity);
                    }
                    reading(graphics, view, index, cursor + PADDING, y, opacity, now);
                    cursor += full + PANEL_GAP;
                }
                y += LINE + ROW_GAP;
            }
            return;
        }
        int separator;
        if (!view.coloredSeparators()) {
            separator = Style1Palette.outline(0.75f, 0.5f);
        } else if (view.separatorGradient()) {
            separator = HudKit.fade(Style1Palette.accent(theme), now, 8);
        } else {
            separator = Style1Palette.accent(theme);
        }
        for (List<Integer> row : rows(view, SEPARATOR_GAP)) {
            float content = 0;
            for (int k = 0; k < row.size(); k++) {
                content += width(view, row.get(k)) + (k > 0 ? SEPARATOR_GAP : 0);
            }
            if (content <= 0) {
                continue;
            }
            if (view.showBackground()) {
                panel(graphics, x, y, content + PADDING * 2, LINE, opacity);
            }
            float cursor = x + PADDING;
            for (int k = 0; k < row.size(); k++) {
                int index = row.get(k);
                reading(graphics, view, index, cursor, y, opacity, now);
                cursor += width(view, index);
                if (k < row.size() - 1) {
                    Draw.rect(graphics, cursor + SEPARATOR_GAP / 2, y + 4, 0.5f, LINE - 8, Argb.fade(separator, opacity));
                    cursor += SEPARATOR_GAP;
                }
            }
            y += LINE + ROW_GAP;
        }
    }

    private static void panel(GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        HudKit.panel(graphics, x, y, width, height, 3, 3, 3, 3, Style1Palette.rect(0.7f), opacity);
    }

    private void reading(GuiGraphics graphics, PlayerInfoView view, int index, float x, float y, float opacity, long now) {
        float offset = iconSpace(view);
        if (view.icons().visible()) {
            Draw.sprite(graphics, ICONS[view.reading(index).ordinal()], x - 1, y + 4, 8, 8,
                Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
        }
        HudKit.text(graphics, SIZE, view.text(index), x + offset, y + 6.5f, Argb.fade(Style1Palette.text(1), opacity));
    }
}
