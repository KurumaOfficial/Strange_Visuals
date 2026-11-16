package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.Jumps;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.WorldPipelines;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

/**
 * Strange Visuals' Dash Cubes ("Прыг кубики"): tiny one-pixel cubes keep appearing on the ground
 * around the player - and, if chosen, around every living thing nearby - and vanish after two
 * seconds, shrinking as they fade. When the player jumps, the cubes around it hop and tumble.
 *
 * <p>Every 50 ms each tracked creature gets up to the chosen number of new cubes, on free spots
 * with ground under them 0.6-2.6 blocks away, snapped to the pixel grid. A cube more than six blocks
 * from its creature fades out over 0.4 s.
 */
public final class DashCubesFeature extends Feature implements WorldRender.Listener {

    /** Where a cube takes its colour from. */
    public enum ColorMode { CLIENT, RGB, ASTOLFO, RANDOM }

    private static final int PIXELS = 16;
    private static final double HALF = 1.0 / PIXELS / 2.0;
    private static final long LIFE = 2000;
    private static final long OUT_OF_RANGE_FADE = 400;
    private static final double MIN_DISTANCE = 0.6;
    private static final double MAX_DISTANCE = 2.6;
    private static final double MAX_FROM_OWNER = 6.0;
    private static final double TRACK_RADIUS = 12.0;
    private static final long SPAWN_INTERVAL = 50;
    private static final long LIMITED_SPAWN_INTERVAL = 120;
    private static final long CACHE_TTL = 150;
    private static final double CACHE_MOVE_SQ = 0.35 * 0.35;
    private static final int[] JUMP_YAWS = {0, 90, 180, 270};

