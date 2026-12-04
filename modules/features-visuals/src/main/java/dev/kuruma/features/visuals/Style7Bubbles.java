package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/**
 * Style 7's hit bubble (ADR-0432): on each attack of another living entity a textured square appears at
 * the target's side that the player faces, turned as the camera was turned at that moment, then it
 * tumbles by a random angle about two axes and spins once round its normal and more while it grows in,
 * holds and fades. The square is drawn twice (as the reference does), added onto the scene and depth
 * tested; it goes after 3.5 s or when it is farther than 100 blocks.
 *
 * <p>Drawing allocates nothing: bubbles are removed in place and one matrix and one rotation are reused.
 */
final class Style7Bubbles {

    static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/hitbubbles/style7/bubble.png");

    /** How long a bubble stays before it is dropped, milliseconds. */
    static final long LIFE = 3500L;
    /** The age at which the fade begins and at which the bubble is gone, milliseconds. */
    static final long FADE_FROM = 1000L;
    static final long FADE_TO = 1600L;
    /** How long the spin takes to settle, milliseconds. */
    static final float SPIN_MILLIS = 5000.0f;
    /** The farthest a bubble may be from the player before it is dropped, squared. */
    static final double DROP_DISTANCE_SQUARED = 100.0 * 100.0;

    private final List<Bubble> bubbles = new ArrayList<>();
    private final Quaternionf turn = new Quaternionf();
    private final Matrix4f matrix = new Matrix4f();

    /** Fast then slow: 0 at 0, nearly 1 soon after, 1 from 1 on. */
    static float expoOut(float x) {
        return x >= 1.0f ? 1.0f : 1.0f - (float) Math.pow(2.0f, -10.0f * x);
    }

    /** Slow then fast: 0 up to 0, 1 at 1. */
    static float expoIn(float x) {
        return x <= 0.0f ? 0.0f : (float) Math.pow(2.0f, 10.0f * x - 10.0f);
    }

    /** Opacity (and, over 1.5, the half-size) of a bubble of {@code age} milliseconds: grows in for 1 s, fades by 1.6 s. */
    static float strength(long age) {
        if (age <= FADE_FROM) {
            return expoOut(Math.clamp(age / (float) FADE_FROM, 0.0f, 1.0f));
        }
        if (age <= FADE_TO) {
            return 1.0f - expoIn(Math.clamp((age - FADE_FROM) / (float) (FADE_TO - FADE_FROM), 0.0f, 1.0f));
        }
        return 0.0f;
    }

    /** How far through its turns a bubble of {@code age} is: from 0 towards 2. */
    static float spin(long age) {
        return expoOut(Math.clamp(age / SPIN_MILLIS, 0.0f, 1.0f)) * 2.0f;
    }

    /** The colour's alpha byte for a strength, cut as the reference cuts it. */
    static int alphaByte(float strength) {
        return Math.clamp((int) (strength * 255.0f), 0, 255);
    }

    boolean isEmpty() {
        return bubbles.isEmpty();
    }

    void clear() {
        bubbles.clear();
    }

    /** A bubble on {@code target}, on its side towards the player, at about two thirds of its height. */
    void attacked(Minecraft minecraft, Entity target) {
        LocalPlayer player = minecraft.player;
        if (player == null || !(target instanceof LivingEntity) || target == player) {
            return;
        }
        double dx = player.getX() - target.getX();
        double dy = player.getY() - target.getY();
        double dz = player.getZ() - target.getZ();
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length * length > 1.0E-6) {
            dx /= length;
            dy /= length;
            dz /= length;
        } else {
            dx = 0.0;
            dy = 0.0;
            dz = 1.0;
        }
        double reach = target.getBbWidth() / 2.0 + 0.2;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        bubbles.add(new Bubble(target.getX() + dx * reach, target.getY() + target.getBbHeight() / 1.55 + dy * reach,
            target.getZ() + dz * reach, new Quaternionf(minecraft.gameRenderer.getMainCamera().rotation()),
            random.nextFloat() * 20.0f - (-25.0f + random.nextFloat() * 55.0f), random.nextFloat() * 20.0f - 10.0f,
            random.nextBoolean() ? 1.0f : -1.0f, System.currentTimeMillis()));
    }

    /** Draws the bubbles in {@code rgb} and drops the old and the far. */
    void render(WorldRender.Context context, int rgb) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        long now = System.currentTimeMillis();
        for (int i = bubbles.size() - 1; i >= 0; i--) {
            Bubble bubble = bubbles.get(i);
            if (now - bubble.born > LIFE || player != null
                && player.distanceToSqr(bubble.x, bubble.y, bubble.z) > DROP_DISTANCE_SQUARED) {
                bubbles.remove(i);
            }
        }
        RenderType type = TEXTURE.type(WorldPipelines.Blend.ADD, true);
        if (bubbles.isEmpty() || type == null) {
            return;
        }
        VertexConsumer consumer = context.buffers().getBuffer(type);
        PoseStack.Pose pose = context.pose().last();
        var camera = context.camera();
        for (int i = 0; i < bubbles.size(); i++) {
            Bubble bubble = bubbles.get(i);
            long age = now - bubble.born;
            float strength = strength(age);
            if (strength <= 0.0f) {
                continue;
            }
            float spin = spin(age);
            matrix.set(pose.pose()).translate((float) (bubble.x - camera.x), (float) (bubble.y - camera.y),
                (float) (bubble.z - camera.z)).rotate(bubble.facing)
                .rotateX((float) Math.toRadians(bubble.tiltX * spin))
                .rotateY((float) Math.toRadians(bubble.tiltY * spin))
                .rotateZ((float) Math.toRadians(spin * 360.0f * bubble.roll));
            float half = strength / 1.5f;
            int color = alphaByte(strength) << 24 | rgb & 0xFFFFFF;
            for (int pass = 0; pass < 2; pass++) {
                consumer.addVertex(matrix, -half, half, 0.0f).setUv(0.0f, 0.0f).setColor(color);
                consumer.addVertex(matrix, half, half, 0.0f).setUv(1.0f, 0.0f).setColor(color);
                consumer.addVertex(matrix, half, -half, 0.0f).setUv(1.0f, 1.0f).setColor(color);
                consumer.addVertex(matrix, -half, -half, 0.0f).setUv(0.0f, 1.0f).setColor(color);
            }
        }
    }

    private record Bubble(double x, double y, double z, Quaternionf facing, float tiltX, float tiltY, float roll,
                          long born) {
    }
}
