package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.MarkRange;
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
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's Hitboxes: while vanilla's hitbox view is on (F3+B), entities' boxes are drawn in
 * the accent or a chosen colour, filled faintly, outlined, or both, reddening as a living entity is
 * hurt, with an optional red square at eye height.
 *
 * <p>Or style 2's Boxes ({@link Style2Boxes}), shown whether or not the hitbox view is on, as
 * in style 2: boxes and glows round the players and mobs in range that the camera sees (ADR-0025).
 *
 * <p>The sixth style ({@link CornerHitboxes}, ADR-0100) replaces the hitbox view with whole boxes or
 * corner strokes, a faint fill and look arrows, in the client colour or its own.
 *
 * <p>The seventh style ({@link Style7Boxes}, ADR-0431) boxes players (or mobs too) whether or not the hitbox view
 * is on: a quarter-opacity fill, a solid or dashed outline, a damage effect towards red.
 */
public final class HitboxesFeature extends Feature implements WorldRender.Listener, dev.kuruma.api.client.Attacks.Listener, PlayerBones {

    public enum Mode { FILL, OUTLINE, BOTH }

    public enum ColorMode { SYNC, CUSTOM }

    private static final float LINE_WIDTH = 2;

    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE6, STYLE7 }

    /** The sixth style's outline: the whole box, or strokes at its corners. */
    public enum OutlineMode { NORMAL, CORNERS }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final VisualTint tint = new VisualTint(settings());
    private final java.util.function.BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final java.util.function.BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final GroupSetting renderGroup = settings().when(style1).group("render");
    private final EnumSetting<Mode> mode = settings().in(renderGroup).enumValue("rendermode", Mode.class, Mode.BOTH);
    private final BooleanSetting eyes = settings().in(renderGroup).bool("eyesline", false);
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting color = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("color", 0xFFFFFFFF);
    private final ColorSetting friendColor = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xFF00FF00);
    // Style 2's Boxes, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final EnumSetting<Style2Boxes.Mode> style2Mode = settings().in(style2Group)
        .enumValue("style2mode", Style2Boxes.Mode.class, Style2Boxes.Mode.BOTH);
    private final dev.kuruma.api.setting.MultiSelectSetting<Style2Boxes.Targets> targets = settings().in(style2Group)
        .multiSelect("targets", Style2Boxes.Targets.class, java.util.List.of(Style2Boxes.Targets.values()),
            java.util.List.of(Style2Boxes.Targets.values()));
    private final EnumSetting<Style2Boxes.Style> style = settings().in(style2Group)
        .enumValue("style", Style2Boxes.Style.class, Style2Boxes.Style.DEFAULT);
    private final java.util.function.BooleanSupplier themed = () -> style.value() == Style2Boxes.Style.THEME;
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group).when(themed)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final BooleanSetting shaderFill = settings().in(style2Group).when(themed).bool("shaderfill", false);
    private final BooleanSetting friendShader = settings().in(style2Group).when(themed).bool("friendshader", true);
    private final EnumSetting<Style2ShaderTheme> friendTheme = settings().in(style2Group)
        .when(() -> themed.getAsBoolean() && friendShader.get())
        .enumValue("friendshadertheme", Style2ShaderTheme.class, Style2ShaderTheme.AURORA);
    private final ColorSetting style2Color = settings().in(style2Group).color("style2color", 0xFF83A6E8);
    private final BooleanSetting hitColorize = settings().in(style2Group).bool("hitcolorize", true);
    private final ColorSetting hitColor = settings().in(style2Group).when(hitColorize::get).color("hitcolor", 0xFFFF6E6E);
    private final dev.kuruma.api.setting.FloatSetting range = settings().in(style2Group).floating("range", MarkRange.BLOCKS, 8, MarkRange.BLOCKS);
    private final dev.kuruma.api.setting.FloatSetting glowSize = settings().in(style2Group)
        .when(() -> style2Mode.value() != Style2Boxes.Mode.BOX).floating("glowsize", 1.0f, 0.5f, 2.5f);
    private final Style2Boxes style2Boxes = new Style2Boxes();
    private final GroupSetting style4Group = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final ColorSetting style4Player = settings().in(style4Group).color("style4player", 0xFFFFFFFF);
    private final ColorSetting style4Friend = settings().in(style4Group).color("style4friend", 0xFF00FF00);
    private final BooleanSetting style4Hover = settings().in(style4Group).bool("style4hover", false);
    private final ColorSetting style4HoverColor = settings().in(style4Group).when(style4Hover::get)
        .color("style4hovercolor", 0xFF00FFFF);
    private final BooleanSetting style4Impact = settings().in(style4Group).bool("style4impact", false);
    private final ColorSetting style4ImpactColor = settings().in(style4Group).when(style4Impact::get)
        .color("style4impactcolor", 0xFFFF0000);
    private final FloatSetting style4Duration = settings().in(style4Group).when(style4Impact::get)
        .steppedFloat("style4duration", 800f, 200f, 2000f, 50f);
    private final FloatSetting style4Fade = settings().in(style4Group).when(style4Impact::get)
        .steppedFloat("style4fade", 50f, 20f, 80f, 5f);
    private final Style4Hitboxes style4Boxes = new Style4Hitboxes();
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
    // The seventh style's boxes, with its defaults (ADR-0431).
    private final Style7Boxes style7Boxes = new Style7Boxes(settings(), () -> variant.value() == Variant.STYLE7);
    private final PlayerMarkers playerMarkers = new PlayerMarkers(settings(), () -> variant.value() == Variant.STYLE4);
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
        style2Boxes.reset();
        style4Boxes.clear();
        style7Boxes.reset();
        Minecraft.getInstance().execute(PlayerBoneEffect::release);
        world = null;
        overrides = null;
    }

    static int towardsRed(int argb, float amount) {
        return dev.kuruma.api.anim.ColorCycles.towardsRed(argb, amount);
    }

    @Override
    public void landed(dev.kuruma.api.client.Attacks.Hit hit) {
        if (variant.value() == Variant.STYLE4) {
            Minecraft minecraft = Minecraft.getInstance();
            if (debugEnabled(minecraft) && !minecraft.showOnlyReducedInfo() && style4Impact.get()) {
                style4Boxes.hit(hit.target(), style4Duration.get(), style4Fade.get() / 100f);
            }
        } else {
            style2Boxes.hit(hit.target());
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        boolean debug = debugEnabled(minecraft);
        if (variant.value() == Variant.STYLE7) {
            style7Boxes.tick(minecraft);
        } else {
            style7Boxes.reset();
        }
        if (variant.value() == Variant.STYLE4 && (debug || playerMarkers.active()) && !minecraft.showOnlyReducedInfo()) {
            style4Boxes.tick(minecraft, debug && style4Hover.get(), debug && style4Impact.get(), style4Duration.get());
        } else {
            style4Boxes.clear();
        }
    }

    @Override
    public int color(int entityId) {
        if (!playerMarkers.skeleton()) {
            return 0;
        }
        Minecraft minecraft = Minecraft.getInstance();
        Entity entity = minecraft.level == null ? null : minecraft.level.getEntity(entityId);
        return !minecraft.showOnlyReducedInfo() && style4Boxes.sees(minecraft, entity)
            && playerMarkers.allows(minecraft, entity, friends)
            ? playerMarkers.color() : 0;
    }

    @Override
    public float width() {
        return playerMarkers.width();
    }

    @Override
    public void render(WorldRender.Context context) {
        if (style2.getAsBoolean()) {
            boolean limited = dev.kuruma.api.client.OverrideSlots.EffectLimits.of(overrides).limitEntityEsp();
            style2Boxes.render(context, new Style2Boxes.Look(style2Mode.value(), targets.contains(Style2Boxes.Targets.PLAYERS),
                targets.contains(Style2Boxes.Targets.MOBS), tint.active() ? Style2Boxes.Style.DEFAULT : style.value(),
                shaderTheme.value(), shaderFill.get(),
                friendShader.get() ? friendTheme.value() : null, tint.apply(style2Color.get()),
                hitColorize.get(), hitColor.get(), range.get(),
                glowSize.get(), limited), friends::isFriend);
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (variant.value() == Variant.STYLE7) {
            style7Boxes.render(context, theme, tint);
            return;
        }
        boolean debug = debugEnabled(minecraft);
        if (variant.value() == Variant.STYLE4) {
            if ((debug || playerMarkers.active()) && !minecraft.showOnlyReducedInfo()) {
                style4Boxes.render(minecraft, context, friends, tint.apply(style4Player.get()), style4Friend.get(),
                    style4HoverColor.get(), style4ImpactColor.get(), style4Duration.get(), style4Fade.get() / 100f,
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
        int base = tint.apply(custom ? color.value() : theme.accent()) | 0xFF000000;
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
            if (shown(entity, minecraft.player, cameraEntity, firstPerson)
                && context.frustum().isVisible(entity.getBoundingBox())) {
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
        int rgb = tint.apply(style6ClientColor.get() ? theme.accent() : style6Color.get()) & 0xFFFFFF;
        int line = 0xFF000000 | rgb;
        boolean corners = style6Mode.value() == OutlineMode.CORNERS;
        float stroke = CornerHitboxes.cornerStroke(style6Corner.get());
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        float partial = context.partialTick();
        visible.clear();
        boxes.clear();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (shown(entity, minecraft.player, cameraEntity, firstPerson)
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

    private static boolean shown(Entity entity, Player observer, Entity cameraEntity, boolean firstPerson) {
        return (entity != cameraEntity || !firstPerson) && visibleTo(entity, observer);
    }

    /** All variants hide invisible entities, even when the viewer can see a translucent teammate. */
    static boolean visibleTo(Entity entity, Player observer) {
        return observer != null && !entity.isSpectator() && !entity.isInvisible() && !entity.isInvisibleTo(observer)
            && !(entity instanceof LivingEntity living && living.hasEffect(MobEffects.INVISIBILITY));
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
