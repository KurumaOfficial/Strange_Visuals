package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The way to a waypoint in this style, which Strange Legacy's HUD did not draw (ADR-0026): the arrow
 * turning towards it - below a point above the crosshair, or circling the crosshair - and the marker
 * over the waypoint - solid glyphs drawn for this style like its other icons - both in its accent
 * fading to a darker half-clear shade, blended over the scene as the style's icons are; the distance sits on a small client rect in the style's font, where the
 * element puts it. Every GPS setting works here as in the other styles.
 */
final class GpsRenderer implements HudRenderer<GpsView> {

    private static final String DIR = "/assets/kuruma/textures/hud/strange_legacy/gps/";
    private static final GuiTexture FILL = GuiTexture.classpath(DIR + "arrow_fill.png");
    private static final GuiTexture OUTLINE = GuiTexture.classpath(DIR + "arrow_outline.png");
    private static final GuiTexture MARKER = GuiTexture.classpath(DIR + "pin.png");
    private static final int SIZE = 5;
    private static final float PILL_HEIGHT = 11;
    private static final float PILL_PAD = 4;
    private static final float MARGIN = 100;

    private final Kit kit;

    GpsRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(GpsView view, HudBox box) {
        box.size(0, 0);
        box.pin(0, 0);
    }

    /** Each channel times {@code factor}, as the other styles darken the arrow's lower end. */
    private static int dark(int argb, float factor) {
        return argb & 0xFF000000 | Math.round((argb >> 16 & 0xFF) * factor) << 16
            | Math.round((argb >> 8 & 0xFF) * factor) << 8 | Math.round((argb & 0xFF) * factor);
    }

    @Override
    public void draw(GuiGraphics graphics, GpsView view, HudBox box) {
        if (!view.active()) {
            return;
        }
        kit.update();
        var window = Minecraft.getInstance().getWindow();
        float middleW = window.getGuiScaledWidth() / 2f;
        float middleH = window.getGuiScaledHeight() / 2f;
        float opacity = box.opacity();
        int top = Kit.fade(kit.theme().accent() | 0xFF000000, opacity);
        int bottom = ColorCycles.fade(dark(top, 0.4f), 0.5f);
        String distance = String.format(Locale.ROOT, "%.1fm", view.distance());
        if (view.arrowShown()) {
            float size = view.arrowSize();
            boolean point = view.anchor() == GpsView.Anchor.POINT;
            float anchorY = point ? middleH / 2f : middleH;
            float posY = point ? anchorY : anchorY - view.radius();
            boolean onArrow = view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.ARROW;
            graphics.pose().pushMatrix();
            graphics.pose().translate(middleW, anchorY);
            graphics.pose().rotate((float) Math.toRadians(view.arrowAngle()));
            graphics.pose().translate(-middleW, -anchorY);
            Draw.gradientSprite(graphics, view.outlineArrow() ? OUTLINE : FILL, middleW - size / 2f, posY, size, size,
                top, bottom, false);
            if (onArrow && (!point || view.textPlace() != GpsView.TextPlace.BOTTOM)) {
                float pillY = point && view.textPlace() == GpsView.TextPlace.ABOVE ? posY - PILL_HEIGHT - 3 : posY + size + 3;
                pill(graphics, view, distance, middleW, pillY, opacity);
            }
            graphics.pose().popMatrix();
            if (onArrow && point && view.textPlace() == GpsView.TextPlace.BOTTOM) {
                pill(graphics, view, distance, middleW, posY + size + 3, opacity);
            }
        }
        float x = view.markerX();
        float y = view.markerY();
        if (view.markerShown() && !Float.isNaN(x) && x >= -MARGIN && x <= window.getGuiScaledWidth() + MARGIN
            && y >= -MARGIN && y <= window.getGuiScaledHeight() + MARGIN) {
            float size = view.markerSize();
            Draw.gradientSprite(graphics, MARKER, x - size / 2f, y, size, size, top, bottom, false);
            if (view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.LOCATION_ICON) {
                pill(graphics, view, distance, x, y + size + 3, opacity);
            }
        }
    }

    /** The distance on a client rect centred on {@code centerX}, its top at {@code y}. */
    private void pill(GuiGraphics graphics, GpsView view, String text, float centerX, float y, float opacity) {
        float width = Kit.width(SIZE, text) + PILL_PAD * 2;
        float x = centerX - width / 2;
        kit.clientRect(graphics, x, y, width, PILL_HEIGHT, opacity);
        Kit.text(graphics, SIZE, text, x + PILL_PAD, y + PILL_HEIGHT / 2 + 2, Kit.fade(view.distanceColor(), opacity));
    }
}
