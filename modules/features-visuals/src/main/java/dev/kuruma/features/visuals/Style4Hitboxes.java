package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldBoxOutline;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/** A depth-tested recolor of Minecraft's debug boxes, with locally observed hover and impact. */
final class Style4Hitboxes {

    private static final double RANGE_SQUARED = MarkRange.SQUARED;
    private static final float HOVER_MILLIS = 1000f;
    private final List<Entity> visible = new ArrayList<>();
    private final Map<Player, Hover> hovers = new IdentityHashMap<>();
    private final Map<Player, Impact> impacts = new IdentityHashMap<>();
    private ClientLevel level;
    private Player focus;

    void clear() {
        visible.clear();
        hovers.clear();
        impacts.clear();
        focus = null;
        level = null;
    }

    void tick(Minecraft minecraft, boolean hoverEnabled, boolean impactEnabled, float impactDuration) {
        if (minecraft.level != level) {
            clear();
            level = minecraft.level;
        }
        LocalPlayer player = minecraft.player;
        visible.clear();
        if (player == null || level == null) {
            return;
        }
        for (Entity entity : level.entitiesForRendering()) {
            if (eligible(player, entity) && player.hasLineOfSight(entity)) {
                visible.add(entity);
            }
        }

        long now = millis();
        Player next = hoverEnabled && minecraft.hitResult instanceof EntityHitResult hit
            && hit.getEntity() instanceof Player target && visible.contains(target) ? target : null;
        if (next != focus) {
            if (focus != null) {
                Hover old = hovers.get(focus);
                hovers.put(focus, new Hover(now, old.amount(now), false));
            }
            focus = next;
            if (next != null) {
                Hover previous = hovers.get(next);
                hovers.put(next, new Hover(now, previous == null ? 0 : previous.amount(now), true));
            }
        }
        hovers.entrySet().removeIf(entry -> !hoverEnabled || !entry.getValue().focused() && entry.getValue().amount(now) == 0);
        impacts.entrySet().removeIf(entry -> !impactEnabled || entry.getKey().isRemoved()
            || now - entry.getValue().at() >= impactDuration);
    }

    void hit(Entity entity, float duration, float fadeStart) {
        if (entity instanceof Player target && target.level() == level && visible.contains(target)) {
            long now = millis();
            Impact previous = impacts.get(target);
            float outline = previous == null ? 0 : previous.amount(now, duration, fadeStart, false);
            float fill = previous == null ? 0 : previous.amount(now, duration, 0.25f, true);
            impacts.put(target, new Impact(now, outline, fill));
        }
    }

    boolean sees(Minecraft minecraft, Entity entity) {
        return minecraft.level == level && minecraft.player != null && entity != null
            && eligible(minecraft.player, entity) && visible.contains(entity);
    }

    void render(Minecraft minecraft, WorldRender.Context context, Friends friends, int playerColor, int friendColor,
                int hoverColor, int impactColor, float duration, float fadeStart, boolean debug, PlayerMarkers markers) {
        LocalPlayer player = minecraft.player;
        if (minecraft.level != level || player == null || visible.isEmpty()) {
            return;
        }
        long now = millis();
        if (debug && impactColor >>> 24 != 0 && !impacts.isEmpty()) {
            VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
            for (int i = 0; i < visible.size(); i++) {
                Entity entity = visible.get(i);
                Impact impact = impacts.get(entity);
                if (impact != null && drawable(minecraft, context, player, entity)) {
                    int color = ColorCycles.fade(impactColor, impact.amount(now, duration, 0.25f, true));
                    if (color >>> 24 != 0) {
                        draw(context, quads, entity, color, true);
                    }
                }
            }
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (int i = 0; i < visible.size(); i++) {
            Entity entity = visible.get(i);
            if (!drawable(minecraft, context, player, entity)) {
                continue;
            }
            if (markers.active() && markers.allows(minecraft, entity, friends)) {
                draw(context, lines, entity, markers.color(), false, markers.width(), markers.cornerLength());
                continue;
            }
            if (!debug) {
                continue;
            }
            int color = 0xFFFFFFFF;
            if (entity instanceof Player) {
                color = friends.isFriend(entity) ? friendColor : playerColor;
                Hover hover = hovers.get(entity);
                if (hover != null) {
                    color = ColorCycles.mix(color, hoverColor, hover.amount(now));
                }
                Impact impact = impacts.get(entity);
                if (impact != null) {
                    color = ColorCycles.mix(color, impactColor, impact.amount(now, duration, fadeStart, false));
                }
            }
            draw(context, lines, entity, color, false);
        }
    }

    private static boolean eligible(LocalPlayer player, Entity entity) {
        return entity.isAlive() && !entity.isInvisible() && !entity.isSpectator()
            && player.distanceToSqr(entity) <= RANGE_SQUARED;
    }

    private static boolean drawable(Minecraft minecraft, WorldRender.Context context, LocalPlayer player, Entity entity) {
        return eligible(player, entity) && context.frustum().isVisible(entity.getBoundingBox())
            && (entity != minecraft.getCameraEntity() || !minecraft.options.getCameraType().isFirstPerson());
    }

    private static void draw(WorldRender.Context context, VertexConsumer buffer, Entity entity, int color, boolean fill) {
        draw(context, buffer, entity, color, fill, 1.0f, -1.0f);
    }

    private static void draw(WorldRender.Context context, VertexConsumer buffer, Entity entity, int color, boolean fill,
                             float width, float cornerLength) {
        PoseStack.Pose pose = context.pose().last();
        Vec3 camera = context.camera();
        double previousWeight = 1.0 - context.partialTick();
        double x = previousWeight * (entity.xo - entity.getX()) - camera.x;
        double y = previousWeight * (entity.yo - entity.getY()) - camera.y;
        double z = previousWeight * (entity.zo - entity.getZ()) - camera.z;
        AABB box = entity.getBoundingBox();
        if (fill) {
            WorldBoxOutline.fillBox(buffer, pose, color,
                box.minX + x, box.minY + y, box.minZ + z, box.maxX + x, box.maxY + y, box.maxZ + z);
        } else if (cornerLength >= 0.0f) {
            WorldDraw.cornerLines(buffer, pose, box.minX + x, box.minY + y, box.minZ + z,
                box.maxX + x, box.maxY + y, box.maxZ + z, color, width, cornerLength);
        } else {
            WorldDraw.boxLines(buffer, pose, box.minX + x, box.minY + y, box.minZ + z,
                box.maxX + x, box.maxY + y, box.maxZ + z, color, width);
        }
    }

    private static long millis() {
        return System.nanoTime() / 1_000_000L;
    }

    private record Hover(long at, float start, boolean focused) {
        float amount(long now) {
            float change = (now - at) / HOVER_MILLIS;
            return focused ? Math.min(1f, start + change) : Math.max(0f, start - change);
        }
    }

    private record Impact(long at, float outline, float fill) {
        float amount(long now, float duration, float fadeStart, boolean isFill) {
            return pulse(now - at, duration, fadeStart, isFill ? fill : outline);
        }
    }

    static float pulse(long age, float duration, float fadeStart, float previous) {
        if (age >= duration) {
            return 0;
        }
        float peak = duration * fadeStart;
        float intoCurve = age < peak ? 1f - age / peak : (age - peak) / (duration - peak);
        float eased = 1f - intoCurve * intoCurve * intoCurve;
        return Mth.lerp(Math.min(1f, age / 100f), previous, eased);
    }
}
