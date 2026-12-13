package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.render.WorldBoxOutline;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Style 7's CustomHitBox (ADR-0431): the boxes of players (or of animals and mobs too) drawn whether
 * or not the hitbox view is on, in one colour (the client's or a chosen one): a fill at a quarter of
 * the colour's opacity, a solid outline or a dashed one with a chosen dash length, and a damage
 * effect that pulls the colour towards red while the entity is hurt. Your own box shows in the third
 * person only. Nothing farther than the owner's twenty blocks is drawn ({@link MarkRange}), and every
 * line and fill is depth tested, so nothing shows through a wall.
 *
 * <p>Drawing allocates nothing: the entity list, the colours and the per-entity damage progress are
 * reused from frame to frame, and boxes are worked out in numbers, not in {@link AABB}s.
 */
final class Style7Boxes {

    /** What the edges of a box look like. */
    enum Outline { OFF, SOLID, DASHED }

    /** The fill's opacity against the colour's. */
    static final float FILL_FACTOR = 0.25f;
    /** How far the damage effect takes the colour to red at full strength. */
    static final float DAMAGE_STRENGTH = 0.78f;
    /** Per second: how fast the damage effect comes on, and how fast it goes. */
    static final float FADE_IN_SPEED = 14.0f;
    static final float FADE_OUT_SPEED = 11.0f;
    /** The progress under which a finished effect is forgotten. */
    static final float FORGET_BELOW = 0.001f;

    private final GroupSetting group;
    private final BooleanSetting clientColor;
    private final ColorSetting color;
    private final BooleanSetting onlyPlayers;
    private final BooleanSetting damageEffect;
    private final BooleanSetting fill;
    private final EnumSetting<Outline> outline;
    private final FloatSetting width;
    private final FloatSetting gap;

    private final Int2FloatOpenHashMap progress = new Int2FloatOpenHashMap();
    private final Int2LongOpenHashMap updated = new Int2LongOpenHashMap();
    private final List<LivingEntity> shown = new ArrayList<>();
    private int[] colors = new int[32];
    private ClientLevel level;

    Style7Boxes(Settings settings, BooleanSupplier active) {
        group = settings.when(active).group("style7");
        Settings in = settings.in(group);
        clientColor = in.bool("style7clientcolor", false);
        color = in.when(() -> !clientColor.get()).color("style7color", 0xFFFFFFFF);
        onlyPlayers = in.bool("style7onlyplayers", true);
        damageEffect = in.bool("style7damage", false);
        fill = in.bool("style7fill", false);
        outline = in.enumValue("style7outline", Outline.class, Outline.SOLID);
        width = in.when(() -> outline.value() != Outline.OFF).floating("style7width", 1.0f, 1.0f, 3.5f, 1);
        gap = in.when(() -> outline.value() == Outline.DASHED).floating("style7gap", 0.2f, 0.1f, 0.35f, 2);
        progress.defaultReturnValue(0.0f);
    }

    /** The fill's colour: the colour's alpha at a quarter, rounded, and never nothing from something. */
    static int fillColor(int argb) {
        int alpha = argb >>> 24;
        if (alpha == 0) {
            return argb;
        }
        int scaled = Math.clamp(Math.round(alpha * FILL_FACTOR), 1, 255);
        return argb & 0x00FFFFFF | scaled << 24;
    }

    /** Whether an entity of this kind is boxed: yourself outside the first person, the rest by the filter. */
    private static boolean boxed(Entity entity, Player observer, Entity self, boolean firstPerson, boolean onlyPlayers) {
        if (!(entity instanceof LivingEntity living) || !living.isAlive() || living.isRemoved()
            || !HitboxesFeature.visibleTo(entity, observer)) {
            return false;
        }
        if (entity == self) {
            return !firstPerson;
        }
        return entity instanceof Player || !onlyPlayers && entity instanceof Mob;
    }

    /**
     * Where the damage effect stands after {@code seconds} when it was at {@code was} and the entity
     * {@code hurt} or not: it eases towards one or zero, quicker on the way in.
     */
    static float step(float was, boolean hurt, float seconds) {
        float target = hurt ? 1.0f : 0.0f;
        float speed = target > was ? FADE_IN_SPEED : FADE_OUT_SPEED;
        float k = Math.clamp(Math.max(seconds, 0.0f) * speed, 0.0f, 1.0f);
        return Math.clamp(was + (target - was) * k, 0.0f, 1.0f);
    }

    /**
     * {@code count} dashes of {@code dash} long spread evenly over an edge of {@code length}, the
     * first at its start and the last ending at its end; one when the edge is no longer than two dashes.
     */
    static int dashCount(float length, float dash) {
        float segment = Math.max(dash, 0.01f);
        return length <= segment * 2.0f ? 1 : Math.max(2, (int) ((length + segment) / (segment * 2.0f)));
    }

    void reset() {
        progress.clear();
        updated.clear();
        shown.clear();
        level = null;
    }

    /** Drops what belongs to entities that are gone; once a second is often enough. */
    void tick(Minecraft minecraft) {
        if (minecraft.level != level) {
            reset();
            level = minecraft.level;
            return;
        }
        if (progress.isEmpty() || level == null || minecraft.player == null || minecraft.player.tickCount % 20 != 0) {
            return;
        }
        var iterator = progress.keySet().iterator();
        while (iterator.hasNext()) {
            int id = iterator.nextInt();
            if (level.getEntity(id) == null) {
                iterator.remove();
                updated.remove(id);
            }
        }
    }

    private float damage(LivingEntity entity, long now) {
        int id = entity.getId();
        float was = progress.get(id);
        boolean hurt = entity.hurtTime > 0 || entity.deathTime > 0;
        if (was == 0.0f && !hurt) {
            return 0.0f;
        }
        long before = updated.getOrDefault(id, now);
        updated.put(id, now);
        float next = step(was, hurt, (now - before) / 1000.0f);
        if (next <= FORGET_BELOW && !hurt) {
            progress.remove(id);
            updated.remove(id);
            return 0.0f;
        }
        progress.put(id, next);
        return next;
    }

    void render(WorldRender.Context context, ClientTheme theme, VisualTint tint) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        boolean fills = fill.get();
        Outline edges = outline.value();
        if (!fills && edges == Outline.OFF) {
            return;
        }
        Entity self = minecraft.getCameraEntity();
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();
        boolean players = onlyPlayers.get();
        Vec3 camera = context.camera();
        float partial = context.partialTick();
        int base = tint.apply(clientColor.get() ? theme.accent() | 0xFF000000 : color.get());
        boolean hurtEffect = damageEffect.get();
        long now = System.currentTimeMillis();
        shown.clear();
        if (players) {
            var list = minecraft.level.players();
            for (int i = 0; i < list.size(); i++) {
                collect(list.get(i), minecraft.player, self, firstPerson, true, context);
            }
        } else {
            for (Entity entity : minecraft.level.entitiesForRendering()) {
                collect(entity, minecraft.player, self, firstPerson, false, context);
            }
        }
        if (shown.isEmpty()) {
            return;
        }
        if (colors.length < shown.size()) {
            colors = new int[Math.max(shown.size(), colors.length * 2)];
        }
        for (int i = 0; i < shown.size(); i++) {
            LivingEntity entity = shown.get(i);
            colors[i] = hurtEffect ? HitboxesFeature.towardsRed(base, damage(entity, now) * DAMAGE_STRENGTH) : base;
        }
        PoseStack.Pose pose = context.pose().last();
        // A shared buffer takes one render type at a time: every fill first, then every line.
        if (fills) {
            VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
            for (int i = 0; i < shown.size(); i++) {
                LivingEntity entity = shown.get(i);
                double dx = Mth.lerp(partial, entity.xo, entity.getX()) - entity.getX() - camera.x;
                double dy = Mth.lerp(partial, entity.yo, entity.getY()) - entity.getY() - camera.y;
                double dz = Mth.lerp(partial, entity.zo, entity.getZ()) - entity.getZ() - camera.z;
                AABB box = entity.getBoundingBox();
                WorldBoxOutline.fillBox(quads, pose, fillColor(colors[i]), box.minX + dx, box.minY + dy, box.minZ + dz,
                    box.maxX + dx, box.maxY + dy, box.maxZ + dz);
            }
        }
        if (edges == Outline.OFF) {
            return;
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        float stroke = width.get();
        float dash = gap.get();
        for (int i = 0; i < shown.size(); i++) {
            LivingEntity entity = shown.get(i);
            double dx = Mth.lerp(partial, entity.xo, entity.getX()) - entity.getX() - camera.x;
            double dy = Mth.lerp(partial, entity.yo, entity.getY()) - entity.getY() - camera.y;
            double dz = Mth.lerp(partial, entity.zo, entity.getZ()) - entity.getZ() - camera.z;
            AABB box = entity.getBoundingBox();
            double x1 = box.minX + dx;
            double y1 = box.minY + dy;
            double z1 = box.minZ + dz;
            double x2 = box.maxX + dx;
            double y2 = box.maxY + dy;
            double z2 = box.maxZ + dz;
            if (edges == Outline.SOLID) {
                WorldDraw.boxLines(lines, pose, x1, y1, z1, x2, y2, z2, colors[i], stroke);
            } else {
                WorldDraw.dashedBoxLines(lines, pose, x1, y1, z1, x2, y2, z2, colors[i], stroke, dash);
            }
        }
    }

    private void collect(Entity entity, Player observer, Entity self, boolean firstPerson, boolean players,
                         WorldRender.Context context) {
        if (!boxed(entity, observer, self, firstPerson, players) || self != null && entity != self
            && !MarkRange.within(self.distanceToSqr(entity))
            || !context.frustum().isVisible(entity.getBoundingBox())) {
            return;
        }
        shown.add((LivingEntity) entity);
    }
}
