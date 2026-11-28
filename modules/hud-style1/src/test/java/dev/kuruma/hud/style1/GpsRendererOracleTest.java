package dev.kuruma.hud.style1;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.junit.jupiter.api.Test;

/**
 * The oracle of this style's GPS element (ADR-0134): every drawing call - what, where, how big,
 * in which colours, under which turn of the pose - for some hundreds of GPS states (arrow at a
 * point or round the crosshair, outline or fill, the marker in and out of view, the distance on
 * the arrow or the marker above, after or below, style 2's pin and edge card with and without a
 * theme and a screen open, waypoint hints), the clock and the text widths fixed. Recorded from
 * the earlier code and compared bit for bit.
 */
final class GpsRendererOracleTest {

    static final class View implements GpsView {
        boolean active;
        boolean arrowShown;
        Anchor anchor = Anchor.POINT;
        boolean outlineArrow;
        float arrowSize;
        float radius;
        float arrowAngle;
        boolean markerShown;
        float markerSize;
        float markerX;
        float markerY;
        boolean distanceShown;
        DistanceAt distanceAt = DistanceAt.ARROW;
        TextPlace textPlace = TextPlace.FOLLOW;
        int distanceColor;
        float distance;
        Style2Marker marker;
        List<WaypointHint> waypoints = List.of();

        @Override public boolean active() { return active; }
        @Override public boolean arrowShown() { return arrowShown; }
        @Override public Anchor anchor() { return anchor; }
        @Override public boolean outlineArrow() { return outlineArrow; }
        @Override public float arrowSize() { return arrowSize; }
        @Override public float radius() { return radius; }
        @Override public float arrowAngle() { return arrowAngle; }
        @Override public boolean markerShown() { return markerShown; }
        @Override public float markerSize() { return markerSize; }
        @Override public float markerX() { return markerX; }
        @Override public float markerY() { return markerY; }
        @Override public boolean distanceShown() { return distanceShown; }
        @Override public DistanceAt distanceAt() { return distanceAt; }
        @Override public TextPlace textPlace() { return textPlace; }
        @Override public int distanceColor() { return distanceColor; }
        @Override public float distance() { return distance; }
        @Override public Style2Marker style2Marker() { return marker; }
        @Override public List<WaypointHint> waypoints() { return waypoints; }

        String describe() {
            Object[] parts = {active, arrowShown, anchor, outlineArrow, arrowSize, radius, arrowAngle, markerShown, markerSize,
                markerX, markerY, distanceShown, distanceAt, textPlace, distanceColor, distance,
                marker == null ? "-" : OracleTrace.record(marker), waypoints};
            StringBuilder out = new StringBuilder();
            for (Object part : parts) {
                out.append(part instanceof List<?> list ? hints(list) : OracleTrace.word(part)).append(' ');
            }
            return out.toString().trim();
        }

        private static String hints(List<?> list) {
            StringBuilder out = new StringBuilder("[");
            for (Object hint : list) {
                // The six parts a hint had when the trace was recorded; the compass reads no others.
                GpsView.WaypointHint point = (GpsView.WaypointHint) hint;
                out.append("WaypointHint(").append(OracleTrace.word(point.heading())).append(' ')
                    .append(OracleTrace.word(point.radius())).append(' ').append(OracleTrace.word(point.arrowColor()))
                    .append(' ').append(OracleTrace.word(point.textColor())).append(' ')
                    .append(OracleTrace.word(point.label())).append(' ').append(OracleTrace.word(point.shaded()))
                    .append(") ");
            }
            return out.append(']').toString();
        }
    }

