package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.WaypointMarks;
import dev.kuruma.render.hud.CachedFormat;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The way to a waypoint in style 4's way; the reference has none (ADR-0026). The arrow - style 4's
 * navigation glyph, filled or in outline - turns towards the waypoint below a point above the
 * crosshair or circling it, and the pin stands over the waypoint, both in the accent fading to a
 * darker half-clear shade as the other styles' do; the distance (11, in its colour) sits on a
 * panel 20 tall where the element puts it.
 *
 * <p>When the feature asks for style 2's look, this style draws the same layout in its own way:
 * the pin over the waypoint with the distance on a panel under it, or, while the waypoint is out of
 * view, a panel on the screen's edge with the pin, a thin divider and the distance; the pin takes
 * the chosen colour, or the shader theme's moving colour.
 *
 * <p>Named points show as arrows around the crosshair with their labels on panels in the compass
 * look; the card and panel looks are drawn by {@link WaypointMarks} in the layout's design.
 */
final class GpsRenderer implements HudRenderer<GpsView> {
    /** The distance, formatted only when it changes (P-10). */
    private static final CachedFormat METERS = new CachedFormat(Locale.ROOT, "%.1fm");

    private static final GuiTexture ARROW = Look.icon("arrow");
    private static final GuiTexture ARROW_OUTLINE = Look.icon("arrow_outline");
    private static final GuiTexture PIN = Look.icon("pin");
    private static final float SIZE = 11;
    private static final float PILL = 20;
    private static final float MARGIN = 100;
    private static final float EDGE = 4;

    private final Look look;
    private final WaypointMarks marks;

    GpsRenderer(Look look) {
        this.look = look;
        this.marks = new WaypointMarks(look.theme, SurfaceLook.STYLE4);
    }

    @Override
    public void measure(GpsView view, HudBox box) {
        box.size(0, 0);
        box.pin(0, 0);
    }

    private static int dark(int argb, float factor) {
        return argb & 0xFF000000 | Math.round((argb >> 16 & 0xFF) * factor) << 16
            | Math.round((argb >> 8 & 0xFF) * factor) << 8 | Math.round((argb & 0xFF) * factor);
    }

    @Override
    public void draw(GuiGraphics graphics, GpsView view, HudBox box) {
        marks.draw(graphics, view, box.opacity());
        drawWaypoints(graphics, view, box.opacity());
        if (!view.active()) {
            return;
        }
        float opacity = box.opacity();
        GpsView.Style2Marker style2 = view.style2Marker();
        if (style2 != null) {
            drawStyle2(graphics, style2, opacity);
            return;
        }
        var window = Minecraft.getInstance().getWindow();
        float middleW = window.getGuiScaledWidth() / 2f;
        float middleH = window.getGuiScaledHeight() / 2f;
        int top = Argb.fade(look.accent() | 0xFF000000, opacity);
        int bottom = ColorCycles.fade(dark(top, 0.4f), 0.5f);
        String distance = METERS.of(view.distance());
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
            Draw.gradientSprite(graphics, view.outlineArrow() ? ARROW_OUTLINE : ARROW, middleW - size / 2f, posY, size, size,
                top, bottom, false);
            float pillHeight = PILL * Look.scale();
            if (onArrow && (!point || view.textPlace() != GpsView.TextPlace.BOTTOM)) {
                float pillY = point && view.textPlace() == GpsView.TextPlace.ABOVE ? posY - pillHeight - 3 : posY + size + 3;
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
            Draw.gradientSprite(graphics, PIN, x - size / 2f, y, size, size, top, bottom, false);
            if (view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.LOCATION_ICON) {
                pill(graphics, view, distance, x, y + size + 3, opacity);
            }
        }
    }

