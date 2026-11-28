package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.DirectionView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The facing card of every layout (ADR-0229): the compass name in the accent and the angle with
 * the world axis in the description colour, in one panel of the layout's design.
 */
public final class DirectionCard implements HudRenderer<DirectionView> {

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public DirectionCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    @Override
    public void measure(DirectionView view, HudBox box) {
        paint.resolve();
        String heading = view.heading();
        float inner = paint.width(view.detail());
        if (!heading.isEmpty()) {
            inner += paint.width(heading) + InfoPaint.GAP;
        }
        box.size(inner + InfoPaint.PAD_X * 2, paint.lineHeight() + InfoPaint.PAD_Y * 2);
    }

    @Override
    public void draw(GuiGraphics graphics, DirectionView view, HudBox box) {
        paint.resolve();
        float alpha = box.opacity();
        paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
        float x = box.x() + InfoPaint.PAD_X;
        float y = box.y() + InfoPaint.PAD_Y;
        String heading = view.heading();
        if (!heading.isEmpty()) {
            paint.text(graphics, heading, x, y, paint.accent(), alpha);
            x += paint.width(heading) + InfoPaint.GAP;
        }
        paint.text(graphics, view.detail(), x, y, paint.description(), alpha);
    }
}
