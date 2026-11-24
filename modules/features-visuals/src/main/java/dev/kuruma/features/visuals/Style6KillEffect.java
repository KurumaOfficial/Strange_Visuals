package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.render.KillEffectShaders;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The sixth style's Kill Effect (ADR-0123): when the living entity last hit dies - if its kind
 * (players, animals, mobs) is chosen - a lightning bolt strikes where it fell, a shockwave runs over
 * the ground there, or its spirit rises ({@link SpiritKillEffect}); a star volley can burst from
 * its middle as well. The bolt is a camera-facing quad two blocks wide reaching 28 blocks above the
 * entity's height with a flash four blocks across at its foot; the shockwave a ground quad ten
 * blocks across; both last 1.5 s, their shaders reading the progress from the vertex alpha. At
 * most five effects run at once.
 */
final class Style6KillEffect {

    enum Effect { LIGHTNING, SHOCKWAVE, SPIRIT }

    static final int LIMIT = 5;
    static final long SHADER_MILLIS = 1500L;

    /** A running bolt or shockwave. */
    record Strike(Effect effect, double x, double ground, double z, double height, long start) {

        float progress(long now) {
            return Math.min(1.0f, (float) (now - start) / SHADER_MILLIS);
        }
    }

    private final MultiSelectSetting<SpiritKillEffect.Target> targets;
    private final SpiritKillEffect spirit;
    private final SparkTrails sparks = new SparkTrails();
    private final Deque<Strike> strikes = new ArrayDeque<>();
    private final Matrix4f quad = new Matrix4f();
    private LivingEntity watched;

    Style6KillEffect(MultiSelectSetting<SpiritKillEffect.Target> targets, SpiritKillEffect spirit) {
        this.targets = targets;
        this.spirit = spirit;
    }

    void clear() {
        strikes.clear();
        sparks.clear();
        watched = null;
    }

    /** The player hit {@code target}: it is the one watched now, if its kind is chosen. */
    void attacked(Entity target) {
        if (target != Minecraft.getInstance().player && target instanceof LivingEntity living) {
            SpiritKillEffect.Target kind = SpiritKillEffect.kind(target);
            if (kind != null && targets.contains(kind)) {
                watched = living;
            }
        }
    }

    /**
     * A tick: the watched entity's death starts the chosen effect; spent bolts and shockwaves leave
     * and sparks move.
     */
    void tick(Minecraft minecraft, Effect effect, boolean volley, int volleyColor) {
        spirit.tick(minecraft);
        if (minecraft.player == null || minecraft.level == null) {
            clear();
            return;
        }
        if (watched != null && (watched.isRemoved() || watched.getHealth() <= 0.0f)) {
            start(minecraft.level, watched, effect, volley, volleyColor);
            watched = null;
        }
        long now = System.currentTimeMillis();
        strikes.removeIf(strike -> strike.progress(now) >= 1.0f);
        while (strikes.size() > LIMIT) {
            strikes.removeFirst();
        }
        sparks.tick();
    }

