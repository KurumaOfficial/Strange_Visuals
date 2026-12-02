package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Ghost trails for the local player's confirmed, visible target. */
final class Style4TargetEsp {

    private static final WorldTexture LINE = WorldTexture.classpath("/assets/kuruma/textures/particles/style4/glow_line.png");
    private static final int GHOSTS = 4;
    private static final int SAMPLES = 33;
    private static final long HOLD_MILLIS = 3000;
    private Trace current = new Trace();
    private Trace previous = new Trace();

    enum Texture {
        HALO, TRIANGLE, CIRCLE, SQUARE, STAR;

        private WorldTexture resource() {
            return switch (this) {
                case HALO -> Style4AmbientParticles.HALO;
                case STAR -> Style4Particles.STAR;
                // The three supplied shape textures have identical bytes to the authorised line texture.
                case TRIANGLE, CIRCLE, SQUARE -> LINE;
            };
        }
    }

    static boolean visibleTarget(LocalPlayer player, LivingEntity target) {
        return target != player && target.level() == player.level() && target.isAlive() && !target.isDeadOrDying()
            && !target.isInvisibleTo(player) && MarkRange.within(player.distanceToSqr(target)) && player.hasLineOfSight(target);
    }

    void clear() {
        current.clear();
        previous.clear();
    }

    void hit(LivingEntity target, long now, int duration, float fadeStart) {
        if (current.entity != target) {
            Trace displaced = previous;
            previous = current;
            current = displaced;
            current.clear();
            current.entity = target;
        }
        current.initialFlash = current.hitAt == 0 ? 0f : current.flash(now, duration, fadeStart);
        current.hitAt = now;
    }

    void tick(LocalPlayer player, long now, float speed) {
        current.tick(player, now, speed, false);
        previous.tick(player, now, speed, true);
    }

    void render(WorldRender.Context context, Camera camera, LocalPlayer player, Texture texture, int baseColor,
                int hitColor, int duration, float fadeStart, long now,
                java.util.function.Predicate<LivingEntity> allowed) {
        boolean showCurrent = canDraw(context, player, current) && allowed.test(current.entity);
        boolean showPrevious = canDraw(context, player, previous) && allowed.test(previous.entity);
        if (!showCurrent && !showPrevious) {
            return;
        }
        RenderType type = texture.resource().glow();
        if (type == null) {
            return;
        }
        VertexConsumer buffer = context.buffers().getBuffer(type);
        if (showPrevious) {
            draw(context, camera, previous, buffer, ColorCycles.mix(baseColor, hitColor, previous.flash(now, duration, fadeStart)));
        }
        if (showCurrent) {
            draw(context, camera, current, buffer, ColorCycles.mix(baseColor, hitColor, current.flash(now, duration, fadeStart)));
        }
    }

    boolean claims(WorldRender.Context context, LocalPlayer player, Texture texture, LivingEntity entity) {
        return (current.entity == entity && canDraw(context, player, current)
            || previous.entity == entity && canDraw(context, player, previous)) && texture.resource().glow() != null;
    }

    private static boolean canDraw(WorldRender.Context context, LocalPlayer player, Trace trace) {
        float coverage = Style4Curves.easeInOutCubic(Mth.lerp(context.partialTick(), trace.oldAlpha, trace.alpha));
        return trace.entity != null && Math.round(255 * coverage) > 0 && visibleTarget(player, trace.entity)
            && context.frustum().isVisible(trace.entity.getBoundingBox().inflate(trace.entity.getBbWidth()));
    }

    private static void draw(WorldRender.Context context, Camera camera, Trace trace, VertexConsumer buffer, int color) {
        float partial = context.partialTick();
        float coverage = Style4Curves.easeInOutCubic(Mth.lerp(partial, trace.oldAlpha, trace.alpha));
        float phase = Mth.lerp(partial, trace.oldPhase, trace.phase);
        Vec3 centre = trace.entity.getPosition(partial).subtract(context.camera());
        float radius = trace.entity.getBbWidth();
        float height = trace.entity.getBbHeight();
        for (int trail = 0; trail < GHOSTS; trail++) {
            for (int point = 0; point < SAMPLES; point++) {
                float angle = trail * 90f - point;
                double radial = Math.toRadians(phase * 7.6f + angle);
                double vertical = Math.toRadians(2f * (phase * 3.2f + angle));
                double x = centre.x + Math.sin(radial) * radius;
                double y = centre.y + height * (0.5 + Math.cos(vertical) * 0.4);
                double z = centre.z + Math.cos(radial) * radius;
                int remaining = SAMPLES - point;
                float fraction = (float) remaining / SAMPLES;
                int grey = (int) (fraction * 255f);
                int tint = ColorCycles.mix(color, 0xFF000000 | grey * 0x010101, 0.7f);
                Style4Particles.quad(context.pose(), camera, buffer, x, y, z, 0.2f + 0.00515f * remaining,
                    ColorCycles.fade(tint, coverage * fraction));
            }
        }
    }

    static float flashFactor(long elapsed, int duration, float fadeStart, float initial) {
        if (elapsed >= duration) {
            return 0;
        }
        float peak = duration * fadeStart;
        float progress = elapsed < peak ? 1f - cube(1f - elapsed / peak)
            : 1f - cube((elapsed - peak) / (duration - peak));
        return Mth.lerp(Math.min(1f, elapsed / 100f), initial, progress);
    }

    private static float cube(float value) {
        return value * value * value;
    }

    private static final class Trace {
        private LivingEntity entity;
        private float alpha;
        private float oldAlpha;
        private float phase;
        private float oldPhase;
        private float initialFlash;
        private long hitAt;

        private void clear() {
            entity = null;
            alpha = 0;
            oldAlpha = 0;
            phase = 0;
            oldPhase = 0;
            initialFlash = 0;
            hitAt = 0;
        }

        private void tick(LocalPlayer player, long now, float speed, boolean fading) {
            if (entity == null) {
                return;
            }
            if (entity.level() != player.level() || !entity.isAlive() || entity.isDeadOrDying()) {
                clear();
                return;
            }
            oldAlpha = alpha;
            oldPhase = phase;
            float goal = fading || now - hitAt >= HOLD_MILLIS ? 0f : 1f;
            alpha = Mth.lerp(fading ? 0.2f : 0.1f, alpha, goal);
            if (goal == 0f && alpha < 0.01f) {
                clear();
            } else {
                phase += speed;
            }
        }

        private float flash(long now, int duration, float fadeStart) {
            return flashFactor(Math.max(0, now - hitAt), duration, fadeStart, initialFlash);
        }
    }
}
