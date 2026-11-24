package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.AABB;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The sixth style's hitbox view (ADR-0100): the whole box outlined, or three strokes at each of its
 * eight corners, optionally filled at a quarter opacity, and a two-block arrow along the look. Lines
 * are two units wide; corner strokes are not capped by the box's size.
 */
final class CornerHitboxes {

    /** Line width of every stroke. */
    static final float WIDTH = 2.0f;
    /** Opacity byte of the fill. */
    static final int FILL_ALPHA = 0x40;
    /** How far the look arrow reaches. */
    static final double ARROW_LENGTH = 2.0;

    private final Quaternionf turn = new Quaternionf();
    private final Vector3f axis = new Vector3f();
    private final Vector3f tip = new Vector3f();
    private static final Vector3f FORWARD = new Vector3f(1.0f, 0.0f, 0.0f);

    /** Length of a corner stroke for the "corner length" setting: a quarter of it. */
    static float cornerStroke(float setting) {
        return setting / 4.0f;
    }

    /** Size of the arrow's head: a tenth of its length, between 0.1 and 1. */
    static float headSize(double length) {
        return (float) Math.clamp(length * 0.1, 0.1, 1.0);
    }

    void corners(VertexConsumer lines, PoseStack.Pose pose, AABB box, int color, float stroke) {
        for (int index = 0; index < 8; index++) {
            boolean highX = (index & 1) != 0;
            boolean highY = (index & 2) != 0;
            boolean highZ = (index & 4) != 0;
            double x = highX ? box.maxX : box.minX;
            double y = highY ? box.maxY : box.minY;
            double z = highZ ? box.maxZ : box.minZ;
            WorldDraw.line(lines, pose, x, y, z, x + (highX ? -stroke : stroke), y, z, color, WIDTH);
            WorldDraw.line(lines, pose, x, y, z, x, y + (highY ? -stroke : stroke), z, color, WIDTH);
            WorldDraw.line(lines, pose, x, y, z, x, y, z + (highZ ? -stroke : stroke), color, WIDTH);
        }
    }

    /** A line from the start to the end with four short barbs at the end, as vanilla's arrow gizmo. */
    void arrow(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
               double x2, double y2, double z2, int color) {
        WorldDraw.line(lines, pose, x1, y1, z1, x2, y2, z2, color, WIDTH);
        double length = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1) + (z2 - z1) * (z2 - z1));
        if (length == 0) {
            return;
        }
        axis.set((float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1)).normalize();
        turn.rotationTo(FORWARD, axis);
        float size = headSize(length);
        barb(lines, pose, x2, y2, z2, -size, size, 0, color);
        barb(lines, pose, x2, y2, z2, -size, 0, size, color);
        barb(lines, pose, x2, y2, z2, -size, -size, 0, color);
        barb(lines, pose, x2, y2, z2, -size, 0, -size, color);
    }

    private void barb(VertexConsumer lines, PoseStack.Pose pose, double x, double y, double z,
                      float dx, float dy, float dz, int color) {
        turn.transform(dx, dy, dz, tip);
        WorldDraw.line(lines, pose, x, y, z, x + tip.x, y + tip.y, z + tip.z, color, WIDTH);
    }
}