    static String texture(GuiTexture texture) {
        try {
            var resource = GuiTexture.class.getDeclaredField("resource");
            var mipmapped = GuiTexture.class.getDeclaredField("mipmapped");
            resource.setAccessible(true);
            mipmapped.setAccessible(true);
            return resource.get(texture) + (mipmapped.getBoolean(texture) ? "+mip" : "");
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    static String pose(Matrix3x2fStack pose) {
        Matrix3x2f m = new Matrix3x2f(pose);
        return OracleTrace.word(new float[] {m.m00, m.m01, m.m10, m.m11, m.m20, m.m21});
    }

    static final class Recorder implements GpsRenderer.Canvas {
        final OracleTrace trace;
        final Matrix3x2fStack pose = new Matrix3x2fStack(16);
        float width;
        float height;
        float yaw;
        boolean screen;
        long millis;

        Recorder(OracleTrace trace) {
            this.trace = trace;
        }

        private void call(Object... parts) {
            Object[] all = new Object[parts.length + 1];
            System.arraycopy(parts, 0, all, 0, parts.length);
            all[parts.length] = "pose " + GpsRendererOracleTest.pose(pose);
            trace.line(all);
        }

        @Override public float width() { return width; }
        @Override public float height() { return height; }
        @Override public float cameraYaw() { return yaw; }
        @Override public boolean screenOpen() { return screen; }
        @Override public long millis() { return millis; }
        @Override public Matrix3x2fStack pose() { return pose; }

        @Override
        public void gradientSprite(GuiTexture texture, float x, float y, float width, float height, int top, int bottom,
                                   boolean glow) {
            call("gradientSprite", texture(texture), x, y, width, height, Integer.toHexString(top), Integer.toHexString(bottom), glow);
        }

        @Override
        public void rotatedGradientSprite(GuiTexture texture, float x, float y, float size, float radians, int top, int bottom) {
            call("rotatedGradientSprite", texture(texture), x, y, size, radians, Integer.toHexString(top), Integer.toHexString(bottom));
        }

        @Override
        public void marker(Style2ShaderTheme theme, GuiTexture shape, float x, float y, float width, float height, float alpha) {
            call("marker", theme, texture(shape), x, y, width, height, alpha);
        }

        @Override
        public int accent() {
            trace.line("accent");
            return 0x3A7BF0;
        }

        @Override
        public int text(float alpha) {
            trace.line("text colour", alpha);
            return Math.round(alpha * 255) << 24 | 0xE6E6F0;
        }

        @Override
        public int rect(float alpha) {
            trace.line("rect colour", alpha);
            return Math.round(alpha * 255) << 24 | 0x14141C;
        }

        @Override
        public float boldWidth(float size, String text) {
            float width = size * 0.31f * text.length() + 0.75f;
            trace.line("boldWidth", size, text, width);
            return width;
        }

        @Override
        public float cell(float size) {
            trace.line("cell", size);
            return size * 1.21f;
        }

        @Override
        public void boldText(float size, String text, float x, float y, int color) {
            call("boldText", size, text, x, y, Integer.toHexString(color));
        }

        @Override
        public void sprite(GuiTexture texture, float x, float y, float width, float height, int color) {
            call("sprite", texture(texture), x, y, width, height, Integer.toHexString(color));
        }

        @Override
        public void insetRect(float x, float y, float width, float height, float radius, float smoothness, int color) {
            call("insetRect", x, y, width, height, radius, smoothness, Integer.toHexString(color));
        }

        @Override
        public void panel(float x, float y, float width, float height, float topLeft, float topRight, float bottomRight,
                          float bottomLeft, int tint, float opacity) {
            call("panel", x, y, width, height, topLeft, topRight, bottomRight, bottomLeft, Integer.toHexString(tint), opacity);
        }
    }


    @Test
    void drawsTheGpsAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        Recorder canvas = new Recorder(trace);
        GpsRenderer renderer = new GpsRenderer(null, dev.kuruma.render.SurfaceLook.STYLE1);
        SplittableRandom random = new SplittableRandom(21);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        for (int i = 0; i < 700; i++) {
            View view = new View();
            view.active = i % 13 != 0;
            view.arrowShown = random.nextInt(4) != 0;
            view.anchor = random.nextBoolean() ? GpsView.Anchor.POINT : GpsView.Anchor.CROSSHAIR;
            view.outlineArrow = random.nextBoolean();
            view.arrowSize = (float) random.nextDouble(6, 40);
            view.radius = (float) random.nextDouble(0, 80);
            view.arrowAngle = (float) random.nextDouble(-400, 400);
            view.markerShown = random.nextInt(3) != 0;
            view.markerSize = (float) random.nextDouble(6, 30);
            view.markerX = random.nextInt(15) == 0 ? Float.NaN : (float) random.nextDouble(-200, 700);
            view.markerY = (float) random.nextDouble(-200, 500);
            view.distanceShown = random.nextInt(4) != 0;
            view.distanceAt = random.nextBoolean() ? GpsView.DistanceAt.ARROW : GpsView.DistanceAt.LOCATION_ICON;
            view.textPlace = GpsView.TextPlace.values()[random.nextInt(3)];
            view.distanceColor = random.nextInt();
            view.distance = random.nextInt(9) == 0 ? (float) random.nextDouble(0, 0.2) : (float) random.nextDouble(0, 40000);
            if (random.nextInt(4) == 0) {
                view.marker = new GpsView.Style2Marker((float) random.nextDouble(-50, 600), (float) random.nextDouble(-50, 400),
                    random.nextBoolean(), (float) random.nextDouble(8, 48), random.nextInt(),
                    random.nextBoolean() ? themes[random.nextInt(themes.length)] : null,
                    new String[] {"12.3m", "1.4km", "", "Base 7", "\u0436\u0443\u043a 999m"}[random.nextInt(5)]);
            }
            if (random.nextInt(3) == 0) {
                List<GpsView.WaypointHint> hints = new ArrayList<>();
                for (int k = random.nextInt(4); k >= 0; k--) {
                    hints.add(new GpsView.WaypointHint((float) random.nextDouble(-7, 7), (float) random.nextDouble(20, 120),
                        random.nextInt(), random.nextInt(), new String[] {"home", "A", "mine 2", "", "x"}[random.nextInt(5)],
                        random.nextBoolean(), "", null, "", "", null));
                }
                view.waypoints = hints;
            }
            HudBox box = new HudBox();
            box.opacity(new float[] {1f, 0.5f, 0.0f, 0.73f, 0.999f}[i % 5]);
            canvas.width = new float[] {640f, 427f, 1920f, 320f}[i % 4];
            canvas.height = new float[] {360f, 240f, 1080f, 180f}[i % 4];
            canvas.yaw = (float) random.nextDouble(-720, 720);
            canvas.screen = random.nextInt(3) == 0;
            canvas.millis = 1_764_000_000_000L + i * 37L;
            trace.line("state", i, view.describe(), box.opacity(), canvas.width, canvas.height, canvas.yaw, canvas.screen);
            renderer.draw(canvas, view, box);
            trace.line("pose after", pose(canvas.pose));
            HudBox measured = new HudBox();
            renderer.measure(view, measured);
            trace.line("measure", measured.width(), measured.height(), measured.pinned());
        }
        trace.verify("gps-renderer");
    }
}
