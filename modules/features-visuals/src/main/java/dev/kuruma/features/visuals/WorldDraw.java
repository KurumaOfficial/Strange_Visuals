package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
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
        Vector3f normal = NORMAL.set((float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1));
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, (float) x1, (float) y1, (float) z1).setColor(color).setNormal(pose, normal).setLineWidth(width);
        lines.addVertex(pose, (float) x2, (float) y2, (float) z2).setColor(color).setNormal(pose, normal).setLineWidth(width);
    }

    /** The twelve edges of {@code box}. */
    static void boxLines(VertexConsumer lines, PoseStack.Pose pose, AABB box, int color, float width) {
        double x1 = box.minX;
        double y1 = box.minY;
        double z1 = box.minZ;
        double x2 = box.maxX;
        double y2 = box.maxY;
        double z2 = box.maxZ;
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

    /** The six faces of {@code box}. */
    static void fillBox(VertexConsumer quads, PoseStack.Pose pose, AABB box, int color) {
        float x1 = (float) box.minX;
        float y1 = (float) box.minY;
        float z1 = (float) box.minZ;
        float x2 = (float) box.maxX;
        float y2 = (float) box.maxY;
        float z2 = (float) box.maxZ;
        quad(quads, pose, color, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
        quad(quads, pose, color, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
        quad(quads, pose, color, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
        quad(quads, pose, color, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        quad(quads, pose, color, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
        quad(quads, pose, color, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
    }

    static void quad(VertexConsumer quads, PoseStack.Pose pose, int color, float ax, float ay, float az,
                     float bx, float by, float bz, float cx, float cy, float cz, float dx, float dy, float dz) {
        quads.addVertex(pose, ax, ay, az).setColor(color);
        quads.addVertex(pose, bx, by, bz).setColor(color);
        quads.addVertex(pose, cx, cy, cz).setColor(color);
        quads.addVertex(pose, dx, dy, dz).setColor(color);
    }

    /** {@code color} with its alpha scaled by {@code factor}, rounded as the reference does. */
    static int fade(int color, float factor) {
        return color & 0x00FFFFFF | Math.round((color >>> 24) * factor) << 24;
    }
}
