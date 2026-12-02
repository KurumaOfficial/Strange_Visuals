package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The ninth style's trails: one thin depth-tested line through the places the local player, or a
 * pearl, arrow or experience bottle the local player threw, has been. A point stays fully opaque for
 * the hold time and then fades out over the fade time; the colour is a chosen one or a hue that
 * follows the age of the point, so the trail reads as a rainbow along its length. Only what is within
 * twenty blocks and in the player's line of sight is followed, and nothing of other players.
 */
final class Style9Trail {

    static final double RANGE = MarkRange.BLOCKS;
    static final int MAX_POINTS = 400;
    static final double MIN_STEP_SQR = 0.0225;
    private static final int HUE_STEPS = 48;

    /** A place on the path and when the entity was there (milliseconds). */
    record Point(Vec3 at, long millis) {}

    /** What the settings ask of a frame. */
    record Look(boolean self, boolean projectiles, float width, long holdMillis, long fadeMillis, boolean rainbow,
                long periodMillis, int rgb) {}

    private final Int2ObjectOpenHashMap<ArrayDeque<Point>> trails = new Int2ObjectOpenHashMap<>();
    /** The ids met this frame, so the trail of something that landed is kept only until it has faded. */
    private final IntOpenHashSet seen = new IntOpenHashSet();
    private final Vector3f normal = new Vector3f();

    void clear() {
        trails.clear();
    }

    boolean isEmpty() {
        return trails.isEmpty();
    }

    /** The opacity, 0 to 255, of a point {@code age} milliseconds old. */
    static int alpha(long age, long hold, long fade) {
        if (age <= hold) {
            return 255;
        }
        if (fade <= 0 || age >= hold + fade) {
            return 0;
        }
        return Mth.clamp(Math.round(255.0f * (1.0f - (float) (age - hold) / fade)), 0, 255);
    }

    /** The hue, 0 to 1, of a point born at {@code born}: steps of 1/48 round once per {@code period}. */
    static float hue(long born, long period) {
        if (period <= 0) {
            return 0.0f;
        }
        double turn = (double) Math.floorMod(born, period) / period;
        return (float) (Math.floor(turn * HUE_STEPS) / HUE_STEPS);
    }

    static int color(Look look, long born, int alpha) {
        int rgb = look.rainbow() ? Mth.hsvToRgb(hue(born, look.periodMillis()), 0.85f, 1.0f) : look.rgb() & 0x00FFFFFF;
        int base = look.rainbow() ? 255 : look.rgb() >>> 24;
        return rgb | Math.round(alpha * base / 255.0f) << 24;
    }

    private static boolean followed(Entity entity, LocalPlayer self, Look look) {
        if (entity == self) {
            return look.self();
        }
        if (!look.projectiles() || !(entity instanceof Projectile projectile) || projectile.getOwner() != self) {
            return false;
        }
        return entity instanceof ThrownEnderpearl || entity instanceof AbstractArrow
            || entity instanceof ThrownExperienceBottle;
    }

    /** Takes the new point of every followed entity in range and in sight, and drops what has faded. */
    void record(Minecraft minecraft, long now, float partialTick, Look look) {
        LocalPlayer self = minecraft.player;
        ClientLevel level = minecraft.level;
        if (self == null || level == null || minecraft.getCameraEntity() != self) {
            trails.clear();
            return;
        }
        seen.clear();
        for (Entity entity : level.getEntities(self, self.getBoundingBox().inflate(RANGE), e -> true)) {
            consider(entity, self, now, partialTick, look);
        }
        consider(self, self, now, partialTick, look);
        long span = look.holdMillis() + look.fadeMillis();
        Iterator<Int2ObjectOpenHashMap.Entry<ArrayDeque<Point>>> each = trails.int2ObjectEntrySet().fastIterator();
        while (each.hasNext()) {
            var entry = each.next();
            ArrayDeque<Point> points = entry.getValue();
            while (!points.isEmpty() && now - points.peekFirst().millis() > span) {
                points.removeFirst();
            }
            if (points.isEmpty() && !seen.contains(entry.getIntKey())) {
                each.remove();
            }
        }
    }

    private void consider(Entity entity, LocalPlayer self, long now, float partialTick, Look look) {
        if (entity.isRemoved() || !followed(entity, self, look)) {
            return;
        }
        if (entity != self && (entity.distanceToSqr(self) > RANGE * RANGE || !self.hasLineOfSight(entity))) {
            return;
        }
        seen.add(entity.getId());
        ArrayDeque<Point> points = trails.computeIfAbsent(entity.getId(), id -> new ArrayDeque<>());
        Vec3 at = entity.getPosition(partialTick);
        if (entity == self) {
            at = at.add(0.0, 0.05, 0.0);
        }
        if (points.isEmpty() || points.peekLast().at().distanceToSqr(at) > MIN_STEP_SQR) {
            points.addLast(new Point(at, now));
            while (points.size() > MAX_POINTS) {
                points.removeFirst();
            }
        }
    }

    void render(WorldRender.Context context, long now, Look look) {
        if (trails.isEmpty()) {
            return;
        }
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (ArrayDeque<Point> points : trails.values()) {
            Point previous = null;
            int previousColor = 0;
            for (Point point : points) {
                int alpha = alpha(now - point.millis(), look.holdMillis(), look.fadeMillis());
                int color = color(look, point.millis(), alpha);
                if (previous != null && (previousColor >>> 24 > 0 || alpha > 0)) {
                    line(lines, pose, previous.at().subtract(camera), point.at().subtract(camera), previousColor, color,
                        look.width());
                }
                previous = point;
                previousColor = color;
            }
        }
    }

    private void line(VertexConsumer lines, PoseStack.Pose pose, Vec3 from, Vec3 to, int first, int second, float width) {
        normal.set((float) (to.x - from.x), (float) (to.y - from.y), (float) (to.z - from.z));
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, (float) from.x, (float) from.y, (float) from.z).setColor(first).setNormal(pose, normal)
            .setLineWidth(width);
        lines.addVertex(pose, (float) to.x, (float) to.y, (float) to.z).setColor(second).setNormal(pose, normal)
            .setLineWidth(width);
    }
}
