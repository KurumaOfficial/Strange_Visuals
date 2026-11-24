package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/** Six-sided tubes along the edges of blocks reached by a style 4 jump wave. */
public final class Style4WaveOutline {

    private static final int SIDES = 6;
    private static final double[] COS = new double[SIDES];
    private static final double[] SIN = new double[SIDES];
    private static final double[] PLANE_COS = new double[SIDES];
    private static final double[] PLANE_SIN = new double[SIDES];
    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/particles/style4/glow_line.png");

    static {
        for (int i = 0; i < SIDES; i++) {
            COS[i] = Math.cos(Math.TAU * i / SIDES);
            SIN[i] = Math.sin(Math.TAU * i / SIDES);
            PLANE_COS[i] = Math.cos(Math.PI * i / SIDES);
            PLANE_SIN[i] = Math.sin(Math.PI * i / SIDES);
        }
    }

    private Style4WaveOutline() {
    }

    public static RenderType type(boolean glow) {
        return glow ? GLOW.glow() : WorldPipelines.TRANSLUCENT_TRIANGLES;
    }

    public static void draw(VertexConsumer vertices, Matrix4f pose, AABB box, Vec3 camera, double radius, int color, boolean glow) {
        double minX = box.minX - camera.x;
        double minY = box.minY - camera.y;
        double minZ = box.minZ - camera.z;
        double width = box.maxX - box.minX;
        double height = box.maxY - box.minY;
        double depth = box.maxZ - box.minZ;
        for (int corner = 0; corner < 8; corner++) {
            boolean highX = (corner & 1) != 0;
            boolean highY = (corner & 2) != 0;
            boolean highZ = (corner & 4) != 0;
            double x = minX + (highX ? width : 0.0);
            double y = minY + (highY ? height : 0.0);
            double z = minZ + (highZ ? depth : 0.0);
            if (!highX) {
                edge(vertices, pose, x, y, z, width, 0, radius, color, glow, highZ);
            }
            if (!highY) {
                edge(vertices, pose, x, y, z, height, 1, radius, color, glow, false);
            }
            if (!highZ) {
                edge(vertices, pose, x, y, z, depth, 2, radius, color, glow, !highX);
            }
        }
    }

    private static void edge(VertexConsumer out, Matrix4f pose, double x, double y, double z, double length,
                             int axis, double radius, int color, boolean glow, boolean reverse) {
        if (length < 0.001) {
            return;
        }
        if (!glow) {
            tube(out, pose, x, y, z, length, axis, radius, color);
            return;
        }
        int direction = reverse ? -1 : 1;
        double endX = x + (axis == 0 ? length : 0);
        double endY = y + (axis == 1 ? length : 0);
        double endZ = z + (axis == 2 ? length : 0);
        if (reverse) {
            glow(out, pose, endX, endY, endZ, x, y, z, axis, direction, radius * 3.0, color);
        } else {
            glow(out, pose, x, y, z, endX, endY, endZ, axis, direction, radius * 3.0, color);
        }
    }

    private static void tube(VertexConsumer out, Matrix4f pose, double x, double y, double z, double length,
                             int axis, double radius, int color) {
        double endX = x + (axis == 0 ? length : 0);
        double endY = y + (axis == 1 ? length : 0);
        double endZ = z + (axis == 2 ? length : 0);
        for (int face = 0; face < SIDES; face++) {
            int next = (face + 1) % SIDES;
            rim(out, pose, x, y, z, axis, radius, face, color);
            rim(out, pose, endX, endY, endZ, axis, radius, face, color);
            rim(out, pose, endX, endY, endZ, axis, radius, next, color);
            rim(out, pose, x, y, z, axis, radius, face, color);
            rim(out, pose, endX, endY, endZ, axis, radius, next, color);
            rim(out, pose, x, y, z, axis, radius, next, color);
        }
        for (int face = 1; face < SIDES - 1; face++) {
            out.addVertex(pose, (float) x, (float) y, (float) z).setColor(color);
            rim(out, pose, x, y, z, axis, radius, face, color);
            rim(out, pose, x, y, z, axis, radius, face + 1, color);
            out.addVertex(pose, (float) endX, (float) endY, (float) endZ).setColor(color);
            rim(out, pose, endX, endY, endZ, axis, radius, face + 1, color);
            rim(out, pose, endX, endY, endZ, axis, radius, face, color);
        }
    }

