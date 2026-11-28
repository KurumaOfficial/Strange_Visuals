package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.MetricsView;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The readings list of every layout (ADR-0229): labels in the description colour down the left,
 * values in the text colour (or the reading's own tint) down the right, in one panel of the
 * layout's design. It grows to the left when the user keeps it on the right half of the screen.
 */
public final class MetricsCard implements HudRenderer<MetricsView> {

    private static final float ROW_GAP = 1;
    /** What an empty card measures while the HUD is edited, so it can still be grabbed. */
    private static final float EMPTY_WIDTH = 60;

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public MetricsCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    @Override
    public void measure(MetricsView view, HudBox box) {
        paint.resolve();
        int rows = view.size();
        float labels = 0;
        float values = 0;
        for (int i = 0; i < rows; i++) {
            labels = Math.max(labels, paint.width(view.label(i)));
            values = Math.max(values, paint.width(view.value(i)));
        }
        float line = paint.lineHeight();
        float width = rows == 0 ? EMPTY_WIDTH : labels + InfoPaint.GAP + values + InfoPaint.PAD_X * 2;
        float height = Math.max(rows, 1) * line + Math.max(rows - 1, 0) * ROW_GAP + InfoPaint.PAD_Y * 2;
        box.size(width, height);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, MetricsView view, HudBox box) {
        paint.resolve();
        float alpha = box.opacity();
        paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
        float line = paint.lineHeight();
        float right = box.x() + box.width() - InfoPaint.PAD_X;
        float y = box.y() + InfoPaint.PAD_Y;
        for (int i = 0; i < view.size(); i++) {
            String value = view.value(i);
            int tint = view.tint(i);
            paint.text(graphics, view.label(i), box.x() + InfoPaint.PAD_X, y, paint.description(), alpha);
            paint.text(graphics, value, right - paint.width(value), y, tint == 0 ? paint.text() : tint | 0xFF000000, alpha);
            y += line + ROW_GAP;
        }
    }
}
