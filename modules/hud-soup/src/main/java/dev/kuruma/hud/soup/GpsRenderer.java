package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's GPS: a glowing arrow turning towards the waypoint - hanging below a point above
 * the crosshair, or circling the crosshair - and a location marker over the waypoint itself, both
 * fading from the accent to a darker half-clear shade, with the distance where chosen. The distance
 * is centred by the width of the font it is drawn in.
 */
final class GpsRenderer implements HudRenderer<GpsView> {

    private static final GuiTexture FILL = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/arrow_fill.png");
    private static final GuiTexture OUTLINE = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/arrow_outline.png");
    private static final GuiTexture MARKER = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/loc.png");
    private static final float TEXT_SIZE = 15;
    private static final float MARGIN = 100;

    private final ClientTheme theme;

    GpsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(GpsView view, HudBox box) {
        box.size(0, 0);
        box.pin(0, 0);
    }

    /** The reference's {@code multDark}: each channel times {@code factor}, rounded. */
    private static int dark(int argb, float factor) {
        return argb & 0xFF000000 | Math.round((argb >> 16 & 0xFF) * factor) << 16
            | Math.round((argb >> 8 & 0xFF) * factor) << 8 | Math.round((argb & 0xFF) * factor);
    }

    @Override
    public void draw(GuiGraphics graphics, GpsView view, HudBox box) {
        if (!view.active()) {
            return;
        }
        var window = Minecraft.getInstance().getWindow();
        float middleW = window.getGuiScaledWidth() / 2f;
        float middleH = window.getGuiScaledHeight() / 2f;
        float opacity = box.opacity();
        int top = dev.kuruma.render.Argb.fade(theme.accent() | 0xFF000000, opacity);
        int bottom = dev.kuruma.api.anim.ColorCycles.fade(dark(top, 0.4f), 0.5f);
        String distance = String.format(Locale.ROOT, "%.1fm", view.distance());
        int textColor = dev.kuruma.render.Argb.fade(view.distanceColor(), opacity);
        if (view.arrowShown()) {
            float size = view.arrowSize();
            boolean point = view.anchor() == GpsView.Anchor.POINT;
            float anchorX = middleW;
            float anchorY = point ? middleH / 2f : middleH;
            float posY = point ? anchorY : anchorY - view.radius();
            graphics.pose().pushMatrix();
            graphics.pose().translate(anchorX, anchorY);
            graphics.pose().rotate((float) Math.toRadians(view.arrowAngle()));
            graphics.pose().translate(-anchorX, -anchorY);
            Draw.gradientSprite(graphics, view.outlineArrow() ? OUTLINE : FILL, anchorX - size / 2f, posY, size, size, top, bottom, true);
            boolean onArrow = view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.ARROW;
            float textX = anchorX - HudKit.boldWidth(TEXT_SIZE, distance) / 2f;
            if (onArrow && (!point || view.textPlace() != GpsView.TextPlace.BOTTOM)) {
                float textY = point && view.textPlace() == GpsView.TextPlace.ABOVE ? posY - 10 : posY + size + 4;
                HudKit.boldText(graphics, TEXT_SIZE, distance, textX, textY, textColor);
            }
            graphics.pose().popMatrix();
            if (onArrow && point && view.textPlace() == GpsView.TextPlace.BOTTOM) {
                HudKit.boldText(graphics, TEXT_SIZE, distance, textX, posY + size + 4, textColor);
            }
        }
        float x = view.markerX();
        float y = view.markerY();
        if (view.markerShown() && !Float.isNaN(x) && x >= -MARGIN && x <= window.getGuiScaledWidth() + MARGIN
            && y >= -MARGIN && y <= window.getGuiScaledHeight() + MARGIN) {
            float size = view.markerSize();
            Draw.gradientSprite(graphics, MARKER, x - size / 2f, y, size, size, top, bottom, true);
            if (view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.LOCATION_ICON) {
                HudKit.boldText(graphics, TEXT_SIZE, distance, x - HudKit.boldWidth(TEXT_SIZE, distance) / 2f, y + size + 4, textColor);
            }
        }
    }
}