    /** The first block that is not air at or up to four below the entity's feet: one above it; else the feet. */
    static double ground(ClientLevel level, double x, double y, double z) {
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int down = 0; down < 5; down++) {
            at.set((int) x, (int) (y - down), (int) z);
            if (!level.getBlockState(at).isAir()) {
                return at.getY() + 1.0;
            }
        }
        return y;
    }

    private void start(ClientLevel level, LivingEntity entity, Effect effect, boolean volley, int volleyColor) {
        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();
        double height = entity.getBbHeight();
        if (volley) {
            volley(new Vector3f((float) x, (float) (y + height / 2.0), (float) z), volleyColor);
        }
        if (effect == Effect.SPIRIT) {
            spirit.start(entity);
            return;
        }
        double ground = ground(level, x, y, z);
        if (effect == Effect.LIGHTNING) {
            level.playLocalSound(x, ground, z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 3.0f, 1.2f, false);
        } else {
            level.playLocalSound(x, ground, z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.MASTER, 3.0f, 1.5f, false);
        }
        strikes.addLast(new Strike(effect, x, ground, z, height, System.currentTimeMillis()));
    }

    /** 24 sparks bursting up and out from {@code at}. */
    void volley(Vector3f at, int color) {
        int opaque = (color >>> 24) == 0 ? color | 0xFF000000 : color;
        for (int i = 0; i < 24; i++) {
            Vector3f velocity = new Vector3f(SparkTrails.between(-0.18f, 0.18f), SparkTrails.between(0.0f, 0.22f),
                SparkTrails.between(-0.18f, 0.18f));
            sparks.add(at, velocity, opaque, SparkTrails.between(0.24f, 0.4f), false);
        }
    }

    void render(WorldRender.Context context, int color, float cameraYaw) {
        sparks.render(context);
        if (strikes.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        Vec3 eye = context.camera();
        float r = (color >> 16 & 255) / 255.0f;
        float g = (color >> 8 & 255) / 255.0f;
        float b = (color & 255) / 255.0f;
        for (Strike strike : strikes) {
            float t = strike.progress(now);
            if (t >= 1.0f) {
                continue;
            }
            PoseStack.Pose pose = context.pose().last();
            if (strike.effect() == Effect.LIGHTNING) {
                quad.set(pose.pose()).translate((float) (strike.x() - eye.x), (float) (strike.ground() - eye.y),
                    (float) (strike.z() - eye.z)).rotate(Axis.YP.rotationDegrees(-cameraYaw + 180.0f));
                VertexConsumer bolt = context.buffers().getBuffer(KillEffectShaders.quads(KillEffectShaders.Kind.LIGHTNING));
                float top = (float) strike.height() + 28.0f;
                bolt.addVertex(quad, -1.0f, 0.0f, 0.0f).setUv(0.0f, 1.0f).setColor(r, g, b, t);
                bolt.addVertex(quad, 1.0f, 0.0f, 0.0f).setUv(1.0f, 1.0f).setColor(r, g, b, t);
                bolt.addVertex(quad, 1.0f, top, 0.0f).setUv(1.0f, 0.0f).setColor(r, g, b, t);
                bolt.addVertex(quad, -1.0f, top, 0.0f).setUv(0.0f, 0.0f).setColor(r, g, b, t);
                context.flush(KillEffectShaders.quads(KillEffectShaders.Kind.LIGHTNING));
                ground(context, pose, eye, strike, KillEffectShaders.Kind.IMPACT, 4.0f, t, r, g, b);
            } else {
                ground(context, pose, eye, strike, KillEffectShaders.Kind.SHOCKWAVE, 10.0f, t, r, g, b);
            }
        }
    }

    /** A flat square {@code size} across lying 0.05 above the ground where the strike fell. */
    private void ground(WorldRender.Context context, PoseStack.Pose pose, Vec3 eye, Strike strike, KillEffectShaders.Kind kind,
                        float size, float t, float r, float g, float b) {
        quad.set(pose.pose()).translate((float) (strike.x() - eye.x), (float) (strike.ground() + 0.05000000213049992 - eye.y),
            (float) (strike.z() - eye.z));
        float half = size / 2.0f;
        VertexConsumer out = context.buffers().getBuffer(KillEffectShaders.quads(kind));
        out.addVertex(quad, -half, 0.0f, -half).setUv(0.0f, 0.0f).setColor(r, g, b, t);
        out.addVertex(quad, -half, 0.0f, half).setUv(0.0f, 1.0f).setColor(r, g, b, t);
        out.addVertex(quad, half, 0.0f, half).setUv(1.0f, 1.0f).setColor(r, g, b, t);
        out.addVertex(quad, half, 0.0f, -half).setUv(1.0f, 0.0f).setColor(r, g, b, t);
        context.flush(KillEffectShaders.quads(kind));
    }

    int strikeCount() {
        return strikes.size();
    }
}
