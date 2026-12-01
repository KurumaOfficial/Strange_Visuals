package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.GraphView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The line graph of every layout (ADR-0230): the name and the latest reading over a plot with one
 * column per reading, each column joined to the next so the line has no gaps. The panel, the text
 * and the accent come from the layout's design.
 */
public final class GraphCard implements HudRenderer<GraphView> {

    private static final float NAME_GAP = 3;
    /** The width of one reading in GUI pixels. */
    private static final int COLUMN = 1;
    private static final int MIN_WIDTH = 60;

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public GraphCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    @Override
    public void measure(GraphView view, HudBox box) {
        paint.resolve();
        float plot = Math.max(view.capacity() * COLUMN, MIN_WIDTH);
        box.size(plot + InfoPaint.PAD_X * 2,
            paint.lineHeight() + NAME_GAP + view.plotHeight() + InfoPaint.PAD_Y * 2);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, GraphView view, HudBox box) {
        paint.resolve();
        float alpha = box.opacity();
        paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
        float x = box.x() + InfoPaint.PAD_X;
        float y = box.y() + InfoPaint.PAD_Y;
        paint.text(graphics, view.label(), x, y, paint.description(), alpha);
        String value = view.value();
        paint.text(graphics, value, box.x() + box.width() - InfoPaint.PAD_X - paint.width(value), y,
            paint.text(), alpha);
        int plotTop = Math.round(y + paint.lineHeight() + NAME_GAP);
        int plotHeight = view.plotHeight();
        int left = Math.round(x);
        int count = view.count();
        int line = Argb.fade(paint.accent(), alpha);
        // The newest reading sits at the right edge, so a short history grows in from the right.
        int first = left + Math.max(view.capacity() * COLUMN, MIN_WIDTH) - count * COLUMN;
        int previous = -1;
        for (int i = 0; i < count; i++) {
            int top = plotTop + Math.round((1 - view.level(i)) * (plotHeight - 1));
            int from = previous < 0 ? top : Math.min(top, previous);
            int to = previous < 0 ? top : Math.max(top, previous);
            int column = first + i * COLUMN;
            graphics.fill(column, from, column + COLUMN, to + 1, line);
            previous = top;
        }
    }
}
