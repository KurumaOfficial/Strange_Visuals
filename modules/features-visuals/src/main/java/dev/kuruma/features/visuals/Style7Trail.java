package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The seventh style's movement trail behind the player: a ribbon as tall as the player with a line
 * along its top and bottom edge ("line"), or a glow at each point of the path ("sprites"). The path
 * is where the player was each frame; a point lives {@code length} seconds and fades from alpha 150
 * to nothing over them. Nothing is drawn from the first person.
 */
final class Style7Trail {

    static final int MAX_ALPHA = 150;
    static final float EDGE = 0.02f;
    static final float LINE_WIDTH = 3.0f;
    private static final double MIN_STEP_SQR = 1.0e-4;
    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/particles/style7/glow.png");

    /** A place on the path and when the player was there (milliseconds). */
    record Point(Vec3 at, long millis) {}

    private final List<Point> points = new ArrayList<>();
    private final Vector3f corner = new Vector3f();
    private final Vector3f normal = new Vector3f();

    void clear() {
        points.clear();
    }

    boolean isEmpty() {
        return points.isEmpty();
    }

    List<Point> points() {
        return points;
    }

    static int capacity(float length) {
        return Math.max((int) (length * 240.0f), 120);
    }

    /** The alpha of a point of {@code born} at {@code now}, with the trail {@code length} seconds long. */
    static int alpha(long born, long now, double length) {
        double span = length * 1000.0;
        double left = span - (now - born);
        double fraction = span <= 0.0 ? 0.0 : left / span;
        return Math.clamp((int) (MAX_ALPHA * fraction), 0, MAX_ALPHA);
    }

    /** Drops what is older than {@code length}, and adds {@code position} if it has moved. */
    void record(long now, Vec3 position, float length) {
        long span = Math.max((long) (length * 1000.0), 1L);
        points.removeIf(point -> now - point.millis() > span);
        if (points.isEmpty() || points.get(points.size() - 1).at().distanceToSqr(position) > MIN_STEP_SQR) {
            points.add(new Point(position, now));
            int most = capacity(length);
            if (points.size() > most) {
                points.subList(0, points.size() - most).clear();
            }
        }
    }

    /** The ribbon between the feet and the head of the player along the path, with its two edge lines. */
    void renderLine(WorldRender.Context context, long now, float length, int rgb, float height) {
        List<Point> seen = new ArrayList<>(points.size());
        for (Point point : points) {
            if (alpha(point.millis(), now, length) > 0) {
                seen.add(point);
            }
        }
        if (seen.size() < 2) {
            return;
        }
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        int base = rgb & 0x00FFFFFF;
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        for (int i = 0; i < seen.size() - 1; i++) {
            Point a = seen.get(i);
            Point b = seen.get(i + 1);
            int ca = base | alpha(a.millis(), now, length) << 24;
            int cb = base | alpha(b.millis(), now, length) << 24;
            float ax = (float) (a.at().x - camera.x);
            float ay = (float) (a.at().y - camera.y);
            float az = (float) (a.at().z - camera.z);
            float bx = (float) (b.at().x - camera.x);
            float by = (float) (b.at().y - camera.y);
            float bz = (float) (b.at().z - camera.z);
            quads.addVertex(pose, ax, ay + EDGE, az).setColor(ca);
            quads.addVertex(pose, ax, ay + height - EDGE, az).setColor(ca);
            quads.addVertex(pose, bx, by + height - EDGE, bz).setColor(cb);
            quads.addVertex(pose, bx, by + EDGE, bz).setColor(cb);
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (int i = 0; i < seen.size() - 1; i++) {
            Point a = seen.get(i);
            Point b = seen.get(i + 1);
            int ca = base | alpha(a.millis(), now, length) << 24;
            int cb = base | alpha(b.millis(), now, length) << 24;
            float ax = (float) (a.at().x - camera.x);
            float ay = (float) (a.at().y - camera.y);
            float az = (float) (a.at().z - camera.z);
            float bx = (float) (b.at().x - camera.x);
            float by = (float) (b.at().y - camera.y);
            float bz = (float) (b.at().z - camera.z);
            line(lines, pose, ax, ay + EDGE, az, bx, by + EDGE, bz, ca, cb);
            line(lines, pose, ax, ay + height - EDGE, az, bx, by + height - EDGE, bz, ca, cb);
        }
    }

    private void line(VertexConsumer lines, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2,
                      float z2, int first, int second) {
        normal.set(x2 - x1, y2 - y1, z2 - z1);
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, x1, y1, z1).setColor(first).setNormal(pose, normal).setLineWidth(LINE_WIDTH);
        lines.addVertex(pose, x2, y2, z2).setColor(second).setNormal(pose, normal).setLineWidth(LINE_WIDTH);
    }

    /** A glow turned to the camera at the middle of the player's height on each point of the path. */
    void renderSprites(WorldRender.Context context, Camera view, long now, float length, float size, int rgb,
                       float height) {
        RenderType type = null;
        VertexConsumer buffer = null;
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        float half = size * 0.1f;
        for (Point point : points) {
            int alpha = alpha(point.millis(), now, length);
            if (alpha <= 0) {
                continue;
            }
            if (buffer == null) {
                type = GLOW.type(WorldPipelines.Blend.TRANSLUCENT, true);
                if (type == null) {
                    return;
                }
                buffer = context.buffers().getBuffer(type);
            }
            float x = (float) (point.at().x - camera.x);
            float y = (float) (point.at().y - camera.y + height * 0.5);
            float z = (float) (point.at().z - camera.z);
            int color = rgb & 0x00FFFFFF | alpha << 24;
            corner(buffer, pose, view, x, y, z, -half, half, 0f, 0f, color);
            corner(buffer, pose, view, x, y, z, half, half, 1f, 0f, color);
            corner(buffer, pose, view, x, y, z, half, -half, 1f, 1f, color);
            corner(buffer, pose, view, x, y, z, -half, -half, 0f, 1f, color);
        }
    }

    private void corner(VertexConsumer buffer, PoseStack.Pose pose, Camera view, float x, float y, float z, float u,
                        float v, float texU, float texV, int color) {
        Vector3f offset = view.rotation().transform(corner.set(u, v, 0f));
        buffer.addVertex(pose, x + offset.x, y + offset.y, z + offset.z).setUv(texU, texV).setColor(color);
    }
}
