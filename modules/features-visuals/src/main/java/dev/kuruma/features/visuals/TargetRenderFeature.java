package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.TargetRings;
import dev.kuruma.api.client.OverrideSlots;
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
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Camera;
import dev.kuruma.render.TargetRingsEffect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The reference's TargetRender: marks the living entity under the crosshair. Legacy - a spinning
 * marker texture facing the camera; Circle - a ring running up and down the target with a glowing
 * band trailing it; Ghosts - glowing orbs orbiting the target in trails. It fades in and out, turns
 * red as the target is hurt and can keep marking a lost target for a while.
 *
 * <p>Or style 2's Target ESP ({@link Style2TargetEsp}): a spinning picture, ghosts in three
 * paths or cubes, in its own colour or a shader theme, seen through walls (ADR-0025). The behaviour
 * settings - how long a lost target stays marked, how far - work for both.
 *
 * <p>Or style 8's rig ({@link TargetRig}, ADR-0096): a lit ground ring filled by the target's health
 * with orbiting shards, cubes or a sweeping band, depth tested, with its own hold and speed.
 *
 * <p>Or style 6's Target ESP ({@link Style6TargetEsp}, ADR-0120): ghosts, a running circle, a
 * spinning picture, an orbit of solids, rings out of the silhouette or ribbons, within 20 blocks and
 * in sight only.
 *
 * <p>Or style 5's Target ESP ({@link Style5TargetEsp}, ADR-0221): a spinning picture of constant
 * screen size, ghosts, circles of points or crystals in the client's accent, within 20 blocks and in
 * sight only.
 */
