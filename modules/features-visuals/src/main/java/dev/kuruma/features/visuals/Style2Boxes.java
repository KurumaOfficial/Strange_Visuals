package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Style 2's Boxes: players and mobs in range that the camera can see get a box - a dim
 * two-tone fill and a dashed outline, added onto the scene - and a soft glow card behind them. The
 * colour is the chosen one (green for friends) or a shader theme's (a friend's theme of its own),
 * flashing to the hit colour for 0.42 s after a hit lands. The fill can take the theme's colours
 * round its corners.
 */
final class Style2Boxes {

    enum Mode { BOX, GLOW, BOTH }

    enum Targets { PLAYERS, MOBS }

    enum Style { DEFAULT, THEME }

    record Look(Mode mode, boolean players, boolean mobs, Style style, Style2ShaderTheme theme, boolean shaderFill,
                Style2ShaderTheme friendTheme, int color, boolean hitColorize, int hitColor, double range, float glowSize,
                boolean limited) {
    }

    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/targetrender/style2/glow.png");
    private static final long HIT_FADE = 420L;
    /** The reference's Entity ESP limit: boxes only, within 20 blocks. */
    static final double LIMITED_RANGE = MarkRange.BLOCKS;
    private static final int GREEN = 0xFF00FF00;

    private final Map<Integer, Long> hits = new HashMap<>();
    private final List<Entity> shown = new ArrayList<>();
    private final List<Vec3> positions = new ArrayList<>();
    private final List<Integer> colors = new ArrayList<>();
    private final List<int[]> corners = new ArrayList<>();

    void hit(LivingEntity target) {
        hits.put(target.getId(), System.currentTimeMillis());
    }

    void reset() {
        hits.clear();
    }

    private float pulse(Entity entity, long now) {
        Long at = hits.get(entity.getId());
        if (at == null) {
            return 0;
        }
        long age = now - at;
        return age >= HIT_FADE ? 0 : 1.0f - age / (float) HIT_FADE;
    }

    private static int lerp(int from, int to, double t) {
        return (int) Math.round(from + t * (to - from));
    }

    /** The reference's colour interpolation, alpha too, rounded. */
    static int interpolate(int first, int second, double amount) {
        double t = Math.max(0, Math.min(1, (float) amount));
        return lerp(first >>> 24, second >>> 24, t) << 24 | lerp(first >> 16 & 0xFF, second >> 16 & 0xFF, t) << 16
            | lerp(first >> 8 & 0xFF, second >> 8 & 0xFF, t) << 8 | lerp(first & 0xFF, second & 0xFF, t);
    }

    private static int multDark(int color, float factor) {
        return color & 0xFF000000 | (int) ((color >> 16 & 0xFF) * factor) << 16 | (int) ((color >> 8 & 0xFF) * factor) << 8
            | (int) ((color & 0xFF) * factor);
    }

    private int color(Entity entity, boolean friend, Look look, long now) {
        int base;
        if (look.style() == Style.THEME) {
            Style2ShaderTheme theme = friend && look.friendTheme() != null ? look.friendTheme() : look.theme();
            base = theme.color(now, entity.getId() * 0.33 + entity.getX() * 0.17 + entity.getY() * 0.11 + entity.getZ() * 0.21);
        } else {
            base = friend ? GREEN : look.color();
        }
        float pulse = look.hitColorize() ? pulse(entity, now) : 0;
        return interpolate(base, look.hitColor(), pulse);
    }

    private static boolean inView(Camera view, Vec3 camera, double x, double y, double z) {
        double dx = x - camera.x;
        double dy = y - camera.y;
        double dz = z - camera.z;
        double flat = dx * dx + dz * dz;
        if (flat < 1.0E-12) {
            return true;
        }
        float yaw = (float) (Mth.atan2(dz, dx) * 180.0 / Math.PI) - 90.0f;
        float pitch = (float) -(Mth.atan2(dy, Math.sqrt(flat)) * 180.0 / Math.PI);
        return Math.abs(Mth.wrapDegrees(yaw - view.yRot())) <= 75.0f && Math.abs(Mth.wrapDegrees(pitch - view.xRot())) <= 75.0f;
    }