    private void drawWaypoints(GuiGraphics graphics, GpsView view, float opacity) {
        var points = view.waypoints();
        if (points.isEmpty() || view.waypointLook() != GpsView.WaypointLook.STYLE4) {
            return;
        }
        var minecraft = Minecraft.getInstance();
        var window = minecraft.getWindow();
        float middleX = window.getGuiScaledWidth() / 2.0f;
        float middleY = window.getGuiScaledHeight() / 2.0f;
        float yaw = (float) Math.toRadians(minecraft.gameRenderer.getMainCamera().yRot());
        for (int i = 0; i < points.size(); i++) {
            var point = points.get(i);
            float angle = point.heading() - yaw;
            float x = middleX + (float) Math.sin(angle) * point.radius();
            float y = middleY - (float) Math.cos(angle) * point.radius();
            int top = Argb.fade(point.arrowColor(), opacity);
            int bottom = point.shaded() ? dark(top, 0.38f) : top;
            Draw.rotatedGradientSprite(graphics, ARROW, x, y, 11, angle, top, bottom);
            String label = point.label();
            float width = look.width(SIZE, label) + 14;
            float left = Draw.compassLabelLeft(x, middleX, width * Look.scale());
            float labelY = Math.abs(x - middleX) < 5.0f ? y + 7 : y - PILL * Look.scale() / 2;
            look.beginAt(graphics, left, labelY, opacity);
            look.panel(0, 0, width, PILL, 6, 1);
            look.text(SIZE, label, 7, Look.centered(SIZE, PILL / 2), point.textColor(), 1);
            look.end();
        }
    }

    /** The distance on a panel centred on {@code centerX} (GUI units), its top at {@code y}. */
    private void pill(GuiGraphics graphics, GpsView view, String text, float centerX, float y, float opacity) {
        float width = look.width(SIZE, text) + 16;
        look.beginAt(graphics, centerX - width * Look.scale() / 2, y, opacity);
        look.panel(0, 0, width, PILL, 6, 1);
        look.text(SIZE, text, 8, Look.centered(SIZE, PILL / 2), view.distanceColor() | 0xFF000000, 1);
        look.end();
    }

    private void drawStyle2(GuiGraphics graphics, GpsView.Style2Marker marker, float opacity) {
        var window = Minecraft.getInstance().getWindow();
        float screenWidth = window.getGuiScaledWidth();
        float screenHeight = window.getGuiScaledHeight();
        float s = Look.scale();
        String label = marker.label();
        float textWidth = look.width(13, label);
        int pin = pinColor(marker);
        if (marker.edge()) {
            float cardWidth = 10 + 13 + 7 + 1 + 7 + textWidth + 10;
            float cardHeight = 26;
            float cardX = Math.clamp(marker.x() - cardWidth * s / 2, EDGE, screenWidth - cardWidth * s - EDGE);
            float cardY = Math.clamp(marker.y() - cardHeight * s / 2, EDGE, screenHeight - cardHeight * s - EDGE);
            look.beginAt(graphics, cardX, cardY, opacity);
            look.panel(0, 0, cardWidth, cardHeight, 8, 1);
            look.icon(PIN, 10, 6.5f, 13, pin, 1);
            look.fill(10 + 13 + 7, 7, 1, cardHeight - 14, 0.5f, Argb.fade(pin, 0.3f));
            look.text(13, label, 10 + 13 + 7 + 1 + 7, 5.5f, Look.WHITE, 1);
            look.end();
            return;
        }
        float size = marker.size();
        float drawX = Math.clamp(marker.x() - size / 2, EDGE, screenWidth - size - EDGE);
        float drawY = Math.clamp(marker.y() - size / 2, EDGE, screenHeight - size - EDGE);
        Draw.sprite(graphics, PIN, drawX, drawY, size, size, Argb.fade(pin, opacity));
        float cardWidth = Math.max(44, textWidth + 16);
        float cardHeight = 22;
        float cardX = Math.clamp(drawX + size / 2 - cardWidth * s / 2, EDGE, screenWidth - cardWidth * s - EDGE);
        float cardY = drawY + size + 4;
        if (cardY > screenHeight - cardHeight * s - EDGE) {
            cardY = drawY - 4 - cardHeight * s;
        }
        look.beginAt(graphics, cardX, cardY, opacity);
        look.panel(0, 0, cardWidth, cardHeight, 6, 1);
        look.text(13, label, (cardWidth - textWidth) / 2, Look.centered(13, cardHeight / 2), Look.WHITE, 1);
        look.end();
    }

    /** The pin's colour: the chosen one, or the shader theme's colour moving through it. */
    private static int pinColor(GpsView.Style2Marker marker) {
        if (marker.theme() == null) {
            return marker.color();
        }
        long now = System.currentTimeMillis();
        return marker.theme().color(now, now * 0.0022) | 0xFF000000;
    }
}
