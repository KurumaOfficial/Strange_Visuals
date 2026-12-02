package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.TotemPops;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.features.visuals.particles.Particle;
import dev.kuruma.features.visuals.particles.ParticleColors;
import dev.kuruma.features.visuals.particles.ParticleLook;
import dev.kuruma.features.visuals.particles.ParticleSystem;
import dev.kuruma.features.visuals.particles.Physics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

/**
 * The reference's TotemParticles: a totem pop - real, or TotemPop's pretend one - throws this
 * client's particles from the entity's middle in place of vanilla's, a burst and then a stream
 * for a while. Vanilla colouring gives each particle the yellows and greens of the totem's own. A 3D
 * effect can be played with it (ADR-0264): fiery wings, a soul leaving the body, chains that break, a glitch or a deck of cards.
 */
public final class TotemParticlesFeature extends Feature implements WorldRender.Listener, TotemPops.Listener {

    public enum ColorMode { SYNC, VANILLA, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    /** The 3D effect played with the particles. */
    public enum Form { NONE, PHOENIX, SOUL, CHAINS, GLITCH, JOKER }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum Motion {
        FALL(Physics.FALL), FLY(Physics.FLY);

        final Physics physics;

        Motion(Physics physics) {
            this.physics = physics;
        }
    }

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.VANILLA);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().group("appearance");
    private final MultiSelectSetting<ParticleLook> looks = settings().in(appearance).multiSelect("mode", ParticleLook.class,
        List.of(ParticleLook.values()), List.of(ParticleLook.BLOOM));
    private final MultiSelectSetting<Motion> motions = settings().in(appearance).multiSelect("physics", Motion.class,
        List.of(Motion.FALL, Motion.FLY), List.of(Motion.FLY));
    private final GroupSetting behavior = settings().group("behavior");
    private final IntSetting count = settings().in(behavior).integer("particlecount", 30, 10, 70);
    private final IntSetting duration = settings().in(behavior).integer("emitterduration", 30, 10, 60);
    private final FloatSetting lifetime = settings().in(behavior).floating("lifetime", 3, 1, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speed", 0.5f, 0.1f, 3.0f);
    private final FloatSetting scale = settings().in(behavior).floating("scale", 1.5f, 0.5f, 3);
    private final FloatSetting linkDistance = settings().when(() -> looks.contains(ParticleLook.NETWORK))
        .floating("linkdistance", 1.0f, 0.5f, 2.0f);

    private final EnumSetting<Form> form = settings().enumValue("form", Form.class, Form.NONE);
    private final ColorSetting formColor = settings().when(() -> form.value() == Form.PHOENIX)
        .color("formcolor", 0xFFFF7A1E);
    /** Each effect has its own colour, so that the soul is pale blue and the glitch is not flame orange. */
    private final ColorSetting soulColor = settings().when(() -> form.value() == Form.SOUL)
        .color("soulcolor", 0xFFA8D8FF);
    private final ColorSetting chainsColor = settings().when(() -> form.value() == Form.CHAINS)
        .color("chainscolor", 0xFFB060FF);
    private final ColorSetting glitchColor = settings().when(() -> form.value() == Form.GLITCH)
        .color("glitchcolor", 0xFF40FFC8);
    private final ColorSetting jokerColor = settings().when(() -> form.value() == Form.JOKER)
        .color("jokercolor", 0xFFC8283C);

    private final ParticleSystem style4 = new ParticleSystem();
    private final TotemFormEffect forms = new TotemFormEffect();
    private final List<Emitter> emitters = new ArrayList<>();
    private WorldRender world;
    private TotemPops pops;
    private ClientTheme theme;

    public TotemParticlesFeature() {
        super("totemparticles", FeatureCategory.PARTICLES);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        pops = services.require(TotemPops.class);
        world.addListener(this);
        pops.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (pops != null) {
            pops.removeListener(this);
        }
        world = null;
        pops = null;
        style4.clear();
        emitters.clear();
        forms.clear();
    }

    @Override
    public boolean popped(Entity entity) {
        if (form.value() != Form.NONE) {
            TotemFormEffect.Kind kind = switch (form.value()) {
                case SOUL -> TotemFormEffect.Kind.SOUL;
                case CHAINS -> TotemFormEffect.Kind.CHAINS;
                case GLITCH -> TotemFormEffect.Kind.GLITCH;
                case JOKER -> TotemFormEffect.Kind.JOKER;
                default -> TotemFormEffect.Kind.PHOENIX;
            };
            int argb = switch (kind) {
                case SOUL -> soulColor.get();
                case CHAINS -> chainsColor.get();
                case GLITCH -> glitchColor.get();
                case JOKER -> jokerColor.get();
                default -> formColor.get();
            };
            forms.start(Minecraft.getInstance().level, entity, kind, argb);
        }
        emitters.add(new Emitter(entity, duration.get()));
        for (int i = 0; i < count.get(); i++) {
            spawn(entity);
        }
        return true;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        int perTick = Math.max(1, count.get() / duration.get());
        for (Emitter emitter : emitters) {
            for (int i = 0; i < perTick; i++) {
                spawn(emitter.entity);
            }
            emitter.ticksLeft--;
        }
        emitters.removeIf(emitter -> emitter.ticksLeft <= 0 || emitter.entity.isRemoved());
        style4.tick();
        forms.tick(Minecraft.getInstance().level);
    }

    /** The totem's own colours: a quarter yellowish, the rest green. */
    private static int vanillaColor(ThreadLocalRandom random) {
        boolean yellow = random.nextDouble() < 0.25;
        int r = (int) ((float) random.nextDouble(yellow ? 0.6 : 0.1, yellow ? 0.8 : 0.3) * 255);
        int g = (int) ((float) random.nextDouble(yellow ? 0.6 : 0.4, yellow ? 0.9 : 0.7) * 255);
        int b = (int) ((float) random.nextDouble(0.0, 0.2) * 255);
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    private void spawn(Entity entity) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<ParticleLook> chosen = looks.value().selected();
        List<Motion> moving = motions.value().selected();
        ParticleLook look = chosen.isEmpty() ? ParticleLook.STARS : chosen.get(random.nextInt(chosen.size()));
        Physics physics = look == ParticleLook.NETWORK ? Physics.FLY
            : moving.isEmpty() ? Physics.FALL : moving.get(random.nextInt(moving.size())).physics;
        Particle particle = new Particle(look, physics, entity.getX(), entity.getY() + entity.getBbHeight() / 2, entity.getZ(),
            lifetime.get(), scale.get()).burst(0.1f * speed.get());
        if (colorMode.value() == ColorMode.VANILLA) {
            particle.base(vanillaColor(random));
        }
        style4.add(particle);
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int n = colorCount.value().ordinal() + 1;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    @Override
    public void render(WorldRender.Context context) {
        forms.render(context, Minecraft.getInstance().level);
        if (style4.isEmpty()) {
            return;
        }
        style4.linkDistance(linkDistance.get());
        style4.render(context, new ParticleColors(theme.accent(), palette(), colorAnimation.value() == ColorAnimation.VERTEX,
            colorMode.value() == ColorMode.VANILLA, System.currentTimeMillis()));
    }

    private static final class Emitter {
        final Entity entity;
        int ticksLeft;

        Emitter(Entity entity, int ticks) {
            this.entity = entity;
            this.ticksLeft = ticks;
        }
    }
}
