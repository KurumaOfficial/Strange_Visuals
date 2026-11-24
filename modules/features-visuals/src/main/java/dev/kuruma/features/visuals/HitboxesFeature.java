package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerBones;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.PlayerBoneEffect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's Hitboxes: while vanilla's hitbox view is on (F3+B), entities' boxes are drawn in
 * the accent or a chosen colour, filled faintly, outlined, or both, reddening as a living entity is
 * hurt, with an optional red square at eye height.
 *
 * <p>Or Strange Visuals' Boxes ({@link StrangeBoxes}), shown whether or not the hitbox view is on, as
 * in Strange: boxes and glows round the players and mobs in range that the camera sees (ADR-0025).
 *
 * <p>The sixth style ({@link CornerHitboxes}, ADR-0100) replaces the hitbox view with whole boxes or
 * corner strokes, a faint fill and look arrows, in the client colour or its own.
 */
public final class HitboxesFeature extends Feature implements WorldRender.Listener, dev.kuruma.api.client.Attacks.Listener, PlayerBones {

    public enum Mode { FILL, OUTLINE, BOTH }

    public enum ColorMode { SYNC, CUSTOM }

    private static final float LINE_WIDTH = 2;

    public enum Variant { SOUP, STRANGE, SYSTEM, STYLE6 }

