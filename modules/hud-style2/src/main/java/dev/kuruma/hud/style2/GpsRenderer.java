package dev.kuruma.hud.style2;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Cosmos;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GpsCaption;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.WaypointMarks;
import dev.kuruma.render.hud.CachedFormat;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;

/**
 * The way to a waypoint in this style. Style 1's look, which style 2's HUD did not draw
 * (ADR-0026): the arrow turning towards it - below a point above the crosshair, or circling the
 * crosshair - and the marker over the waypoint, both in its accent fading to a darker half-clear
 * shade, blended over the scene as the style's icons are; the distance sits on a small client rect
 * in the style's font, where the element puts it. Every GPS setting works here as in the other styles.
 *
 * <p>Style 2's look is style 2's own GPS marker: its pin over the waypoint with the distance
 * on a client rect under it, or, while the waypoint is out of view, a card on the screen's edge -
 * the pin, a thin divider, the distance. The pin is tinted with the chosen colour, or painted with
 * a shader theme by {@link Cosmos#guiMarker}; while a screen is open it is tinted with the
 * theme's moving colour instead, as there.
 *
 * <p>Named points show as arrows around the crosshair in the compass look; the card and panel looks
 * are drawn by {@link WaypointMarks} in the layout's design, style 2's for every layout of the family.
 */
final class GpsRenderer implements HudRenderer<GpsView> {
    /** The distance, formatted only when it changes (P-10). */
    private static final CachedFormat METERS = new CachedFormat(Locale.ROOT, "%.1fm");

    private static final String DIR = "/assets/kuruma/textures/hud/style2/gps/";
    private static final GuiTexture FILL = GuiTexture.classpath(DIR + "arrow_fill.png");
    private static final GuiTexture OUTLINE = GuiTexture.classpath(DIR + "arrow_outline.png");
    /** Style 2's GPS pin, 512 pixels: mipmapped, as it is drawn at a few dozen. */
    private static final GuiTexture MARKER = GuiTexture.classpath(DIR + "marker.png").mipmapped();
    private static final float CARD_HEIGHT = 18;
    private static final float CARD_MIN_WIDTH = 44;
    private static final float CARD_MARGIN = 4;
    private static final float ICON_AREA = 18;
    private static final float ICON_SIZE = 10;
    private static final int LABEL_SIZE = 7;
    private static final int SIZE = 5;
    private static final float PILL_HEIGHT = 11;
    private static final float PILL_PAD = 4;
    private static final float MARGIN = 100;

    /** Test seam (ADR-0133): the style's kit, the drawing and what the element reads of the game. */
    interface Canvas {
        float width();

        float height();

        float cameraYaw();

        boolean screenOpen();

        long millis();

        Matrix3x2fStack pose();

        void update();

        int accent();

        float textWidth(int size, CharSequence value);

        int text(int alpha, float opacity);

        void text(int size, CharSequence value, float x, float y, int color);

        void clientRect(float x, float y, float width, float height, float opacity);

        void round(float x, float y, float width, float height, float radius, int color);

        void image(GuiTexture texture, float x, float y, float width, float height, int color);

        void gradientSprite(GuiTexture texture, float x, float y, float width, float height, int top, int bottom, boolean glow);

        void rotatedGradientSprite(GuiTexture texture, float x, float y, float size, float radians, int top, int bottom);

        void marker(Style2ShaderTheme theme, GuiTexture shape, float x, float y, float width, float height, float alpha);
    }

    private final Kit kit;
    private final WaypointMarks marks;

