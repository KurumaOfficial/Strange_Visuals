package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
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
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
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
 * <p>Or Strange Visuals' Target ESP ({@link StrangeTargetEsp}): a spinning picture, ghosts in three
 * paths or cubes, in its own colour or a shader theme, seen through walls (ADR-0025). The behaviour
 * settings - how long a lost target stays marked, how far - work for both.
 *
 * <p>Or Strange 2.0's rig ({@link TargetRig}, ADR-0096): a lit ground ring filled by the target's
 * health with orbiting shards, cubes or a sweeping band, depth tested, with its own hold and speed.
 */
public final class TargetRenderFeature extends Feature implements WorldRender.Listener, TargetMarks.Look, Attacks.Listener {

    private static final long FADE_MILLIS = 500;

    /** SOUP's marks, Strange Legacy's Target ESP, System's ghosts, or Strange 2.0's lit rig. */
    public enum Variant { SOUP, STRANGE, SYSTEM, RIG }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final java.util.function.BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final java.util.function.BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<TargetMarks.ColorMode> colorMode = settings().in(colors).enumValue("colormode", TargetMarks.ColorMode.class, TargetMarks.ColorMode.SYNC);
    private final EnumSetting<TargetMarks.ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", TargetMarks.ColorCount.class, TargetMarks.ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<TargetMarks.RenderKind> kind = settings().when(soup).enumValue("rendertype", TargetMarks.RenderKind.class, TargetMarks.RenderKind.LEGACY);
    private final GroupSetting legacy = settings().when(() -> soup.getAsBoolean() && kind.value() == TargetMarks.RenderKind.LEGACY).group("legacy");
    private final EnumSetting<TargetMarks.LegacyTexture> legacyTexture = settings().in(legacy)
        .enumValue("legacytexture", TargetMarks.LegacyTexture.class, TargetMarks.LegacyTexture.CAPTURE);
    private final BooleanSetting optimalAim = settings().in(legacy).bool("optimalaim", false);
    private final BooleanSetting staticMode = settings().in(legacy).bool("staticmode", false);
    private final FloatSetting legacySize = settings().in(legacy).floating("legacysize", 1.0f, 0.5f, 1.5f);
    private final GroupSetting ghosts = settings().when(() -> soup.getAsBoolean() && kind.value() == TargetMarks.RenderKind.GHOSTS).group("ghosts");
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
    // Strange Visuals' Target ESP, with its defaults.
    private final GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final EnumSetting<StrangeTargetEsp.Mode> strangeMode = settings().in(strangeGroup)
        .enumValue("strangemode", StrangeTargetEsp.Mode.class, StrangeTargetEsp.Mode.IMAGE);
    private final java.util.function.BooleanSupplier strangeImage = () -> strangeMode.value() == StrangeTargetEsp.Mode.IMAGE;
    private final java.util.function.BooleanSupplier strangeGhosts = () -> strangeMode.value() == StrangeTargetEsp.Mode.GHOSTS;
    private final java.util.function.BooleanSupplier strangeCubes = () -> strangeMode.value() == StrangeTargetEsp.Mode.CUBES;
    private final EnumSetting<StrangeTargetEsp.Ghosts> strangeGhostMode = settings().in(strangeGroup).when(strangeGhosts)
        .enumValue("strangeghosts", StrangeTargetEsp.Ghosts.class, StrangeTargetEsp.Ghosts.CLASSIC);
    private final EnumSetting<StrangeTargetEsp.Cubes> strangeCubeMode = settings().in(strangeGroup).when(strangeCubes)
        .enumValue("strangecubes", StrangeTargetEsp.Cubes.class, StrangeTargetEsp.Cubes.RING);
    private final FloatSetting imageSize = settings().in(strangeGroup).when(strangeImage).floating("imagesize", 1.5f, 0.5f, 3.0f);
    private final java.util.function.BooleanSupplier ring = () -> strangeCubes.getAsBoolean()
        && strangeCubeMode.value() == StrangeTargetEsp.Cubes.RING;
    private final java.util.function.BooleanSupplier rising = () -> strangeCubes.getAsBoolean()
        && strangeCubeMode.value() == StrangeTargetEsp.Cubes.RISING;
    private final FloatSetting cubeSize = settings().in(strangeGroup).when(ring).floating("cubesize", 0.19f, 0.1f, 0.5f);
    private final IntSetting cubeCount = settings().in(strangeGroup).when(ring).integer("cubecount", 24, 12, 48);
    private final FloatSetting risingSize = settings().in(strangeGroup).when(rising).floating("risingsize", 0.12f, 0.05f, 0.3f);
    private final FloatSetting spawnRate = settings().in(strangeGroup).when(rising).floating("spawnrate", 0.02f, 0.01f, 0.1f);
    private final IntSetting strangeGhostCount = settings().in(strangeGroup).when(strangeGhosts).integer("strangeghostcount", 12, 6, 24);
    private final FloatSetting ghostRadius = settings().in(strangeGroup).when(strangeGhosts).floating("ghostradius", 1.0f, 0.5f, 2.5f);
    private final FloatSetting ghostSpeed = settings().in(strangeGroup).when(strangeGhosts).floating("ghostspeed", 1.0f, 0.4f, 2.4f);
    private final FloatSetting ghostPath = settings().in(strangeGroup).when(strangeGhosts).floating("ghostpath", 1.0f, 0.35f, 2.2f);
    private final dev.kuruma.api.setting.ColorSetting strangeColor = settings().in(strangeGroup).color("strangecolor", 0xFF83A6E8);
    private final BooleanSetting shaderColors = settings().in(strangeGroup).bool("shadercolors", false);
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup).when(shaderColors::get)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final StrangeTargetEsp strangeEsp = new StrangeTargetEsp();

    private final GroupSetting systemGroup = settings().when(this::system).group("systemghosts");
    private final EnumSetting<SystemTargetEsp.Texture> systemTexture = settings().in(systemGroup)
        .enumValue("systemtexture", SystemTargetEsp.Texture.class, SystemTargetEsp.Texture.HALO);
    private final BooleanSetting rainbow = settings().in(systemGroup).bool("systemrainbow", true);
    private final ColorSetting systemColor = settings().in(systemGroup).when(() -> !rainbow.get())
        .color("systemcolor", 0xFF42A5F5);
    private final FloatSetting systemSpeed = settings().in(systemGroup).floating("systemghostspeed", 0.5f, 0.1f, 2f, 1);
    private final BooleanSetting hitFlash = settings().in(systemGroup).bool("systemhitflash", true);
    private final ColorSetting hitColor = settings().in(systemGroup).when(hitFlash::get).color("systemhitcolor", 0xFFFF0000);
    private final FloatSetting hitDuration = settings().in(systemGroup).when(hitFlash::get)
        .steppedFloat("systemhitduration", 800, 200, 2000, 50);
    private final FloatSetting fadeStart = settings().in(systemGroup).when(hitFlash::get)
        .steppedFloat("systemfadestart", 50, 20, 80, 5);
    private final SystemTargetEsp systemEsp = new SystemTargetEsp();

    private final GroupSetting rigGroup = settings().when(this::rig).group("rig");
    private final EnumSetting<TargetRig.Style> rigStyle = settings().in(rigGroup)
        .enumValue("rigstyle", TargetRig.Style.class, TargetRig.Style.ORBIT);
    private final BooleanSetting rigReact = settings().in(rigGroup).bool("rigreact", true);
    private final ColorSetting rigColor = settings().in(rigGroup).color("rigcolor", 0xFFAFC6FF);
    private final FloatSetting rigSize = settings().in(rigGroup).steppedFloat("rigsize", 1.0f, 0.5f, 2.5f, 0.05f);
    private final FloatSetting rigHold = settings().in(rigGroup).steppedFloat("righold", 1.8f, 0.0f, 5.0f, 0.1f);
    private final FloatSetting rigSpeed = settings().in(rigGroup).steppedFloat("rigspeed", 1.0f, 0.2f, 3.0f, 0.05f);
    private final TargetRig targetRig = new TargetRig();

    private final GroupSetting behavior = settings().when(() -> !system() && !rig()).group("behavior");
    private final FloatSetting followTime = settings().in(behavior).floating("followtime", 0, 0, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speedmod", 0.5f, 0.5f, 2.0f);
    private final FloatSetting maxDistance = settings().in(behavior).floating("maxdistance", 64, 16, 128);

    private WorldRender world;
    private Attacks attacks;
    private ClientTheme theme;

    private LivingEntity target;
    private LivingEntity lastTarget;
    private long lastTargetTime;
    /** The fade's linear progress, 0 hidden to 1 shown; eased on output. */
    private float shown;
    private long lastFrame;
    private TargetMarks marks;
    private dev.kuruma.api.feature.FeatureCatalog catalog;

    public TargetRenderFeature() {
        super("targetrender", FeatureCategory.VISUALS);
        variant.addListener(ignored -> {
            systemEsp.clear();
            targetRig.clear();
        });
    }

    private boolean rig() {
        return variant.value() == Variant.RIG;
    }

    private boolean system() {
        return variant.value() == Variant.SYSTEM;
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
        systemEsp.clear();
        targetRig.clear();
        target = null;
        lastTarget = null;
        lastTargetTime = 0;
        shown = 0;
        lastFrame = 0;
        strangeEsp.reset();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (system() || rig()) {
            target = null;
            lastTarget = null;
            if (rig()) {
                return;
            }
            if (minecraft.player == null) {
                systemEsp.clear();
            } else {
                systemEsp.tick(minecraft.player, System.currentTimeMillis(), systemSpeed.get());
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
    public void beforeAttack(net.minecraft.world.entity.Entity attacked) {
        if (rig()) {
            targetRig.struck(attacked, System.nanoTime());
        }
    }

    @Override
    public void landed(Attacks.Hit hit) {
        if (!system() || !hit.damaging() || hit.killed()) {
            return;
        }
        var player = Minecraft.getInstance().player;
        if (player != null && SystemTargetEsp.visibleTarget(player, hit.target())) {
            systemEsp.hit(hit.target(), System.currentTimeMillis(), (int) hitDuration.get(), fadeStart.get() / 100f);
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (system()) {
            if (minecraft.player != null && minecraft.screen == null) {
                long now = System.currentTimeMillis();
                int base = rainbow.get() ? java.awt.Color.HSBtoRGB((now % 3000L) / 3000f, 0.8f, 1f)
                    : systemColor.get() | 0xFF000000;
                systemEsp.render(context, minecraft.gameRenderer.getMainCamera(), minecraft.player, systemTexture.value(),
                    base, hitFlash.get() ? hitColor.get() : base, (int) hitDuration.get(), fadeStart.get() / 100f, now);
            }
            return;
        }
        if (rig()) {
            int color = rigColor.get();
            targetRig.render(context, TargetRig.aimed(minecraft), new TargetRig.Look(rigStyle.value(), rigReact.get(),
                color, (color >>> 24) / 255.0f, rigSize.get(), rigHold.get(), rigSpeed.get()), System.nanoTime());
            return;
        }
        long nanos = System.nanoTime();
        float frame = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1e6f / FADE_MILLIS;
        lastFrame = nanos;
        if (minecraft.player == null) {
            return;
        }
        boolean show = target != null && context.frustum().isVisible(target.getBoundingBox()) && !friendsFirst();
        if (target == null && lastTarget != null) {
            show = System.currentTimeMillis() - lastTargetTime < (long) (followTime.get() * 1000)
                && context.frustum().isVisible(lastTarget.getBoundingBox())
                && lastTarget.isAlive() && !lastTarget.isDeadOrDying();
        }
        shown = Math.clamp(shown + (show ? frame : -frame), 0, 1);
        if (target != null) {
            lastTarget = target;
        }
        if (strange.getAsBoolean()) {
            strangeEsp.render(context, lastTarget, show, strangeLook());
            return;
        }
        if (lastTarget == null || shown == 0 && !show) {
            return;
        }
        float fade = shown * (2 - shown);
        float partial = context.partialTick();
        float red = Math.clamp((lastTarget.hurtTime - partial) / 10.0f, 0, 1);
        marks.draw(this, context, lastTarget, fade, red);
    }

    private StrangeTargetEsp.Look strangeLook() {
        return new StrangeTargetEsp.Look(strangeMode.value(), strangeGhostMode.value(), strangeCubeMode.value(),
            imageSize.get(), cubeSize.get(), cubeCount.get(), risingSize.get(), spawnRate.get(), strangeGhostCount.get(),
            ghostRadius.get(), ghostSpeed.get(), ghostPath.get(), strangeColor.get(),
            shaderColors.get() ? shaderTheme.value() : null);
    }

    /** The entity under the crosshair this tick, for FriendsTargetRender's priority. */
    LivingEntity currentTarget() {
        return target;
    }

    /** Whether FriendsTargetRender takes this target: a friend aims at it and friends go first. */
    private boolean friendsFirst() {
        return catalog != null && catalog.isEnabled("friendstargetrender")
            && catalog.find("friendstargetrender").map(feature -> ((FriendsTargetRenderFeature) feature).claims(target)).orElse(false);
    }

    @Override
    public int[] palette() {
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
