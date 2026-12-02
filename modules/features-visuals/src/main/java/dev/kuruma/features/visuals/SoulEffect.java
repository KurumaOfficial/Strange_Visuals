package dev.kuruma.features.visuals;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.ModelFade;
import dev.kuruma.api.client.WorldRender;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * KillEffect's souls: a pale copy of a fallen player - its skin, bare, standing - rises 1.8 blocks
 * and turns half round over 1.6 s, easing out, and fades away between 62% and 94% of the way.
 *
 * <p>A soul starts when a player hit in the last 3 s dies, or when a player other than the local
 * one pops a totem. The copy is a model of its own (a player entity that is never in the world,
 * with the fallen player's id, so its skin), shown through vanilla's see-through model at the soul's
 * opacity ({@link ModelFade}), lit fully, without a name, shadow or fire.
 */
final class SoulEffect implements WorldRender.EntityEffect, ModelFade {

    static final long DURATION_MILLIS = 1600L;
    static final float RISE = 1.8f;
    static final float SPIN = 180.0f;
    static final float START_ALPHA = 0.65f;
    static final float FADE_START = 0.62f;
    static final float FADE_END = 0.94f;
    static final long HIT_WINDOW_MILLIS = 3000L;
    private static final double START_LIFT = 0.1;
    private static final int LIMIT = 8;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/killeffect/souls");

    private final Soul[] souls = new Soul[LIMIT];
    private final PoseStack modelPose = new PoseStack();
    private int next;
    private Player lastTarget;
    private long lastHit;
    private ClientLevel level;
    private boolean captureWarning;
    private boolean submitWarning;

    /** Ease-out cubic: fast at first, settling at the top. */
    static float easeOutCubic(float t) {
        float inverse = 1.0f - t;
        return 1.0f - inverse * inverse * inverse;
    }

    /** Perlin's smoother step, 6t⁵ − 15t⁴ + 10t³. */
    static float smootherStep(float t) {
        return t * t * t * (t * (t * 6.0f - 15.0f) + 10.0f);
    }

    /** A soul's opacity at {@code progress} through its life. */
    static float opacity(float progress) {
        float fade = Mth.clamp((progress - FADE_START) / (FADE_END - FADE_START), 0.0f, 1.0f);
        return Mth.clamp(START_ALPHA * (1.0f - smootherStep(fade)), 0.0f, START_ALPHA);
    }

    void clear() {
        Arrays.fill(souls, null);
        lastTarget = null;
        level = null;
        next = 0;
    }

    /** A hit sent at another player: if it dies within 3 s, its soul rises. */
    void hit(Minecraft minecraft, Player target) {
        updateLevel(minecraft);
        if (visible(minecraft, target)) {
            lastTarget = target;
            lastHit = System.currentTimeMillis();
        }
    }

    /** A totem popped on {@code player}; the local player's own pops leave no soul. */
    void popped(Minecraft minecraft, Player player) {
        updateLevel(minecraft);
        if (visible(minecraft, player)) {
            start(minecraft, player);
        }
    }

    void tick(Minecraft minecraft) {
        updateLevel(minecraft);
        if (level == null || lastTarget == null) {
            return;
        }
        if (System.currentTimeMillis() - lastHit > HIT_WINDOW_MILLIS || lastTarget.isRemoved()) {
            lastTarget = null;
        } else if (!lastTarget.isAlive() || lastTarget.getHealth() <= 0.0f) {
            if (visible(minecraft, lastTarget)) {
                start(minecraft, lastTarget);
            }
            lastTarget = null;
        }
    }

    private void updateLevel(Minecraft minecraft) {
        ClientLevel current = minecraft.player == null ? null : minecraft.level;
        if (current != level) {
            clear();
            level = current;
        }
    }

    private boolean visible(Minecraft minecraft, Player target) {
        var player = minecraft.player;
        return player != null && target != player && target.level() == level && !target.isRemoved()
            && !target.isSpectator() && !target.isInvisible() && !target.isInvisibleTo(player)
            && MarkRange.within(player.distanceToSqr(target)) && player.hasLineOfSight(target);
    }

    private void start(Minecraft minecraft, Player player) {
        LivingEntityRenderState model = capture(minecraft, player);
        if (model == null) {
            return;
        }
        souls[next] = new Soul(new Vec3(player.getX(), player.getY() + START_LIFT, player.getZ()), player.getYRot(),
            System.currentTimeMillis(), model);
        next = (next + 1) % LIMIT;
    }

    /** The bare standing model of a fresh player with {@code player}'s id, set up as a soul. */
    private LivingEntityRenderState capture(Minecraft minecraft, Player player) {
        try {
            RemotePlayer ghost = new RemotePlayer(minecraft.level, new GameProfile(player.getUUID(), "soul"));
            ghost.snapTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0f);
            ghost.setPose(Pose.STANDING);
            if (!(minecraft.getEntityRenderDispatcher().extractEntity(ghost, 1.0f) instanceof LivingEntityRenderState state)) {
                return null;
            }
            state.ageInTicks = 0.0f;
            state.lightCoords = LightTexture.FULL_BRIGHT;
            state.outlineColor = EntityRenderState.NO_OUTLINE;
            state.nameTag = null;
            state.nameTagAttachment = null;
            state.leashStates = null;
            state.shadowRadius = 0.0f;
            state.shadowPieces.clear();
            state.displayFireAnimation = false;
            state.isInvisible = true;
            state.isInvisibleToPlayer = false;
            state.hasRedOverlay = false;
            state.deathTime = 0.0f;
            state.walkAnimationPos = 0.0f;
            state.walkAnimationSpeed = 0.0f;
            state.yRot = 0.0f;
            state.xRot = 0.0f;
            return state;
        } catch (RuntimeException exception) {
            if (!captureWarning) {
                captureWarning = true;
                LOGGER.warn("Could not make a soul's model", exception);
            }
            return null;
        }
    }

    @Override
    public float alpha(LivingEntityRenderState state) {
        for (Soul soul : souls) {
            if (soul != null && soul.model == state) {
                return soul.alpha;
            }
        }
        return -1.0f;
    }

    @Override
    public void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        if (level == null || level != minecraft.level) {
            return;
        }
        long now = System.currentTimeMillis();
        for (int i = 0; i < souls.length; i++) {
            Soul soul = souls[i];
            if (soul == null) {
                continue;
            }
            float progress = Mth.clamp((float) (now - soul.start) / (float) DURATION_MILLIS, 0.0f, 1.0f);
            if (progress >= 1.0f) {
                souls[i] = null;
                continue;
            }
            float rise = easeOutCubic(progress);
            soul.alpha = opacity(progress);
            if (soul.alpha <= 0.001f) {
                continue;
            }
            soul.model.bodyRot = soul.yaw + SPIN * rise;
            modelPose.last().set(pose.last());
            modelPose.translate(soul.at.x - camera.pos.x, soul.at.y + rise * RISE - camera.pos.y, soul.at.z - camera.pos.z);
            try {
                minecraft.getEntityRenderDispatcher().submit(soul.model, camera, 0, 0, 0, modelPose, collector);
            } catch (RuntimeException exception) {
                souls[i] = null;
                if (!submitWarning) {
                    submitWarning = true;
                    LOGGER.warn("Could not submit a soul's model", exception);
                }
            } finally {
                while (!modelPose.isEmpty()) {
                    modelPose.popPose();
                }
            }
        }
    }

    private static final class Soul {

        final Vec3 at;
        final float yaw;
        final long start;
        final LivingEntityRenderState model;
        float alpha;

        Soul(Vec3 at, float yaw, long start, LivingEntityRenderState model) {
            this.at = at;
            this.yaw = yaw;
            this.start = start;
            this.model = model;
        }
    }
}
