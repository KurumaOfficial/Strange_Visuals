package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldLens;
import java.util.Arrays;
import java.util.function.Supplier;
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
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Owns the recent attacks, frozen render snapshots and short-lived world effects of the four
 * death styles: Shatter (the frozen model breaks into glass), Soul (the model rises on wings),
 * Portal (a gateway sphere) and Tornado (a funnel), the last two painted over the world by
 * {@link WorldLens}.
 */
final class DeathBursts implements WorldRender.EntityEffect {

    /** The four styles, each with its opening sounds and the echo that follows. */
    enum Style {
        SHATTER(140_000_000L), SOUL(600_000_000L), PORTAL(320_000_000L), TORNADO(450_000_000L);

        final long echoNanos;

        Style(long echoNanos) {
            this.echoNanos = echoNanos;
        }

        boolean lens() {
            return this == PORTAL || this == TORNADO;
        }
    }

    static final int EFFECT_LIMIT = 4;
    private static final int ATTACK_LIMIT = 8;
    private static final long WATCH_NANOS = 8_000_000_000L;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/killeffect/burst");

    private final Supplier<Style> style;
    private final ColorSetting color;
    private final FloatSetting size;
    private final FloatSetting duration;
    private final LivingEntity[] targets = new LivingEntity[ATTACK_LIMIT];
    private final long[] attackedAt = new long[ATTACK_LIMIT];
    private final Burst[] active = new Burst[EFFECT_LIMIT];
    private final PoseStack modelPose = new PoseStack();
    private final float[] lensSpots = new float[EFFECT_LIMIT * 4];
    private final float[] lensPhases = new float[EFFECT_LIMIT * 4];
    private final Matrix4f projectView = new Matrix4f();
    private final org.joml.Vector3d frameCamera = new org.joml.Vector3d();
    private ShatterGeometry shatterGeometry;
    private SoulGeometry soulGeometry;
    private WorldLens lens;
    private ClientLevel level;
    private long levelStart;
    private int nextTarget;
    private int nextBurst;
    private boolean captureWarning;
    private boolean submitWarning;
    private boolean lensWarning;

    DeathBursts(Supplier<Style> style, ColorSetting color, FloatSetting size, FloatSetting duration) {
        this.style = style;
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
        if (lens != null) {
            lens.close();
            lens = null;
        }
    }

