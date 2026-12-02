package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * A soft aura of light behind a player model: two glow sprites facing the camera, centred a little
 * below the middle of the body and pushed just behind it, added onto the scene and depth tested,
 * so the body hides their middle and only a halo shows around it. The aura breathes slowly.
 *
 * <p>The player's own aura shows from outside the body. Other players get one only when chosen,
 * within 20 blocks and in direct sight, so it never shows someone hidden.
 */
final class PlayerAura {

    static final float OUTER_ALPHA = 0.42f;
    static final float INNER_ALPHA = 0.28f;
    private static final double DEPTH_OFFSET = 0.012;
    private static final double OTHERS_RANGE_SQ = MarkRange.SQUARED;
    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/bodyglow/glow.png");

    private final Vector3f right = new Vector3f();
    private final Vector3f up = new Vector3f();

    /** The breathing: 0.88 to 1, a full breath every 3.5 s. */
    static float pulse(long nanos) {
        float wave = ((float) Math.sin(nanos * 1.8e-9) + 1.0f) * 0.5f;
        return 0.88f + wave * 0.12f;
    }

    /** The outer sprite's width and height for a body of {@code width} by {@code height}. */
    static float outerWidth(float width) {
        return Math.max(1.55f, Math.max(width, 0.45f) * 2.65f);
    }

    static float outerHeight(float height) {
        return Math.max(2.55f, Math.max(height, 1.2f) * 1.42f);
    }

    /** How far above the feet the aura's centre is. */
    static float centerHeight(float height) {
        return Math.max(height, 1.2f) * 0.46f;
    }

    void render(WorldRender.Context context, int argb, boolean others, boolean friendsToo, Friends friends) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer self = minecraft.player;
        if (level == null || self == null || argb >>> 24 == 0) {
            return;
        }
        RenderType type = null;
        Camera camera = minecraft.gameRenderer.getMainCamera();
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson() && minecraft.getCameraEntity() == self;
        float pulse = pulse(System.nanoTime());
        for (AbstractClientPlayer player : level.players()) {
            if (!player.isAlive() || player.isInvisible() || player.isSpectator()) {
                continue;
            }
            if (player == self) {
                if (firstPerson) {
                    continue;
                }
            } else if (!others || ClientEntities.fakePlayer(player) || !friendsToo && friends.isFriend(player)
                || self.distanceToSqr(player) > OTHERS_RANGE_SQ || !self.hasLineOfSight(player)) {
                continue;
            }
            if (type == null) {
                type = GLOW.glow();
                if (type == null) {
                    return;
                }
                right.set(1.0f, 0.0f, 0.0f).rotate(camera.rotation());
                up.set(0.0f, 1.0f, 0.0f).rotate(camera.rotation());
            }
            draw(context, context.buffers().getBuffer(type), player, argb, pulse);
        }
    }

    private void draw(WorldRender.Context context, VertexConsumer consumer, AbstractClientPlayer player, int argb, float pulse) {
        Vec3 camera = context.camera();
        Vec3 feet = player.getPosition(context.partialTick());
        float width = player.getBbWidth();
        float height = player.getBbHeight();
        float lift = centerHeight(height);
        float outerW = outerWidth(width);
        float outerH = outerHeight(height);
        double cx = feet.x - camera.x;
        double cy = feet.y + lift - camera.y;
        double cz = feet.z - camera.z;
        double length = Math.sqrt(cx * cx + cy * cy + cz * cz);
        double push = length > 1.0e-3 ? DEPTH_OFFSET / length : 0.0;
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(feet.x - camera.x + cx * push, feet.y - camera.y + cy * push, feet.z - camera.z + cz * push);
        PoseStack.Pose last = pose.last();
        float colorAlpha = (argb >>> 24) / 255.0f;
        int rgb = argb & 0xFFFFFF;
        layer(consumer, last, lift, outerW, outerH, rgb, colorAlpha * OUTER_ALPHA * pulse);
        layer(consumer, last, lift, outerW * 0.76f, outerH * 0.78f, rgb, colorAlpha * INNER_ALPHA * pulse);
        pose.popPose();
    }

    private void layer(VertexConsumer consumer, PoseStack.Pose pose, float lift, float width, float height, int rgb,
                       float alpha) {
        float hw = width * 0.5f;
        float hh = height * 0.5f;
        int color = Mth.clamp((int) (alpha * 255.0f), 0, 255) << 24 | rgb;
        vertex(consumer, pose, lift, -hw, -hh, 0.0f, 1.0f, color);
        vertex(consumer, pose, lift, hw, -hh, 1.0f, 1.0f, color);
        vertex(consumer, pose, lift, hw, hh, 1.0f, 0.0f, color);
        vertex(consumer, pose, lift, -hw, hh, 0.0f, 0.0f, color);
    }

    private void vertex(VertexConsumer consumer, PoseStack.Pose pose, float lift, float u, float v, float tu, float tv,
                        int color) {
        float x = right.x * u + up.x * v;
        float y = lift + right.y * u + up.y * v;
        float z = right.z * u + up.z * v;
        consumer.addVertex(pose, x, y, z).setUv(tu, tv).setColor(color);
    }
}
