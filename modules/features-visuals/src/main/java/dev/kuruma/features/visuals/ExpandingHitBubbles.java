package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/**
 * The sixth style's hit bubble (ADR-0100): on each attack, a textured square one block in front of
 * the eyes (or where a block cuts the way), facing the way the player looked. It grows from nothing
 * to two blocks across over 1.5 s while fading from 0.8 to nothing and turning a degree every 4 ms,
 * added onto the scene over everything.
 */
final class ExpandingHitBubbles {

    /** The two textures. */
    enum Texture {
        BUBBLE_1("style6_bubble1"), BUBBLE_2("style6_bubble2");

        final WorldTexture texture;

        Texture(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/hitbubbles/" + file + ".png");
        }
    }

    /** How long a bubble takes to grow out, in milliseconds. */
    static final float GROWTH_MILLIS = 1500.0f;
    /** How far in front of the eyes the bubble appears. */
    static final double REACH = 1.0;

    private final List<Bubble> bubbles = new ArrayList<>();
    private final Quaternionf turn = new Quaternionf();
    private final Matrix4f matrix = new Matrix4f();

    /** Side of the square at {@code age} milliseconds. */
    static float size(long age) {
        return age / GROWTH_MILLIS * 2.0f;
    }

    /** Opacity at {@code age} milliseconds; none from 1.5 s on. */
    static float alpha(long age) {
        return (1.0f - age / GROWTH_MILLIS) * 0.8f;
    }

    /** Roll at {@code age} milliseconds, degrees: a quarter of the age, backwards. */
    static float roll(long age) {
        return -age / 4.0f;
    }

    void attacked(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        float partial = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        Vec3 eyes = player.getEyePosition(partial);
        Vec3 end = eyes.add(player.getViewVector(partial).scale(REACH));
        BlockHitResult hit = minecraft.level.clip(new ClipContext(eyes, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE,
            player));
        Vec3 at = hit.getType() != HitResult.Type.MISS ? hit.getLocation() : end;
        bubbles.add(new Bubble(at, -player.getViewYRot(partial), player.getViewXRot(partial), System.currentTimeMillis()));
    }

    boolean isEmpty() {
        return bubbles.isEmpty();
    }

    void clear() {
        bubbles.clear();
    }

    /** Draws the bubbles and drops those older than {@code lifeMillis}. */
    void render(WorldRender.Context context, Texture texture, int rgb, long lifeMillis) {
        long now = System.currentTimeMillis();
        RenderType type = texture.texture.type(WorldPipelines.Blend.ADD, false);
        if (type != null) {
            Vec3 camera = context.camera();
            VertexConsumer consumer = context.buffers().getBuffer(type);
            PoseStack.Pose pose = context.pose().last();
            for (Bubble bubble : bubbles) {
                long age = now - bubble.born;
                float alpha = alpha(age);
                if (age >= lifeMillis || alpha <= 0.0f) {
                    continue;
                }
                turn.rotationY((float) Math.toRadians(bubble.yaw)).rotateX((float) Math.toRadians(bubble.pitch))
                    .rotateZ((float) Math.toRadians(roll(age)));
                matrix.set(pose.pose()).translate((float) (bubble.at.x - camera.x), (float) (bubble.at.y - camera.y),
                    (float) (bubble.at.z - camera.z)).rotate(turn);
                float half = size(age) / 2.0f;
                int color = GradientConeHat.alphaByte(alpha) << 24 | rgb;
                consumer.addVertex(matrix, -half, -half, 0.0f).setUv(0.0f, 0.0f).setColor(color);
                consumer.addVertex(matrix, half, -half, 0.0f).setUv(1.0f, 0.0f).setColor(color);
                consumer.addVertex(matrix, half, half, 0.0f).setUv(1.0f, 1.0f).setColor(color);
                consumer.addVertex(matrix, -half, half, 0.0f).setUv(0.0f, 1.0f).setColor(color);
            }
        }
        bubbles.removeIf(bubble -> now - bubble.born >= lifeMillis);
    }

    private record Bubble(Vec3 at, float yaw, float pitch, long born) {
    }
}