    GpsRenderer(Kit kit, WaypointMarks marks) {
        this.kit = kit;
        this.marks = marks;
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
            public void update() {
                kit.update();
            }

            @Override
            public int accent() {
                return kit.accent();
            }

            @Override
            public float textWidth(int size, CharSequence value) {
                return kit.width(size, value);
            }

            @Override
            public int text(int alpha, float opacity) {
                return kit.text(alpha, opacity);
            }

            @Override
            public void text(int size, CharSequence value, float x, float y, int color) {
                kit.text(graphics, size, value, x, y, color);
            }

            @Override
            public void clientRect(float x, float y, float width, float height, float opacity) {
                kit.clientRect(graphics, x, y, width, height, opacity);
            }

            @Override
            public void round(float x, float y, float width, float height, float radius, int color) {
                Kit.round(graphics, x, y, width, height, radius, color);
            }

            @Override
            public void image(GuiTexture texture, float x, float y, float width, float height, int color) {
                Kit.image(graphics, texture, x, y, width, height, color);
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

    /** Each channel times {@code factor}, as the other styles darken the arrow's lower end. */
    private static int dark(int argb, float factor) {
        return argb & 0xFF000000 | Math.round((argb >> 16 & 0xFF) * factor) << 16
            | Math.round((argb >> 8 & 0xFF) * factor) << 8 | Math.round((argb & 0xFF) * factor);
    }

    @Override
    public void draw(GuiGraphics graphics, GpsView view, HudBox box) {
        marks.draw(graphics, view, box.opacity());
        draw(canvas(graphics), view, box);
    }

    void draw(Canvas graphics, GpsView view, HudBox box) {
        graphics.update();
        float opacity = box.opacity();
        drawWaypoints(graphics, view, opacity);
        if (view.active()) {
            GpsView.Style2Marker marker = view.style2Marker();
            if (marker == null) {
                showDirection(graphics, view, opacity);
            } else {
                drawStyle2(graphics, marker, opacity);
            }
        }
    }

    private void showDirection(Canvas graphics, GpsView view, float opacity) {
        int bright = Kit.fade(graphics.accent() | 0xFF000000, opacity);
        int shade = ColorCycles.fade(dark(bright, 0.4f), 0.5f);
        String meters = METERS.of(view.distance());
        if (view.arrowShown()) {
            showArrow(graphics, view, meters, bright, shade, opacity);
        }
        float x = view.markerX();
        float y = view.markerY();
        if (view.markerShown() && x >= -MARGIN && x <= graphics.width() + MARGIN
            && y >= -MARGIN && y <= graphics.height() + MARGIN) {
            float extent = view.markerSize();
            graphics.gradientSprite(MARKER, x - extent / 2f, y, extent, extent, bright, shade, false);
            if (view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.LOCATION_ICON) {
                pill(graphics, view, meters, x, y + extent + 3, opacity);
            }
        }
    }

    private void showArrow(Canvas graphics, GpsView view, String meters, int bright, int shade, float opacity) {
        boolean atPoint = view.anchor() == GpsView.Anchor.POINT;
        float pivotX = graphics.width() / 2f;
        float centerY = graphics.height() / 2f;
        float pivotY = atPoint ? centerY / 2f : centerY;
        float top = atPoint ? pivotY : pivotY - view.radius();
        float extent = view.arrowSize();
        GuiTexture sprite = view.outlineArrow() ? OUTLINE : FILL;
        var stack = graphics.pose();
        stack.pushMatrix().translate(pivotX, pivotY).rotate((float) Math.toRadians(view.arrowAngle())).translate(-pivotX, -pivotY);
        graphics.gradientSprite(sprite, pivotX - extent / 2f, top, extent, extent, bright, shade, false);
        boolean label = view.distanceShown() && view.distanceAt() == GpsView.DistanceAt.ARROW;
        boolean steady = atPoint && view.textPlace() == GpsView.TextPlace.BOTTOM;
        if (label && !steady) {
            float labelY = atPoint && view.textPlace() == GpsView.TextPlace.ABOVE ? top - PILL_HEIGHT - 3 : top + extent + 3;
            pill(graphics, view, meters, pivotX, labelY, opacity);
        }
        stack.popMatrix();
        if (label && steady) {
            pill(graphics, view, meters, pivotX, top + extent + 3, opacity);
        }
    }

    private void drawWaypoints(Canvas graphics, GpsView view, float opacity) {
        var points = view.waypoints();
        if (points.isEmpty() || view.waypointLook() != GpsView.WaypointLook.STYLE4) {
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
            float width = graphics.textWidth(LABEL_SIZE, label) + 8;
            float left = Draw.compassLabelLeft(x, middleX, width);
            float labelY = Math.abs(x - middleX) < 5.0f ? y + 7 : y - PILL_HEIGHT / 2;
            graphics.clientRect(left, labelY, width, PILL_HEIGHT, opacity);
            graphics.text(LABEL_SIZE, label, left + 4, labelY + 8, Argb.fade(point.textColor(), opacity));
        }
    }

    /** The distance on a client rect centred on {@code centerX}, its top at {@code y}. */
    private void pill(Canvas graphics, GpsView view, String text, float centerX, float y, float opacity) {
        float width = graphics.textWidth(SIZE, text) + PILL_PAD * 2;
        float x = centerX - width / 2;
        graphics.clientRect(x, y, width, PILL_HEIGHT, opacity);
        graphics.text(SIZE, text, x + PILL_PAD, y + PILL_HEIGHT / 2 + 2, Kit.fade(view.distanceColor(), opacity));
    }

    private void drawStyle2(Canvas graphics, GpsView.Style2Marker marker, float opacity) {
        float width = graphics.width();
        float height = graphics.height();
        String label = marker.label();
        float textWidth = graphics.textWidth(LABEL_SIZE, label);
        if (marker.edge()) {
            float cardWidth = Math.max(CARD_MIN_WIDTH, textWidth + ICON_AREA + 8);
            float cardX = Math.clamp(marker.x() - cardWidth / 2, CARD_MARGIN, width - cardWidth - CARD_MARGIN);
            float cardY = Math.clamp(marker.y() - CARD_HEIGHT / 2, CARD_MARGIN, height - CARD_HEIGHT - CARD_MARGIN);
            graphics.clientRect(cardX, cardY, cardWidth, CARD_HEIGHT, opacity);
            pin(graphics, marker, cardX + (ICON_AREA - ICON_SIZE) / 2 + 1, cardY + (CARD_HEIGHT - ICON_SIZE) / 2, ICON_SIZE,
                220, opacity);
            float dividerX = cardX + ICON_AREA - 5;
            graphics.round(dividerX, cardY + 3.5f, 1, 11, 0.5f, Kit.with(marker.color(), 72, opacity));
            float areaX = dividerX + 4;
            float areaWidth = cardWidth - (areaX - cardX) - 4;
            graphics.text(LABEL_SIZE, label, areaX + (areaWidth - textWidth) / 2, cardY + 11.2f, graphics.text(230, opacity));
            return;
        }
        GpsCaption caption = GpsCaption.around(marker, width, height, textWidth);
        pin(graphics, marker, caption.pinX(), caption.pinY(), marker.size(), -1, opacity);
        float cardY = caption.cardY();
        graphics.clientRect(caption.cardX(), cardY, caption.cardWidth(), CARD_HEIGHT, opacity);
        float textX = caption.cardX() + (caption.cardWidth() - textWidth) / 2f;
        int text = graphics.text(230, opacity);
        // The reference's text shadow: a quarter of the colour at half alpha, one unit down and right.
        int shadow = Math.round(128 * opacity) << 24 | (text >> 16 & 0xFF) / 4 << 16 | (text >> 8 & 0xFF) / 4 << 8
            | (text & 0xFF) / 4;
        graphics.text(LABEL_SIZE, label, textX + 1, cardY + 11.2f + 1, shadow);
        graphics.text(LABEL_SIZE, label, textX, cardY + 11.2f, text);
    }

    /**
     * The pin at {@code x, y}, {@code size} square: tinted, or painted with the theme.
     *
     * @param alpha the alpha the pin is drawn at (0-255), or -1 for the colour's own
     */
    private static void pin(Canvas graphics, GpsView.Style2Marker marker, float x, float y, float size, int alpha,
                            float opacity) {
        if (marker.theme() == null) {
            int color = alpha < 0 ? Kit.fade(marker.color(), opacity) : Kit.with(marker.color(), alpha, opacity);
            graphics.image(MARKER, x, y, size, size, color);
            return;
        }
        int painted = alpha < 0 ? 255 : alpha;
        if (graphics.screenOpen()) {
            long now = graphics.millis();
            int moving = marker.theme().color(now, now * 0.0022 + x * 0.08 + y * 0.06);
            graphics.image(MARKER, x, y, size, size, Kit.with(moving, painted, opacity));
            return;
        }
        graphics.marker(marker.theme(), MARKER, x, y, size, size, painted / 255f * opacity);
    }
}
