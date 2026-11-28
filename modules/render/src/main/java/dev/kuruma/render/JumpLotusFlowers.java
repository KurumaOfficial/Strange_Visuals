package dev.kuruma.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The sixth style's lotus jump flower (ADR-0243): a glowing flower opening in tiers from the jump
 * spot, a ball of light with pollen in its heart and a soft glow on the ground, the petals burning
 * away at the end. The petals are curved strips in three tiers, their outline cut by the shader; the
 * heart and the ground are squares. All geometry is built here relative to the camera each frame and
 * drawn by {@link ModelForms} with the 2.0 reference's own fragment shader. Render thread.
 */
public final class JumpLotusFlowers {

    /** Petals in the outer, middle and inner tier. */
    static final int[] PETALS = {9, 8, 6};
    /** How far each tier ends up from upright, in degrees above flat. */
    private static final float[] OPEN = {14.0f, 38.0f, 66.0f};
    /** Petal lengths in units of the flower's size. */
    private static final float[] LENGTH = {0.92f, 0.74f, 0.54f};
    private static final float[] START = {0.0f, 0.08f, 0.16f};
    private static final int SEGMENTS = 6;
    private static final int UNIFORM_BYTES = 96;
    private static final int PART_PETALS = 0;
    private static final int PART_CORE = 1;
    private static final int PART_GROUND = 2;

    private JumpLotusFlowers() {
    }

