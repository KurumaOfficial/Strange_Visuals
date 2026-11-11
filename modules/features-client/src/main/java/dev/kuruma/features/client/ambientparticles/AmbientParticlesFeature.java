package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleGlyphs;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticleMotion;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.ParticleRenderer;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import dev.kuruma.features.client.particles.WorldParticle;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible AmbientParticles feature.
 *
 * <p>Maintains Soup's regular, geometric and firefly particle populations around the local player.
 * Regular and geometric particles use Soup's base physics motion and a random 100–200 tick
 * lifetime; fireflies use their own fading trail renderer.</p>
 */
public final class AmbientParticlesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "ambientparticles";

    private final AmbientParticlesSettings settings;
    private final ThemeService theme;
    private final ParticleRenderer renderer;
    private final FireflyRenderer fireflyRenderer = new FireflyRenderer();
    private final List<WorldParticle> particles = new ArrayList<>();
    private final List<WorldParticle> geometrics = new ArrayList<>();
    private final List<FireflyParticle> fireflies = new ArrayList<>();
    private final List<AmbientParticleMode> regularModes = new ArrayList<>();
    private final List<AmbientParticleMode> geometricModes = new ArrayList<>();
    private boolean active;
    private ClientLevel lastLevel;

    /**
     * Creates the AmbientParticles feature.
     *
     * @param theme active theme service
     */
    public AmbientParticlesFeature(ThemeService theme) {
        this.settings = new AmbientParticlesSettings();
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
        WorldRenderEvents.END_EXTRACTION.register(this::captureFrustum);
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void captureFrustum(WorldExtractionContext context) {
        renderer.captureFrustum(context);
        fireflyRenderer.captureFrustum(context);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
        clearParticles();
        lastLevel = null;
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        Player player = minecraft.player;
        if (level == null || player == null) {
            clearParticles();
            return;
        }
        if (level != lastLevel) {
            clearParticles();
            lastLevel = level;
        }
        removeExpired(particles);
        removeExpired(geometrics);
        removeExpiredFireflies(fireflies, level, player);

        List<AmbientParticleMode> selected = settings.mode().selected();
        regularModes.clear();
        geometricModes.clear();
        boolean firefly = false;
        for (int index = 0; index < selected.size(); index++) {
            AmbientParticleMode mode = selected.get(index);
            if (mode.firefly()) {
                firefly = true;
            } else if (mode.geometric()) {
                geometricModes.add(mode);
            } else if (mode.standard()) {
                regularModes.add(mode);
            }
        }

        if (regularModes.isEmpty()) {
            particles.clear();
        } else {
            while (particles.size() < settings.regularCount()) {
                spawnRegular(player);
            }
        }
        if (geometricModes.isEmpty()) {
            geometrics.clear();
        } else {
            while (geometrics.size() < settings.geometricsCount()) {
                spawnGeometric(player);
            }
        }
        if (!firefly) {
            fireflies.clear();
        } else {
            while (fireflies.size() < settings.fireflyCount()) {
                spawnFirefly(player);
            }
        }
    }

    private static void removeExpired(List<WorldParticle> particles) {
        for (int index = particles.size() - 1; index >= 0; index--) {
            if (particles.get(index).update()) {
                particles.remove(index);
            }
        }
    }

    private static void removeExpiredFireflies(
        List<FireflyParticle> fireflies,
        ClientLevel level,
        Player player
    ) {
        for (int index = fireflies.size() - 1; index >= 0; index--) {
            if (fireflies.get(index).tick(level, player)) {
                fireflies.remove(index);
            }
        }
    }

    private void spawnRegular(Player player) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        AmbientParticleMode mode = regularModes.get(random.nextInt(regularModes.size()));
        ParticlePhysics physics = mode.network()
            ? ParticlePhysics.FLY
            : randomPhysics(random);
        Vec3 position = spawnPosition(player, random, physics == ParticlePhysics.EMERGE);
        String glyph = glyph(mode, random);
        particles.add(new WorldParticle(
            (float) position.x,
            (float) position.y,
            (float) position.z,
            particleColor(),
            (float) (random.nextDouble() * 180.0),
            (float) (random.nextDouble() * 5.0 + 5.0),
            0.0f,
            mode.particleMode(),
            physics,
            glyph,
            0.0f,
            settings.regularScale(),
            0.0f,
            ParticleMotion.BASE
        ));
    }

    private void spawnGeometric(Player player) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        AmbientParticleMode mode = geometricModes.get(random.nextInt(geometricModes.size()));
        ParticlePhysics physics = randomPhysics(random);
        Vec3 position = spawnPosition(player, random, physics == ParticlePhysics.EMERGE);
        geometrics.add(new WorldParticle(
            (float) position.x,
            (float) position.y,
            (float) position.z,
            particleColor(),
            (float) (random.nextDouble() * 180.0),
            (float) (random.nextDouble() * 5.0 + 5.0),
            0.0f,
            mode.particleMode(),
            physics,
            null,
            0.0f,
            settings.geometricsScale(),
            0.0f,
            ParticleMotion.BASE
        ));
    }

    private void spawnFirefly(Player player) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        float radius = settings.spawnRadius();
        float height = settings.spawnHeight();
        float x = (float) (
            player.getX() + (random.nextDouble() * 2.0 - 1.0) * radius
        );
        float y = (float) (
            player.getY() + 2.0 + random.nextDouble() * (height - 2.0f)
        );
        float z = (float) (
            player.getZ() + (random.nextDouble() * 2.0 - 1.0) * radius
        );
        fireflies.add(new FireflyParticle(
            x,
            y,
            z,
            particleColor(),
            customColors(),
            settings.fireflyScale(),
            settings.fireflyTrailLength()
        ));
    }

    private Vec3 spawnPosition(
        Player player,
        ThreadLocalRandom random,
        boolean emerge
    ) {
        float radius = settings.spawnRadius();
        float height = settings.spawnHeight();
        double x = player.getX() + (random.nextDouble() * 2.0 - 1.0) * radius;
        double y = emerge
            ? player.getY() - 1.0 - random.nextDouble() * 2.0
            : player.getY() + 2.0 + random.nextDouble() * (height - 2.0f);
        double z = player.getZ() + (random.nextDouble() * 2.0 - 1.0) * radius;
        return new Vec3(x, y, z);
    }

    private ParticlePhysics randomPhysics(ThreadLocalRandom random) {
        List<ParticlePhysics> selected = settings.physics().selected();
        return selected.isEmpty()
            ? ParticlePhysics.FALL
            : selected.get(random.nextInt(selected.size()));
    }

    private static String glyph(
        AmbientParticleMode mode,
        ThreadLocalRandom random
    ) {
        if (mode.particleMode() == ParticleMode.GLYPH) {
            return ParticleGlyphs.randomGlyph(random);
        }
        if (mode.particleMode() == ParticleMode.THINGS) {
            return ParticleGlyphs.randomThing(random);
        }
        return null;
    }

    private int particleColor() {
        return settings.colorMode() == SyncCustomColorMode.SYNC
            ? theme.primaryClientColor()
            : settings.colors().color1();
    }

    private int[] customColors() {
        if (settings.colorMode() != SyncCustomColorMode.CUSTOM) {
            return null;
        }
        int count = settings.colorCount().count();
        MultiColor palette = settings.colors();
        int[] colors = new int[count];
        colors[0] = palette.color1();
        if (count > 1) {
            colors[1] = palette.color2();
        }
        if (count > 2) {
            colors[2] = palette.color3();
        }
        if (count > 3) {
            colors[3] = palette.color4();
        }
        return colors;
    }

    private void render(WorldRenderContext context) {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (minecraft.level != lastLevel) {
            clearParticles();
            lastLevel = minecraft.level;
        }
        if (particles.isEmpty() && geometrics.isEmpty() && fireflies.isEmpty()) {
            return;
        }
        float partialTick = minecraft.getDeltaTracker()
            .getGameTimeDeltaPartialTick(false);
        ParticleRenderer.ParticleStyle style = new ParticleRenderer.ParticleStyle(
            settings.colorMode() == SyncCustomColorMode.SYNC
                ? ParticleColorMode.SYNC
                : ParticleColorMode.CUSTOM,
            settings.colorCount(),
            settings.colors(),
            settings.colorAnimation(),
            settings.linkDistance(),
            settings.maxLinks()
        );
        if (!particles.isEmpty()) {
            renderer.render(context, particles, style, partialTick);
        }
        if (!geometrics.isEmpty()) {
            renderer.render(context, geometrics, style, partialTick);
        }
        fireflyRenderer.render(context, fireflies, partialTick);
    }

    private void clearParticles() {
        particles.clear();
        geometrics.clear();
        fireflies.clear();
    }
}
