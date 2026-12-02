package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots.DownpourLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The eighth style's falling drops (ADR-0290), in place of vanilla's downpour: streaks that fall in a disc of
 * thirteen blocks around the camera, only over ground that sees the sky, each a thin quad fading from clear
 * at its tail to the tint at its head, drawn twice - dark and translucent, then bright and added. How
 * many fall is 220 (fast) or 620 (full) times how hard it pours. The shape, speeds and amounts are the reference's.
 * Render thread only.
 */
public final class Style8Downpour {

    static final int FAST_COUNT = 220;
    static final int QUALITY_COUNT = 620;
    private static final float SPREAD = 13.0F;
    private static final float TOP = 9.0F;
    private static final float LENGTH = 0.85F;
    private static final float WIDTH = 0.012F;
    private static final Vector3f LIGHT_DIRECTION = new Vector3f(-0.42F, 0.78F, -0.46F).normalize();

    private static final Vector3f A = new Vector3f();
    private static final Vector3f B = new Vector3f();
    private static final Vector3f C = new Vector3f();
    private static final Vector3f D = new Vector3f();
    private static final Vector3f EDGE_1 = new Vector3f();
    private static final Vector3f EDGE_2 = new Vector3f();
    private static final Vector3f NORMAL = new Vector3f();
    private static final BlockPos.MutableBlockPos PROBE = new BlockPos.MutableBlockPos();
    private static double clock;
    private static long lastNanos = System.nanoTime();

    private Style8Downpour() {
    }

    /** A number from 0 to 1 for {@code seed}, always the same: the reference's hash of an index. */
    static float noise(int seed) {
        int scrambled = seed * 0x9E3779B1;
        scrambled = (scrambled ^ (scrambled >>> 15)) * 0x85EBCA6B;
        scrambled = scrambled ^ (scrambled >>> 13);
        return ((scrambled >>> 8) & 0xFFFF) / 65535.0F;
    }

    /** How many drops fall at {@code downpour}, 0 to 1. */
    static int count(boolean quality, float downpour) {
        return Math.round((quality ? QUALITY_COUNT : FAST_COUNT) * downpour);
    }

    /** {@code rgb} moved {@code amount} of the way to {@code to}, each channel rounded. */
    static int mix(int rgb, int to, float amount) {
        float t = Math.max(0.0F, Math.min(1.0F, amount));
        int r = Math.round((rgb >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (rgb >> 16 & 0xFF)) * t);
        int g = Math.round((rgb >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (rgb >> 8 & 0xFF)) * t);
        int b = Math.round((rgb & 0xFF) + ((to & 0xFF) - (rgb & 0xFF)) * t);
        return (r << 16) | (g << 8) | b;
    }

    static int argb(int rgb, float alpha) {
        return Math.max(0, Math.min(255, Math.round(alpha * 255.0F))) << 24 | rgb & 0xFFFFFF;
    }

    /** The share of a drop's alpha its facing and the light give: thicker seen edge on, brighter facing the light. */
    static float surface(Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        EDGE_1.set(b).sub(a);
        EDGE_2.set(d).sub(a);
        EDGE_1.cross(EDGE_2, NORMAL);
        float length = NORMAL.length();
        if (length < 1.0E-6F) {
            return 1.0F;
        }
        NORMAL.div(length);
        // The camera is the origin: the way to the eye is the middle of the quad, backwards.
        float tx = (a.x + b.x + c.x + d.x) * 0.25F;
        float ty = (a.y + b.y + c.y + d.y) * 0.25F;
        float tz = (a.z + b.z + c.z + d.z) * 0.25F;
        float distance = (float) Math.sqrt(tx * tx + ty * ty + tz * tz);
        if (distance < 1.0E-6F) {
            return 1.0F;
        }
        float facing = Math.abs((NORMAL.x * tx + NORMAL.y * ty + NORMAL.z * tz) / distance);
        float thickness = Math.min(2.7F, 1.0F / Math.max(0.17F, facing));
        float lambert = 0.6F + 0.4F * Math.abs(NORMAL.dot(LIGHT_DIRECTION));
        return lambert * thickness;
    }

