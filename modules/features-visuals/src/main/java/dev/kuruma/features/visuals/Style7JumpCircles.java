package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Style 7's jump circle (ADR-0432): on each jump a textured square lies flat on the ground under the
 * player, grows and brightens towards full, stays for the life time, then shrinks and dims away. Each
 * frame the opacity and the size move towards their target by a share of the remaining distance (the
 * reference's per-frame easing, so the pace follows the frame rate as it does there). The square is
 * added onto the scene and depth tested.
 *
 * <p>Drawing allocates nothing: circles are removed in place and one matrix is reused.
 */
final class Style7JumpCircles {

    /** The two looks. */
    enum Look {
        GLOW("glow"), RING("ring");

        final WorldTexture texture;

        Look(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/jumpcircles/style7/" + file + ".png");
        }
    }

    /** A tick, in milliseconds: the settings count in ticks. */
    static final long TICK_MILLIS = 50L;
    /** How high above the player's feet a circle is made, and how far under that it is drawn. */
    static final double RAISE = 0.125;
    static final float SINK = 0.01f;
    /** Opacity under which a circle that is on its way out is dropped: no longer a visible step. */
    static final float GONE_BELOW = 1.0f / 512.0f;

    private final List<Circle> circles = new ArrayList<>();
    private final Matrix4f matrix = new Matrix4f();

    /** What the settings count in ticks, as milliseconds; never under one tick. */
    static long millis(int ticks) {
        return Math.max(ticks, 1) * TICK_MILLIS;
    }

    /**
     * One frame of the reference's chase: the value moves from {@code value} towards {@code target} by the
     * sine-out of the share of {@code duration} that the frame took; a frame as long as the duration lands on it.
     */
    static float chase(float value, float target, long frameMillis, long duration) {
        double part = duration <= 0 ? 1.0 : (double) Math.max(frameMillis, 0L) / duration;
        return part >= 1.0 ? target : (float) (value + (target - value) * Math.sin(part * Math.PI / 2.0));
    }

    boolean isEmpty() {
        return circles.isEmpty();
    }

    void clear() {
        circles.clear();
    }

    void jumped(double x, double y, double z, float size, int lifeTicks, int spawnTicks, int dieTicks) {
        circles.add(new Circle(x, y + RAISE, z, size, millis(lifeTicks), millis(spawnTicks), millis(dieTicks),
            System.currentTimeMillis()));
    }

    /** Draws the circles in {@code rgb} (alpha scales their opacity) and drops the finished. */
    void render(WorldRender.Context context, Look look, int argb) {
        long now = System.currentTimeMillis();
        RenderType type = look.texture.type(WorldPipelines.Blend.ADD, true);
        if (circles.isEmpty()) {
            return;
        }
        VertexConsumer consumer = type == null ? null : context.buffers().getBuffer(type);
        PoseStack.Pose pose = context.pose().last();
        Vec3 camera = context.camera();
        boolean mirrored = look == Look.RING;
        float u0 = mirrored ? 1.0f : 0.0f;
        float u1 = mirrored ? 0.0f : 1.0f;
        for (int i = circles.size() - 1; i >= 0; i--) {
            Circle circle = circles.get(i);
            boolean back = now - circle.born >= circle.spawn + circle.life;
            long duration = back ? circle.die : circle.spawn;
            float target = back ? 0.0f : 1.0f;
            // The first frame only starts the animation, as the reference's does: it begins from nothing.
            if (circle.first) {
                circle.alpha = 0.0f;
                circle.scale = 0.0f;
            } else {
                circle.alpha = chase(circle.alpha, target, now - circle.last, duration);
                circle.scale = chase(circle.scale, target, now - circle.last, duration);
            }
            circle.last = now;
            circle.first = false;
            if (back && circle.alpha < GONE_BELOW) {
                circles.remove(i);
                continue;
            }
            float alpha = Math.clamp(circle.alpha, 0.0f, 1.0f);
            float side = circle.size * Math.clamp(circle.scale, 0.0f, 1.0f);
            if (consumer == null || alpha <= 0.0f || side <= 0.0f) {
                continue;
            }
            int a = Math.clamp((int) (alpha * (argb >>> 24)), 0, 255);
            int color = a << 24 | argb & 0xFFFFFF;
            float half = side * 0.5f;
            // Flat on the ground, the square's corner at its low x and z: a quarter turn about x, as the reference.
            matrix.set(pose.pose()).translate((float) (circle.x - camera.x), (float) (circle.y - camera.y),
                (float) (circle.z - camera.z)).rotateX((float) (Math.PI / 2.0)).translate(-half, -half, SINK);
            consumer.addVertex(matrix, 0.0f, 0.0f, 0.0f).setUv(u0, 1.0f).setColor(color);
            consumer.addVertex(matrix, side, 0.0f, 0.0f).setUv(u1, 1.0f).setColor(color);
            consumer.addVertex(matrix, side, side, 0.0f).setUv(u1, 0.0f).setColor(color);
            consumer.addVertex(matrix, 0.0f, side, 0.0f).setUv(u0, 0.0f).setColor(color);
        }
    }

    private static final class Circle {
        final double x;
        final double y;
        final double z;
        final float size;
        final long life;
        final long spawn;
        final long die;
        final long born;
        long last;
        float alpha;
        float scale;
        boolean first = true;

        Circle(double x, double y, double z, float size, long life, long spawn, long die, long born) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.size = size;
            this.life = life;
            this.spawn = spawn;
            this.die = die;
            this.born = born;
        }
    }
}
