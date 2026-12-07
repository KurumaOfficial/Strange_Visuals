package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3dc;

/** A box outline made of translucent octagonal tubes, depth tested or seen through walls. */
public final class WorldBoxOutline {

    private static final int SIDES = 8;
    private static final double[] RING_X = new double[SIDES];
    private static final double[] RING_Y = new double[SIDES];

    static {
        for (int i = 0; i < SIDES; i++) {
            double angle = i * (Math.TAU / SIDES);
            RING_X[i] = Math.cos(angle);
            RING_Y[i] = Math.sin(angle);
        }
    }

    private WorldBoxOutline() {
    }

    /**
     * Draws camera-relative geometry for the supplied world-space bounds. With a positive
     * `cornerLength`, each edge is shortened to separate segments at its two endpoints.
     */
    public static void draw(WorldRender.Context context, Vector3dc min, Vector3dc max, int outline, int fill,
                            double radius, double cornerLength) {
        draw(context, min, max, outline, fill, radius, cornerLength, false);
    }

    /** As {@link #draw(WorldRender.Context, Vector3dc, Vector3dc, int, int, double, double)}; {@code through} draws over blocks. */
    public static void draw(WorldRender.Context context, Vector3dc min, Vector3dc max, int outline, int fill,
                            double radius, double cornerLength, boolean through) {
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        double x1 = min.x() - camera.x;
        double y1 = min.y() - camera.y;
        double z1 = min.z() - camera.z;
        double x2 = max.x() - camera.x;
        double y2 = max.y() - camera.y;
        double z2 = max.z() - camera.z;
        if ((fill >>> 24) != 0) {
            var quadType = through ? WorldPipelines.TRANSLUCENT_QUADS_THROUGH : WorldPipelines.TRANSLUCENT_QUADS;
            VertexConsumer quads = context.buffers().getBuffer(quadType);
            fillBox(quads, pose, fill, x1, y1, z1, x2, y2, z2);
            context.flush(quadType);
        }
        if ((outline >>> 24) == 0) {
            return;
        }
        VertexConsumer tubes = context.buffers().getBuffer(through ? WorldPipelines.TRANSLUCENT_TRIANGLES_THROUGH
            : WorldPipelines.TRANSLUCENT_TRIANGLES);
        edges(tubes, pose, x1, y1, z1, x2, y2, z2, radius, cornerLength, outline);
    }

    private static void edges(VertexConsumer vertices, PoseStack.Pose pose, double x1, double y1, double z1,
                              double x2, double y2, double z2, double radius, double cornerLength, int color) {
        boolean corners = cornerLength > 0;
        double dx = corners ? Math.min(cornerLength, (x2 - x1) * 0.5) : x2 - x1;
        double dy = corners ? Math.min(cornerLength, (y2 - y1) * 0.5) : y2 - y1;
        double dz = corners ? Math.min(cornerLength, (z2 - z1) * 0.5) : z2 - z1;
        for (int i = 0; i < 8; i++) {
            boolean highX = (i & 1) != 0;
            boolean highY = (i & 2) != 0;
            boolean highZ = (i & 4) != 0;
            double x = highX ? x2 : x1;
            double y = highY ? y2 : y1;
            double z = highZ ? z2 : z1;
            if (corners || !highX) {
                tube(vertices, pose, radius, color, 0, x, y, z, x + (highX ? -dx : dx), y, z);
            }
            if (corners || !highY) {
                tube(vertices, pose, radius, color, 1, x, y, z, x, y + (highY ? -dy : dy), z);
            }
            if (corners || !highZ) {
                tube(vertices, pose, radius, color, 2, x, y, z, x, y, z + (highZ ? -dz : dz));
            }
        }
    }

    private static void tube(VertexConsumer vertices, PoseStack.Pose pose, double radius, int color, int axis,
                             double x1, double y1, double z1, double x2, double y2, double z2) {
        if (Math.abs(x2 - x1) + Math.abs(y2 - y1) + Math.abs(z2 - z1) < 0.001) {
            return;
        }
        for (int side = 0; side < SIDES; side++) {
            int next = (side + 1) % SIDES;
            ringVertex(vertices, pose, x1, y1, z1, radius, axis, side, color);
            ringVertex(vertices, pose, x2, y2, z2, radius, axis, side, color);
            ringVertex(vertices, pose, x2, y2, z2, radius, axis, next, color);
            ringVertex(vertices, pose, x1, y1, z1, radius, axis, side, color);
            ringVertex(vertices, pose, x2, y2, z2, radius, axis, next, color);
            ringVertex(vertices, pose, x1, y1, z1, radius, axis, next, color);
        }
        cap(vertices, pose, x1, y1, z1, radius, axis, color);
        cap(vertices, pose, x2, y2, z2, radius, axis, color);
    }

    private static void cap(VertexConsumer vertices, PoseStack.Pose pose, double x, double y, double z,
                            double radius, int axis, int color) {
        for (int side = 0; side < SIDES; side++) {
            vertices.addVertex(pose, (float) x, (float) y, (float) z).setColor(color);
            ringVertex(vertices, pose, x, y, z, radius, axis, side, color);
            ringVertex(vertices, pose, x, y, z, radius, axis, (side + 1) % SIDES, color);
        }
    }

    private static void ringVertex(VertexConsumer vertices, PoseStack.Pose pose, double x, double y, double z,
                                   double radius, int axis, int side, int color) {
        double u = RING_X[side] * radius;
        double v = RING_Y[side] * radius;
        float px = (float) (x + (axis == 0 ? 0 : u));
        float py = (float) (y + (axis == 1 ? 0 : axis == 0 ? u : v));
        float pz = (float) (z + (axis == 2 ? 0 : v));
        vertices.addVertex(pose, px, py, pz).setColor(color);
    }

    /** Submits the six faces of a camera-relative box to a position-colour quad buffer. */
    public static void fillBox(VertexConsumer quads, PoseStack.Pose pose, int color,
                               double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        float x1 = (float) minX;
        float y1 = (float) minY;
        float z1 = (float) minZ;
        float x2 = (float) maxX;
        float y2 = (float) maxY;
        float z2 = (float) maxZ;
        quad(quads, pose, color, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
        quad(quads, pose, color, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        quad(quads, pose, color, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
        quad(quads, pose, color, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        quad(quads, pose, color, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
        quad(quads, pose, color, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
    }

    private static void quad(VertexConsumer quads, PoseStack.Pose pose, int color, float ax, float ay, float az,
                             float bx, float by, float bz, float cx, float cy, float cz, float dx, float dy, float dz) {
        quads.addVertex(pose, ax, ay, az).setColor(color);
        quads.addVertex(pose, bx, by, bz).setColor(color);
        quads.addVertex(pose, cx, cy, cz).setColor(color);
        quads.addVertex(pose, dx, dy, dz).setColor(color);
    }
}
