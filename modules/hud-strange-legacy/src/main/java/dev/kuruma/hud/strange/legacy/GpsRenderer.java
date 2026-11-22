package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Cosmos;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The way to a waypoint in this style. SOUP's look, which Strange Legacy's HUD did not draw
 * (ADR-0026): the arrow turning towards it - below a point above the crosshair, or circling the
 * crosshair - and the marker over the waypoint, both in its accent fading to a darker half-clear
 * shade, blended over the scene as the style's icons are; the distance sits on a small client rect
 * in the style's font, where the element puts it. Every GPS setting works here as in the other styles.
 *
 * <p>Strange's look is Strange Visuals' own GPS marker: its pin over the waypoint with the distance
 * on a client rect under it, or, while the waypoint is out of view, a card on the screen's edge -
 * the pin, a thin divider, the distance. The pin is tinted with the chosen colour, or painted with
 * a shader theme by {@link Cosmos#guiMarker}; while a screen is open it is tinted with the
 * theme's moving colour instead, as there.
 */
final class GpsRenderer implements HudRenderer<GpsView> {

    private static final String DIR = "/assets/kuruma/textures/hud/strange_legacy/gps/";
    private static final GuiTexture FILL = GuiTexture.classpath(DIR + "arrow_fill.png");
    private static final GuiTexture OUTLINE = GuiTexture.classpath(DIR + "arrow_outline.png");
    /** Strange Visuals' GPS pin, 512 pixels: mipmapped, as it is drawn at a few dozen. */
    private static final GuiTexture MARKER = GuiTexture.classpath(DIR + "marker.png").mipmapped();
    private static final float CARD_HEIGHT = 18;
    private static final float CARD_MIN_WIDTH = 44;
    private static final float CARD_MARGIN = 4;
    private static final float ICON_AREA = 18;
    private static final float ICON_SIZE = 10;
    private static final float LABEL_GAP = 4;
    private static final int LABEL_SIZE = 7;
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
        kit.update();
        drawWaypoints(graphics, view, box.opacity());
        if (!view.active()) {
            return;
        }
        GpsView.StrangeMarker strange = view.strangeMarker();
        if (strange != null) {
            drawStrange(graphics, strange, box.opacity());
            return;
        }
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

    private void drawWaypoints(GuiGraphics graphics, GpsView view, float opacity) {
        var points = view.waypoints();
        if (points.isEmpty()) {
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
            Draw.rotatedGradientSprite(graphics, FILL, x, y, 11, angle, top, bottom);
            String label = point.label();
            float width = Kit.width(LABEL_SIZE, label) + 8;
            float left = Draw.compassLabelLeft(x, middleX, width);
            float labelY = Math.abs(x - middleX) < 5.0f ? y + 7 : y - PILL_HEIGHT / 2;
            kit.clientRect(graphics, left, labelY, width, PILL_HEIGHT, opacity);
            Kit.text(graphics, LABEL_SIZE, label, left + 4, labelY + 8, Argb.fade(point.textColor(), opacity));
        }
    }

    /** The distance on a client rect centred on {@code centerX}, its top at {@code y}. */
    private void pill(GuiGraphics graphics, GpsView view, String text, float centerX, float y, float opacity) {
        float width = Kit.width(SIZE, text) + PILL_PAD * 2;
        float x = centerX - width / 2;
        kit.clientRect(graphics, x, y, width, PILL_HEIGHT, opacity);
        Kit.text(graphics, SIZE, text, x + PILL_PAD, y + PILL_HEIGHT / 2 + 2, Kit.fade(view.distanceColor(), opacity));
    }

    private void drawStrange(GuiGraphics graphics, GpsView.StrangeMarker marker, float opacity) {
        var window = Minecraft.getInstance().getWindow();
        float width = window.getGuiScaledWidth();
        float height = window.getGuiScaledHeight();
        String label = marker.label();
        float textWidth = Kit.width(LABEL_SIZE, label);
        if (marker.edge()) {
            float cardWidth = Math.max(CARD_MIN_WIDTH, textWidth + ICON_AREA + 8);
            float cardX = Math.clamp(marker.x() - cardWidth / 2, CARD_MARGIN, width - cardWidth - CARD_MARGIN);
            float cardY = Math.clamp(marker.y() - CARD_HEIGHT / 2, CARD_MARGIN, height - CARD_HEIGHT - CARD_MARGIN);
            kit.clientRect(graphics, cardX, cardY, cardWidth, CARD_HEIGHT, opacity);
            pin(graphics, marker, cardX + (ICON_AREA - ICON_SIZE) / 2 + 1, cardY + (CARD_HEIGHT - ICON_SIZE) / 2, ICON_SIZE,
                220, opacity);
            float dividerX = cardX + ICON_AREA - 5;
            Kit.round(graphics, dividerX, cardY + 3.5f, 1, 11, 0.5f, Kit.with(marker.color(), 72, opacity));
            float areaX = dividerX + 4;
            float areaWidth = cardWidth - (areaX - cardX) - 4;
            Kit.text(graphics, LABEL_SIZE, label, areaX + (areaWidth - textWidth) / 2, cardY + 11.2f, kit.text(230, opacity));
            return;
        }
        float size = marker.size();
        float drawX = Math.clamp(marker.x() - size / 2, CARD_MARGIN, width - size - CARD_MARGIN);
        float drawY = Math.clamp(marker.y() - size / 2, CARD_MARGIN, height - size - CARD_MARGIN);
        pin(graphics, marker, drawX, drawY, size, -1, opacity);
        float cardWidth = Math.max(28, textWidth + 8);
        float cardX = Math.clamp(drawX + size / 2 - cardWidth / 2, CARD_MARGIN, width - cardWidth - CARD_MARGIN);
        float cardY = drawY + size + LABEL_GAP;
        if (cardY > height - CARD_HEIGHT - CARD_MARGIN) {
            cardY = drawY - LABEL_GAP - CARD_HEIGHT;
        }
        kit.clientRect(graphics, cardX, cardY, cardWidth, CARD_HEIGHT, opacity);
        float textX = cardX + (cardWidth - textWidth) / 2;
        int text = kit.text(230, opacity);
        // The reference's text shadow: a quarter of the colour at half alpha, one unit down and right.
        int shadow = Math.round(128 * opacity) << 24 | (text >> 16 & 0xFF) / 4 << 16 | (text >> 8 & 0xFF) / 4 << 8
            | (text & 0xFF) / 4;
        Kit.text(graphics, LABEL_SIZE, label, textX + 1, cardY + 11.2f + 1, shadow);
        Kit.text(graphics, LABEL_SIZE, label, textX, cardY + 11.2f, text);
    }

    /**
     * The pin at {@code x, y}, {@code size} square: tinted, or painted with the theme.
     *
     * @param alpha the alpha the pin is drawn at (0-255), or -1 for the colour's own
     */
    private static void pin(GuiGraphics graphics, GpsView.StrangeMarker marker, float x, float y, float size, int alpha,
                            float opacity) {
        if (marker.theme() == null) {
            int color = alpha < 0 ? Kit.fade(marker.color(), opacity) : Kit.with(marker.color(), alpha, opacity);
            Kit.image(graphics, MARKER, x, y, size, size, color);
            return;
        }
        int painted = alpha < 0 ? 255 : alpha;
        if (Minecraft.getInstance().screen != null) {
            long now = System.currentTimeMillis();
            int moving = marker.theme().color(now, now * 0.0022 + x * 0.08 + y * 0.06);
            Kit.image(graphics, MARKER, x, y, size, size, Kit.with(moving, painted, opacity));
            return;
        }
        Cosmos.guiMarker(graphics, marker.theme(), MARKER, x, y, size, size, painted / 255f * opacity);
    }
}