    /** How open tier {@code tier} is at {@code progress}: 0 closed, 1 open. */
    static float bloom(int tier, float progress) {
        float t = Math.clamp((progress - START[tier]) / 0.3f, 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    /** The petals' angle above flat, in radians, at {@code bloom}: nearly upright when closed. */
    static float elevation(int tier, float bloom) {
        float closed = 84.0f;
        return (float) Math.toRadians(closed + (OPEN[tier] - closed) * bloom);
    }

    /**
     * Draws one flower now.
     *
     * @param pose     the world pose the camera-relative position is given in
     * @param size     the flower's reach, in blocks
     * @param progress share of its life, 0 to 1
     * @param seconds  seconds since the jump
     * @param seed     0 to 1
     * @param argb     the colour; its alpha scales the whole flower
     */
    public static void draw(Matrix4f pose, float x, float y, float z, float size, float progress, float seconds,
                            float seed, int argb) {
        Matrix4f rotation = new Matrix4f(pose);
        rotation.setTranslation(0.0f, 0.0f, 0.0f);
        Vector3f right = new Vector3f(pose.m00(), pose.m10(), pose.m20()).normalize();
        Vector3f up = new Vector3f(pose.m01(), pose.m11(), pose.m21()).normalize();
        ModelForms.Shader shader = ModelForms.Shader.LOTUS;
        // The ground glow first, then the petals, the heart last.
        ByteBuffer ground = ModelForms.allocate(shader, 6);
        quad(ground, x, y + 0.015f, z, new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), size * 1.25f,
            new Vector3f(0.0f, 1.0f, 0.0f));
        ModelForms.drawOnce(shader, ModelForms.Pass.GLOW, ground, 6, null,
            uniforms(rotation, PART_GROUND, progress, seconds, seed, argb));
        int petals = 0;
        for (int count : PETALS) {
            petals += count;
        }
        ByteBuffer buffer = ModelForms.allocate(shader, petals * SEGMENTS * 6);
        int vertices = 0;
        for (int tier = 0; tier < PETALS.length; tier++) {
            float open = bloom(tier, progress);
            float elevation = elevation(tier, open);
            float turn = seed * 6.2831855f + tier * 3.1415927f / PETALS[tier];
            for (int i = 0; i < PETALS[tier]; i++) {
                float azimuth = turn + i * 6.2831855f / PETALS[tier];
                vertices += petal(buffer, x, y, z, azimuth, elevation, tier, size, open);
            }
        }
        ModelForms.drawOnce(shader, ModelForms.Pass.GLOW, buffer, vertices, null,
            uniforms(rotation, PART_PETALS, progress, seconds, seed, argb));
        ByteBuffer core = ModelForms.allocate(shader, 6);
        quad(core, x, y + size * 0.3f, z, right, up, size * 0.5f, new Vector3f(right).cross(up));
        ModelForms.drawOnce(shader, ModelForms.Pass.GLOW, core, 6, null,
            uniforms(rotation, PART_CORE, progress, seconds, seed, argb));
    }

    /** One petal as a curved strip of {@link #SEGMENTS} quads; returns its vertex count. */
    private static int petal(ByteBuffer buffer, float x, float y, float z, float azimuth, float elevation, int tier,
                             float size, float open) {
        float length = LENGTH[tier] * size;
        float half = length * 0.3f;
        float radialX = (float) Math.cos(azimuth);
        float radialZ = (float) Math.sin(azimuth);
        float sideX = -radialZ;
        float sideZ = radialX;
        float curl = (float) Math.toRadians(34.0f) * (0.4f + 0.6f * open);
        float baseRadius = (0.1f - tier * 0.03f) * size;
        float px = x + radialX * baseRadius;
        float py = y + 0.03f + tier * 0.035f * size;
        float pz = z + radialZ * baseRadius;
        float[] ring = new float[(SEGMENTS + 1) * 9];
        for (int s = 0; s <= SEGMENTS; s++) {
            float v = s / (float) SEGMENTS;
            float angle = elevation + curl * v;
            // Tangent of the strip at this ring, and its normal facing outwards and up.
            float tangentRadial = (float) Math.cos(angle);
            float tangentUp = (float) Math.sin(angle);
            float nx = -tangentUp * radialX;
            float ny = tangentRadial;
            float nz = -tangentUp * radialZ;
            ring[s * 9] = px - sideX * half;
            ring[s * 9 + 1] = py;
            ring[s * 9 + 2] = pz - sideZ * half;
            ring[s * 9 + 3] = px + sideX * half;
            ring[s * 9 + 4] = py;
            ring[s * 9 + 5] = pz + sideZ * half;
            ring[s * 9 + 6] = nx;
            ring[s * 9 + 7] = ny;
            ring[s * 9 + 8] = nz;
            px += radialX * tangentRadial * length / SEGMENTS;
            py += tangentUp * length / SEGMENTS;
            pz += radialZ * tangentRadial * length / SEGMENTS;
        }
        int count = 0;
        for (int s = 0; s < SEGMENTS; s++) {
            float v0 = s / (float) SEGMENTS;
            float v1 = (s + 1) / (float) SEGMENTS;
            int a = s * 9;
            int b = (s + 1) * 9;
            float[][] corner = {
                {ring[a], ring[a + 1], ring[a + 2], 0.0f, v0, ring[a + 6], ring[a + 7], ring[a + 8]},
                {ring[a + 3], ring[a + 4], ring[a + 5], 1.0f, v0, ring[a + 6], ring[a + 7], ring[a + 8]},
                {ring[b + 3], ring[b + 4], ring[b + 5], 1.0f, v1, ring[b + 6], ring[b + 7], ring[b + 8]},
                {ring[b], ring[b + 1], ring[b + 2], 0.0f, v1, ring[b + 6], ring[b + 7], ring[b + 8]}};
            int[] order = {0, 1, 2, 0, 2, 3};
            for (int i : order) {
                float[] c = corner[i];
                buffer.putFloat(c[0]).putFloat(c[1]).putFloat(c[2]).putFloat(c[3]).putFloat(c[4])
                    .putFloat(c[5]).putFloat(c[6]).putFloat(c[7]);
                count++;
            }
        }
        return count;
    }

    /** A square spanned by {@code a} and {@code b} round a point, texture coordinates 0 to 1. */
    private static void quad(ByteBuffer buffer, float x, float y, float z, Vector3f a, Vector3f b, float half,
                             Vector3f normal) {
        float[][] corner = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        for (float[] c : corner) {
            buffer.putFloat(x + (a.x * c[0] + b.x * c[1]) * half).putFloat(y + (a.y * c[0] + b.y * c[1]) * half)
                .putFloat(z + (a.z * c[0] + b.z * c[1]) * half).putFloat((c[0] + 1.0f) * 0.5f)
                .putFloat((c[1] + 1.0f) * 0.5f).putFloat(normal.x).putFloat(normal.y).putFloat(normal.z);
        }
    }

    private static ByteBuffer uniforms(Matrix4f rotation, int part, float progress, float seconds, float seed, int argb) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(UNIFORM_BYTES).order(ByteOrder.nativeOrder());
        Std140Builder.intoBuffer(buffer).putMat4f(rotation).putInt(part).putFloat(progress).putFloat(seconds)
            .putFloat(seed).putVec4((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f,
                (argb >>> 24) / 255.0f);
        return buffer;
    }
}
