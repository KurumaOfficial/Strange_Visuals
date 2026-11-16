package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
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
 */
public final class HitboxesFeature extends Feature implements WorldRender.Listener {

    public enum Mode { FILL, OUTLINE, BOTH }

    public enum ColorMode { SYNC, CUSTOM }

    private static final float LINE_WIDTH = 2;

    private final GroupSetting renderGroup = settings().group("render");
    private final EnumSetting<Mode> mode = settings().in(renderGroup).enumValue("rendermode", Mode.class, Mode.BOTH);
    private final BooleanSetting eyes = settings().in(renderGroup).bool("eyesline", false);
    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting color = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("color", 0xFFFFFFFF);
    private final ColorSetting friendColor = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .color("friendcolor", 0xFF00FF00);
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
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.HITBOXES_REPLACED);
        }
        world = null;
        overrides = null;
    }

    static int towardsRed(int argb, float amount) {
        return dev.kuruma.api.anim.ColorCycles.towardsRed(argb, amount);
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || !minecraft.debugEntries.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES)) {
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

    private static boolean shown(Entity entity, Entity cameraEntity, boolean firstPerson) {
        return entity != cameraEntity || !firstPerson;
    }

    private static AABB box(Entity entity, Vec3 camera, float partial) {
        Vec3 offset = entity.getPosition(partial).subtract(entity.position()).subtract(camera);
        return entity.getBoundingBox().move(offset).inflate(1e-3);
    }

    private static int color(Entity entity, int base) {
        return entity instanceof LivingEntity living ? towardsRed(base, Math.min(living.hurtTime / 10f, 1)) : base;
    }
}