    void watch(Minecraft minecraft, LivingEntity target) {
        LocalPlayer player = minecraft.player;
        LOGGER.info("DBG watch {} alive={} visible={}", target, target.isAlive(), player != null && visible(player, target));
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
            } else if (!burst.echoPlayed && now - burst.start >= burst.style.echoNanos) {
                burst.echoPlayed = true;
                echo(burst);
            }
        }
    }

    private void processDeaths(Minecraft minecraft, LocalPlayer player, long now) {
        for (int i = 0; i < targets.length; i++) {
            LivingEntity target = targets[i];
            if (target == null) {
                continue;
            }
            LOGGER.info("DBG tick {} alive={} removed={} same={}", target, target.isAlive(), target.isRemoved(),
                level.getEntity(target.getId()) == target);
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
            levelStart = System.nanoTime();
        }
    }

    private static boolean visible(LocalPlayer player, LivingEntity target) {
        return target.level() == player.level() && !target.isInvisible() && !target.isInvisibleTo(player)
            && !target.isSpectator() && target.shouldRender(player.getX(), player.getY(), player.getZ())
            && player.hasLineOfSight(target);
    }

    private void start(Minecraft minecraft, LivingEntity target, long now) {
        Style chosen = style.get();
        LOGGER.info("DBG start {} {}", chosen, target);
        Vec3 position = target.position();
        float height = Math.max(0.7f, target.getBbHeight());
        float width = Math.max(0.3f, target.getBbWidth());
        float girth = Math.max(width, height * 0.4f);
        double span = (girth * 8.2 + 2.0) * size.max();
        AABB bounds = new AABB(position.x - span, position.y - 2.2, position.z - span,
            position.x + span, position.y + span, position.z + span);
        EntityRenderState model = chosen.lens() ? null : capture(minecraft, target);
        active[nextBurst] = new Burst(chosen, position, bounds, height, width, girth, target.yBodyRot, now, model);
        nextBurst = (nextBurst + 1) % active.length;
        switch (chosen) {
            case SHATTER -> {
                play(position, SoundEvents.GLASS_BREAK, 1.0f, 0.6f);
                play(position, SoundEvents.AMETHYST_CLUSTER_BREAK, 0.9f, 0.65f);
            }
            case SOUL -> {
                play(position, SoundEvents.RESPAWN_ANCHOR_DEPLETE.value(), 0.8f, 0.55f);
                play(position, SoundEvents.BEACON_ACTIVATE, 0.35f, 1.6f);
            }
            case PORTAL -> {
                play(position, SoundEvents.PORTAL_TRIGGER, 0.55f, 1.45f);
                play(position, SoundEvents.ENDERMAN_TELEPORT, 0.7f, 0.65f);
            }
            case TORNADO -> {
                play(position, SoundEvents.ENDER_DRAGON_FLAP, 1.0f, 0.55f);
                play(position, SoundEvents.BREEZE_WIND_CHARGE_BURST.value(), 0.9f, 0.7f);
            }
        }
    }

    private void echo(Burst burst) {
        switch (burst.style) {
            case SHATTER -> play(burst.position, SoundEvents.GENERIC_EXPLODE.value(), 0.45f, 1.7f);
            case SOUL -> play(burst.position, SoundEvents.AMETHYST_BLOCK_CHIME, 0.7f, 0.75f);
            case PORTAL -> play(burst.position, SoundEvents.GENERIC_EXPLODE.value(), 0.35f, 1.9f);
            case TORNADO -> play(burst.position, SoundEvents.BREEZE_WIND_CHARGE_BURST.value(), 0.6f, 0.5f);
        }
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
                LOGGER.warn("Could not capture a death effect model", exception);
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
        float scale = size.get();
        for (int i = 0; i < active.length; i++) {
            Burst burst = active[i];
            if (burst == null || burst.model == null) {
                continue;
            }
            float age = burst.age(now, life);
            if (burst.style == Style.SHATTER) {
                float hold = ShatterGeometry.hold(age);
                if (hold > 0.02f) {
                    int shakeFrame = (int) (burst.seconds(now) * 90) + i * 31;
                    float shake = (1.0f - hold) * burst.height * scale * 0.06f + 0.01f;
                    submitModel(minecraft, pose, camera, collector, burst,
                        (ShatterGeometry.noise(shakeFrame) - 0.5f) * shake, 0.0f,
                        (ShatterGeometry.noise(shakeFrame + 17) - 0.5f) * shake, scale * (0.86f + 0.14f * hold));
                }
            } else if (burst.style == Style.SOUL && age < 1.0f) {
                float bodyScale = scale * SoulGeometry.bodyScale(age);
                if (bodyScale > 0.02f) {
                    submitModel(minecraft, pose, camera, collector, burst, sway(now, i), SoulGeometry.climb(burst.height * scale, age),
                        0.0f, bodyScale);
                }
            }
        }
    }

    /** Soul's side-to-side drift for slot {@code slot}. */
    private float sway(long now, int slot) {
        return (float) Math.sin(clock(now) * 0.8 + slot) * 0.06f;
    }

    /** Seconds since this level was joined, the clock shared by every burst's motion. */
    private float clock(long now) {
        return (now - levelStart) * 1.0e-9f;
    }

    private void submitModel(Minecraft minecraft, PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector,
                             Burst burst, float offsetX, float offsetY, float offsetZ, float modelScale) {
        modelPose.last().set(pose.last());
        modelPose.translate(burst.position.x - camera.pos.x + offsetX, burst.position.y - camera.pos.y + offsetY,
            burst.position.z - camera.pos.z + offsetZ);
        modelPose.scale(modelScale, modelScale, modelScale);
        try {
            minecraft.getEntityRenderDispatcher().submit(burst.model, camera, 0, 0, 0, modelPose, collector);
        } catch (RuntimeException exception) {
            burst.model = null;
            if (!submitWarning) {
                submitWarning = true;
                LOGGER.warn("Could not submit a death effect model", exception);
            }
        } finally {
            while (!modelPose.isEmpty()) {
                modelPose.popPose();
            }
        }
    }

    void render(WorldRender.Context context, WorldProjection projection) {
        if (level == null || level != Minecraft.getInstance().level) {
            return;
        }
        long now = System.nanoTime();
        float life = duration.get();
        float scale = size.get();
        int tint = color.get();
        float clock = clock(now);
        int lensCount = 0;
        for (int i = 0; i < active.length; i++) {
            Burst burst = active[i];
            if (burst == null) {
                continue;
            }
            float age = burst.age(now, life);
            if (age >= 1.0f) {
                continue;
            }
            switch (burst.style) {
                case SHATTER -> {
                    if (context.frustum().isVisible(burst.bounds)) {
                        if (shatterGeometry == null) {
                            shatterGeometry = new ShatterGeometry();
                        }
                        shatterGeometry.add(context.camera(), burst.position, burst.height * scale, burst.girth * scale,
                            age, burst.seconds(now), i, tint);
                    }
                }
                case SOUL -> {
                    if (soulGeometry == null) {
                        soulGeometry = new SoulGeometry();
                    }
                    soulGeometry.add(context.camera(), burst.position, burst.yaw, burst.height * scale, burst.girth * scale,
                        age, clock, i, tint & 0xFFFFFF, (tint >>> 24) / 255.0f);
                }
                case PORTAL, TORNADO -> lensCount = lensEvent(context.camera(), burst, age, scale, lensCount);
            }
        }
        if (shatterGeometry != null) {
            shatterGeometry.draw(context);
        }
        if (soulGeometry != null) {
            soulGeometry.draw(context);
        }
        if (lensCount > 0) {
            drawLens(projection, clock, tint, lensCount);
        }
    }

    /** The gateway's sphere sits 0.62 of the height up; the funnel stands on the ground. */
    private int lensEvent(Vec3 camera, Burst burst, float age, float scale, int count) {
        boolean funnel = burst.style == Style.TORNADO;
        float height = burst.height * scale;
        int row = count * 4;
        lensSpots[row] = (float) (burst.position.x - camera.x);
        lensSpots[row + 1] = (float) (burst.position.y - camera.y + (funnel ? 0.0f : height * 0.62f));
        lensSpots[row + 2] = (float) (burst.position.z - camera.z);
        lensSpots[row + 3] = funnel ? Math.max(1.1f, burst.width * 1.8f) * scale : Math.max(1.1f, height * 0.85f);
        lensPhases[row] = age;
        lensPhases[row + 1] = funnel ? 1.0f : 0.0f;
        lensPhases[row + 2] = (burst.height * 3.4f + 5.5f) * scale;
        lensPhases[row + 3] = 0.0f;
        return count + 1;
    }

    private void drawLens(WorldProjection projection, float clock, int tint, int count) {
        if (projection == null || !projection.lastFrame(projectView, frameCamera)) {
            return;
        }
        if (lens == null) {
            lens = new WorldLens(WorldLens.Kind.DEATH);
        }
        try {
            lens.draw(Minecraft.getInstance().getMainRenderTarget(), projectView, clock, tint, lensSpots, lensPhases, count);
        } catch (RuntimeException exception) {
            if (!lensWarning) {
                lensWarning = true;
                LOGGER.warn("Could not draw a death effect over the world", exception);
            }
        }
    }

    private static final class Burst {

        final Style style;
        final Vec3 position;
        final AABB bounds;
        final float height;
        final float width;
        final float girth;
        final float yaw;
        final long start;
        EntityRenderState model;
        boolean echoPlayed;

        Burst(Style style, Vec3 position, AABB bounds, float height, float width, float girth, float yaw, long start,
              EntityRenderState model) {
            this.style = style;
            this.position = position;
            this.bounds = bounds;
            this.height = height;
            this.width = width;
            this.girth = girth;
            this.yaw = yaw;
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
