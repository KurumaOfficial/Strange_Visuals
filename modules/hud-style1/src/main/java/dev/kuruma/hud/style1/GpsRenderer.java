package dev.kuruma.hud.style1;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.ClientTheme;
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
import org.joml.Matrix3x2fStack;

/**
 * The reference's GPS: a glowing arrow turning towards the waypoint - hanging below a point above
 * the crosshair, or circling the crosshair - and a location marker over the waypoint itself, both
 * fading from the accent to a darker half-clear shade, with the distance where chosen. The distance
 * is centred by the width of the font it is drawn in.
 *
 * <p>Style 2's look (ADR-0026: drawn in this style's language): style 2's layout - the pin
 * over the waypoint with the distance on a small panel under it, or a card on the screen's edge with
 * the pin, a thin divider and the distance while the waypoint is out of view - with this style's
 * pin, frosted panels and bold font. The pin is tinted with the chosen colour or painted with a
 * shader theme ({@link Cosmos#guiMarker}); with a screen open it takes the theme's moving
 * colour, as style 2's does.
 */
final class GpsRenderer implements HudRenderer<GpsView> {

    private static final GuiTexture FILL = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/arrow_fill.png");
    private static final GuiTexture OUTLINE = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/arrow_outline.png");
    private static final GuiTexture MARKER = GuiTexture.classpath("/assets/kuruma/textures/hud/gps/loc.png");
    private static final GuiTexture PIN = MARKER.mipmapped();
    private static final float CARD_HEIGHT = 18;
    private static final float CARD_MIN_WIDTH = 44;
    private static final float CARD_MARGIN = 4;
    private static final float ICON_AREA = 18;
    private static final float ICON_SIZE = 10;
    private static final float LABEL_GAP = 4;
    private static final float LABEL_SIZE = 15;
    private static final float TEXT_SIZE = 15;
    private static final float MARGIN = 100;

    /** Test seam (ADR-0133): where and with what the element draws, and what it reads of the game. */
    interface Canvas {
        float width();

        float height();

        float cameraYaw();

        boolean screenOpen();

        long millis();

        Matrix3x2fStack pose();

        int accent();

        int text(float alpha);

        int rect(float alpha);

        float boldWidth(float size, String text);

        float cell(float size);

        void boldText(float size, String text, float x, float y, int color);

        void gradientSprite(GuiTexture texture, float x, float y, float width, float height, int top, int bottom, boolean glow);

        void rotatedGradientSprite(GuiTexture texture, float x, float y, float size, float radians, int top, int bottom);

        void sprite(GuiTexture texture, float x, float y, float width, float height, int color);

        void insetRect(float x, float y, float width, float height, float radius, float smoothness, int color);

        void panel(float x, float y, float width, float height, float topLeft, float topRight, float bottomRight,
                   float bottomLeft, int tint, float opacity);

        void marker(Style2ShaderTheme theme, GuiTexture shape, float x, float y, float width, float height, float alpha);
    }

    private final ClientTheme theme;

    GpsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private Canvas canvas(GuiGraphics graphics) {
        return new Canvas() {
            @Override
            public float width() {
                return Minecraft.getInstance().getWindow().getGuiScaledWidth();
            }

            @Override
            public float height() {
                return Minecraft.getInstance().getWindow().getGuiScaledHeight();
            }

            @Override
            public float cameraYaw() {
                return Minecraft.getInstance().gameRenderer.getMainCamera().yRot();
            }

            @Override
            public boolean screenOpen() {
                return Minecraft.getInstance().screen != null;
            }

            @Override
            public long millis() {
                return System.currentTimeMillis();
            }

            @Override
            public Matrix3x2fStack pose() {
                return graphics.pose();
            }

            @Override
            public int accent() {
                return Style1Palette.accent(theme);
            }

            @Override
            public int text(float alpha) {
                return Style1Palette.text(alpha);
            }

            @Override
            public int rect(float alpha) {
                return Style1Palette.rect(alpha);
            }

            @Override
            public float boldWidth(float size, String text) {
                return HudKit.boldWidth(size, text);
            }

            @Override
            public float cell(float size) {
                return HudKit.cell(size);
            }

            @Override
            public void boldText(float size, String text, float x, float y, int color) {
                HudKit.boldText(graphics, size, text, x, y, color);
            }

            @Override
            public void gradientSprite(GuiTexture texture, float x, float y, float width, float height, int top, int bottom,
                                       boolean glow) {
                Draw.gradientSprite(graphics, texture, x, y, width, height, top, bottom, glow);
            }

            @Override
            public void rotatedGradientSprite(GuiTexture texture, float x, float y, float size, float radians, int top,
                                              int bottom) {
                Draw.rotatedGradientSprite(graphics, texture, x, y, size, radians, top, bottom);
            }

            @Override
            public void sprite(GuiTexture texture, float x, float y, float width, float height, int color) {
                Draw.sprite(graphics, texture, x, y, width, height, color);
            }

            @Override
            public void insetRect(float x, float y, float width, float height, float radius, float smoothness, int color) {
                Draw.insetRect(graphics, x, y, width, height, radius, smoothness, color);
            }

            @Override
            public void panel(float x, float y, float width, float height, float topLeft, float topRight, float bottomRight,
                              float bottomLeft, int tint, float opacity) {
                HudKit.panel(graphics, x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, tint, opacity);
            }

            @Override
            public void marker(Style2ShaderTheme theme, GuiTexture shape, float x, float y, float width, float height,
                               float alpha) {
                Cosmos.guiMarker(graphics, theme, shape, x, y, width, height, alpha);
            }
        };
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
        draw(canvas(graphics), view, box);
    }