    /**
     * Draws this frame's drops.
     *
     * @param pose the world pose, camera-relative
     * @param camera the camera's position in the world
     * @param downpour how hard it pours, 0 to 1
     */
    public static void draw(PoseStack pose, MultiBufferSource buffers, Vec3 camera, DownpourLook look, float downpour) {
        long stamp = System.nanoTime();
        clock += Math.min((stamp - lastNanos) / 1.0e9D, 0.05D);
        lastNanos = stamp;
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null || downpour < 0.02F) {
            return;
        }
        int count = count(look.quality(), downpour);
        Matrix4f matrix = pose.last().pose();
        float time = (float) (clock % 65_536.0D);
        float amount = downpour * look.strength();
        for (int layer = 0; layer < 2; layer++) {
            boolean lit = layer > 0;
            VertexConsumer target = buffers.getBuffer(lit ? WorldPipelines.GLOW_QUADS : WorldPipelines.TRANSLUCENT_QUADS);
            for (int n = 0; n < count; n++) {
                drop(target, matrix, lit, level, camera, n, time, amount, look.color());
            }
        }
    }

    private static void drop(VertexConsumer target, Matrix4f matrix, boolean lit, ClientLevel level, Vec3 eye, int index,
                             float time, float amount, int tint) {
        float spread = noise(index * 3 + 1);
        float angle = noise(index * 3 + 2) * (float) (Math.PI * 2.0);
        float radius = SPREAD * (float) Math.sqrt(spread);
        double x = 0.5D + Math.floor(eye.x + Math.cos(angle) * radius);
        double z = 0.5D + Math.floor(eye.z + Math.sin(angle) * radius);

        int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, (int) Math.floor(x), (int) Math.floor(z));
        if (ground > eye.y + TOP) {
            return;
        }
        PROBE.set((int) Math.floor(x), ground, (int) Math.floor(z));
        if (!level.canSeeSky(PROBE)) {
            return;
        }
        float seed = noise(index * 3 + 3);
        float pace = 14.0F + seed * 7.0F;
        float ceiling = TOP + (float) eye.y;
        float span = Math.max(1.0F, ceiling - ground);
        float fallen = (time * pace + seed * 97.0F) % span;
        float height = ceiling - fallen;
        if (height < ground) {
            return;
        }
        float head = (float) (height - eye.y);
        float across = WIDTH * (1.0F + seed);
        float length = LENGTH * (0.7F + seed * 0.6F);
        float dx = (float) (x - eye.x);
        float dz = (float) (z - eye.z);

        // Across the line of sight, flat to the ground: the quad shows its broad face to the camera.
        float perpX = -dz;
        float perpZ = dx;
        float norm = (float) Math.sqrt(perpX * perpX + perpZ * perpZ);
        if (norm < 0.0001F) {
            return;
        }
        float halfX = perpX / norm * across;
        float halfZ = perpZ / norm * across;
        A.set(dx - halfX, head + length, dz - halfZ);
        B.set(dx + halfX, head + length, dz + halfZ);
        C.set(dx + halfX * 0.35F, head, dz + halfZ * 0.35F);
        D.set(dx - halfX * 0.35F, head, dz - halfZ * 0.35F);

        if (!lit) {
            int deep = mix(tint, 0x000000, 0.25F);
            float gain = surface(A, B, C, D);
            quad(target, matrix, scaleAlpha(argb(deep, 0.0F), gain), scaleAlpha(argb(deep, 0.32F * amount), gain));
        } else {
            int bright = mix(tint, 0xFFFFFF, 0.45F);
            quad(target, matrix, argb(bright, 0.0F), argb(bright, 0.22F * amount));
        }
    }

    /** {@code argb} with its alpha scaled by {@code factor}, the colour kept. */
    private static int scaleAlpha(int argb, float factor) {
        int scaled = Math.min(255, Math.round(((argb >>> 24) & 0xFF) * factor));
        return (argb & 0xFFFFFF) | (scaled << 24);
    }

    /** The four corners: the tail pair (A, B) with {@code tail}, the head pair (C, D) with {@code head}. */
    private static void quad(VertexConsumer target, Matrix4f matrix, int tail, int head) {
        vertex(target, matrix, A, tail);
        vertex(target, matrix, B, tail);
        vertex(target, matrix, C, head);
        vertex(target, matrix, D, head);
    }

    private static void vertex(VertexConsumer target, Matrix4f matrix, Vector3f at, int argb) {
        target.addVertex(matrix, at.x, at.y, at.z).setColor(argb);
    }
}
