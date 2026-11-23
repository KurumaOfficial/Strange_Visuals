package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Owns Shatter's recent attacks, frozen render snapshots and short-lived world effects. */
final class ShatterDeathEffect implements WorldRender.EntityEffect {

    static final int EFFECT_LIMIT = 4;
    private static final int ATTACK_LIMIT = 8;
    private static final long WATCH_NANOS = 8_000_000_000L;
    private static final long ECHO_NANOS = 140_000_000L;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/killeffect/shatter");

    private final ColorSetting color;
    private final FloatSetting size;
    private final FloatSetting duration;
    private final LivingEntity[] targets = new LivingEntity[ATTACK_LIMIT];
    private final long[] attackedAt = new long[ATTACK_LIMIT];
    private final Burst[] active = new Burst[EFFECT_LIMIT];
    private final PoseStack modelPose = new PoseStack();
    private ShatterGeometry geometry;
    private ClientLevel level;
    private int nextTarget;
    private int nextBurst;
    private boolean captureWarning;
    private boolean submitWarning;

    ShatterDeathEffect(ColorSetting color, FloatSetting size, FloatSetting duration) {
        this.color = color;
        this.size = size;
        this.duration = duration;
    }

    void clear() {
        Arrays.fill(targets, null);
        Arrays.fill(active, null);
        level = null;
        nextTarget = 0;
        nextBurst = 0;
    }

    void watch(Minecraft minecraft, LivingEntity target) {
        LocalPlayer player = minecraft.player;
        if (player == null || !target.isAlive() || !visible(player, target)) {
            return;
        }
        inLevel(minecraft.level);
        long now = System.nanoTime();
        for (int i = 0; i < targets.length; i++) {
            if (targets[i] == target) {
                attackedAt[i] = now;
                return;
            }
        }
        targets[nextTarget] = target;
        attackedAt[nextTarget] = now;
        nextTarget = (nextTarget + 1) % targets.length;
    }

    void tick(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        inLevel(player == null ? null : minecraft.level);
        if (level == null) {
            return;
        }
        long now = System.nanoTime();
        processDeaths(minecraft, player, now);
        float life = duration.get();
        for (int i = 0; i < active.length; i++) {
            Burst burst = active[i];
            if (burst == null) {
                continue;
            }
            if (burst.age(now, life) >= 1.0f) {
                active[i] = null;
            } else if (!burst.echoPlayed && now - burst.start >= ECHO_NANOS) {
                burst.echoPlayed = true;
                play(burst.position, SoundEvents.GENERIC_EXPLODE.value(), 0.45f, 1.7f);
            }
        }
    }

    private void processDeaths(Minecraft minecraft, LocalPlayer player, long now) {
        for (int i = 0; i < targets.length; i++) {
            LivingEntity target = targets[i];
            if (target == null) {
                continue;
            }
            if (now - attackedAt[i] > WATCH_NANOS || target.isRemoved() || level.getEntity(target.getId()) != target) {
                targets[i] = null;
            } else if (!target.isAlive()) {
                targets[i] = null;
                if (visible(player, target)) {
                    start(minecraft, target, now);
                }
            }
        }
    }

    private void inLevel(ClientLevel current) {
        if (level != current) {
            clear();
            level = current;
        }
    }

    private static boolean visible(LocalPlayer player, LivingEntity target) {
        return target.level() == player.level() && !target.isInvisible() && !target.isInvisibleTo(player)
            && !target.isSpectator() && target.shouldRender(player.getX(), player.getY(), player.getZ())
            && player.hasLineOfSight(target);
    }

    private void start(Minecraft minecraft, LivingEntity target, long now) {
        Vec3 position = target.position();
        float height = Math.max(0.7f, target.getBbHeight());
        float girth = Math.max(0.3f, Math.max(target.getBbWidth(), height * 0.4f));
        double span = (girth * 8.2 + 2.0) * size.max();
        AABB bounds = new AABB(position.x - span, position.y - 2.2, position.z - span,
            position.x + span, position.y + span, position.z + span);
        active[nextBurst] = new Burst(position, bounds, height, girth, now, capture(minecraft, target));
        nextBurst = (nextBurst + 1) % active.length;
        play(position, SoundEvents.GLASS_BREAK, 1.0f, 0.6f);
        play(position, SoundEvents.AMETHYST_CLUSTER_BREAK, 0.9f, 0.65f);
    }