public final class TargetRenderFeature extends Feature implements WorldRender.Listener, TargetMarks.Look, Attacks.Listener,
    TargetRings {

    private static final long FADE_MILLIS = 500;

    public enum Variant { STYLE1, STYLE2, STYLE4, RIG, STYLE7, STYLE6, STYLE5 }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final VisualTint tint = new VisualTint(settings());
    private final java.util.function.BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final java.util.function.BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<TargetMarks.ColorMode> colorMode = settings().in(colors).enumValue("colormode", TargetMarks.ColorMode.class, TargetMarks.ColorMode.SYNC);
    private final EnumSetting<TargetMarks.ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", TargetMarks.ColorCount.class, TargetMarks.ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<TargetMarks.RenderKind> kind = settings().when(style1).enumValue("rendertype", TargetMarks.RenderKind.class, TargetMarks.RenderKind.LEGACY);
    private final GroupSetting legacy = settings().when(() -> style1.getAsBoolean() && kind.value() == TargetMarks.RenderKind.LEGACY).group("legacy");
    private final EnumSetting<TargetMarks.LegacyTexture> legacyTexture = settings().in(legacy)
        .enumValue("legacytexture", TargetMarks.LegacyTexture.class, TargetMarks.LegacyTexture.CAPTURE);
    private final BooleanSetting optimalAim = settings().in(legacy).bool("optimalaim", false);
    private final BooleanSetting staticMode = settings().in(legacy).bool("staticmode", false);
    private final FloatSetting legacySize = settings().in(legacy).floating("legacysize", 1.0f, 0.5f, 1.5f);
    private final GroupSetting ghosts = settings().when(() -> style1.getAsBoolean() && kind.value() == TargetMarks.RenderKind.GHOSTS).group("ghosts");
    private final GroupSetting ghostsVisual = settings().in(ghosts).group("ghostsvisual");
    private final EnumSetting<TargetMarks.GhostTexture> ghostTexture = settings().in(ghostsVisual)
        .enumValue("ghoststexture", TargetMarks.GhostTexture.class, TargetMarks.GhostTexture.SOFT);
    private final EnumSetting<TargetMarks.GhostBlend> ghostBlend = settings().in(ghostsVisual)
        .enumValue("ghostsblend", TargetMarks.GhostBlend.class, TargetMarks.GhostBlend.PLASMA);
    private final GroupSetting ghostsAnimation = settings().in(ghosts).group("ghostsanimation");
    private final FloatSetting ghostLength = settings().in(ghostsAnimation).floating("ghostslength", 1.3f, 0.5f, 1.5f);
    private final EnumSetting<TargetMarks.Trajectory> trajectory = settings().in(ghostsAnimation)
        .enumValue("ghoststrajectory", TargetMarks.Trajectory.class, TargetMarks.Trajectory.STANDARD);
    private final GroupSetting ghostsSize = settings().in(ghosts).group("ghostssize");
    private final FloatSetting radiusModifier = settings().in(ghostsSize).floating("ghostsradiusmodifier", 1.6f, 0.5f, 2.0f);
    /** Size at the head of each trail (the reference's id names it the start). */
    private final FloatSetting headSize = settings().in(ghostsSize).floating("ghostsstartsize", 0.1f, 0.1f, 1.0f);
    /** Size at the tail of each trail. */
    private final FloatSetting tailSize = settings().in(ghostsSize).floating("ghostsendsize", 0.7f, 0.1f, 1.0f);
    private final IntSetting ghostCount = settings().in(ghostsSize).integer("ghostscount", 4, 1, 8);
    private final IntSetting subdivision = settings().in(ghostsSize).integer("ghostssubdivision", 5, 1, 8);
    // Style 2's Target ESP, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final EnumSetting<Style2TargetEsp.Mode> style2Mode = settings().in(style2Group)
        .enumValue("style2mode", Style2TargetEsp.Mode.class, Style2TargetEsp.Mode.IMAGE);
    private final java.util.function.BooleanSupplier style2Image = () -> style2Mode.value() == Style2TargetEsp.Mode.IMAGE;
    private final java.util.function.BooleanSupplier style2Ghosts = () -> style2Mode.value() == Style2TargetEsp.Mode.GHOSTS;
    private final java.util.function.BooleanSupplier style2Cubes = () -> style2Mode.value() == Style2TargetEsp.Mode.CUBES;
    private final EnumSetting<Style2TargetEsp.Ghosts> style2GhostMode = settings().in(style2Group).when(style2Ghosts)
        .enumValue("style2ghosts", Style2TargetEsp.Ghosts.class, Style2TargetEsp.Ghosts.CLASSIC);
    private final EnumSetting<Style2TargetEsp.Cubes> style2CubeMode = settings().in(style2Group).when(style2Cubes)
        .enumValue("style2cubes", Style2TargetEsp.Cubes.class, Style2TargetEsp.Cubes.RING);
    private final FloatSetting imageSize = settings().in(style2Group).when(style2Image).floating("imagesize", 1.5f, 0.5f, 3.0f);
    private final java.util.function.BooleanSupplier ring = () -> style2Cubes.getAsBoolean()
        && style2CubeMode.value() == Style2TargetEsp.Cubes.RING;
    private final java.util.function.BooleanSupplier rising = () -> style2Cubes.getAsBoolean()
        && style2CubeMode.value() == Style2TargetEsp.Cubes.RISING;
    private final FloatSetting cubeSize = settings().in(style2Group).when(ring).floating("cubesize", 0.19f, 0.1f, 0.5f);
    private final IntSetting cubeCount = settings().in(style2Group).when(ring).integer("cubecount", 24, 12, 48);
    private final FloatSetting risingSize = settings().in(style2Group).when(rising).floating("risingsize", 0.12f, 0.05f, 0.3f);
    private final FloatSetting spawnRate = settings().in(style2Group).when(rising).floating("spawnrate", 0.02f, 0.01f, 0.1f);
    private final IntSetting style2GhostCount = settings().in(style2Group).when(style2Ghosts).integer("style2ghostcount", 12, 6, 24);
    private final FloatSetting ghostRadius = settings().in(style2Group).when(style2Ghosts).floating("ghostradius", 1.0f, 0.5f, 2.5f);
    private final FloatSetting ghostSpeed = settings().in(style2Group).when(style2Ghosts).floating("ghostspeed", 1.0f, 0.4f, 2.4f);
    private final FloatSetting ghostPath = settings().in(style2Group).when(style2Ghosts).floating("ghostpath", 1.0f, 0.35f, 2.2f);
    private final dev.kuruma.api.setting.ColorSetting style2Color = settings().in(style2Group).color("style2color", 0xFF83A6E8);
    private final BooleanSetting shaderColors = settings().in(style2Group).bool("shadercolors", false);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group).when(shaderColors::get)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final Style2TargetEsp style2Esp = new Style2TargetEsp();

    private final GroupSetting style4Group = settings().when(this::style4).group("style4ghosts");
    private final EnumSetting<Style4TargetEsp.Texture> style4Texture = settings().in(style4Group)
        .enumValue("style4texture", Style4TargetEsp.Texture.class, Style4TargetEsp.Texture.HALO);
    private final BooleanSetting rainbow = settings().in(style4Group).bool("style4rainbow", true);
    private final ColorSetting style4Color = settings().in(style4Group).when(() -> !rainbow.get())
        .color("style4color", 0xFF42A5F5);
    private final FloatSetting style4Speed = settings().in(style4Group).floating("style4ghostspeed", 0.5f, 0.1f, 2f, 1);
    private final BooleanSetting hitFlash = settings().in(style4Group).bool("style4hitflash", true);
    private final ColorSetting hitColor = settings().in(style4Group).when(hitFlash::get).color("style4hitcolor", 0xFFFF0000);
    private final FloatSetting hitDuration = settings().in(style4Group).when(hitFlash::get)
        .steppedFloat("style4hitduration", 800, 200, 2000, 50);
    private final FloatSetting fadeStart = settings().in(style4Group).when(hitFlash::get)
        .steppedFloat("style4fadestart", 50, 20, 80, 5);
    private final Style4TargetEsp style4Esp = new Style4TargetEsp();

    private final GroupSetting rigGroup = settings().when(this::rig).group("rig");
    private final EnumSetting<TargetRig.Style> rigStyle = settings().in(rigGroup)
        .enumValue("rigstyle", TargetRig.Style.class, TargetRig.Style.ORBIT);
    private final BooleanSetting rigReact = settings().in(rigGroup).bool("rigreact", true);
    private final ColorSetting rigColor = settings().in(rigGroup).color("rigcolor", 0xFFAFC6FF);
    private final FloatSetting rigSize = settings().in(rigGroup).steppedFloat("rigsize", 1.0f, 0.5f, 2.5f, 0.05f);
    private final FloatSetting rigHold = settings().in(rigGroup).steppedFloat("righold", 1.8f, 0.0f, 5.0f, 0.1f);
    private final FloatSetting rigSpeed = settings().in(rigGroup).steppedFloat("rigspeed", 1.0f, 0.2f, 3.0f, 0.05f);
    private final TargetRig targetRig = new TargetRig();

    private final GroupSetting style7Group = settings().when(this::style7).group("style7");
    private final EnumSetting<Style7TargetEsp.Look> style7Look = settings().in(style7Group)
        .enumValue("style7look", Style7TargetEsp.Look.class, Style7TargetEsp.Look.CIRCLE);
    private final BooleanSetting style7ClientColor = settings().in(style7Group).bool("style7clientcolor", false);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFFFFFF);
    private final java.util.function.BooleanSupplier style7Marker = () -> Style7TargetEsp.marker(style7Look.value());
    private final java.util.function.BooleanSupplier style7Ghosts = () -> style7Look.value() == Style7TargetEsp.Look.GHOSTS;
    private final FloatSetting style7MarkerSize = settings().in(style7Group).when(style7Marker)
        .steppedFloat("style7markersize", 0.9f, 0.5f, 1.0f, 0.05f);
    private final BooleanSetting style7HitAnimation = settings().in(style7Group).when(style7Marker).bool("style7hitanimation", false);
    private final FloatSetting style7RingSpeed = settings().in(style7Group).when(() -> style7Look.value() == Style7TargetEsp.Look.RING)
        .steppedFloat("style7ringspeed", 1.5f, 0.5f, 2.0f, 0.05f);
    private final IntSetting style7GhostCount = settings().in(style7Group).when(style7Ghosts).integer("style7ghostcount", 2, 1, 2);
    private final FloatSetting style7GhostSize = settings().in(style7Group).when(style7Ghosts)
        .steppedFloat("style7ghostsize", 0.08f, 0.05f, 0.1f, 0.01f);
    private final IntSetting style7GhostLength = settings().in(style7Group).when(style7Ghosts).integer("style7ghostlength", 40, 16, 45);
    private final FloatSetting style7GhostSpeed = settings().in(style7Group).when(style7Ghosts)
        .steppedFloat("style7ghostspeed", 5.0f, 0.2f, 5.0f, 0.05f);
    private final FloatSetting style7GhostRadius = settings().in(style7Group).when(style7Ghosts)
        .steppedFloat("style7ghostradius", 0.8f, 0.6f, 1.0f, 0.01f);
    private final IntSetting style7GhostAlpha = settings().in(style7Group).when(style7Ghosts).integer("style7ghostalpha", 60, 5, 80);
    private final Style7TargetEsp style7Esp = new Style7TargetEsp();

    private final GroupSetting style6Group = settings().when(this::style6).group("style6");
    private final EnumSetting<Style6TargetEsp.Mode> style6Mode = settings().in(style6Group)
        .enumValue("style6mode", Style6TargetEsp.Mode.class, Style6TargetEsp.Mode.ORBIT);
    private final java.util.function.BooleanSupplier style6Rings = () -> style6Mode.value() == Style6TargetEsp.Mode.RINGS;
    private final java.util.function.BooleanSupplier style6Ghosts = () -> style6Mode.value() == Style6TargetEsp.Mode.GHOSTS;
    private final java.util.function.BooleanSupplier style6Circle = () -> style6Mode.value() == Style6TargetEsp.Mode.CIRCLE;
    private final java.util.function.BooleanSupplier style6Square = () -> style6Mode.value() == Style6TargetEsp.Mode.SQUARE;
    private final java.util.function.BooleanSupplier style6Orbit = () -> style6Mode.value() == Style6TargetEsp.Mode.ORBIT;
    private final java.util.function.BooleanSupplier style6Ribbons = () -> style6Mode.value() == Style6TargetEsp.Mode.RIBBONS;
    private final FloatSetting style6RingRange = settings().in(style6Group).when(style6Rings)
        .steppedFloat("style6ringrange", 64, 16, 160, 4);
    private final FloatSetting style6RingStep = settings().in(style6Group).when(style6Rings)
        .steppedFloat("style6ringstep", 12, 4, 32, 1);
    private final FloatSetting style6RingWidth = settings().in(style6Group).when(style6Rings)
        .steppedFloat("style6ringwidth", 5, 1, 12, 0.5f);
    private final FloatSetting style6RingSpeed = settings().in(style6Group).when(style6Rings)
        .steppedFloat("style6ringspeed", 24, 4, 64, 1);
    private final FloatSetting style6GhostSpeed = settings().in(style6Group).when(style6Ghosts)
        .steppedFloat("style6ghostspeed", 1.5f, 0.5f, 5.0f, 0.1f);
    private final FloatSetting style6GhostSize = settings().in(style6Group).when(style6Ghosts)
        .steppedFloat("style6ghostsize", 0.25f, 0.05f, 0.5f, 0.01f);
    private final IntSetting style6GhostCount = settings().in(style6Group).when(style6Ghosts)
        .integer("style6ghostcount", 4, 2, 6);
    private final FloatSetting style6CircleSpeed = settings().in(style6Group).when(style6Circle)
        .steppedFloat("style6circlespeed", 1.5f, 0.5f, 5.0f, 0.1f);
    private final FloatSetting style6SquareSpeed = settings().in(style6Group).when(style6Square)
        .steppedFloat("style6squarespeed", 2.5f, 0.5f, 5.0f, 0.1f);
    private final FloatSetting style6SquareSize = settings().in(style6Group).when(style6Square)
        .steppedFloat("style6squaresize", 1.4f, 0.5f, 2.0f, 0.1f);
    private final EnumSetting<Style6TargetEsp.Shape> style6Shape = settings().in(style6Group).when(style6Orbit)
        .enumValue("style6shape", Style6TargetEsp.Shape.class, Style6TargetEsp.Shape.ARROWS);
    private final FloatSetting style6OrbitSpeed = settings().in(style6Group).when(style6Orbit)
        .steppedFloat("style6orbitspeed", 1.5f, 0.5f, 5.0f, 0.1f);
    private final IntSetting style6OrbitCount = settings().in(style6Group).when(style6Orbit)
        .integer("style6orbitcount", 3, 2, 8);
    private final IntSetting style6OrbitLayers = settings().in(style6Group).when(style6Orbit)
        .integer("style6orbitlayers", 3, 2, 5);
    private final FloatSetting style6OrbitSpacing = settings().in(style6Group).when(style6Orbit)
        .steppedFloat("style6orbitspacing", 1.0f, 0.3f, 2.0f, 0.05f);
    private final FloatSetting style6OrbitDistance = settings().in(style6Group).when(style6Orbit)
        .steppedFloat("style6orbitdistance", 0.9f, 0.5f, 2.0f, 0.05f);
    private final FloatSetting style6OrbitSize = settings().in(style6Group).when(style6Orbit)
        .steppedFloat("style6orbitsize", 0.2f, 0.08f, 0.4f, 0.01f);
    private final BooleanSetting style6OrbitSpin = settings().in(style6Group).when(style6Orbit).bool("style6orbitspin", true);
    private final BooleanSetting style6OrbitGlow = settings().in(style6Group).when(style6Orbit).bool("style6orbitglow", true);
    private final FloatSetting style6OrbitGlowSize = settings().in(style6Group)
        .when(() -> style6Orbit.getAsBoolean() && style6OrbitGlow.get()).steppedFloat("style6orbitglowsize", 0.85f, 0.1f, 1.0f, 0.05f);
    private final FloatSetting style6OrbitGlowAlpha = settings().in(style6Group)
        .when(() -> style6Orbit.getAsBoolean() && style6OrbitGlow.get()).steppedFloat("style6orbitglowalpha", 0.25f, 0.1f, 1.0f, 0.05f);
    private final IntSetting style6RibbonCount = settings().in(style6Group).when(style6Ribbons)
        .integer("style6ribboncount", 3, 1, 4);
    private final FloatSetting style6RibbonLength = settings().in(style6Group).when(style6Ribbons)
        .steppedFloat("style6ribbonlength", 0.6f, 0.2f, 1.2f, 0.05f);
    private final FloatSetting style6RibbonSpeed = settings().in(style6Group).when(style6Ribbons)
        .steppedFloat("style6ribbonspeed", 1.0f, 0.2f, 3.0f, 0.1f);
    private final FloatSetting style6RibbonSize = settings().in(style6Group).when(style6Ribbons)
        .steppedFloat("style6ribbonsize", 0.3f, 0.1f, 0.8f, 0.05f);
    private final FloatSetting style6RibbonGlow = settings().in(style6Group).when(style6Ribbons)
        .steppedFloat("style6ribbonglow", 40, 0, 100, 5);
    private final BooleanSetting style6RibbonTrail = settings().in(style6Group).when(style6Ribbons).bool("style6ribbontrail", true);
    private final FloatSetting style6Lifetime = settings().in(style6Group).steppedFloat("style6lifetime", 1.0f, 0.0f, 2.0f, 0.1f);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final BooleanSetting style6Hit = settings().in(style6Group).bool("style6hit", true);
    private final BooleanSetting style6HitTint = settings().in(style6Group).when(style6Hit::get).bool("style6hittint", true);
    private final ColorSetting style6HitColor = settings().in(style6Group).when(() -> style6Hit.get() && style6HitTint.get())
        .color("style6hitcolor", 0xFFFF3232);
    private final BooleanSetting style6HitSpeedUp = settings().in(style6Group).when(style6Hit::get).bool("style6hitspeedup", true);
    private final FloatSetting style6HitMultiplier = settings().in(style6Group).when(() -> style6Hit.get() && style6HitSpeedUp.get())
        .steppedFloat("style6hitmultiplier", 3.0f, 1.2f, 5.0f, 0.1f);
    private final FloatSetting style6HitDuration = settings().in(style6Group).when(() -> style6Hit.get() && style6HitSpeedUp.get())
        .steppedFloat("style6hitduration", 0.8f, 0.3f, 2.0f, 0.1f);
    private final Style6TargetEsp style6Esp = new Style6TargetEsp();

    private final GroupSetting style5Group = settings().when(this::style5).group("style5");
    private final EnumSetting<Style5TargetEsp.Mode> style5Mode = settings().in(style5Group)
        .enumValue("style5mode", Style5TargetEsp.Mode.class, Style5TargetEsp.Mode.ORIGINAL);
    private final BooleanSetting style5Npcs = settings().in(style5Group).bool("style5npcs", false);
    private final FloatSetting style5Size = settings().in(style5Group)
        .when(() -> style5Mode.value() == Style5TargetEsp.Mode.ORIGINAL).steppedFloat("style5size", 15, 10, 25, 1);
    private final FloatSetting style5Speed = settings().in(style5Group)
        .when(() -> style5Mode.value() == Style5TargetEsp.Mode.GHOSTS || style5Mode.value() == Style5TargetEsp.Mode.CIRCLES)
        .steppedFloat("style5speed", 1.0f, 0.2f, 3.0f, 0.05f);
    private final IntSetting style5Crystals = settings().in(style5Group)
        .when(() -> style5Mode.value() == Style5TargetEsp.Mode.CRYSTALS).integer("style5crystals", 14, 4, 40);
    private final Style5TargetEsp style5Esp = new Style5TargetEsp();

    private final GroupSetting behavior = settings().when(() -> !style4() && !style7() && !rig() && !style6() && !style5())
        .group("behavior");
    private final FloatSetting followTime = settings().in(behavior).floating("followtime", 0, 0, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speedmod", 0.5f, 0.5f, 2.0f);
    private final FloatSetting maxDistance = settings().in(behavior).floating("maxdistance", 64, 16, 128);

    private WorldRender world;
    private Attacks attacks;
    private Overrides overrides;
    private ClientTheme theme;

    private LivingEntity target;
    private LivingEntity lastTarget;
    private long lastTargetTime;
    /** The fade's linear progress, 0 hidden to 1 shown; eased on output. */
    private float shown;
    private long lastFrame;
    private long preparedFrame;
    private long frameNow;
    private Entity frameTarget;
    private LivingEntity ringOwner;
    private TargetRings.Look ringCandidate;
    private TargetRings.Look ringsToDraw;
    private TargetMarks marks;
    private dev.kuruma.api.feature.FeatureCatalog catalog;
    private dev.kuruma.api.client.WorldProjection projection;
    private dev.kuruma.api.client.Friends friends;

    public TargetRenderFeature() {
        super("targetrender", FeatureCategory.VISUALS);
        variant.addListener(ignored -> {
            style4Esp.clear();
            style7Esp.clear();
            targetRig.clear();
            style6Esp.clear();
            style5Esp.clear();
            if (!style6()) {
                releaseRings();
            }
        });
        style6Mode.addListener(mode -> {
            if (mode != Style6TargetEsp.Mode.RINGS) {
                releaseRings();
            }
        });
    }

    private void releaseRings() {
        if (overrides != null) {
            Minecraft.getInstance().execute(TargetRingsEffect::release);
        }
    }

    private boolean rig() {
        return variant.value() == Variant.RIG;
    }

    private boolean style4() {
        return variant.value() == Variant.STYLE4;
    }

    private boolean style7() {
        return variant.value() == Variant.STYLE7;
    }

    private final Style7TargetEsp.Settings style7Settings = new Style7TargetEsp.Settings() {
        @Override
        public Style7TargetEsp.Look look() {
            return style7Look.value();
        }

        @Override
        public int argb() {
            return tint.apply(style7ClientColor.get() ? theme.accent() : style7Color.get());
        }

        @Override
        public float markerSize() {
            return style7MarkerSize.get();
        }

        @Override
        public boolean hitAnimation() {
            return style7HitAnimation.get();
        }

        @Override
        public float ringSpeed() {
            return style7RingSpeed.get();
        }

        @Override
        public int ghostCount() {
            return style7GhostCount.get();
        }

        @Override
        public float ghostSize() {
            return style7GhostSize.get();
        }

        @Override
        public int ghostLength() {
            return style7GhostLength.get();
        }

        @Override
        public float ghostSpeed() {
            return style7GhostSpeed.get();
        }

        @Override
        public float ghostRadius() {
            return style7GhostRadius.get();
        }

        @Override
        public int ghostAlpha() {
            return style7GhostAlpha.get();
        }
    };

    private boolean style6() {
        return variant.value() == Variant.STYLE6;
    }

    private boolean style5() {
        return variant.value() == Variant.STYLE5;
    }

    private Style5TargetEsp.Look style5Look() {
        return new Style5TargetEsp.Look(style5Mode.value(), style5Npcs.get(), style5Size.get(), style5Speed.get(),
            style5Crystals.get(), tint.apply(theme.accent()));
    }

    private boolean custom() {
        return colorMode.value() == TargetMarks.ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        marks = new TargetMarks(theme);
        catalog = services.require(dev.kuruma.api.feature.FeatureCatalog.class);
        world = services.require(WorldRender.class);
        world.addListener(this);
        attacks = services.require(Attacks.class);
        attacks.addListener(this);
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.TARGET_RINGS, this);
        projection = services.require(dev.kuruma.api.client.WorldProjection.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        if (attacks != null) {
            attacks.removeListener(this);
        }
        attacks = null;
        style4Esp.clear();
        targetRig.clear();
        style6Esp.clear();
        style5Esp.clear();
        releaseRings();
        if (overrides != null) {
            overrides.clear(OverrideSlots.TARGET_RINGS);
        }
        overrides = null;
        target = null;
        lastTarget = null;
        lastTargetTime = 0;
        shown = 0;
        lastFrame = 0;
        preparedFrame = 0;
        frameTarget = null;
        ringOwner = null;
        ringCandidate = null;
        ringsToDraw = null;
        style2Esp.reset();
        style7Esp.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (style7()) {
            target = null;
            lastTarget = null;
            if (minecraft.player == null) {
                style7Esp.clear();
            } else {
                style7Esp.tick(minecraft, style7Settings);
            }
            return;
        }
        if (style4() || rig()) {
            target = null;
            lastTarget = null;
            if (rig()) {
                return;
            }
            if (minecraft.player == null) {
                style4Esp.clear();
            } else {
                style4Esp.tick(minecraft.player, System.currentTimeMillis(), style4Speed.get());
            }
            return;
        }
        if (style5()) {
            target = null;
            lastTarget = null;
            if (minecraft.player == null) {
                style5Esp.clear();
            }
            return;
        }
        if (style6()) {
            target = null;
            lastTarget = null;
            if (minecraft.player == null) {
                style6Esp.clear();
            } else {
                style6Esp.tick(minecraft.player, minecraft.hitResult, style6Lifetime.get(), System.currentTimeMillis());
            }
            return;
        }
        if (minecraft.player == null) {
            return;
        }
        LivingEntity previous = target;
        target = null;
        if (minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity entity
            && entity.isAlive() && !entity.isDeadOrDying() && minecraft.player.distanceTo(entity) <= maxDistance.get()) {
            target = entity;
        }
        if (previous != null && target == null) {
            lastTargetTime = System.currentTimeMillis();
        }
        marks.tick(speed.get());
    }

    @Override
    public void beforeAttack(Entity attacked) {
        if (rig()) {
            targetRig.struck(attacked, System.nanoTime());
        } else if (style7()) {
            style7Esp.attacked(attacked, style7Settings);
        }
    }

    @Override
    public void landed(Attacks.Hit hit) {
        if (!style4() || !hit.damaging() || hit.killed()) {
            return;
        }
        var player = Minecraft.getInstance().player;
        if (player != null && Style4TargetEsp.visibleTarget(player, hit.target())) {
            style4Esp.hit(hit.target(), System.currentTimeMillis(), (int) hitDuration.get(), fadeStart.get() / 100f);
        }
    }

    /**
     * Advances the current variant once per world pass, independently of which feature draws first.
     * Arbitration uses the render candidate, which can differ from the entity under the crosshair.
     */
    private void prepare(WorldRender.Context context) {
        long frameId = context.frameId();
        if (frameId != 0 && preparedFrame == frameId) {
            return;
        }
        preparedFrame = frameId;
        frameTarget = null;
        frameNow = System.currentTimeMillis();
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (style7()) {
            frameTarget = style7Esp.prepare(context, style7Settings, frameNow);
        } else if (rig()) {
            frameTarget = targetRig.prepare(TargetRig.aimed(minecraft), rigLook(), System.nanoTime());
        } else if (style6()) {
            if (player != null) {
                style6Esp.prepare(player, style6Look(), frameNow);
            }
        } else if (style5()) {
            if (player != null) {
                frameTarget = style5Esp.prepare(minecraft, player, style5Look(), friends, context.partialTick(), frameNow);
            }
        } else if (!style4() && player != null) {
            prepareLegacy(context);
        }
    }

    private void prepareLegacy(WorldRender.Context context) {
        long nanos = System.nanoTime();
        float frame = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1e6f / FADE_MILLIS;
        lastFrame = nanos;
        LivingEntity candidate = target == null ? lastTarget : target;
        boolean visible = candidate != null && !candidate.isRemoved() && !candidate.isInvisible()
            && context.frustum().isVisible(candidate.getBoundingBox());
        boolean show = visible && (target != null || frameNow - lastTargetTime < (long) (followTime.get() * 1000)
            && lastTarget.isAlive() && !lastTarget.isDeadOrDying());
        shown = Math.clamp(shown + (show ? frame : -frame), 0, 1);
        if (target != null) {
            lastTarget = target;
        }
        if (style2.getAsBoolean()) {
            frameTarget = style2Esp.prepare(lastTarget, show, style2Look(), frameNow);
        } else if (visible && shown > 0f && marks.available(this, shown * (2 - shown), palette())) {
            frameTarget = lastTarget;
        }
    }

    boolean claims(WorldRender.Context context, LivingEntity entity) {
        prepare(context);
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null) {
            return false;
        }
        if (style4()) {
            return minecraft.screen == null && style4Esp.claims(context, player, style4Texture.value(), entity);
        }
        if (style6()) {
            return style6Rings.getAsBoolean() ? ringOwner == entity && capturedRings()
                : style6Esp.claims(context, player, entity);
        }
        return frameTarget == entity;
    }

    @Override
    public void render(WorldRender.Context context) {
        prepare(context);
        FriendsTargetRenderFeature friends = catalog.isEnabled("friendstargetrender")
            ? catalog.find("friendstargetrender").map(FriendsTargetRenderFeature.class::cast).orElse(null) : null;
        java.util.function.Predicate<LivingEntity> allowed = friends != null && friends.friendsFirst()
            ? entity -> !friends.claims(context, entity) : entity -> true;
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (style7()) {
            if (frameTarget instanceof LivingEntity entity && allowed.test(entity)) {
                style7Esp.render(context, style7Settings);
            }
        } else if (style4()) {
            if (player != null && minecraft.screen == null) {
                int base = tint.apply(rainbow.get() ? java.awt.Color.HSBtoRGB((frameNow % 3000L) / 3000f, 0.8f, 1f)
                    : style4Color.get()) | 0xFF000000;
                style4Esp.render(context, minecraft.gameRenderer.getMainCamera(), player, style4Texture.value(),
                    base, hitFlash.get() ? hitColor.get() : base, (int) hitDuration.get(), fadeStart.get() / 100f, frameNow,
                    allowed);
            }
        } else if (rig()) {
            if (frameTarget != null && (!(frameTarget instanceof LivingEntity entity) || allowed.test(entity))) {
                targetRig.render(context, rigLook(), System.nanoTime());
            }
        } else if (style5()) {
            if (player != null && frameTarget instanceof LivingEntity entity && allowed.test(entity)) {
                style5Esp.render(context, minecraft.gameRenderer.getMainCamera(), player, entity, style5Look(), projection,
                    minecraft.getWindow().getGuiScaledHeight(), frameNow);
            }
        } else if (style6()) {
            if (style6Rings.getAsBoolean()) {
                ringsToDraw = capturedRings() && allowed.test(ringOwner) ? ringCandidate : null;
            } else if (player != null) {
                style6Esp.render(context, minecraft.gameRenderer.getMainCamera(), player, frameNow, allowed);
            }
        } else if (frameTarget instanceof LivingEntity entity && allowed.test(entity)) {
            if (style2.getAsBoolean()) {
                style2Esp.render(context, style2Look(), frameNow);
            } else {
                float fade = shown * (2 - shown);
                float red = Math.clamp((entity.hurtTime - context.partialTick()) / 10.0f, 0, 1);
                marks.draw(this, context, entity, fade, red);
            }
        }
    }

    private TargetRig.Look rigLook() {
        int color = tint.apply(rigColor.get());
        return new TargetRig.Look(rigStyle.value(), rigReact.get(), color, (color >>> 24) / 255.0f,
            rigSize.get(), rigHold.get(), rigSpeed.get());
    }

    private Style2TargetEsp.Look style2Look() {
        return new Style2TargetEsp.Look(style2Mode.value(), style2GhostMode.value(), style2CubeMode.value(),
            imageSize.get(), cubeSize.get(), cubeCount.get(), risingSize.get(), spawnRate.get(), style2GhostCount.get(),
            ghostRadius.get(), ghostSpeed.get(), ghostPath.get(), tint.apply(style2Color.get()),
            !tint.active() && shaderColors.get() ? shaderTheme.value() : null);
    }

    private Style6TargetEsp.Look style6Look() {
        int base = tint.apply(style6ClientColor.get() ? theme.accent() : style6Color.get());
        return new Style6TargetEsp.Look(style6Mode.value(), style6GhostSpeed.get(), style6GhostSize.get(),
            style6GhostCount.get(), style6CircleSpeed.get(), style6SquareSpeed.get(), style6SquareSize.get(),
            style6Shape.value(), style6OrbitSpeed.get(), style6OrbitCount.get(), style6OrbitLayers.get(),
            style6OrbitSpacing.get(), style6OrbitDistance.get(), style6OrbitSize.get(), style6OrbitSpin.get(),
            style6OrbitGlow.get(), style6OrbitGlowSize.get(), style6OrbitGlowAlpha.get(), style6RibbonCount.get(),
            style6RibbonLength.get(), style6RibbonSpeed.get(), style6RibbonSize.get(), style6RibbonGlow.get(),
            style6RibbonTrail.get(), style6RingStep.get(), style6RingWidth.get(), style6RingRange.get(),
            style6RingSpeed.get(), base, style6Hit.get(), style6HitTint.get(), style6HitColor.get() | 0xFF000000,
            style6HitSpeedUp.get(), style6HitMultiplier.get(), style6HitDuration.get());
    }

    @Override
    public void beginFrame() {
        var player = Minecraft.getInstance().player;
        ringOwner = style6() && style6Rings.getAsBoolean() && player != null ? style6Esp.strongest(player) : null;
        ringCandidate = style6Esp.rings(ringOwner);
        ringsToDraw = null;
    }

    @Override
    public boolean marks(Entity entity) {
        return ringCandidate != null && ringOwner == entity;
    }

    private boolean capturedRings() {
        return ringCandidate != null && TargetRingsEffect.hasCapture();
    }

    @Override
    public TargetRings.Look look() {
        return ringsToDraw;
    }

    @Override
    public int[] palette() {
        if (tint.active()) {
            return new int[] {tint.apply(theme.accent())};
        }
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

    @Override
    public TargetMarks.RenderKind kind() {
        return kind.value();
    }

    @Override
    public TargetMarks.LegacyTexture legacyTexture() {
        return legacyTexture.value();
    }

    @Override
    public boolean optimalAim() {
        return optimalAim.get();
    }

    @Override
    public boolean staticMode() {
        return staticMode.get();
    }

    @Override
    public float legacySize() {
        return legacySize.get();
    }

    @Override
    public TargetMarks.GhostTexture ghostTexture() {
        return ghostTexture.value();
    }

    @Override
    public TargetMarks.GhostBlend ghostBlend() {
        return ghostBlend.value();
    }

    @Override
    public float ghostLength() {
        return ghostLength.get();
    }

    @Override
    public TargetMarks.Trajectory trajectory() {
        return trajectory.value();
    }

    @Override
    public float radiusModifier() {
        return radiusModifier.get();
    }

    @Override
    public float headSize() {
        return headSize.get();
    }

    @Override
    public float tailSize() {
        return tailSize.get();
    }

    @Override
    public int ghostCount() {
        return ghostCount.get();
    }

    @Override
    public int subdivision() {
        return subdivision.get();
    }

    @Override
    public float speed() {
        return speed.get();
    }
}