    void render(WorldRender.Context context, Look look, Predicate<Entity> friend) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        long now = System.currentTimeMillis();
        hits.values().removeIf(at -> now - at > 5_000L);
        // Owner rule: marks never reach past 20 blocks, whatever the setting or an old config holds.
        double range = Math.min(look.range(), LIMITED_RANGE);
        Mode mode = look.limited() ? Mode.BOX : look.mode();
        Camera view = minecraft.gameRenderer.getMainCamera();
        Vec3 camera = context.camera();
        float partial = context.partialTick();
        shown.clear();
        positions.clear();
        colors.clear();
        corners.clear();
        for (Entity entity : minecraft.level.getEntities(player, player.getBoundingBox().inflate(range))) {
            if (entity.isRemoved() || player.distanceToSqr(entity) > range * range
                || !HitboxesFeature.visibleTo(entity, player)) {
                continue;
            }
            boolean isPlayer = entity instanceof Player;
            if (isPlayer ? !look.players() : !(entity instanceof LivingEntity && look.mobs())) {
                continue;
            }
            Vec3 at = entity.getPosition(partial);
            double center = at.y + entity.getBbHeight() * 0.5;
            if (!inView(view, camera, at.x, center, at.z)) {
                continue;
            }
            HitResult blocked = minecraft.level.clip(new ClipContext(camera, new Vec3(at.x, center, at.z),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
            if (blocked.getType() != HitResult.Type.MISS) {
                continue;
            }
            shown.add(entity);
            positions.add(at);
            boolean isFriend = friend.test(entity);
            int color = color(entity, isFriend, look, now);
            colors.add(color);
            corners.add(corners(isFriend, at, color, look, now));
        }
        if (shown.isEmpty()) {
            return;
        }
        Matrix4f m = context.pose().last().pose();
        boolean boxes = mode != Mode.GLOW;
        if (boxes) {
            VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
            for (int i = 0; i < shown.size(); i++) {
                fill(quads, m, box(shown.get(i), positions.get(i), camera), corners.get(i));
            }
            VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
            for (int i = 0; i < shown.size(); i++) {
                outline(lines, m, box(shown.get(i), positions.get(i), camera), corners.get(i));
            }
        }
        RenderType glow = GLOW.type(WorldPipelines.Blend.ADD, true);
        if (mode != Mode.BOX && glow != null) {
            VertexConsumer cards = context.buffers().getBuffer(glow);
            PoseStack pose = context.pose();
            for (int i = 0; i < shown.size(); i++) {
                Entity entity = shown.get(i);
                Vec3 at = positions.get(i);
                float width = (entity.getBbWidth() + 0.6f) * look.glowSize();
                float height = (entity.getBbHeight() + 0.45f) * look.glowSize();
                int alpha = 70 + (int) (pulse(entity, now) * 90.0f);
                int color = colors.get(i);
                pose.pushPose();
                pose.translate(at.x - camera.x, at.y - camera.y + entity.getBbHeight() * 0.55f, at.z - camera.z);
                pose.mulPose(Axis.YP.rotationDegrees(-view.yRot()));
                pose.mulPose(Axis.XP.rotationDegrees(view.xRot()));
                pose.scale(width, height, 1.0f);
                Matrix4f cm = pose.last().pose();
                int r = color >> 16 & 0xFF;
                int g = color >> 8 & 0xFF;
                int b = color & 0xFF;
                cards.addVertex(cm, -0.5f, -0.5f, 0).setUv(0, 1).setColor(r, g, b, alpha);
                cards.addVertex(cm, 0.5f, -0.5f, 0).setUv(1, 1).setColor(r, g, b, alpha);
                cards.addVertex(cm, 0.5f, 0.5f, 0).setUv(1, 0).setColor(r, g, b, alpha);
                cards.addVertex(cm, -0.5f, 0.5f, 0).setUv(0, 0).setColor(r, g, b, alpha);
                pose.popPose();
            }
        }
    }

    /** The entity's box where it is drawn this frame, camera-relative, its floor raised a hair. */
    private static AABB box(Entity entity, Vec3 at, Vec3 camera) {
        AABB box = entity.getBoundingBox();
        double dx = at.x - entity.getX() - camera.x;
        double dy = at.y - entity.getY() - camera.y;
        double dz = at.z - entity.getZ() - camera.z;
        return new AABB(box.minX + dx, box.minY + dy + 0.01f, box.minZ + dz, box.maxX + dx, box.maxY + dy, box.maxZ + dz);
    }

    /** The four corner colours: the theme's round the corners, or the colour darkened two ways. */
    private static int[] corners(boolean friend, Vec3 at, int base, Look look, long now) {
        if (look.shaderFill() && look.style() == Style.THEME) {
            Style2ShaderTheme theme = friend && look.friendTheme() != null ? look.friendTheme() : look.theme();
            double phase = now * 0.0014 + at.x * 0.27 + at.y * 0.18 + at.z * 0.23;
            return new int[] {
                interpolate(theme.color(now, phase), base, 0.28),
                interpolate(theme.color(now, phase + 0.65 + Math.PI * 0.5), base, 0.28),
                interpolate(theme.color(now, phase + 1.30), base, 0.28),
                interpolate(theme.color(now, phase + 1.95 + Math.PI * 0.5), base, 0.28),
            };
        }
        int dark = multDark(base, 0.35f);
        int mid = multDark(base, 0.62f);
        return new int[] {dark, mid, dark, mid};
    }

    private static void vertex(VertexConsumer buffer, Matrix4f m, double x, double y, double z, int color, int alpha) {
        buffer.addVertex(m, (float) x, (float) y, (float) z).setColor(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, alpha);
    }

    /** The six faces at the reference's alpha of 92, each corner its colour. */
    private static void fill(VertexConsumer q, Matrix4f m, AABB b, int[] c) {
        int a = 92;
        vertex(q, m, b.minX, b.minY, b.minZ, c[0], a);
        vertex(q, m, b.maxX, b.minY, b.minZ, c[1], a);
        vertex(q, m, b.maxX, b.minY, b.maxZ, c[2], a);
        vertex(q, m, b.minX, b.minY, b.maxZ, c[3], a);
        vertex(q, m, b.minX, b.maxY, b.minZ, c[0], a);
        vertex(q, m, b.minX, b.maxY, b.maxZ, c[3], a);
        vertex(q, m, b.maxX, b.maxY, b.maxZ, c[2], a);
        vertex(q, m, b.maxX, b.maxY, b.minZ, c[1], a);
        vertex(q, m, b.minX, b.minY, b.maxZ, c[3], a);
        vertex(q, m, b.maxX, b.minY, b.maxZ, c[2], a);
        vertex(q, m, b.maxX, b.maxY, b.maxZ, c[2], a);
        vertex(q, m, b.minX, b.maxY, b.maxZ, c[3], a);
        vertex(q, m, b.maxX, b.minY, b.minZ, c[1], a);
        vertex(q, m, b.minX, b.minY, b.minZ, c[0], a);
        vertex(q, m, b.minX, b.maxY, b.minZ, c[0], a);
        vertex(q, m, b.maxX, b.maxY, b.minZ, c[1], a);
        vertex(q, m, b.minX, b.minY, b.minZ, c[0], a);
        vertex(q, m, b.minX, b.minY, b.maxZ, c[3], a);
        vertex(q, m, b.minX, b.maxY, b.maxZ, c[3], a);
        vertex(q, m, b.minX, b.maxY, b.minZ, c[0], a);
        vertex(q, m, b.maxX, b.minY, b.maxZ, c[2], a);
        vertex(q, m, b.maxX, b.minY, b.minZ, c[1], a);
        vertex(q, m, b.maxX, b.maxY, b.minZ, c[1], a);
        vertex(q, m, b.maxX, b.maxY, b.maxZ, c[2], a);
    }

    private static void outline(VertexConsumer l, Matrix4f m, AABB b, int[] c) {
        dashes(l, m, b.minX, b.minY, b.minZ, b.maxX, b.minY, b.minZ, c[0], c[1]);
        dashes(l, m, b.maxX, b.minY, b.minZ, b.maxX, b.minY, b.maxZ, c[1], c[2]);
        dashes(l, m, b.maxX, b.minY, b.maxZ, b.minX, b.minY, b.maxZ, c[2], c[3]);
        dashes(l, m, b.minX, b.minY, b.maxZ, b.minX, b.minY, b.minZ, c[3], c[0]);
        dashes(l, m, b.minX, b.maxY, b.minZ, b.maxX, b.maxY, b.minZ, c[0], c[1]);
        dashes(l, m, b.maxX, b.maxY, b.minZ, b.maxX, b.maxY, b.maxZ, c[1], c[2]);
        dashes(l, m, b.maxX, b.maxY, b.maxZ, b.minX, b.maxY, b.maxZ, c[2], c[3]);
        dashes(l, m, b.minX, b.maxY, b.maxZ, b.minX, b.maxY, b.minZ, c[3], c[0]);
        dashes(l, m, b.minX, b.minY, b.minZ, b.minX, b.maxY, b.minZ, c[0], c[0]);
        dashes(l, m, b.maxX, b.minY, b.minZ, b.maxX, b.maxY, b.minZ, c[1], c[1]);
        dashes(l, m, b.maxX, b.minY, b.maxZ, b.maxX, b.maxY, b.maxZ, c[2], c[2]);
        dashes(l, m, b.minX, b.minY, b.maxZ, b.minX, b.maxY, b.maxZ, c[3], c[3]);
    }

    /** Dashes 0.15 long with 0.08 gaps, the colour going from {@code from} to {@code to} along the edge, opaque. */
    private static void dashes(VertexConsumer l, Matrix4f m, double x1, double y1, double z1, double x2, double y2,
                               double z2, int from, int to) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 0.001) {
            return;
        }
        double ux = dx / length;
        double uy = dy / length;
        double uz = dz / length;
        int a1 = 255;
        int a2 = 255;
        for (double at = 0; at < length; at += 0.15 + 0.08) {
            double end = Math.min(at + 0.15, length);
            if (end <= at) {
                continue;
            }
            double t = at / length;
            l.addVertex(m, (float) (x1 + ux * at), (float) (y1 + uy * at), (float) (z1 + uz * at))
                .setColor(channel(from, to, 16, t), channel(from, to, 8, t), channel(from, to, 0, t), (int) (a1 + (a2 - a1) * t));
            t = end / length;
            l.addVertex(m, (float) (x1 + ux * end), (float) (y1 + uy * end), (float) (z1 + uz * end))
                .setColor(channel(from, to, 16, t), channel(from, to, 8, t), channel(from, to, 0, t), (int) (a1 + (a2 - a1) * t));
        }
    }

    private static int channel(int from, int to, int shift, double t) {
        int a = from >> shift & 0xFF;
        int b = to >> shift & 0xFF;
        return (int) (a + (b - a) * t);
    }
}
