package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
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
        VIRUS(ParticleLook.VIRUS), STYLE1_OLD(ParticleLook.STYLE1_OLD), SWORD(ParticleLook.SWORD), FIREFLY(null),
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

    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE6, STYLE7 }

    /** The seventh style's specks as sprites or as turning wireframe cubes. */
    public enum Style7Mode { PARTICLES, CUBES }

    /** The seventh style's sprites, in its order (the pictures of {@link Style7Particles}). */
    public enum Style7Type { DOLLAR, GLOW, HEART, LIGHTNING, DOT, SNOWFLAKE, STAR, SPARKLE }

    public enum Style4Mode { CUBES, TRIANGLES, ORBS, COMETS }

    /** Style 2's particles coloured by the colour, or by a shader theme. */
    public enum Style2Style { CUSTOM, THEME }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final Style6WorldParticles style6 = new Style6WorldParticles(settings(), () -> variant.value() == Variant.STYLE6,
        () -> this.theme == null ? 0xFFFFFFFF : this.theme.accent());
    private final java.util.function.BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final GroupSetting worldGroup = settings().when(() -> variant.value() == Variant.STYLE2).group("style2world");
    private final BooleanSetting worldOn = settings().in(worldGroup).bool("worldparticles", true);
    private final EnumSetting<Style2Style> worldStyle = settings().in(worldGroup).when(worldOn::get)
        .enumValue("worldstyle", Style2Style.class, Style2Style.CUSTOM);
    private final ColorSetting worldColor = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == Style2Style.CUSTOM).color("worldcolor", 0xFF83A6E8);
    private final EnumSetting<Style2Particles.Type> worldType = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == Style2Style.CUSTOM)
        .enumValue("worldtype", Style2Particles.Type.class, Style2Particles.Type.BLOOM);
    private final EnumSetting<Style2ShaderTheme> worldTheme = settings().in(worldGroup)
        .when(() -> worldOn.get() && worldStyle.value() == Style2Style.THEME)
        .enumValue("worldtheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final FloatSetting worldSize = settings().in(worldGroup).when(worldOn::get).floating("worldsize", 0.5f, 0.0f, 1.0f);
    private final GroupSetting fireflyStyle2 = settings().when(() -> variant.value() == Variant.STYLE2).group("style2firefly");
    private final BooleanSetting fireflyOn = settings().in(fireflyStyle2).bool("fireflies", false);
    private final IntSetting ffCount = settings().in(fireflyStyle2).when(fireflyOn::get).integer("ffcount", 80, 20, 220);
    private final FloatSetting ffRange = settings().in(fireflyStyle2).when(fireflyOn::get).floating("ffrange", 24, 8, 50);
    private final FloatSetting ffSize = settings().in(fireflyStyle2).when(fireflyOn::get).floating("ffsize", 0.12f, 0.04f, 0.34f);
    private final FloatSetting ffSpeed = settings().in(fireflyStyle2).when(fireflyOn::get).floating("ffspeed", 1.0f, 0.25f, 3.0f);
    private final IntSetting ffAlpha = settings().in(fireflyStyle2).when(fireflyOn::get).integer("ffalpha", 180, 35, 255);
    private final IntSetting ffTrailLength = settings().in(fireflyStyle2).when(fireflyOn::get).integer("fftraillength", 16, 4, 28);
    private final IntSetting ffTrailLife = settings().in(fireflyStyle2).when(fireflyOn::get).integer("fftraillife", 1500, 500, 2600);
    private final BooleanSetting ffRainbow = settings().in(fireflyStyle2).when(fireflyOn::get).bool("ffrainbow", false);
    private final BooleanSetting ffShader = settings().in(fireflyStyle2).when(fireflyOn::get).bool("ffshadercolors", true);
    private final EnumSetting<Style2ShaderTheme> ffTheme = settings().in(fireflyStyle2).when(() -> fireflyOn.get() && ffShader.get())
        .enumValue("fftheme", Style2ShaderTheme.class, Style2ShaderTheme.SOLARIS);
    private final ColorSetting ffColor = settings().in(fireflyStyle2).when(fireflyOn::get).color("ffcolor", 0xFFFFD273);
    private final Style2WorldParticles style2World = new Style2WorldParticles();
    private final Style2Fireflies style2Fireflies = new Style2Fireflies();
    private final GroupSetting style7Group = settings().when(() -> variant.value() == Variant.STYLE7).group("style7");
    private final EnumSetting<Style7Mode> style7Mode = settings().in(style7Group)
        .enumValue("style7mode", Style7Mode.class, Style7Mode.PARTICLES);
    private final EnumSetting<Style7Type> style7Type = settings().in(style7Group)
        .when(() -> style7Mode.value() == Style7Mode.PARTICLES).enumValue("style7type", Style7Type.class, Style7Type.DOLLAR);
    private final FloatSetting style7Count = settings().in(style7Group).steppedFloat("style7count", 15f, 1f, 30f, 1f);
    private final dev.kuruma.api.setting.BooleanSetting style7ClientColor = settings().in(style7Group)
        .bool("style7clientcolor", true);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFFFFFF);
    private final Style7Drift style7Drift = new Style7Drift();
    private net.minecraft.client.multiplayer.ClientLevel style7Level;
    private final GroupSetting style4Group = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final EnumSetting<Style4Mode> style4Mode = settings().in(style4Group)
        .enumValue("style4mode", Style4Mode.class, Style4Mode.CUBES);
    private final ColorSetting style4Color = settings().in(style4Group).color("style4color", 0xFFFFFFFF);
    private final FloatSetting style4Count = settings().in(style4Group).steppedFloat("style4count", 100f, 10f, 200f, 10f);
    private final FloatSetting style4Radius = settings().in(style4Group).steppedFloat("style4radius", 20f, 5f, 50f, 5f);
    private final FloatSetting style4Lifetime = settings().in(style4Group).steppedFloat("style4lifetime", 3000f, 500f, 10000f, 100f);
    private final FloatSetting style4Size = settings().in(style4Group).steppedFloat("style4size", 0.2f, 0.05f, 1f, 0.05f);
    private final FloatSetting style4GlowAlpha = settings().in(style4Group).floating("style4glowalpha", 0.4f, 0f, 1f, 1);
    private final FloatSetting style4GlowSize = settings().in(style4Group).steppedFloat("style4glowsize", 4f, 1f, 10f, 0.5f);
    private final Style4AmbientParticles style4Particles = new Style4AmbientParticles();
    private boolean active;
    private boolean listening;
    private boolean fireflyShown;

    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(style1).group("appearance");
    private final MultiSelectSetting<Look> looks = settings().in(appearance).multiSelect("mode", Look.class,
        List.of(Look.values()), List.of(Look.STARS));
    private final MultiSelectSetting<Physics> motions = settings().in(appearance).multiSelect("physics", Physics.class,
        List.of(Physics.FALL, Physics.FLY, Physics.EMERGE), List.of(Physics.FLY));
    private final GroupSetting regular = settings().when(() -> style1.getAsBoolean() && any(Look::regular)).group("regular");
    private final IntSetting regularCount = settings().in(regular).integer("regularcount", 100, 20, 500);
    private final FloatSetting regularScale = settings().in(regular).floating("regularscale", 2.5f, 0.1f, 15);
    private final GroupSetting fireflyGroup = settings().when(() -> style1.getAsBoolean() && looks.contains(Look.FIREFLY)).group("firefly");
    private final IntSetting fireflyCount = settings().in(fireflyGroup).integer("fireflycount", 30, 10, 100);
    private final FloatSetting fireflyScale = settings().in(fireflyGroup).floating("fireflyscale", 1, 0.3f, 3);
    private final IntSetting trailLength = settings().in(fireflyGroup).integer("fireflytraillength", 20, 5, 60);
    private final GroupSetting geometrics = settings().when(() -> style1.getAsBoolean() && any(Look::shape)).group("geometrics");
    private final IntSetting geometricsCount = settings().in(geometrics).integer("geometricscount", 50, 10, 200);
    private final FloatSetting geometricsScale = settings().in(geometrics).floating("geometricsscale", 2, 0.5f, 15);
    private final GroupSetting networkGroup = settings().when(() -> style1.getAsBoolean() && looks.contains(Look.NETWORK)).group("network");
    private final FloatSetting linkDistance = settings().in(networkGroup).floating("linkdistance", 5, 2, 8);
    private final IntSetting maxLinks = settings().in(networkGroup).integer("maxlinks", 5, 1, 10);
    private final GroupSetting spawn = settings().when(style1).group("spawn");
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
     * Style 2's fireflies fade out over about 0.6 s when turned off, as the reference's do: the
     * world listener stays until they are gone.
     */
    @Override
    public void onDisable(ServiceRegistry services) {
        active = false;
        updateFireflies();
        if (!style2Fireflies.showing()) {
            stopListening();
        }
        sight = null;
        style6.clear();
        style2World.clear();
        particles.clear();
        shapes.clear();
        fireflies.clear();
        style4Particles.clear();
        style7Drift.clear();
        style7Level = null;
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
        boolean wanted = active && variant.value() == Variant.STYLE2 && fireflyOn.get();
        if (wanted != fireflyShown) {
            fireflyShown = wanted;
            style2Fireflies.switchTo(wanted);
        }
    }

    private Style2Fireflies.Look fireflyLook() {
        return new Style2Fireflies.Look(ffCount.get(), ffRange.get(), ffSize.get(), ffSpeed.get(), ffAlpha.get(),
            ffTrailLength.get(), ffTrailLife.get(), ffRainbow.get(), ffShader.get() ? ffTheme.value() : null, ffColor.get());
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            style6.clear();
            style4Particles.clear();
            return;
        }
        updateFireflies();
        style2Fireflies.tick(fireflyLook());
        EffectLimits style2Limits = EffectLimits.of(overrides);
        if (variant.value() == Variant.STYLE2 && worldOn.get() && style2Limits.particles(1) > 0) {
            style2World.tick(new Style2WorldParticles.Look(worldStyle.value() == Style2Style.THEME ? worldTheme.value() : null,
                worldColor.get(), worldType.value(), worldSize.get(), style2Limits.particleMultiplier(),
                style2Limits.limitWorldEffects()));
        } else {
            style2World.clear();
        }
        if (variant.value() == Variant.STYLE4) {
            particles.clear();
            shapes.clear();
            fireflies.clear();
            float radius = style2Limits.limitWorldEffects() ? Math.min(20f, style4Radius.get()) : style4Radius.get();
            style4Particles.tick(minecraft.level, player, style4Mode.value(), style2Limits.particles((int) style4Count.get()),
                radius, style4Size.get(), style4Lifetime.get());
            return;
        }
        style4Particles.clear();
        if (variant.value() == Variant.STYLE7) {
            style6.clear();
            particles.clear();
            shapes.clear();
            fireflies.clear();
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            if (!style2Limits.skipModuleParticles() && style2Limits.particles(1) > 0) {
                style6.tick(minecraft, style2Limits.particleMultiplier());
            } else {
                style6.clear();
            }
        } else {
            style6.clear();
        }
        if (variant.value() == Variant.STYLE2 || variant.value() == Variant.STYLE6) {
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

    /** The seventh style's specks: moved to this frame, then drawn. */
    private void renderStyle7(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        EffectLimits limits = EffectLimits.of(overrides);
        if (player == null || minecraft.level == null || limits.skipModuleParticles() || limits.particles(1) == 0) {
            style7Drift.clear();
            style7Level = null;
            return;
        }
        if (style7Level != minecraft.level) {
            style7Drift.clear();
            style7Level = minecraft.level;
        }
        Vec3 at = player.getPosition(context.partialTick());
        style7Drift.update(System.nanoTime(), at.x, at.y, at.z, style7Count.get());
        if (style7Drift.specks().isEmpty()) {
            return;
        }
        int rgb = style7ClientColor.get() ? theme.accent() : style7Color.get();
        if (style7Mode.value() == Style7Mode.CUBES) {
            Style7Particles.drawCubes(context, minecraft.gameRenderer.getMainCamera(), style7Drift.specks(), rgb);
        } else {
            Style7Particles.drawSpecks(context, minecraft.gameRenderer.getMainCamera(), style7Drift.specks(), rgb,
                style7Type.value().ordinal());
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        if (!active) {
            // Only the fireflies' fade-out is left to draw.
            style2Fireflies.render(context, fireflyLook());
            if (!style2Fireflies.showing()) {
                style2Fireflies.clear();
                stopListening();
            }
            return;
        }
        style2World.render(context);
        if (style2Fireflies.showing()) {
            style2Fireflies.render(context, fireflyLook());
        }
        if (variant.value() == Variant.STYLE4) {
            Minecraft minecraft = Minecraft.getInstance();
            EffectLimits limits = EffectLimits.of(overrides);
            if (minecraft.level != null && limits.particles(1) > 0) {
                style4Particles.render(context, minecraft.gameRenderer.getMainCamera(), style4Color.get(), style4Size.get(),
                    style4GlowSize.get(), style4GlowAlpha.get(), style4Radius.get(), limits.limitWorldEffects());
            }
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            renderStyle7(context);
            return;
        }
        style7Drift.clear();
        if (variant.value() == Variant.STYLE6) {
            EffectLimits limits = EffectLimits.of(overrides);
            if (!limits.skipModuleParticles() && limits.particles(1) > 0) {
                style6.render(context, Minecraft.getInstance(), limits.particleMultiplier());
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