    /** The sixth style's outline: the whole box, or strokes at its corners. */
    public enum OutlineMode { NORMAL, CORNERS }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final java.util.function.BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final java.util.function.BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final GroupSetting renderGroup = settings().when(soup).group("render");
    private final EnumSetting<Mode> mode = settings().in(renderGroup).enumValue("rendermode", Mode.class, Mode.BOTH);
    private final BooleanSetting eyes = settings().in(renderGroup).bool("eyesline", false);
    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting color = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("color", 0xFFFFFFFF);
    private final ColorSetting friendColor = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xFF00FF00);
    // Strange Visuals' Boxes, with its defaults.
    private final GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final EnumSetting<StrangeBoxes.Mode> strangeMode = settings().in(strangeGroup)
        .enumValue("strangemode", StrangeBoxes.Mode.class, StrangeBoxes.Mode.BOTH);
    private final dev.kuruma.api.setting.MultiSelectSetting<StrangeBoxes.Targets> targets = settings().in(strangeGroup)
        .multiSelect("targets", StrangeBoxes.Targets.class, java.util.List.of(StrangeBoxes.Targets.values()),
            java.util.List.of(StrangeBoxes.Targets.values()));
    private final EnumSetting<StrangeBoxes.Style> style = settings().in(strangeGroup)
        .enumValue("style", StrangeBoxes.Style.class, StrangeBoxes.Style.DEFAULT);
    private final java.util.function.BooleanSupplier themed = () -> style.value() == StrangeBoxes.Style.THEME;
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup).when(themed)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final BooleanSetting shaderFill = settings().in(strangeGroup).when(themed).bool("shaderfill", false);
    private final BooleanSetting friendShader = settings().in(strangeGroup).when(themed).bool("friendshader", true);
    private final EnumSetting<StrangeShaderTheme> friendTheme = settings().in(strangeGroup)
        .when(() -> themed.getAsBoolean() && friendShader.get())
        .enumValue("friendshadertheme", StrangeShaderTheme.class, StrangeShaderTheme.AURORA);
    private final ColorSetting strangeColor = settings().in(strangeGroup).color("strangecolor", 0xFF83A6E8);
    private final BooleanSetting hitColorize = settings().in(strangeGroup).bool("hitcolorize", true);
    private final ColorSetting hitColor = settings().in(strangeGroup).when(hitColorize::get).color("hitcolor", 0xFFFF6E6E);
    private final dev.kuruma.api.setting.FloatSetting range = settings().in(strangeGroup).floating("range", 32, 8, 64);
    private final dev.kuruma.api.setting.FloatSetting glowSize = settings().in(strangeGroup)
        .when(() -> strangeMode.value() != StrangeBoxes.Mode.BOX).floating("glowsize", 1.0f, 0.5f, 2.5f);
    private final StrangeBoxes strangeBoxes = new StrangeBoxes();
    private final GroupSetting systemGroup = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final ColorSetting systemPlayer = settings().in(systemGroup).color("systemplayer", 0xFFFFFFFF);
    private final ColorSetting systemFriend = settings().in(systemGroup).color("systemfriend", 0xFF00FF00);
    private final BooleanSetting systemHover = settings().in(systemGroup).bool("systemhover", false);
    private final ColorSetting systemHoverColor = settings().in(systemGroup).when(systemHover::get)
        .color("systemhovercolor", 0xFF00FFFF);
    private final BooleanSetting systemImpact = settings().in(systemGroup).bool("systemimpact", false);
    private final ColorSetting systemImpactColor = settings().in(systemGroup).when(systemImpact::get)
        .color("systemimpactcolor", 0xFFFF0000);
    private final FloatSetting systemDuration = settings().in(systemGroup).when(systemImpact::get)
        .steppedFloat("systemduration", 800f, 200f, 2000f, 50f);
    private final FloatSetting systemFade = settings().in(systemGroup).when(systemImpact::get)
        .steppedFloat("systemfade", 50f, 20f, 80f, 5f);
    private final SystemHitboxes systemBoxes = new SystemHitboxes();
    // The sixth style's hitboxes, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final EnumSetting<OutlineMode> style6Mode = settings().in(style6Group)
        .enumValue("style6mode", OutlineMode.class, OutlineMode.NORMAL);
    private final FloatSetting style6Corner = settings().in(style6Group).when(() -> style6Mode.value() == OutlineMode.CORNERS)
        .steppedFloat("style6cornerlength", 0.5f, 0.1f, 1.0f, 0.05f);
    private final BooleanSetting style6Look = settings().in(style6Group).bool("style6looklines", false);
    private final BooleanSetting style6Fill = settings().in(style6Group).bool("style6fill", true);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final CornerHitboxes cornerBoxes = new CornerHitboxes();
    private final PlayerMarkers playerMarkers = new PlayerMarkers(settings(), () -> variant.value() == Variant.SYSTEM);
    private dev.kuruma.api.client.Attacks attacks;
    private final java.util.List<Entity> visible = new java.util.ArrayList<>();
    private final java.util.List<AABB> boxes = new java.util.ArrayList<>();
    private Overrides overrides;
    private WorldRender world;
    private dev.kuruma.api.client.Friends friends;
    private ClientTheme theme;

    public HitboxesFeature() {
        super("hitboxes", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        overrides.set(OverrideSlots.HITBOXES_REPLACED, true);
        overrides.set(OverrideSlots.PLAYER_BONES, this);
        attacks = services.require(dev.kuruma.api.client.Attacks.class);
        attacks.addListener(this);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.HITBOXES_REPLACED);
            overrides.clear(OverrideSlots.PLAYER_BONES);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        attacks = null;
        strangeBoxes.reset();
        systemBoxes.clear();
        Minecraft.getInstance().execute(PlayerBoneEffect::release);
        world = null;
        overrides = null;
    }

    static int towardsRed(int argb, float amount) {
        return dev.kuruma.api.anim.ColorCycles.towardsRed(argb, amount);
    }

    @Override
    public void landed(dev.kuruma.api.client.Attacks.Hit hit) {
        if (variant.value() == Variant.SYSTEM) {
            Minecraft minecraft = Minecraft.getInstance();
            if (debugEnabled(minecraft) && !minecraft.showOnlyReducedInfo() && systemImpact.get()) {
                systemBoxes.hit(hit.target(), systemDuration.get(), systemFade.get() / 100f);
            }
        } else {
            strangeBoxes.hit(hit.target());
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        boolean debug = debugEnabled(minecraft);
        if (variant.value() == Variant.SYSTEM && (debug || playerMarkers.active()) && !minecraft.showOnlyReducedInfo()) {
            systemBoxes.tick(minecraft, debug && systemHover.get(), debug && systemImpact.get(), systemDuration.get());
        } else {
            systemBoxes.clear();
        }
    }

    @Override
    public int color(int entityId) {
        if (!playerMarkers.skeleton()) {
            return 0;
        }
        Minecraft minecraft = Minecraft.getInstance();
        Entity entity = minecraft.level == null ? null : minecraft.level.getEntity(entityId);
        return !minecraft.showOnlyReducedInfo() && systemBoxes.sees(minecraft, entity)
            && playerMarkers.allows(minecraft, entity, friends)
            ? playerMarkers.color() : 0;
    }

    @Override
    public float width() {
        return playerMarkers.width();
    }

    @Override
    public void render(WorldRender.Context context) {
        if (strange.getAsBoolean()) {
            boolean limited = dev.kuruma.api.client.OverrideSlots.EffectLimits.of(overrides).limitEntityEsp();
            strangeBoxes.render(context, new StrangeBoxes.Look(strangeMode.value(), targets.contains(StrangeBoxes.Targets.PLAYERS),
                targets.contains(StrangeBoxes.Targets.MOBS), style.value(), shaderTheme.value(), shaderFill.get(),
                friendShader.get() ? friendTheme.value() : null, strangeColor.get(), hitColorize.get(), hitColor.get(), range.get(),
                glowSize.get(), limited), friends::isFriend);
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        boolean debug = debugEnabled(minecraft);
        if (variant.value() == Variant.SYSTEM) {
            if ((debug || playerMarkers.active()) && !minecraft.showOnlyReducedInfo()) {
                systemBoxes.render(minecraft, context, friends, systemPlayer.get(), systemFriend.get(),
                    systemHoverColor.get(), systemImpactColor.get(), systemDuration.get(), systemFade.get() / 100f,
                    debug, playerMarkers);
            }
            return;
        }
        if (!debug) {
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            renderStyle6(minecraft, context);
            return;
        }
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();
        Entity cameraEntity = minecraft.getCameraEntity();
        boolean custom = colorMode.value() == ColorMode.CUSTOM;
        int base = (custom ? color.value() : theme.accent()) | 0xFF000000;
        int friend = (custom ? friendColor.value() : theme.palette().friend()) | 0xFF000000;
        boolean outline = mode.value() != Mode.FILL;
        boolean fill = mode.value() != Mode.OUTLINE;
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        float partial = context.partialTick();
        // Only what the camera can see, as vanilla's hitbox view; each box worked out once.
        visible.clear();
        boxes.clear();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (shown(entity, cameraEntity, firstPerson) && context.frustum().isVisible(entity.getBoundingBox())) {
                visible.add(entity);
                boxes.add(box(entity, camera, partial));
            }
        }
        // A shared buffer takes one render type at a time: every fill first, then every line.
        if (fill) {
            VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
            for (int i = 0; i < visible.size(); i++) {
                WorldDraw.fillBox(quads, pose, boxes.get(i), WorldDraw.fade(color(visible.get(i), friends.isFriend(visible.get(i)) ? friend : base), 0.1f));
            }
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (int i = 0; i < visible.size(); i++) {
            Entity entity = visible.get(i);
            if (outline) {
                WorldDraw.boxLines(lines, pose, boxes.get(i), color(entity, friends.isFriend(entity) ? friend : base), LINE_WIDTH);
            }
            if (eyes.get() && entity instanceof LivingEntity) {
                float width = entity.getBbWidth();
                Vec3 eye = entity.getEyePosition(partial).subtract(camera).add(-width / 2.0, 0, -width / 2.0);
                int red = 0xFFFF0000;
                WorldDraw.line(lines, pose, eye.x, eye.y, eye.z, eye.x + width, eye.y, eye.z, red, LINE_WIDTH);
                WorldDraw.line(lines, pose, eye.x + width, eye.y, eye.z, eye.x + width, eye.y, eye.z + width, red, LINE_WIDTH);
                WorldDraw.line(lines, pose, eye.x, eye.y, eye.z, eye.x, eye.y, eye.z + width, red, LINE_WIDTH);
                WorldDraw.line(lines, pose, eye.x, eye.y, eye.z + width, eye.x + width, eye.y, eye.z + width, red, LINE_WIDTH);
            }
        }
    }

    /** The sixth style: visible entities only, nothing while the player is blind; no reddening. */
    private void renderStyle6(Minecraft minecraft, WorldRender.Context context) {
        if (minecraft.player != null && minecraft.player.hasEffect(net.minecraft.world.effect.MobEffects.BLINDNESS)) {
            return;
        }
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();
        Entity cameraEntity = minecraft.getCameraEntity();
        int rgb = (style6ClientColor.get() ? theme.accent() : style6Color.get()) & 0xFFFFFF;
        int line = 0xFF000000 | rgb;
        boolean corners = style6Mode.value() == OutlineMode.CORNERS;
        float stroke = CornerHitboxes.cornerStroke(style6Corner.get());
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        float partial = context.partialTick();
        visible.clear();
        boxes.clear();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (!entity.isInvisible() && shown(entity, cameraEntity, firstPerson)
                && context.frustum().isVisible(entity.getBoundingBox())) {
                visible.add(entity);
                Vec3 offset = entity.getPosition(partial).subtract(entity.position()).subtract(camera);
                boxes.add(entity.getBoundingBox().move(offset));
            }
        }
        if (style6Fill.get()) {
            VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
            for (AABB box : boxes) {
                WorldDraw.fillBox(quads, pose, box, CornerHitboxes.FILL_ALPHA << 24 | rgb);
            }
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (int i = 0; i < visible.size(); i++) {
            AABB box = boxes.get(i);
            if (corners) {
                cornerBoxes.corners(lines, pose, box, line, stroke);
            } else {
                WorldDraw.boxLines(lines, pose, box, line, CornerHitboxes.WIDTH);
            }
            if (style6Look.get()) {
                Entity entity = visible.get(i);
                Vec3 eye = entity.getPosition(partial).add(0, entity.getEyeHeight(), 0).subtract(camera);
                Vec3 look = entity.getViewVector(partial).scale(CornerHitboxes.ARROW_LENGTH);
                cornerBoxes.arrow(lines, pose, eye.x, eye.y, eye.z, eye.x + look.x, eye.y + look.y, eye.z + look.z, line);
            }
        }
    }

    private static boolean shown(Entity entity, Entity cameraEntity, boolean firstPerson) {
        return entity != cameraEntity || !firstPerson;
    }

    private static boolean debugEnabled(Minecraft minecraft) {
        return minecraft.level != null && minecraft.debugEntries.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES);
    }

    private static AABB box(Entity entity, Vec3 camera, float partial) {
        Vec3 offset = entity.getPosition(partial).subtract(entity.position()).subtract(camera);
        return entity.getBoundingBox().move(offset).inflate(1e-3);
    }

    private static int color(Entity entity, int base) {
        return entity instanceof LivingEntity living ? towardsRed(base, Math.min(living.hurtTime / 10f, 1)) : base;
    }
}
