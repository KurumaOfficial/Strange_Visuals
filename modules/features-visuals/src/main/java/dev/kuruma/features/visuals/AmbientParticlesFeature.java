package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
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
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The reference's AmbientParticles: the air round the player kept full of drifting particles -
 * any mix of the textured looks and network links, turning wireframe shapes, and fireflies that
 * wander leaving glowing trails. What is out of sight ticks slowly and is not drawn.
 */
public final class AmbientParticlesFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    /** The reference's menu: the particle looks with fireflies among them. */
    public enum Look {
        STARS(ParticleLook.STARS), HEARTS(ParticleLook.HEARTS), BLOOM(ParticleLook.BLOOM), GLYPH(ParticleLook.GLYPH),
        THINGS(ParticleLook.THINGS), BLINK(ParticleLook.BLINK), CORON(ParticleLook.CORON), DOLLAR(ParticleLook.DOLLAR),
        FLAME(ParticleLook.FLAME), GEOMETRIC(ParticleLook.GEOMETRIC), SNOWFLAKE(ParticleLook.SNOWFLAKE), LOGO(ParticleLook.LOGO),
        VIRUS(ParticleLook.VIRUS), SOUPAPI_OLD(ParticleLook.SOUPAPI_OLD), SWORD(ParticleLook.SWORD), FIREFLY(null),
        NETWORK(ParticleLook.NETWORK), CUBE(ParticleLook.CUBE), PYRAMID(ParticleLook.PYRAMID);

        final ParticleLook look;

        Look(ParticleLook look) {
            this.look = look;
        }

        boolean shape() {
            return this == CUBE || this == PYRAMID;
        }

        boolean regular() {
            return this != FIREFLY && !shape();
        }
    }

    private static final WorldTexture FIREFLY = WorldTexture.classpath("/assets/kuruma/textures/particles/firefly.png");

    public enum Variant { SOUP, STRANGE, SYSTEM }

    public enum SystemMode { CUBES, TRIANGLES, ORBS, COMETS }

    /** Strange's particles coloured by the colour, or by a shader theme. */
    public enum StrangeStyle { CUSTOM, THEME }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final java.util.function.BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final GroupSetting worldGroup = settings().when(() -> variant.value() == Variant.STRANGE).group("strangeworld");
    private final BooleanSetting worldOn = settings().in(worldGroup).bool("worldparticles", true);
    private final EnumSetting<StrangeStyle> worldStyle = settings().in(worldGroup).when(worldOn::get)
        .enumValue("worldstyle", StrangeStyle.class, StrangeStyle.CUSTOM);
    private final ColorSetting worldColor = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == StrangeStyle.CUSTOM).color("worldcolor", 0xFF83A6E8);
    private final EnumSetting<StrangeParticles.Type> worldType = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == StrangeStyle.CUSTOM)
        .enumValue("worldtype", StrangeParticles.Type.class, StrangeParticles.Type.BLOOM);
    private final EnumSetting<StrangeShaderTheme> worldTheme = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == StrangeStyle.THEME)
        .enumValue("worldtheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final FloatSetting worldSize = settings().in(worldGroup).when(worldOn::get).floating("worldsize", 0.5f, 0.0f, 1.0f);
    private final GroupSetting fireflyStrange = settings().when(() -> variant.value() == Variant.STRANGE).group("strangefirefly");
    private final BooleanSetting fireflyOn = settings().in(fireflyStrange).bool("fireflies", false);
    private final IntSetting ffCount = settings().in(fireflyStrange).when(fireflyOn::get).integer("ffcount", 80, 20, 220);
    private final FloatSetting ffRange = settings().in(fireflyStrange).when(fireflyOn::get).floating("ffrange", 24, 8, 50);
    private final FloatSetting ffSize = settings().in(fireflyStrange).when(fireflyOn::get).floating("ffsize", 0.12f, 0.04f, 0.34f);
    private final FloatSetting ffSpeed = settings().in(fireflyStrange).when(fireflyOn::get).floating("ffspeed", 1.0f, 0.25f, 3.0f);
    private final IntSetting ffAlpha = settings().in(fireflyStrange).when(fireflyOn::get).integer("ffalpha", 180, 35, 255);
    private final IntSetting ffTrailLength = settings().in(fireflyStrange).when(fireflyOn::get).integer("fftraillength", 16, 4, 28);
    private final IntSetting ffTrailLife = settings().in(fireflyStrange).when(fireflyOn::get).integer("fftraillife", 1500, 500, 2600);
    private final BooleanSetting ffRainbow = settings().in(fireflyStrange).when(fireflyOn::get).bool("ffrainbow", false);
    private final BooleanSetting ffShader = settings().in(fireflyStrange).when(fireflyOn::get).bool("ffshadercolors", true);
    private final EnumSetting<StrangeShaderTheme> ffTheme = settings().in(fireflyStrange).when(() -> fireflyOn.get() && ffShader.get())
        .enumValue("fftheme", StrangeShaderTheme.class, StrangeShaderTheme.SOLARIS);
    private final ColorSetting ffColor = settings().in(fireflyStrange).when(fireflyOn::get).color("ffcolor", 0xFFFFD273);
    private final StrangeWorldParticles strangeWorld = new StrangeWorldParticles();
    private final StrangeFireflies strangeFireflies = new StrangeFireflies();
    private final GroupSetting systemGroup = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final EnumSetting<SystemMode> systemMode = settings().in(systemGroup)
        .enumValue("systemmode", SystemMode.class, SystemMode.CUBES);
    private final ColorSetting systemColor = settings().in(systemGroup).color("systemcolor", 0xFFFFFFFF);
    private final FloatSetting systemCount = settings().in(systemGroup).steppedFloat("systemcount", 100f, 10f, 200f, 10f);
    private final FloatSetting systemRadius = settings().in(systemGroup).steppedFloat("systemradius", 20f, 5f, 50f, 5f);
    private final FloatSetting systemLifetime = settings().in(systemGroup).steppedFloat("systemlifetime", 3000f, 500f, 10000f, 100f);
    private final FloatSetting systemSize = settings().in(systemGroup).steppedFloat("systemsize", 0.2f, 0.05f, 1f, 0.05f);
    private final FloatSetting systemGlowAlpha = settings().in(systemGroup).floating("systemglowalpha", 0.4f, 0f, 1f, 1);
    private final FloatSetting systemGlowSize = settings().in(systemGroup).steppedFloat("systemglowsize", 4f, 1f, 10f, 0.5f);
    private final SystemAmbientParticles systemParticles = new SystemAmbientParticles();
    private boolean active;
    private boolean listening;
    private boolean fireflyShown;

    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(soup).group("appearance");
    private final MultiSelectSetting<Look> looks = settings().in(appearance).multiSelect("mode", Look.class,
        List.of(Look.values()), List.of(Look.STARS));
    private final MultiSelectSetting<Physics> motions = settings().in(appearance).multiSelect("physics", Physics.class,
        List.of(Physics.FALL, Physics.FLY, Physics.EMERGE), List.of(Physics.FLY));
    private final GroupSetting regular = settings().when(() -> soup.getAsBoolean() && any(Look::regular)).group("regular");
    private final IntSetting regularCount = settings().in(regular).integer("regularcount", 100, 20, 500);
    private final FloatSetting regularScale = settings().in(regular).floating("regularscale", 2.5f, 0.1f, 15);
    private final GroupSetting fireflyGroup = settings().when(() -> soup.getAsBoolean() && looks.contains(Look.FIREFLY)).group("firefly");
    private final IntSetting fireflyCount = settings().in(fireflyGroup).integer("fireflycount", 30, 10, 100);
    private final FloatSetting fireflyScale = settings().in(fireflyGroup).floating("fireflyscale", 1, 0.3f, 3);
    private final IntSetting trailLength = settings().in(fireflyGroup).integer("fireflytraillength", 20, 5, 60);
    private final GroupSetting geometrics = settings().when(() -> soup.getAsBoolean() && any(Look::shape)).group("geometrics");
    private final IntSetting geometricsCount = settings().in(geometrics).integer("geometricscount", 50, 10, 200);
    private final FloatSetting geometricsScale = settings().in(geometrics).floating("geometricsscale", 2, 0.5f, 15);
    private final GroupSetting networkGroup = settings().when(() -> soup.getAsBoolean() && looks.contains(Look.NETWORK)).group("network");
    private final FloatSetting linkDistance = settings().in(networkGroup).floating("linkdistance", 5, 2, 8);
    private final IntSetting maxLinks = settings().in(networkGroup).integer("maxlinks", 5, 1, 10);
    private final GroupSetting spawn = settings().when(soup).group("spawn");
    private final FloatSetting spawnRadius = settings().in(spawn).floating("spawnradius", 25, 10, 40);
    private final FloatSetting spawnHeight = settings().in(spawn).floating("spawnheight", 4, 2, 20);

    private final ParticleSystem particles = new ParticleSystem();
    private final ParticleSystem shapes = new ParticleSystem();
    private final List<Firefly> fireflies = new ArrayList<>();
    private final Quaternionf camera = new Quaternionf();
    private final Vector3f right = new Vector3f();
    private final Vector3f up = new Vector3f();
    private Frustum sight;
    private WorldRender world;
    private Overrides overrides;
    private ClientTheme theme;

    public AmbientParticlesFeature() {
        super("ambientparticles", FeatureCategory.PARTICLES);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    private boolean any(java.util.function.Predicate<Look> test) {
        for (Look look : looks.value().selected()) {
            if (test.test(look)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        overrides = services.require(Overrides.class);
        active = true;
        if (!listening) {
            world.addListener(this);
            listening = true;
        }
    }

    /**
     * Strange's fireflies fade out over about 0.6 s when turned off, as the reference's do: the
     * world listener stays until they are gone.
     */
    @Override
    public void onDisable(ServiceRegistry services) {
        active = false;
        updateFireflies();
        if (!strangeFireflies.showing()) {
            stopListening();
        }
        sight = null;
        strangeWorld.clear();
        particles.clear();
        shapes.clear();
        fireflies.clear();
        systemParticles.clear();
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    private void stopListening() {
        if (world != null && listening) {
            world.removeListener(this);
        }
        listening = false;
    }

    private void updateFireflies() {
        boolean wanted = active && variant.value() == Variant.STRANGE && fireflyOn.get();
        if (wanted != fireflyShown) {
            fireflyShown = wanted;
            strangeFireflies.switchTo(wanted);
        }
    }

    private StrangeFireflies.Look fireflyLook() {
        return new StrangeFireflies.Look(ffCount.get(), ffRange.get(), ffSize.get(), ffSpeed.get(), ffAlpha.get(),
            ffTrailLength.get(), ffTrailLife.get(), ffRainbow.get(), ffShader.get() ? ffTheme.value() : null, ffColor.get());
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            systemParticles.clear();
            return;
        }
        updateFireflies();
        strangeFireflies.tick(fireflyLook());
        EffectLimits strangeLimits = EffectLimits.of(overrides);
        if (variant.value() == Variant.STRANGE && worldOn.get() && strangeLimits.particles(1) > 0) {
            strangeWorld.tick(new StrangeWorldParticles.Look(worldStyle.value() == StrangeStyle.THEME ? worldTheme.value() : null,
                worldColor.get(), worldType.value(), worldSize.get(), strangeLimits.particleMultiplier(),
                strangeLimits.limitWorldEffects()));
        } else {
            strangeWorld.clear();
        }
        if (variant.value() == Variant.SYSTEM) {
            particles.clear();
            shapes.clear();
            fireflies.clear();
            float radius = strangeLimits.limitWorldEffects() ? Math.min(20f, systemRadius.get()) : systemRadius.get();
            systemParticles.tick(minecraft.level, player, systemMode.value(), strangeLimits.particles((int) systemCount.get()),
                radius, systemSize.get(), systemLifetime.get());
            return;
        }
        systemParticles.clear();
        if (variant.value() == Variant.STRANGE) {
            particles.clear();
            shapes.clear();
            fireflies.clear();
            return;
        }
        List<Look> chosen = looks.value().selected();
        List<Physics> moving = motions.value().selected();
        if (chosen.contains(Look.FIREFLY)) {
            fireflies.removeIf(firefly -> firefly.tick(minecraft, player));
        } else {
            fireflies.clear();
        }
        particles.tick(sight);
        shapes.tick(sight);
        EffectLimits limits = EffectLimits.of(overrides);
        if (chosen.isEmpty() || moving.isEmpty() || limits.skipModuleParticles() || limits.particles(1) == 0) {
            particles.clear();
            shapes.clear();
            fireflies.clear();
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<Look> regularLooks = chosen.stream().filter(Look::regular).toList();
        if (regularLooks.isEmpty()) {
            particles.clear();
        } else {
            for (int i = particles.size(); i < limits.particles(regularCount.get()); i++) {
                Look look = regularLooks.get(random.nextInt(regularLooks.size()));
                Physics physics = look == Look.NETWORK ? Physics.FLY : moving.get(random.nextInt(moving.size()));
                particles.add(spawn(player, look.look, physics, regularScale.get()));
            }
        }
        List<Look> shapeLooks = chosen.stream().filter(Look::shape).toList();
        if (shapeLooks.isEmpty()) {
            shapes.clear();
        } else {
            for (int i = shapes.size(); i < limits.particles(geometricsCount.get()); i++) {
                Look look = shapeLooks.get(random.nextInt(shapeLooks.size()));
                shapes.add(spawn(player, look.look, moving.get(random.nextInt(moving.size())), geometricsScale.get()));
            }
        }
        if (chosen.contains(Look.FIREFLY)) {
            int[] palette = palette();
            int color = palette != null ? palette[0] : theme.accent() | 0xFF000000;
            for (int i = fireflies.size(); i < limits.particles(fireflyCount.get()); i++) {
                fireflies.add(new Firefly(around(player, random, false), color, palette, fireflyScale.get(), trailLength.get()));
            }
        }
    }

    /** A spawn point in the box round the player: above for most, below for rising particles. */
    private Vec3 around(LocalPlayer player, ThreadLocalRandom random, boolean below) {
        float radius = spawnRadius.get();
        float height = spawnHeight.get();
        double y = below ? player.getY() - 1 - random.nextDouble() * 2 : player.getY() + 2 + random.nextDouble() * (height - 2);
        return new Vec3(player.getX() + (random.nextDouble() * 2 - 1) * radius, y,
            player.getZ() + (random.nextDouble() * 2 - 1) * radius);
    }

    private Particle spawn(LocalPlayer player, ParticleLook look, Physics physics, float scale) {
        Vec3 at = around(player, ThreadLocalRandom.current(), physics == Physics.EMERGE);
        return new Particle(look, physics, at.x, at.y, at.z, 0, scale).spin(5, 10).launch();
    }

    @Override
    public void render(WorldRender.Context context) {
        if (!active) {
            // Only the fireflies' fade-out is left to draw.
            strangeFireflies.render(context, fireflyLook());
            if (!strangeFireflies.showing()) {
                strangeFireflies.clear();
                stopListening();
            }
            return;
        }
        strangeWorld.render(context);
        if (strangeFireflies.showing()) {
            strangeFireflies.render(context, fireflyLook());
        }
        if (variant.value() == Variant.SYSTEM) {
            Minecraft minecraft = Minecraft.getInstance();
            EffectLimits limits = EffectLimits.of(overrides);
            if (minecraft.level != null && limits.particles(1) > 0) {
                systemParticles.render(context, minecraft.gameRenderer.getMainCamera(), systemColor.get(), systemSize.get(),
                    systemGlowSize.get(), systemGlowAlpha.get(), systemRadius.get(), limits.limitWorldEffects());
            }
            return;
        }
        sight = context.frustum();
        ParticleColors colors = new ParticleColors(theme.accent(), palette(), colorAnimation.value() == ColorAnimation.VERTEX,
            System.currentTimeMillis());
        if (!fireflies.isEmpty()) {
            fireflies(context);
        }
        particles.linkDistance(linkDistance.get());
        particles.linkLimit(maxLinks.get(), true);
        particles.render(context, colors);
        shapes.render(context, colors);
    }

    private void fireflies(WorldRender.Context context) {
        RenderType type = FIREFLY.type(WorldPipelines.Blend.ADD, true);
        if (type == null) {
            return;
        }
        float partial = context.partialTick();
        Vec3 view = context.camera();
        PoseStack.Pose pose = context.pose().last();
        camera.set(Minecraft.getInstance().gameRenderer.getMainCamera().rotation());
        // Camera-facing, mirrored left to right as the reference's billboard; axes once a frame.
        camera.transform(right.set(-1, 0, 0));
        camera.transform(up.set(0, 1, 0));
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (Firefly firefly : fireflies) {
            if (!firefly.visible || firefly.trail.isEmpty()) {
                continue;
            }
            float life = (float) firefly.age / firefly.maxAge;
            int total = firefly.trail.size();
            float s = firefly.size;
            for (int i = 0; i < total; i++) {
                TrailPoint point = firefly.trail.get(i);
                float alpha = life * point.strength(partial);
                int color = firefly.color(1.0f - (float) i / total, alpha);
                float x = (float) (point.px + (point.x - point.px) * partial - view.x);
                float y = (float) (point.py + (point.y - point.py) * partial - view.y);
                float z = (float) (point.pz + (point.z - point.pz) * partial - view.z);
                // The reference's firefly square hangs below and to one side of its point.
                sprite(consumer, pose, x, y, z, 0, -s, 0, 1, color);
                sprite(consumer, pose, x, y, z, -s, -s, 1, 1, color);
                sprite(consumer, pose, x, y, z, -s, 0, 1, 0, color);
                sprite(consumer, pose, x, y, z, 0, 0, 0, 0, color);
            }
        }
    }

    private void sprite(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                        float u, float v, float texU, float texV, int color) {
        consumer.addVertex(pose, x + right.x * u + up.x * v, y + right.y * u + up.y * v, z + right.z * u + up.z * v)
            .setUv(texU, texV).setColor(color);
    }

    /** A point of a firefly's trail; it fades out over the trail's length in ticks. */
    private static final class TrailPoint {
        double px;
        double py;
        double pz;
        final double x;
        final double y;
        final double z;
        final int lifetime;
        int ticks;
        int previousTicks;

        TrailPoint(Vec3 from, double x, double y, double z, int lifetime) {
            this.px = from.x;
            this.py = from.y;
            this.pz = from.z;
            this.x = x;
            this.y = y;
            this.z = z;
            this.lifetime = lifetime;
            this.ticks = lifetime;
        }

        float strength(float partial) {
            return Math.max(0, (previousTicks + (ticks - previousTicks) * partial) / lifetime);
        }

        /** {@code true} when spent. */
        boolean tick() {
            previousTicks = ticks;
            px = x;
            py = y;
            pz = z;
            return ticks-- <= 0;
        }
    }

    private final class Firefly {
        final List<TrailPoint> trail = new ArrayList<>();
        final int base;
        final int[] palette;
        final float size;
        final int length;
        final int maxAge;
        double x;
        double y;
        double z;
        double motionX;
        double motionY;
        double motionZ;
        int age;
        boolean visible = true;

        Firefly(Vec3 at, int base, int[] palette, float size, int length) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            this.x = at.x;
            this.y = at.y;
            this.z = at.z;
            this.base = base;
            this.palette = palette == null ? null : Arrays.copyOf(palette, palette.length);
            this.size = size;
            this.length = length;
            this.motionX = (float) ((random.nextDouble() * 2 - 1) * 0.2);
            this.motionY = (float) ((random.nextDouble() * 2 - 1) * 0.1);
            this.motionZ = (float) ((random.nextDouble() * 2 - 1) * 0.2);
            this.age = random.nextInt(100, 301);
            this.maxAge = age;
        }

        /** {@code true} when spent: out of sight, far away or inside blocks it ages faster. */
        boolean tick(Minecraft minecraft, LocalPlayer player) {
            if (sight != null) {
                float half = fireflyScale.get() * 0.5f;
                visible = sight.isVisible(new AABB(x - half, y - half, z - half, x + half, y + half, z + half));
            }
            if (!visible) {
                age -= 2;
            } else if (player.distanceToSqr(x, y, z) > 100) {
                age -= 4;
            } else if (!minecraft.level.getBlockState(BlockPos.containing((int) x, (int) y, (int) z)).isAir()) {
                age -= 8;
            } else {
                age--;
            }
            if (age < 0) {
                return true;
            }
            trail.removeIf(TrailPoint::tick);
            Vec3 from = trail.isEmpty() ? new Vec3(x, y, z) : new Vec3(trail.getLast().x, trail.getLast().y, trail.getLast().z);
            x += motionX;
            y += motionY;
            z += motionZ;
            trail.add(new TrailPoint(from, x, y, z, length));
            motionX *= 0.99f;
            motionY *= 0.99f;
            motionZ *= 0.99f;
            return false;
        }

        /** Along the trail, {@code position} 1 at the head: the custom colours in turn, or its one colour. */
        int color(float position, float alpha) {
            int a = (int) (alpha * 255) << 24;
            if (palette == null || palette.length < 2) {
                return (palette == null ? base : palette[0]) & 0x00FFFFFF | a;
            }
            float scaled = Math.clamp(position, 0, 1) * (palette.length - 1);
            int segment = Math.min((int) Math.floor(scaled), palette.length - 2);
            float t = scaled - segment;
            int from = palette[segment];
            int to = palette[segment + 1];
            int r = (int) ((from >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * t);
            int g = (int) ((from >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * t);
            int b = (int) ((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * t);
            return a | r << 16 | g << 8 | b;
        }
    }
}
