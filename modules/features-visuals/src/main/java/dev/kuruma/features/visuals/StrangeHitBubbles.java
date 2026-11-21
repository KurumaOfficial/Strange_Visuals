package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Strange Visuals' Hit Bubble: a textured ring facing the camera where a hit landed, spinning 520°
 * as it grows over 0.9 s.
 *
 * <p>The ring sits in front of the target at 80% of its height, as far from the player as the target
 * is. It is added onto the scene in full (one, one), as the reference blends it, so its fading alpha
 * does not dim it: only a fully clear pixel is left out.
 */
final class StrangeHitBubbles {

    /** Which ring. */
    enum Texture {
        BUBBLE_1("strange_bubble1"), BUBBLE_2("strange_bubble2");

        final WorldTexture texture;

        Texture(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/hitbubbles/" + file + ".png");
        }
    }

    private static final long LIFE = 900L;

    private final List<Bubble> bubbles = new ArrayList<>();

    private record Bubble(Vec3 at, long born) {

        float progress(long now) {
            return Mth.clamp((now - born) / (float) LIFE, 0.0f, 1.0f);
        }
    }

    /** A hit on {@code target} landed. */
    void hit(LivingEntity target) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        Vec3 eye = player.position().add(0.0, player.getEyeHeight(player.getPose()), 0.0);
        Vec3 to = target.position().add(0.0, target.getBbHeight() * 0.8, 0.0);
        Vec3 diff = to.subtract(eye);
        double distance = Math.max(0.0, player.distanceTo(target) - 0.5 + player.getBbWidth() * 0.5);
        double yaw = Math.atan2(diff.z, diff.x) - Math.PI / 2.0;
        bubbles.add(new Bubble(new Vec3(player.getX() - Math.sin(yaw) * distance, to.y, player.getZ() + Math.cos(yaw) * distance),
            System.currentTimeMillis()));
    }

    void clear() {
        bubbles.clear();
    }

    boolean isEmpty() {
        return bubbles.isEmpty();
    }

    /**
     * Draws the rings; {@code theme} colours them from a shader theme, else {@code color}.
     */
    void render(WorldRender.Context context, Texture texture, StrangeShaderTheme theme, int color) {
        long now = System.currentTimeMillis();
        bubbles.removeIf(bubble -> now - bubble.born() >= LIFE);
        RenderType type = texture.texture.type(WorldPipelines.Blend.ADDITIVE, true);
        if (bubbles.isEmpty() || type == null) {
            return;
        }
        VertexConsumer buffer = context.buffers().getBuffer(type);
        Vec3 camera = context.camera();
        PoseStack pose = context.pose();
        var rotation = Minecraft.getInstance().gameRenderer.getMainCamera().rotation();
        for (Bubble bubble : bubbles) {
            float progress = bubble.progress(now);
            float alpha = alpha(progress);
            if (alpha <= 0.01f) {
                continue;
            }
            int base;
            if (theme != null) {
                double phase = bubble.at().x * 0.17 + bubble.at().z * 0.11 + progress * Math.PI * 2.4;
                int primary = theme.color(now, phase);
                int secondary = theme.color(now, phase + 0.8 + Math.PI * 0.5);
                base = StrangeJumpCircles.interpolate(primary, secondary, 0.5f + 0.5f * (float) Math.sin(phase * 1.3));
            } else {
                base = color;
            }
            int argb = Math.round((base >>> 24) * Mth.clamp(alpha, 0.0f, 1.0f)) << 24 | base & 0xFFFFFF;
            float grow = (float) (1.0 - Math.pow(1.0 - Math.min(1.0f, progress / 0.58f), 3));
            float scale = 0.82f * (0.72f + grow * 0.62f);
            pose.pushPose();
            pose.translate(bubble.at().x - camera.x, bubble.at().y - camera.y, bubble.at().z - camera.z);
            pose.mulPose(rotation);
            pose.mulPose(Axis.ZP.rotationDegrees(progress * 520.0f));
            pose.scale(scale, scale, scale);
            Matrix4f m = pose.last().pose();
            int r = argb >> 16 & 0xFF;
            int g = argb >> 8 & 0xFF;
            int b = argb & 0xFF;
            int a = argb >>> 24;
            buffer.addVertex(m, -0.5f, -0.5f, 0.0f).setUv(0.0f, 1.0f).setColor(r, g, b, a);
            buffer.addVertex(m, 0.5f, -0.5f, 0.0f).setUv(1.0f, 1.0f).setColor(r, g, b, a);
            buffer.addVertex(m, 0.5f, 0.5f, 0.0f).setUv(1.0f, 0.0f).setColor(r, g, b, a);
            buffer.addVertex(m, -0.5f, 0.5f, 0.0f).setUv(0.0f, 0.0f).setColor(r, g, b, a);
            pose.popPose();
        }
    }

    /** In over the first 35%, out over the last 35%, through a quartic ease out. */
    private static float alpha(float progress) {
        if (progress <= 0.0f || progress >= 1.0f) {
            return 0.0f;
        }
        float in = Mth.clamp(progress / 0.35f, 0.0f, 1.0f);
        float out = Mth.clamp((1.0f - progress) / 0.35f, 0.0f, 1.0f);
        return (float) (1.0 - Math.pow(1.0 - Math.min(in, out), 4));
    }
}