    private static void glow(VertexConsumer out, Matrix4f pose, double x, double y, double z,
                             double endX, double endY, double endZ, int axis, int direction, double radius, int color) {
        for (int plane = 0; plane < SIDES; plane++) {
            double u = PLANE_COS[plane] * radius * direction;
            double v = PLANE_SIN[plane] * radius;
            textured(out, pose, x, y, z, axis, -u, -v, 0f, 0f, color);
            textured(out, pose, endX, endY, endZ, axis, -u, -v, 1f, 0f, color);
            textured(out, pose, endX, endY, endZ, axis, u, v, 1f, 1f, color);
            textured(out, pose, x, y, z, axis, u, v, 0f, 1f, color);
        }
        glowCap(out, pose, x, y, z, axis, direction, -direction, radius, color);
        glowCap(out, pose, endX, endY, endZ, axis, direction, direction, radius, color);
    }

    private static void glowCap(VertexConsumer out, Matrix4f pose, double x, double y, double z,
                                int axis, int direction, int outward, double radius, int color) {
        for (int ring = 0; ring < 3; ring++) {
            float near = ring / 3f;
            float far = (ring + 1) / 3f;
            for (int side = 0; side < SIDES; side++) {
                int next = (side + 1) % SIDES;
                glowCapVertex(out, pose, x, y, z, axis, direction, outward, radius, near, side, color);
                glowCapVertex(out, pose, x, y, z, axis, direction, outward, radius, far, side, color);
                glowCapVertex(out, pose, x, y, z, axis, direction, outward, radius, far, next, color);
                glowCapVertex(out, pose, x, y, z, axis, direction, outward, radius, near, next, color);
            }
        }
    }

    private static void glowCapVertex(VertexConsumer out, Matrix4f pose, double x, double y, double z, int axis,
                                      int direction, int outward, double radius, float position, int side, int color) {
        double extension = position * radius * 0.3 * outward;
        double u = COS[side] * position;
        double v = SIN[side] * position;
        int fading = color & 0xFFFFFF | (int) ((color >>> 24) * (1f - position)) << 24;
        textured(out, pose, x + (axis == 0 ? extension : 0), y + (axis == 1 ? extension : 0),
            z + (axis == 2 ? extension : 0), axis, u * radius * direction, v * radius,
            (float) (0.5 + 0.5 * u), (float) (0.5 + 0.5 * v), fading);
    }

    private static void textured(VertexConsumer out, Matrix4f pose, double x, double y, double z, int axis,
                                 double u, double v, float texU, float texV, int color) {
        out.addVertex(pose, (float) (x + (axis == 0 ? 0.0 : axis == 1 ? v : u)),
            (float) (y + (axis == 1 ? 0.0 : v)), (float) (z + (axis == 0 ? -u : axis == 1 ? u : 0.0)))
            .setUv(texU, texV).setColor(color);
    }

    private static void rim(VertexConsumer out, Matrix4f pose, double x, double y, double z, int axis,
                            double radius, int corner, int color) {
        double u = radius * COS[corner];
        double v = radius * SIN[corner];
        out.addVertex(pose, (float) (x + (axis == 0 ? 0.0 : axis == 1 ? v : u)),
            (float) (y + (axis == 1 ? 0.0 : v)), (float) (z + (axis == 0 ? -u : axis == 1 ? u : 0.0)))
            .setColor(color);
    }
}
