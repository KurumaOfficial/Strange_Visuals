package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.GraphView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's line graph (ADR-0437): the reference's "Graph" as the bare line alone - no panel, no name, no reading - one
 * column to a reading, each column joined to the next, in the colour of the HUD text for the height it stands at. The
 * first ten columns fade in from nothing and the last ten fade out to it, so the line has soft ends; the newest reading
 * sits at the right edge and a short history grows in from the right.
 *
 * <p>The name and the latest reading ({@code label}, {@code value}) are not drawn: the reference's graph has neither
 * (a residual of the parity gate).
 */
final class Style9GraphRenderer implements HudRenderer<GraphView> {

    /** How many columns at either end fade. */
    static final int FADE = 10;

    private final Style9Text text;

    Style9GraphRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    /** How much of its colour column {@code position} of {@code width} keeps, 0 to 1. */
    static float ends(int position, int width) {
        if (position <= FADE) {
            return Math.max(0, position / (float) FADE);
        }
        if (position >= width - FADE) {
            return Math.max(0, 1 - (position - width + FADE) / (float) FADE);
        }
        return 1;
    }

    @Override
    public void measure(GraphView view, HudBox box) {
        box.size(Math.max(view.capacity(), 2), Math.max(view.plotHeight(), 2));
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, GraphView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        int width = Math.max(view.capacity(), 2);
        int plotHeight = Math.max(view.plotHeight(), 2);
        int plotTop = Math.round(box.y());
        int left = Math.round(box.x());
        int count = view.count();
        int first = width - count;
        int previous = -1;
        for (int i = 0; i < count; i++) {
            int top = plotTop + Math.round((1 - view.level(i)) * (plotHeight - 1));
            int from = previous < 0 ? top : Math.min(top, previous);
            int to = previous < 0 ? top : Math.max(top, previous);
            int column = left + first + i;
            float keep = ends(first + i, width);
            if (keep > 0) {
                graphics.fill(column, from, column + 1, to + 1, Argb.fade(text.line(now, top - box.y()), keep * box.opacity()));
            }
            previous = top;
        }
    }
}
