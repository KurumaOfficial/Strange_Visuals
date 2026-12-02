package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots.DownpourLook;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The eighth style's falling drops (ADR-0290), in place of vanilla's downpour. The behaviour is the reference's,
 * the code is Kuruma's: a drop is a thin quad in a disc of thirteen blocks around the camera, standing only over
 * ground that sees the sky, falling at a pace of its own through the nine blocks above the camera and fading
 * from clear at its tail to the tint at its head. How many fall is 220 (fast) or 620 (full) times how hard it
 * pours. The frame is made in two steps: every drop is placed once into a {@link Streak}, then the streaks are
 * painted in two layers, dark and translucent, then bright and added. Render thread only.
 */
public final class Style8Downpour {

    static final int FAST_COUNT = 220;
    static final int QUALITY_COUNT = 620;
    /** Radius of the disc the drops fall in, in blocks. */
    static final float REACH = 13.0F;
    /** How far above the camera a drop starts, in blocks. */
    static final float CEILING = 9.0F;
    static final float TAIL = 0.85F;
    static final float THIN = 0.012F;
    /** How much narrower the head of a streak is than its tail. */
    static final float HEAD_TAPER = 0.35F;

    /** Steps of the index hash: shift, then the factor that follows the xor (1 leaves the value alone). */
    private static final int[][] HASH_STEPS = {{15, 0x85EBCA6B}, {13, 1}};
    private static final Vector3f SUN = new Vector3f(-0.42F, 0.78F, -0.46F).normalize();

    private static Streak[] streaks = new Streak[0];
    private static final Vector3f SIDE = new Vector3f();
    private static final Vector3f ALONG = new Vector3f();
    private static final Vector3f FACE = new Vector3f();
    private static final BlockPos.MutableBlockPos PROBE = new BlockPos.MutableBlockPos();
    private static double clock;
    private static long previous = System.nanoTime();

    private Style8Downpour() {
    }

    /** One drop of this frame: its four corners, camera-relative, and how its facing and the light shade it. */
    static final class Streak {
        final Vector3f[] corner = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
        float shade;
    }

    /** A number from 0 to 1 for {@code seed}, always the same. */
    static float noise(int seed) {
        int scrambled = seed * 0x9E3779B1;
        for (int[] step : HASH_STEPS) {
            scrambled = (scrambled ^ (scrambled >>> step[0])) * step[1];
        }
        float low16 = (scrambled >>> 8) & 0xFFFF;
        return low16 / 65535.0F;
    }

    /** How many drops fall at {@code downpour}, 0 to 1. */
    static int count(boolean quality, float downpour) {
        int full = quality ? QUALITY_COUNT : FAST_COUNT;
        return Math.round(full * downpour);
    }

    /** {@code rgb} moved {@code amount} of the way to {@code to}, each channel rounded. */
    static int mix(int rgb, int to, float amount) {
        float t = Mth.clamp(amount, 0.0F, 1.0F);
        int result = 0;
        for (int shift = 16; shift >= 0; shift -= 8) {
            int from = (rgb >> shift) & 0xFF;
            int target = (to >> shift) & 0xFF;
            result |= Math.round(from + (target - from) * t) << shift;
        }
        return result;
    }

    /** {@code rgb} with the alpha {@code alpha} (0 to 1) in the top byte. */
    static int argb(int rgb, float alpha) {
        int top = Mth.clamp(Math.round(alpha * 255.0F), 0, 255);
        return (top << 24) | (rgb & 0xFFFFFF);
    }

    /** {@code color} with its alpha byte scaled by {@code factor}. */
    private static int fade(int color, float factor) {
        int alpha = Math.min(255, Math.round(((color >>> 24) & 0xFF) * factor));
        return (color & 0xFFFFFF) | (alpha << 24);
    }

    /** The factor a quad's facing and the light give its alpha: thicker seen edge on, brighter facing the light. */
    static float surface(Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        SIDE.set(b).sub(a);
        ALONG.set(d).sub(a);
        SIDE.cross(ALONG, FACE);
        if (FACE.length() < 1.0E-6F) {
            return 1.0F;
        }
        FACE.normalize();
        // The camera is the origin, so the way to the eye is the middle of the quad, backwards.
        SIDE.set(a).add(b).add(c).add(d).mul(0.25F);
        float away = SIDE.length();
        if (away < 1.0E-6F) {
            return 1.0F;
        }
        float facing = Math.abs(FACE.dot(SIDE) / away);
        float thickness = Math.min(2.7F, 1.0F / Math.max(0.17F, facing));
        return thickness * (0.6F + 0.4F * Math.abs(FACE.dot(SUN)));
    }

