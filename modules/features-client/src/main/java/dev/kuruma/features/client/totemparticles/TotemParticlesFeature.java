package dev.kuruma.features.client.totemparticles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.ParticleRenderer;
import dev.kuruma.features.client.particles.WorldParticle;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible TotemParticles feature.
 *
 * <p>Listens for totem pops, emits the selected Soup particle modes around the entity for the
 * configured emitter duration, and renders the shared world-particle system.</p>
 */
public final class TotemParticlesFeature implements Feature, TotemParticleService {
    /** Stable feature identifier. */
    public static final String ID = "totemparticles";

    private static final String[] GLYPH_TEXTURES = {
        "abs.png", "arrow.png", "arrow_line.png", "circle.png", "cross.png",
        "inf.png", "line.png", "quad.png", "star.png", "triangle.png", "zigzag.png"
    };
    private static final String[] GLYPH_ALT_TEXTURES = {
        "abs.png", "arrow.png", "arrow_line.png", "blink_outline.png", "circle.png",
        "cross.png", "flower.png", "inf.png", "line.png", "quad.png", "holo.png",
        "holo_2.png", "triangle.png", "zigzag.png"
    };

    private final TotemParticlesSettings settings;
    private final ParticleRenderer renderer;
    private final ThemeService theme;
    private final List<WorldParticle> particles = new ArrayList<>();
    private final List<Emitter> emitters = new ArrayList<>();
    private boolean active;

    /**
     * Creates the TotemParticles feature.
     *
     * @param theme active theme service
     */
    public TotemParticlesFeature(ThemeService theme) {
        this.settings = new TotemParticlesSettings();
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
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public void onTotem(Entity entity) {
        if (!active || entity == null) {
            return;
        }
        emitters.add(new Emitter(entity, System.currentTimeMillis(), settings.emitterDuration()));
        int count = Math.round(settings.particleCount());
        for (int index = 0; index < count; index++) {
            spawn(entity);
        }
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        long now = System.currentTimeMillis();
        for (int index = emitters.size() - 1; index >= 0; index--) {
            Emitter emitter = emitters.get(index);
            if (emitter.expired(now)) {
                emitters.remove(index);
                continue;
            }
            int perTick = Math.max(
                1,
                Math.round(settings.particleCount() / settings.emitterDuration())
            );
            for (int spawn = 0; spawn < perTick; spawn++) {
                spawn(emitter.entity());
            }
        }
        for (int index = particles.size() - 1; index >= 0; index--) {
            if (particles.get(index).update()) {
                particles.remove(index);
            }
        }
    }

    private void spawn(Entity entity) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        ParticleMode mode = randomMode(random);
        ParticlePhysics physics = mode == ParticleMode.NETWORK
            ? ParticlePhysics.FLY
            : randomPhysics(random);
        String glyph = null;
        if (mode == ParticleMode.GLYPH) {
            glyph = GLYPH_TEXTURES[random.nextInt(GLYPH_TEXTURES.length)];
        } else if (mode == ParticleMode.THINGS) {
            glyph = GLYPH_ALT_TEXTURES[random.nextInt(GLYPH_ALT_TEXTURES.length)];
        }
        particles.add(new WorldParticle(
            (float) entity.getX(),
            (float) (entity.getY() + entity.getBbHeight() / 2.0),
            (float) entity.getZ(),
            particleColor(random),
            (float) (random.nextDouble() * 180.0),
            (float) (random.nextDouble() * 25.0 + 5.0),
            0.0f,
            mode,
            physics,
            glyph,
            settings.lifeTime(),
            settings.scale(),
            0.1f * settings.speed()
        ));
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

    private int particleColor(ThreadLocalRandom random) {
        if (settings.colorMode() == ParticleColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        if (settings.colorMode() == ParticleColorMode.CUSTOM) {
            return settings.colors().color1();
        }
        if (random.nextDouble() < 0.25) {
            float red = (float) random.nextDouble(0.6, 0.8);
            float green = (float) random.nextDouble(0.6, 0.9);
            float blue = (float) random.nextDouble(0.0, 0.2);
            return argb(red, green, blue);
        }
        float red = (float) random.nextDouble(0.1, 0.3);
        float green = (float) random.nextDouble(0.4, 0.7);
        float blue = (float) random.nextDouble(0.0, 0.2);
        return argb(red, green, blue);
    }

    private static int argb(float red, float green, float blue) {
        return 0xFF000000
            | (int) (red * 255.0f) << 16
            | (int) (green * 255.0f) << 8
            | (int) (blue * 255.0f);
    }

    private void render(WorldRenderContext context) {
        if (!active || particles.isEmpty()) {
            return;
        }
        float partialTick = Minecraft.getInstance()
            .getDeltaTracker()
            .getGameTimeDeltaPartialTick(false);
        renderer.render(
            context,
            particles,
            new ParticleRenderer.ParticleStyle(
                settings.colorMode(),
                settings.colorCount(),
                settings.colors(),
                settings.colorAnimation(),
                settings.linkDistance()
            ),
            partialTick
        );
    }

    private record Emitter(Entity entity, long startMs, float durationTicks) {
        boolean expired(long now) {
            return now - startMs > (long) (durationTicks * 50.0f);
        }
    }
}
