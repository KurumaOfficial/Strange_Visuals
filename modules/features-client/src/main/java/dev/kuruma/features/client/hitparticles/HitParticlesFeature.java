package dev.kuruma.features.client.hitparticles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.combat.CriticalHit;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleGlyphs;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.ParticleRenderer;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import dev.kuruma.features.client.particles.WorldParticle;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible HitParticles feature.
 *
 * <p>Tracks the local attack, records whether it was critical, and starts a short emitter at the
 * configured Soup position. Each emitter spawns {@code amount} particles per client tick for
 * {@code spawnfrequency} ticks through the shared world-particle engine.</p>
 */
public final class HitParticlesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hitparticles";

    private final HitParticlesSettings settings;
    private final ThemeService theme;
    private final ParticleRenderer renderer;
    private final List<WorldParticle> particles = new ArrayList<>();
    private final List<Emitter> emitters = new ArrayList<>();
    private boolean active;
    private boolean lastAttackCrit;
    private ClientLevel lastLevel;

    /**
     * Creates the HitParticles feature.
     *
     * @param theme active theme service
     */
    public HitParticlesFeature(ThemeService theme) {
        this.settings = new HitParticlesSettings();
        this.theme = Objects.requireNonNull(theme, "theme");
        this.renderer = new ParticleRenderer(theme);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.PARTICLES;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        // Registered before FakePlayer: its FAIL result must not stop this observer callback.
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (!active
                || player != minecraft.player
                || minecraft.level == null
                || entity == null) {
                return InteractionResult.PASS;
            }
            if (player.getAttackStrengthScale(0.5f) > 0.9f) {
                lastAttackCrit = CriticalHit.isCritical(player);
            }
            if (!settings.showSelf() && entity == minecraft.player) {
                return InteractionResult.PASS;
            }
            if (settings.onlyCrits() && !lastAttackCrit) {
                return InteractionResult.PASS;
            }
            Vec3 point = resolvePoint(minecraft, entity, hitResult);
            if (point == null) {
                return InteractionResult.PASS;
            }
            emitters.add(
                new Emitter(point, System.currentTimeMillis(), settings.spawnFrequency())
            );
            return InteractionResult.PASS;
        });
        WorldRenderEvents.END_EXTRACTION.register(renderer::captureFrustum);
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
        particles.clear();
        emitters.clear();
        lastAttackCrit = false;
        lastLevel = null;
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        for (int index = particles.size() - 1; index >= 0; index--) {
            if (particles.get(index).update()) {
                particles.remove(index);
            }
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null
            && minecraft.player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastAttackCrit = CriticalHit.isCritical(minecraft.player);
        }
        if (emitters.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        for (int index = 0; index < emitters.size(); index++) {
            spawnFromEmitter(emitters.get(index));
        }
        emitters.removeIf(emitter -> emitter.expired(now));
    }

    private static Vec3 hitPoint(
        Minecraft minecraft,
        Entity target,
        EntityHitResult hitResult
    ) {
        if (minecraft.hitResult instanceof EntityHitResult hit
            && hit.getEntity() == target) {
            return hit.getLocation();
        }
        return hitResult == null ? null : hitResult.getLocation();
    }

    private Vec3 spawnPoint(Entity target) {
        return new Vec3(
            target.getX(),
            target.getY() + target.getBbHeight() / 2.0,
            target.getZ()
        );
    }

    private Vec3 resolvePoint(Minecraft minecraft, Entity target, EntityHitResult hitResult) {
        return settings.spawnLocation() == HitSpawnLocation.HIT_LOC
            ? hitPoint(minecraft, target, hitResult)
            : spawnPoint(target);
    }

    private void spawnFromEmitter(Emitter emitter) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int index = 0; index < settings.amount(); index++) {
            ParticleMode mode = randomMode(random);
            ParticlePhysics physics = mode == ParticleMode.NETWORK
                ? ParticlePhysics.FLY
                : randomPhysics(random);
            String glyph = null;
            if (mode == ParticleMode.GLYPH) {
                glyph = ParticleGlyphs.randomGlyph(random);
            } else if (mode == ParticleMode.THINGS) {
                glyph = ParticleGlyphs.randomThing(random);
            }
            particles.add(new WorldParticle(
                (float) emitter.position().x,
                (float) emitter.position().y,
                (float) emitter.position().z,
                particleColor(),
                (float) (random.nextDouble() * 360.0),
                (float) (random.nextDouble() * 25.0 + 5.0),
                0.0f,
                mode,
                physics,
                glyph,
                settings.lifeTime(),
                settings.scale(),
                0.05f * settings.speed()
            ));
        }
    }

    private ParticleMode randomMode(ThreadLocalRandom random) {
        List<ParticleMode> selected = settings.mode().selected();
        return selected.isEmpty()
            ? ParticleMode.STARS
            : selected.get(random.nextInt(selected.size()));
    }

    private ParticlePhysics randomPhysics(ThreadLocalRandom random) {
        List<ParticlePhysics> selected = settings.physics().selected();
        return selected.isEmpty()
            ? ParticlePhysics.FALL
            : selected.get(random.nextInt(selected.size()));
    }

    private int particleColor() {
        return settings.colorMode() == SyncCustomColorMode.SYNC
            ? theme.primaryClientColor()
            : settings.colors().color1();
    }

    private void render(WorldRenderContext context) {
        if (!active || particles.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (minecraft.level != lastLevel) {
            particles.clear();
            emitters.clear();
            lastLevel = minecraft.level;
        }
        float partialTick = minecraft.getDeltaTracker()
            .getGameTimeDeltaPartialTick(false);
        renderer.render(
            context,
            particles,
            new ParticleRenderer.ParticleStyle(
                settings.colorMode() == SyncCustomColorMode.SYNC
                    ? ParticleColorMode.SYNC
                    : ParticleColorMode.CUSTOM,
                settings.colorCount(),
                settings.colors(),
                settings.colorAnimation(),
                settings.linkDistance()
            ),
            partialTick
        );
    }

    private record Emitter(Vec3 position, long startMs, int durationTicks) {
        boolean expired(long now) {
            return now - startMs > (long) durationTicks * 50L;
        }
    }
}
