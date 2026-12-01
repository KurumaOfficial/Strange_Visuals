package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.IndicatorView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The effect timers of every layout (ADR-0230): for each effect its name on the left and the time
 * left on the right, with a thin bar of what remains in the effect's own colour under the line. One
 * panel of the layout's design holds the lines.
 */
public final class IndicatorCard implements HudRenderer<IndicatorView> {

    private static final float BAR_HEIGHT = 2;
    private static final float BAR_GAP = 1;
    private static final float ROW_GAP = 3;
    private static final float MIN_WIDTH = 90;

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public IndicatorCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    private float row() {
        return paint.lineHeight() + BAR_GAP + BAR_HEIGHT + ROW_GAP;
    }

    @Override
    public void measure(IndicatorView view, HudBox box) {
        paint.resolve();
        int rows = view.size();
        float labels = 0;
        float values = 0;
        for (int i = 0; i < rows; i++) {
            labels = Math.max(labels, paint.width(view.label(i)));
            values = Math.max(values, paint.width(view.value(i)));
        }
        float width = rows == 0 ? MIN_WIDTH : Math.max(MIN_WIDTH, labels + InfoPaint.GAP + values + InfoPaint.PAD_X * 2);
        float height = Math.max(rows, 1) * row() - ROW_GAP + InfoPaint.PAD_Y * 2;
        box.size(width, height);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, IndicatorView view, HudBox box) {
        paint.resolve();
        float alpha = box.opacity();
        paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
        float inner = box.width() - InfoPaint.PAD_X * 2;
        float y = box.y() + InfoPaint.PAD_Y;
        for (int i = 0; i < view.size(); i++) {
            String value = view.value(i);
            paint.text(graphics, view.label(i), box.x() + InfoPaint.PAD_X, y, paint.text(), alpha);
            paint.text(graphics, value, box.x() + box.width() - InfoPaint.PAD_X - paint.width(value), y,
                paint.description(), alpha);
            float barY = y + paint.lineHeight() + BAR_GAP;
            paint.fill(graphics, box.x() + InfoPaint.PAD_X, barY, inner, BAR_HEIGHT, Argb.fade(paint.description(), 0.25f), alpha);
            paint.fill(graphics, box.x() + InfoPaint.PAD_X, barY, inner * view.progress(i), BAR_HEIGHT, view.tint(i), alpha);
            y += row();
        }
    }
}
