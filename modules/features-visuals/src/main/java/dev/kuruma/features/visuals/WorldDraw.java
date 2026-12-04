package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.WorldBoxOutline;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3f;

/**
 * Lines and filled boxes in the world, in camera-relative coordinates, as the reference's
 * {@code Render3DUtil} drew them: lines {@code width} pixels wide, fills as translucent quads,
 * both depth-tested.
 *
 * <p>The world's buffers share one builder: asking for another render type finishes the previous
 * one, so a caller draws everything of one type before it asks for the next.
 */
final class WorldDraw {

    private WorldDraw() {
    }

    /** Reused for every line's direction; world drawing runs on the render thread only. */
    private static final Vector3f NORMAL = new Vector3f();

    static void line(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                     double x2, double y2, double z2, int color, float width) {
        line(lines, pose, x1, y1, z1, x2, y2, z2, color, color, width);
    }

    static void line(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                     double x2, double y2, double z2, int startColor, int endColor, float width) {
        Vector3f normal = NORMAL.set((float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1));
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, (float) x1, (float) y1, (float) z1).setColor(startColor).setNormal(pose, normal).setLineWidth(width);
        lines.addVertex(pose, (float) x2, (float) y2, (float) z2).setColor(endColor).setNormal(pose, normal).setLineWidth(width);
    }

    /** The twelve edges of {@code box}. */
    static void boxLines(VertexConsumer lines, PoseStack.Pose pose, AABB box, int color, float width) {
        boxLines(lines, pose, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, color, width);
    }

    static void boxLines(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                         double x2, double y2, double z2, int color, float width) {
        line(lines, pose, x1, y1, z1, x2, y1, z1, color, width);
        line(lines, pose, x2, y1, z1, x2, y1, z2, color, width);
        line(lines, pose, x2, y1, z2, x1, y1, z2, color, width);
        line(lines, pose, x1, y1, z2, x1, y1, z1, color, width);
        line(lines, pose, x1, y2, z1, x2, y2, z1, color, width);
        line(lines, pose, x2, y2, z1, x2, y2, z2, color, width);
        line(lines, pose, x2, y2, z2, x1, y2, z2, color, width);
        line(lines, pose, x1, y2, z2, x1, y2, z1, color, width);
        line(lines, pose, x1, y1, z1, x1, y2, z1, color, width);
        line(lines, pose, x2, y1, z1, x2, y2, z1, color, width);
        line(lines, pose, x2, y1, z2, x2, y2, z2, color, width);
        line(lines, pose, x1, y1, z2, x1, y2, z2, color, width);
    }

    /** The twelve edges of a box as dashes of {@code dash} long, spread evenly along each edge (see {@link #dashedLine}). */
    static void dashedBoxLines(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                               double x2, double y2, double z2, int color, float width, float dash) {
        dashedLine(lines, pose, x1, y1, z1, x2, y1, z1, color, width, dash);
        dashedLine(lines, pose, x2, y1, z1, x2, y1, z2, color, width, dash);
        dashedLine(lines, pose, x2, y1, z2, x1, y1, z2, color, width, dash);
        dashedLine(lines, pose, x1, y1, z2, x1, y1, z1, color, width, dash);
        dashedLine(lines, pose, x1, y2, z1, x2, y2, z1, color, width, dash);
        dashedLine(lines, pose, x2, y2, z1, x2, y2, z2, color, width, dash);
        dashedLine(lines, pose, x2, y2, z2, x1, y2, z2, color, width, dash);
        dashedLine(lines, pose, x1, y2, z2, x1, y2, z1, color, width, dash);
        dashedLine(lines, pose, x1, y1, z1, x1, y2, z1, color, width, dash);
        dashedLine(lines, pose, x2, y1, z1, x2, y2, z1, color, width, dash);
        dashedLine(lines, pose, x2, y1, z2, x2, y2, z2, color, width, dash);
        dashedLine(lines, pose, x1, y1, z2, x1, y2, z2, color, width, dash);
    }

    /**
     * A line as dashes of {@code dash} long (at least 0.01), the first at its start and the last ending at
     * its end, the gaps between them equal; a line no longer than two dashes is drawn whole.
     */
    static void dashedLine(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                           double x2, double y2, double z2, int color, float width, float dash) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 0.001f) {
            return;
        }
        float segment = Math.max(dash, 0.01f);
        if (length <= segment * 2.0f) {
            line(lines, pose, x1, y1, z1, x2, y2, z2, color, width);
            return;
        }
        int count = Style7Boxes.dashCount(length, dash);
        float stride = segment + (length - segment * count) / (count - 1);
        for (int i = 0; i < count; i++) {
            float from = stride * i / length;
            float to = (i == count - 1 ? length : stride * i + segment) / length;
            line(lines, pose, x1 + dx * from, y1 + dy * from, z1 + dz * from, x1 + dx * to, y1 + dy * to, z1 + dz * to,
                color, width);
        }
    }

    /** Three short segments at each corner, capped at half the adjacent edge. */
    static void cornerLines(VertexConsumer lines, PoseStack.Pose pose, double minX, double minY, double minZ,
                            double maxX, double maxY, double maxZ, int color, float width, float corner) {
        if (corner == 0 || color >>> 24 == 0) {
            return;
        }
        double dx = Math.min(corner, (maxX - minX) / 2.0);
        double dy = Math.min(corner, (maxY - minY) / 2.0);
        double dz = Math.min(corner, (maxZ - minZ) / 2.0);
        for (int index = 0; index < 8; index++) {
            boolean highX = (index & 1) != 0;
            boolean highY = (index & 2) != 0;
            boolean highZ = (index & 4) != 0;
            double x = highX ? maxX : minX;
            double y = highY ? maxY : minY;
            double z = highZ ? maxZ : minZ;
            line(lines, pose, x, y, z, x + (highX ? -dx : dx), y, z, color, width);
            line(lines, pose, x, y, z, x, y + (highY ? -dy : dy), z, color, width);
            line(lines, pose, x, y, z, x, y, z + (highZ ? -dz : dz), color, width);
        }
    }

    /** The six faces of {@code box}. */
    static void fillBox(VertexConsumer quads, PoseStack.Pose pose, AABB box, int color) {
        WorldBoxOutline.fillBox(quads, pose, color,
            box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ);
    }

    /** {@code color} with its alpha scaled by {@code factor}, rounded as the reference does. */
    static int fade(int color, float factor) {
        return color & 0x00FFFFFF | Math.round((color >>> 24) * factor) << 24;
    }
}