    private EntityRenderState capture(Minecraft minecraft, LivingEntity target) {
        try {
            float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
            EntityRenderState state = minecraft.getEntityRenderDispatcher().extractEntity(target, partialTick);
            state.displayFireAnimation = false;
            state.nameTag = null;
            state.nameTagAttachment = null;
            state.shadowRadius = 0.0f;
            state.shadowPieces.clear();
            state.leashStates = null;
            state.outlineColor = EntityRenderState.NO_OUTLINE;
            if (state instanceof LivingEntityRenderState living) {
                living.deathTime = 0.0f;
                living.hasRedOverlay = false;
            }
            return state;
        } catch (RuntimeException exception) {
            if (!captureWarning) {
                captureWarning = true;
                LOGGER.warn("Could not capture a Shatter model", exception);
            }
            return null;
        }
    }

    private void play(Vec3 position, SoundEvent sound, float volume, float pitch) {
        level.playLocalSound(position.x, position.y, position.z, sound, SoundSource.PLAYERS, volume, pitch, false);
    }

    @Override
    public void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        if (level == null || level != minecraft.level) {
            return;
        }
        long now = System.nanoTime();
        float life = duration.get();
        for (int i = 0; i < active.length; i++) {
            Burst burst = active[i];
            if (burst == null || burst.model == null) {
                continue;
            }
            float hold = ShatterGeometry.hold(burst.age(now, life));
            if (hold > 0.02f) {
                submitModel(minecraft, pose, camera, collector, burst, hold, (int) (burst.seconds(now) * 90) + i * 31);
            }
        }
    }

    private void submitModel(Minecraft minecraft, PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector,
                             Burst burst, float hold, int shakeFrame) {
        float scale = size.get();
        float shake = (1.0f - hold) * burst.height * scale * 0.06f + 0.01f;
        float offsetX = (ShatterGeometry.noise(shakeFrame) - 0.5f) * shake;
        float offsetZ = (ShatterGeometry.noise(shakeFrame + 17) - 0.5f) * shake;
        float modelScale = scale * (0.86f + 0.14f * hold);
        modelPose.last().set(pose.last());
        modelPose.translate(burst.position.x - camera.pos.x + offsetX, burst.position.y - camera.pos.y,
            burst.position.z - camera.pos.z + offsetZ);
        modelPose.scale(modelScale, modelScale, modelScale);
        try {
            minecraft.getEntityRenderDispatcher().submit(burst.model, camera, 0, 0, 0, modelPose, collector);
        } catch (RuntimeException exception) {
            burst.model = null;
            if (!submitWarning) {
                submitWarning = true;
                LOGGER.warn("Could not submit a Shatter model", exception);
            }
        } finally {
            while (!modelPose.isEmpty()) {
                modelPose.popPose();
            }
        }
    }

    void render(WorldRender.Context context) {
        if (level == null || level != Minecraft.getInstance().level) {
            return;
        }
        long now = System.nanoTime();
        float life = duration.get();
        float scale = size.get();
        for (int i = 0; i < active.length; i++) {
            Burst burst = active[i];
            if (burst == null || !context.frustum().isVisible(burst.bounds)) {
                continue;
            }
            float age = burst.age(now, life);
            if (age < 1.0f) {
                if (geometry == null) {
                    geometry = new ShatterGeometry();
                }
                geometry.add(context.camera(), burst.position, burst.height * scale, burst.girth * scale,
                    age, burst.seconds(now), i, color.get());
            }
        }
        if (geometry != null) {
            geometry.draw(context);
        }
    }

    private static final class Burst {

        final Vec3 position;
        final AABB bounds;
        final float height;
        final float girth;
        final long start;
        EntityRenderState model;
        boolean echoPlayed;

        Burst(Vec3 position, AABB bounds, float height, float girth, long start, EntityRenderState model) {
            this.position = position;
            this.bounds = bounds;
            this.height = height;
            this.girth = girth;
            this.start = start;
            this.model = model;
        }

        float seconds(long now) {
            return (now - start) * 1.0e-9f;
        }

        float age(long now, float duration) {
            return seconds(now) / duration;
        }
    }
}