    private final IntSetting count = settings().integer("count", 3, 1, 20);
    private final BooleanSetting jumping = settings().bool("jumping", true);
    private final BooleanSetting allEntities = settings().bool("allentities", true);
    private final ColorSetting color = settings().color("color", 0xFF83A6E8);
    private final EnumSetting<ColorMode> colorMode = settings().enumValue("colormode", ColorMode.class, ColorMode.CLIENT);
    private final BooleanSetting shaderColors = settings().bool("shadercolors", false);
    private final EnumSetting<StrangeShaderTheme> shaderTheme =
        settings().when(() -> shaderColors.get()).enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);

    private final Random random = new Random(192372624L);
    private final List<Cube> cubes = new ArrayList<>();
    private final Map<UUID, SpotCache> caches = new HashMap<>();
    private final Runnable jumpListener = this::jumped;
    private WorldRender world;
    private Jumps jumps;
    private Overrides overrides;
    private long lastSpawn;

    private record Spot(BlockPos pos, double surfaceY) {
    }

    private static final class SpotCache {
        final double x;
        final double y;
        final double z;
        final long created;
        final List<Spot> spots;
        long seen;

        SpotCache(LivingEntity entity, List<Spot> spots, long now) {
            this.x = entity.getX();
            this.y = entity.getY();
            this.z = entity.getZ();
            this.created = now;
            this.seen = now;
            this.spots = spots;
        }

        boolean reusable(LivingEntity entity, long now) {
            if (entity.isRemoved() || now - created > CACHE_TTL) {
                return false;
            }
            double dx = entity.getX() - x;
            double dy = entity.getY() - y;
            double dz = entity.getZ() - z;
            return dx * dx + dy * dy + dz * dz <= CACHE_MOVE_SQ;
        }
    }

    private final class Cube {
        final double x;
        final double y;
        final double z;
        final LivingEntity owner;
        final long born = System.currentTimeMillis();
        final int randomColor = Color.getHSBColor(random.nextFloat(), 1.0f, 1.0f).getRGB();
        int jumpTicksMax;
        int jumpTicks;
        int previousJumpTicks;
        int jumpYaw;
        double jumpHeight;
        long outOfRangeSince = -1;

        Cube(double x, double y, double z, LivingEntity owner) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.owner = owner;
        }

        float life(long now) {
            return Math.max(0, Math.min(1, (float) (now - born) / LIFE));
        }

        float rangeFade(long now) {
            return outOfRangeSince < 0 ? 1 : 1 - Math.max(0, Math.min(1, (float) (now - outOfRangeSince) / OUT_OF_RANGE_FADE));
        }

        boolean dead(long now) {
            if (owner.isRemoved() || owner.isInvisible() || life(now) >= 1) {
                return true;
            }
            double dx = owner.getX() - x;
            double dy = owner.getY() - y;
            double dz = owner.getZ() - z;
            if (dx * dx + dy * dy + dz * dz > MAX_FROM_OWNER * MAX_FROM_OWNER && outOfRangeSince < 0) {
                outOfRangeSince = now;
            }
            return outOfRangeSince >= 0 && rangeFade(now) <= 0.01f;
        }

        void tick() {
            previousJumpTicks = jumpTicks;
            if (jumpTicks > 0) {
                jumpTicks--;
            }
        }

        void jump() {
            if (jumpTicks <= 0) {
                jumpTicksMax = jumpTicks = (int) (14.0F * (0.5F + 0.5F * random.nextFloat()));
                jumpHeight = (2 + random.nextInt(11)) / 16.0;
                jumpYaw = JUMP_YAWS[random.nextInt(JUMP_YAWS.length)];
            }
        }

        /** Fades in over the first tenth of its life, out over the last fifth. */
        float alpha(long now) {
            float t = life(now);
            float fade = t < 0.1f ? t / 0.1f : t > 0.8f ? 1 - (t - 0.8f) / 0.2f : 1;
            return fade * rangeFade(now);
        }

        float jumpPhase(float partialTick) {
            return 1 - (previousJumpTicks + (jumpTicks - previousJumpTicks) * partialTick) / (float) jumpTicksMax;
        }
    }

    public DashCubesFeature() {
        super("dashcubes", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.require(WorldRender.class);
        world.addListener(this);
        jumps = services.require(Jumps.class);
        jumps.addListener(jumpListener);
        overrides = services.require(Overrides.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (jumps != null) {
            jumps.removeListener(jumpListener);
        }
        world = null;
        jumps = null;
        cubes.clear();
        caches.clear();
        lastSpawn = 0;
    }

    private void jumped() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!jumping.get() || minecraft.player == null) {
            return;
        }
        for (Cube cube : cubes) {
            if (cube.owner == minecraft.player) {
                cube.jump();
            }
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            cubes.clear();
            caches.clear();
            return;
        }
        long now = System.currentTimeMillis();
        boolean limited = EffectLimits.of(overrides).limitWorldEffects();
        if (now - lastSpawn >= (limited ? LIMITED_SPAWN_INTERVAL : SPAWN_INTERVAL)) {
            for (LivingEntity entity : tracked(minecraft, limited)) {
                SpotCache cache = caches.get(entity.getUUID());
                if (cache == null || !cache.reusable(entity, now)) {
                    cache = new SpotCache(entity, spots(minecraft.level, entity), now);
                    caches.put(entity.getUUID(), cache);
                }
                cache.seen = now;
                spawn(entity, cache.spots, limited ? Math.min(count.get(), 2) : count.get());
            }
            long stamp = now;
            caches.values().removeIf(cache -> cache.seen != stamp);
            lastSpawn = now;
        }
        for (int i = cubes.size() - 1; i >= 0; i--) {
            Cube cube = cubes.get(i);
            cube.tick();
            if (cube.dead(now)) {
                cubes.remove(i);
            }
        }
    }

    private List<LivingEntity> tracked(Minecraft minecraft, boolean limited) {
        List<LivingEntity> result = new ArrayList<>();
        Player player = minecraft.player;
        if (!allEntities.get() || limited) {
            result.add(player);
            return result;
        }
        if (player.isAlive() && !player.isRemoved() && !player.isInvisible() && !player.isSpectator()) {
            result.add(player);
        }
        for (Entity entity : minecraft.level.getEntities(player, player.getBoundingBox().inflate(TRACK_RADIUS))) {
            if (entity instanceof LivingEntity living && living.isAlive() && !living.isRemoved() && !living.isInvisible()
                && !(living instanceof Player other && other.isSpectator())
                && living.distanceToSqr(player) <= TRACK_RADIUS * TRACK_RADIUS) {
                result.add(living);
            }
        }
        return result;
    }

    /** Free spots with ground under them, from three blocks below to the creature's feet level. */
    private static List<Spot> spots(ClientLevel level, LivingEntity base) {
        List<Spot> result = new ArrayList<>();
        double baseX = base.getX();
        double baseY = base.getY() + 1.0;
        double baseZ = base.getZ();
        AABB area = new AABB(baseX - MAX_DISTANCE, baseY - 3, baseZ - MAX_DISTANCE, baseX + MAX_DISTANCE + 1, baseY + 1,
            baseZ + MAX_DISTANCE + 1);
        List<AABB> blocking = new ArrayList<>();
        for (Entity entity : level.getEntities((Entity) null, area, entity -> !entity.isRemoved() && entity.isAlive())) {
            blocking.add(entity.getBoundingBox());
        }
        Set<BlockPos> seen = new HashSet<>();
        for (double x = baseX - MAX_DISTANCE; x < baseX + MAX_DISTANCE; x++) {
            for (double z = baseZ - MAX_DISTANCE; z < baseZ + MAX_DISTANCE; z++) {
                for (double y = baseY - 3; y < baseY; y++) {
                    BlockPos pos = BlockPos.containing(x, y, z);
                    if (seen.add(pos) && placeable(level, pos, blocking)) {
                        VoxelShape below = level.getBlockState(pos.below()).getCollisionShape(level, pos.below());
                        result.add(new Spot(pos, pos.getY() - 1 + below.bounds().maxY));
                    }
                }
            }
        }
        return result;
    }

    private static boolean placeable(ClientLevel level, BlockPos pos, List<AABB> blocking) {
        if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
            return false;
        }
        if (level.getBlockState(pos.below()).getCollisionShape(level, pos.below()).isEmpty()) {
            return false;
        }
        AABB box = new AABB(pos);
        for (AABB entity : blocking) {
            if (entity.intersects(box)) {
                return false;
            }
        }
        return true;
    }

    private void spawn(LivingEntity entity, List<Spot> spots, int wanted) {
        if (spots.isEmpty()) {
            return;
        }
        Vec3 center = entity.position();
        int attempts = Math.min(96, Math.max(spots.size(), wanted * 8));
        int spawned = 0;
        for (int attempt = 0; attempt < attempts && spawned < wanted; attempt++) {
            Spot spot = spots.get(random.nextInt(spots.size()));
            for (int tries = 0; tries < 8; tries++) {
                double x = spot.pos().getX() + random.nextDouble();
                double z = spot.pos().getZ() + random.nextDouble();
                double y = spot.surfaceY() + HALF;
                double dx = x - center.x;
                double dy = y - center.y;
                double dz = z - center.z;
                double distanceSq = dx * dx + dy * dy + dz * dz;
                if (distanceSq >= MIN_DISTANCE * MIN_DISTANCE && distanceSq <= MAX_DISTANCE * MAX_DISTANCE) {
                    // Snapped to the pixel grid, as the reference places them.
                    cubes.add(new Cube(Math.floor(x * PIXELS) / PIXELS + HALF, y, Math.floor(z * PIXELS) / PIXELS + HALF, entity));
                    spawned++;
                    break;
                }
            }
        }
    }

    private int colorOf(Cube cube, float alpha, long now) {
        if (shaderColors.get()) {
            return fade(shaderTheme.value().color(now, now * 0.002 + alpha * 4.0), alpha);
        }
        int base = switch (colorMode.value()) {
            case RGB -> Color.HSBtoRGB((int) (now / 10 % 360) / 360f, 1, 1) | 0xFF000000;
            case ASTOLFO -> astolfo(now);
            case RANDOM -> cube.randomColor;
            case CLIENT -> color.get();
        };
        return fade(base, alpha);
    }

    /** The reference's sky rainbow: a half-saturated hue sweep, mirrored in its first half. */
    private static int astolfo(long now) {
        double angle = (int) (now / 25 % 360) % 360;
        float hue = angle / 360.0 < 0.5 ? -(float) (angle / 360.0) : (float) (angle / 360.0);
        return Color.getHSBColor(hue, 0.5f, 1.0f).getRGB();
    }

    private static int fade(int color, float alpha) {
        return Math.round((color >>> 24) * Math.max(0, Math.min(1, alpha))) << 24 | color & 0xFFFFFF;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (cubes.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        float partial = context.partialTick();
        Vec3 view = context.camera();
        PoseStack pose = context.pose();
        VertexConsumer faces = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        for (Cube cube : cubes) {
            draw(cube, pose, faces, view, partial, now, true);
        }
        VertexConsumer edges = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
        for (Cube cube : cubes) {
            draw(cube, pose, edges, view, partial, now, false);
        }
    }

    private void draw(Cube cube, PoseStack pose, VertexConsumer consumer, Vec3 view, float partial, long now, boolean fill) {
        if (cube.life(now) >= 1) {
            return;
        }
        float alpha = cube.alpha(now);
        if (alpha <= 0.01f) {
            return;
        }
        double lift = 0;
        if (cube.jumpTicksMax > 0) {
            double value = Math.sin(cube.jumpPhase(partial) * Math.PI) * cube.jumpHeight;
            lift = Double.isNaN(value) ? 0 : value;
        }
        int colour = fade(colorOf(cube, alpha, now), fill ? 0.22f : 0.35f);
        pose.pushPose();
        pose.translate(cube.x - view.x, cube.y + lift - view.y, cube.z - view.z);
        if (cube.jumpTicksMax > 0) {
            pose.mulPose(Axis.YP.rotationDegrees(cube.jumpYaw));
            pose.mulPose(Axis.XP.rotationDegrees(90 * cube.jumpPhase(partial)));
        }
        pose.scale(alpha, alpha, alpha);
        Matrix4f m = pose.last().pose();
        float h = (float) HALF;
        if (fill) {
            float[][] faces = {
                {-h, -h, -h, h, -h, -h, h, -h, h, -h, -h, h}, {-h, h, -h, h, h, -h, h, h, h, -h, h, h},
                {-h, -h, -h, h, -h, -h, h, h, -h, -h, h, -h}, {-h, -h, h, h, -h, h, h, h, h, -h, h, h},
                {-h, -h, -h, -h, -h, h, -h, h, h, -h, h, -h}, {h, -h, -h, h, -h, h, h, h, h, h, h, -h}};
            for (float[] f : faces) {
                for (int i = 0; i < 12; i += 3) {
                    consumer.addVertex(m, f[i], f[i + 1], f[i + 2]).setColor(colour);
                }
            }
        } else {
            float[][] edges = {
                {-h, -h, -h, h, -h, -h}, {h, -h, -h, h, -h, h}, {h, -h, h, -h, -h, h}, {-h, -h, h, -h, -h, -h},
                {-h, h, -h, h, h, -h}, {h, h, -h, h, h, h}, {h, h, h, -h, h, h}, {-h, h, h, -h, h, -h},
                {-h, -h, -h, -h, h, -h}, {h, -h, -h, h, h, -h}, {h, -h, h, h, h, h}, {-h, -h, h, -h, h, h}};
            for (float[] e : edges) {
                consumer.addVertex(m, e[0], e[1], e[2]).setColor(colour);
                consumer.addVertex(m, e[3], e[4], e[5]).setColor(colour);
            }
        }
        pose.popPose();
    }
}