    void draw(Canvas graphics, GpsView view, HudBox box) {
        drawWaypoints(graphics, view, box.opacity());
        if (!view.active()) {
            return;
        }
        GpsView.Style2Marker style2 = view.style2Marker();
        if (style2 != null) {
            drawStyle2(graphics, style2, box.opacity());
            return;
        }
        Canvas window = graphics;
        float middleW = window.width() / 2f;
        float middleH = window.height() / 2f;
        float opacity = box.opacity();
        int top = dev.kuruma.render.Argb.fade(graphics.accent() | 0xFF000000, opacity);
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
            graphics.gradientSprite(view.outlineArrow() ? OUTLINE : FILL, anchorX - size / 2f, posY, size, size, top, bottom, true);
            boolean onArrow = view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.ARROW;
            float textX = anchorX - graphics.boldWidth(TEXT_SIZE, distance) / 2f;
            if (onArrow && (!point || view.textPlace() != GpsView.TextPlace.BOTTOM)) {
                float textY = point && view.textPlace() == GpsView.TextPlace.ABOVE ? posY - 10 : posY + size + 4;
                graphics.boldText(TEXT_SIZE, distance, textX, textY, textColor);
            }
            graphics.pose().popMatrix();
            if (onArrow && point && view.textPlace() == GpsView.TextPlace.BOTTOM) {
                graphics.boldText(TEXT_SIZE, distance, textX, posY + size + 4, textColor);
            }
        }
        float x = view.markerX();
        float y = view.markerY();
        if (view.markerShown() && !Float.isNaN(x) && x >= -MARGIN && x <= window.width() + MARGIN
            && y >= -MARGIN && y <= window.height() + MARGIN) {
            float size = view.markerSize();
            graphics.gradientSprite(MARKER, x - size / 2f, y, size, size, top, bottom, true);
            if (view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.LOCATION_ICON) {
                graphics.boldText(TEXT_SIZE, distance, x - graphics.boldWidth(TEXT_SIZE, distance) / 2f, y + size + 4, textColor);
            }
        }
    }

    private void drawWaypoints(Canvas graphics, GpsView view, float opacity) {
        var points = view.waypoints();
        if (points.isEmpty()) {
            return;
        }
        float middleX = graphics.width() / 2.0f;
        float middleY = graphics.height() / 2.0f;
        float yaw = (float) Math.toRadians(graphics.cameraYaw());
        for (int i = 0; i < points.size(); i++) {
            var point = points.get(i);
            float angle = point.heading() - yaw;
            float x = middleX + (float) Math.sin(angle) * point.radius();
            float y = middleY - (float) Math.cos(angle) * point.radius();
            int top = Argb.fade(point.arrowColor(), opacity);
            int bottom = point.shaded() ? dark(top, 0.38f) : top;
            graphics.rotatedGradientSprite(FILL, x, y, 11, angle, top, bottom);
            String label = point.label();
            float width = graphics.boldWidth(11, label);
            float left = Draw.compassLabelLeft(x, middleX, width);
            float labelY = Math.abs(x - middleX) < 5.0f ? y + 7 : y - 4;
            graphics.boldText(11, label, left, labelY, Argb.fade(point.textColor(), opacity));
        }
    }

    private static void drawStyle2(Canvas graphics, GpsView.Style2Marker marker, float opacity) {
        float width = graphics.width();
        float height = graphics.height();
        String label = marker.label();
        float textWidth = graphics.boldWidth(LABEL_SIZE, label);
        float textRise = (CARD_HEIGHT - graphics.cell(LABEL_SIZE) / 2) / 2 + 3;
        int text = Argb.fade(graphics.text(1), opacity);
        if (marker.edge()) {
            float cardWidth = Math.max(CARD_MIN_WIDTH, textWidth + ICON_AREA + 8);
            float cardX = Math.clamp(marker.x() - cardWidth / 2, CARD_MARGIN, width - cardWidth - CARD_MARGIN);
            float cardY = Math.clamp(marker.y() - CARD_HEIGHT / 2, CARD_MARGIN, height - CARD_HEIGHT - CARD_MARGIN);
            graphics.panel(cardX, cardY, cardWidth, CARD_HEIGHT, 3, 3, 3, 3, graphics.rect(0.7f), opacity);
            pin(graphics, marker, cardX + (ICON_AREA - ICON_SIZE) / 2 + 1, cardY + (CARD_HEIGHT - ICON_SIZE) / 2, ICON_SIZE,
                220, opacity);
            float dividerX = cardX + ICON_AREA - 5;
            graphics.insetRect(dividerX, cardY + 3.5f, 1, 11, 0.5f, 1,
                Argb.fade(72 << 24 | marker.color() & 0xFFFFFF, opacity));
            float areaX = dividerX + 4;
            float areaWidth = cardWidth - (areaX - cardX) - 4;
            graphics.boldText(LABEL_SIZE, label, areaX + (areaWidth - textWidth) / 2, cardY + textRise, text);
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
        graphics.panel(cardX, cardY, cardWidth, CARD_HEIGHT, 3, 3, 3, 3, graphics.rect(0.7f), opacity);
        graphics.boldText(LABEL_SIZE, label, cardX + (cardWidth - textWidth) / 2, cardY + textRise, text);
    }

    /** @param alpha the alpha the pin is drawn at (0-255), or -1 for the colour's own */
    private static void pin(Canvas graphics, GpsView.Style2Marker marker, float x, float y, float size, int alpha,
                            float opacity) {
        int painted = alpha < 0 ? marker.color() >>> 24 : alpha;
        if (marker.theme() == null) {
            graphics.sprite(PIN, x, y, size, size, Argb.fade(painted << 24 | marker.color() & 0xFFFFFF, opacity));
            return;
        }
        painted = alpha < 0 ? 255 : alpha;
        if (graphics.screenOpen()) {
            long now = graphics.millis();
            int moving = marker.theme().color(now, now * 0.0022 + x * 0.08 + y * 0.06);
            graphics.sprite(PIN, x, y, size, size, Argb.fade(painted << 24 | moving & 0xFFFFFF, opacity));
            return;
        }
        graphics.marker(marker.theme(), PIN, x, y, size, size, painted / 255f * opacity);
    }
}
