package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.server.level.ParticleStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Strange Visuals' Optimization ("Оптимизация"): lowers the game's graphics options while on, and
 * the client's own effects.
 *
 * <p>Each option is lowered when its toggle turns on, its old value kept, and put back when the
 * toggle or the feature turns off - unless the player has changed the option meanwhile. The
 * "minimal vanilla" profile lowers its own group of options and, with it, clouds, entity distance,
 * particles, simulation distance, entity shadows and VSync whatever their own toggles say, as the
 * reference does. Options are checked every tick.
 *
 * <p>The reference's "fast graphics" was one option in its game version; here it is the four the
 * fast preset turns down that the fancy one does not: leaf transparency, improved transparency,
 * the rain radius and the vignette.
 */
public final class OptimizationFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/optimization");

    private final BooleanSetting autoMin = settings().bool("automin", true);
    private final BooleanSetting fastGraphics = settings().when(autoMin::get).bool("fastgraphics", true);
    private final BooleanSetting ambientOcclusion = settings().when(autoMin::get).bool("ambientocclusion", true);
    private final BooleanSetting mipmap = settings().when(autoMin::get).bool("mipmap", true);
    private final BooleanSetting biomeBlend = settings().when(autoMin::get).bool("biomeblend", true);
    private final BooleanSetting distortion = settings().when(autoMin::get).bool("distortion", true);
    private final BooleanSetting fovEffects = settings().when(autoMin::get).bool("foveffects", true);
    private final BooleanSetting darkness = settings().when(autoMin::get).bool("darkness", true);
    private final BooleanSetting damageTilt = settings().when(autoMin::get).bool("damagetilt", true);
    private final BooleanSetting nearbyChunks = settings().when(autoMin::get).bool("nearbychunks", true);

    private final BooleanSetting particles = settings().bool("particles", false);
    private final BooleanSetting clouds = settings().bool("clouds", false);
    private final BooleanSetting entities = settings().bool("entities", false);
    private final BooleanSetting viewDistance = settings().bool("viewdistance", false);
    private final BooleanSetting simulation = settings().bool("simulation", false);
    private final BooleanSetting shadows = settings().bool("shadows", false);
    private final BooleanSetting vsync = settings().bool("vsync", false);

    private final BooleanSetting hudBlur = settings().bool("hudblur", true);
    private final BooleanSetting screenShaders = settings().bool("screenshaders", true);
    private final BooleanSetting handShaders = settings().bool("handshaders", true);
    private final BooleanSetting moduleParticles = settings().bool("moduleparticles", true);
    private final FloatSetting particleMultiplier = settings().when(() -> !moduleParticles.get())
        .floating("particlemultiplier", 1.0f, 0.0f, 4.0f);
    private final BooleanSetting worldEffects = settings().bool("worldeffects", true);
    private final BooleanSetting trailBloom = settings().bool("trailbloom", true);
    private final BooleanSetting entityEsp = settings().bool("entityesp", true);

    private final List<Lowered<?>> lowered = new ArrayList<>();
    private Overrides overrides;

    /** One option lowered to a value while {@code wanted} holds. */
    private static final class Lowered<T> {
        final String name;
        final Function<Options, OptionInstance<T>> option;
        final T value;
        final Supplier<Boolean> wanted;
        T original;
        boolean applied;

        Lowered(String name, Function<Options, OptionInstance<T>> option, T value, Supplier<Boolean> wanted) {
            this.name = name;
            this.option = option;
            this.value = value;
            this.wanted = wanted;
        }

        void sync(Options options) {
            boolean target = wanted.get();
            if (target == applied) {
                return;
            }
            try {
                if (target) {
                    apply(options);
                } else {
                    restore(options);
                }
            } catch (RuntimeException e) {
                LOGGER.warn("Failed to update optimization setting {}", name, e);
            }
        }

        void apply(Options options) {
            OptionInstance<T> instance = option.apply(options);
            original = instance.get();
            instance.set(value);
            applied = true;
        }

        /** Puts the old value back, unless the player has changed the option meanwhile. */
        void restore(Options options) {
            OptionInstance<T> instance = option.apply(options);
            if (original != null && Objects.equals(instance.get(), value)) {
                instance.set(original);
            }
            original = null;
            applied = false;
        }
    }

    public OptimizationFeature() {
        super("optimization", FeatureCategory.OTHER);
        Supplier<Boolean> profile = autoMin::get;
        lower("cutout_leaves", Options::cutoutLeaves, false, () -> profile.get() && fastGraphics.get());
        lower("improved_transparency", Options::improvedTransparency, false, () -> profile.get() && fastGraphics.get());
        lower("weather_radius", Options::weatherRadius, 5, () -> profile.get() && fastGraphics.get());
        lower("vignette", Options::vignette, false, () -> profile.get() && fastGraphics.get());
        lower("ambient_occlusion", Options::ambientOcclusion, false, () -> profile.get() && ambientOcclusion.get());
        lower("mipmap_levels", Options::mipmapLevels, 0, () -> profile.get() && mipmap.get());
        lower("biome_blend", Options::biomeBlendRadius, 0, () -> profile.get() && biomeBlend.get());
        lower("distortion_effects", Options::screenEffectScale, 0.0, () -> profile.get() && distortion.get());
        lower("fov_effects", Options::fovEffectScale, 0.0, () -> profile.get() && fovEffects.get());
        lower("darkness_effects", Options::darknessEffectScale, 0.0, () -> profile.get() && darkness.get());
        lower("damage_tilt", Options::damageTiltStrength, 0.0, () -> profile.get() && damageTilt.get());
        lower("chunk_builder_mode", Options::prioritizeChunkUpdates, PrioritizeChunkUpdates.NEARBY,
            () -> profile.get() && nearbyChunks.get());
        lower("clouds", Options::cloudStatus, CloudStatus.OFF, () -> profile.get() || clouds.get());
        // The reference asks for 0.35, below the option's least value 0.5, which the game refuses by
        // setting the default 1.0 instead; its least value is what it meant.
        lower("entity_distance", Options::entityDistanceScaling, 0.5, () -> profile.get() || entities.get());
        lower("particles", Options::particles, ParticleStatus.MINIMAL, () -> profile.get() || particles.get());
        lower("view_distance", Options::renderDistance, 6, viewDistance::get);
        lower("simulation_distance", Options::simulationDistance, 5, () -> profile.get() || simulation.get());
        lower("entity_shadows", Options::entityShadows, false, () -> profile.get() || shadows.get());
        lower("vsync", Options::enableVsync, false, () -> profile.get() || vsync.get());
    }

    private <T> void lower(String name, Function<Options, OptionInstance<T>> option, T value, Supplier<Boolean> wanted) {
        lowered.add(new Lowered<>(name, option, value, wanted));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        sync();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.EFFECT_LIMITS);
        }
        overrides = null;
        Options options = Minecraft.getInstance().options;
        if (options != null) {
            for (Lowered<?> option : lowered) {
                if (option.applied) {
                    option.restore(options);
                }
            }
        }
        for (Lowered<?> option : lowered) {
            option.applied = false;
            option.original = null;
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        sync();
    }

    private void sync() {
        if (overrides != null) {
            overrides.set(OverrideSlots.EFFECT_LIMITS, new EffectLimits(hudBlur.get(), screenShaders.get(), handShaders.get(),
                moduleParticles.get(), particleMultiplier.get(), worldEffects.get(), trailBloom.get() || worldEffects.get(),
                entityEsp.get()));
        }
        Options options = Minecraft.getInstance().options;
        if (options == null) {
            return;
        }
        for (Lowered<?> option : lowered) {
            option.sync(options);
        }
    }
}