    /** The block column {@code out = {x, z}} that drop number {@code index} stands over, in the disc around the eye. */
    static void column(int index, double eyeX, double eyeZ, int[] out) {
        double angle = noise(index * 3 + 2) * (Math.PI * 2.0);
        double distance = REACH * Math.sqrt(noise(index * 3 + 1));
        out[0] = Mth.floor(eyeX + Math.cos(angle) * distance);
        out[1] = Mth.floor(eyeZ + Math.sin(angle) * distance);
    }

    /**
     * Shapes drop number {@code index}, standing over {@code column} whose first solid block is at {@code ground},
     * into {@code into}.
     *
     * @param time seconds on the drops' clock
     * @return whether the drop is in the air this frame: it is not once it has fallen to the ground
     */
    static boolean shape(int index, Vec3 eye, int[] column, int ground, float time, Streak into) {
        float seed = noise(index * 3 + 3);
        float roof = (float) eye.y + CEILING;
        float travelled = (time * (14.0F + seed * 7.0F) + seed * 97.0F) % Math.max(1.0F, roof - ground);
        float altitude = roof - travelled;
        if (altitude < ground) {
            return false;
        }
        float head = (float) (altitude - eye.y);
        float tail = head + TAIL * (0.7F + seed * 0.6F);
        float half = THIN * (1.0F + seed);
        float cx = (float) (column[0] + 0.5D - eye.x);
        float cz = (float) (column[1] + 0.5D - eye.z);
        // A line across the way to the drop, level with the ground: the quad shows its broad face to the camera.
        SIDE.set(-cz, 0.0F, cx);
        if (SIDE.length() < 0.0001F) {
            return false;
        }
        SIDE.normalize(half);
        into.corner[0].set(cx - SIDE.x, tail, cz - SIDE.z);
        into.corner[1].set(cx + SIDE.x, tail, cz + SIDE.z);
        into.corner[2].set(cx + SIDE.x * HEAD_TAPER, head, cz + SIDE.z * HEAD_TAPER);
        into.corner[3].set(cx - SIDE.x * HEAD_TAPER, head, cz - SIDE.z * HEAD_TAPER);
        into.shade = surface(into.corner[0], into.corner[1], into.corner[2], into.corner[3]);
        return true;
    }

    /** Draws this frame's drops; {@code pose} is the world pose, camera-relative. */
    public static void draw(PoseStack pose, MultiBufferSource buffers, Vec3 camera, DownpourLook look, float downpour) {
        long stamp = System.nanoTime();
        clock += Math.min((stamp - previous) / 1.0e9D, 0.05D);
        previous = stamp;
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || downpour < 0.02F) {
            return;
        }
        int wanted = count(look.quality(), downpour);
        if (streaks.length < wanted) {
            Streak[] grown = Arrays.copyOf(streaks, wanted);
            for (int i = streaks.length; i < wanted; i++) {
                grown[i] = new Streak();
            }
            streaks = grown;
        }
        float time = (float) (clock % 65_536.0D);
        int standing = 0;
        int[] column = new int[2];
        for (int index = 0; index < wanted; index++) {
            column(index, camera.x, camera.z, column);
            int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, column[0], column[1]);
            if (ground > camera.y + CEILING || !level.canSeeSky(PROBE.set(column[0], ground, column[1]))) {
                continue;
            }
            if (shape(index, camera, column, ground, time, streaks[standing])) {
                standing++;
            }
        }
        Matrix4f matrix = pose.last().pose();
        float amount = downpour * look.strength();
        int dark = mix(look.color(), 0x000000, 0.25F);
        int light = mix(look.color(), 0xFFFFFF, 0.45F);
        VertexConsumer shadow = buffers.getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        for (int i = 0; i < standing; i++) {
            Streak streak = streaks[i];
            emit(shadow, matrix, streak, fade(argb(dark, 0.0F), streak.shade), fade(argb(dark, 0.32F * amount), streak.shade));
        }
        VertexConsumer glow = buffers.getBuffer(WorldPipelines.GLOW_QUADS);
        for (int i = 0; i < standing; i++) {
            emit(glow, matrix, streaks[i], argb(light, 0.0F), argb(light, 0.22F * amount));
        }
    }

    private static void emit(VertexConsumer target, Matrix4f matrix, Streak streak, int tailColor, int headColor) {
        for (int i = 0; i < 4; i++) {
            Vector3f at = streak.corner[i];
            target.addVertex(matrix, at.x, at.y, at.z).setColor(i < 2 ? tailColor : headColor);
        }
    }
}
