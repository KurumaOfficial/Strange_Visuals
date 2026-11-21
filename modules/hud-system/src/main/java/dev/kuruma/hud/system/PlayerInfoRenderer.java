package dev.kuruma.hud.system;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The player's readings in the watermark's way; the reference has none (ADR-0026). Each reading
 * is a part as the watermark's: with icons its icon (13) - a gauge for the speed, a server for
 * the ticks, a locator for the position - 3 before its text (13, white), on a panel 26 tall.
 * "Mono" sets them all on one panel 5 apart, with the coloured separators a thin accent line
 * between them (still or flowing); "split" gives each a panel of its own, 5 apart. They run side
 * by side or one under another; the panels can be left out. A part's width eases to its text's at
 * 10 a second, so the panel does not jitter as the numbers change.
 */
final class PlayerInfoRenderer implements HudRenderer<PlayerInfoView> {

    private static final float HEIGHT = 26;
    private static final float SIZE = 13;
    private static final float GAP = 5;
    private static final float ICON = 13;

    private final Look look;
    private float[] widths = new float[3];
    private long last;

    PlayerInfoRenderer(Look look) {
        this.look = look;
    }

    private static GuiTexture icon(PlayerInfoView.Reading reading) {
        return Look.icon(switch (reading) {
            case BPS -> "speed";
            case TPS -> "server";
            case XYZ -> "position";
        });
    }

    private float content(PlayerInfoView view, int i) {
        return (view.icons().visible() ? ICON + 3 : 0) + Look.width(SIZE, view.text(i));
    }

    private static boolean vertical(PlayerInfoView view) {
        return view.layout() == PlayerInfoView.Layout.VERTICAL;
    }

    private static boolean mono(PlayerInfoView view) {
        return view.style() == PlayerInfoView.Style.MONO;
    }

    @Override
    public void measure(PlayerInfoView view, HudBox box) {
        int count = view.size();
        if (count == 0) {
            box.size(0, 0);
            return;
        }
        if (widths.length < count) {
            widths = java.util.Arrays.copyOf(widths, count * 2);
        }
        long now = System.nanoTime();
        float seconds = last == 0 ? 1 : Math.min(1, (now - last) / 1e9f);
        last = now;
        float factor = 1 - (float) Math.exp(-10 * seconds);
        float across = 0;
        float down = 0;
        boolean mono = mono(view);
        boolean vertical = vertical(view);
        for (int i = 0; i < count; i++) {
            float target = content(view, i);
            widths[i] = widths[i] == 0 ? target : widths[i] + (target - widths[i]) * factor;
            if (Math.abs(target - widths[i]) < 0.5f) {
                widths[i] = target;
            }
            float part = GAP + widths[i] + GAP;
            if (vertical) {
                across = Math.max(across, part);
                down += (i == 0 ? 0 : mono ? 0 : GAP) + HEIGHT;
            } else {
                across += (i == 0 ? 0 : mono ? -GAP : GAP) + part;
                down = HEIGHT;
            }
        }
        Look.size(box, across, down);
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerInfoView view, HudBox box) {
        int count = view.size();
        if (count == 0) {
            return;
        }
        look.begin(graphics, box);
        long now = System.currentTimeMillis();
        boolean mono = mono(view);
        boolean vertical = vertical(view);
        float boxWidth = box.width() / Look.scale();
        float boxHeight = box.height() / Look.scale();
        if (mono && view.showBackground()) {
            look.panel(0, 0, boxWidth, boxHeight, 8, 1);
        }
        float x = 0;
        float y = 0;
        for (int i = 0; i < count; i++) {
            float part = GAP + widths[i] + GAP;
            float panelWidth = vertical && mono ? boxWidth : part;
            if (mono && i > 0 && view.coloredSeparators()) {
                int accent = view.separatorGradient()
                    ? dev.kuruma.api.anim.ColorCycles.accentFade(look.theme.accent(), i * 30, now)
                    : look.theme.accent();
                if (vertical) {
                    look.fill(7, y - 0.5f, boxWidth - 14, 1, 0.5f, accent | 0xFF000000);
                } else {
                    look.fill(x + GAP / 2 - 0.5f, 7, 1, HEIGHT - 14, 0.5f, accent | 0xFF000000);
                }
            }
            if (!mono && view.showBackground()) {
                look.panel(x, y, panelWidth, HEIGHT, 8, 1);
            }
            float contentX = x + GAP;
            float textY = 6.5f - 1 + y;
            if (view.icons().visible()) {
                look.icon(icon(view.reading(i)), contentX, textY + 0.5f, ICON, look.iconColor(view.icons(), Look.WHITE, now), 1);
                contentX += ICON + 3;
            }
            look.text(SIZE, view.text(i), contentX, textY, Look.WHITE, 1);
            if (vertical) {
                y += HEIGHT + (mono ? 0 : GAP);
            } else {
                x += part + (mono ? 0 : GAP) - (mono ? GAP : 0);
            }
        }
        look.end();
    }
}
