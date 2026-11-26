package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldBoxOutline;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * A wave of light running over the ground from where an attacked entity stands: the top blocks of
 * the ground within the radius light up as a one-block band passes over them, and the whole wave
 * fades over the last 35% of its life.
 *
 * <p>A plant is passed over and the ground under it lights in its place. Each lit block is a translucent box over the whole block, with, if chosen, its twelve edges as
 * thin boxes of a brighter colour. The ground is read once, when the wave starts.
 */
public final class HitWavesFeature extends Feature implements WorldRender.Listener, Attacks.Listener {

    /** The share of a wave's life over which it fades out. */
    static final float END_FADE_PORTION = 0.35f;
    /** How far from the band's centre a block still lights, in blocks. */
    static final float BAND_HALF_WIDTH = 1.0f;
    /** The fill's opacity: 150/255 at full strength, times the fill share. */
    static final float FILL_ALPHA = 150.0f;
    static final float FILL_SHARE = 0.35f;
    /** The colour's own opacity counts up to this much. */
    static final float MAX_STRENGTH = 0.8f;
    private static final double FILL_INFLATE = 0.002;
    private static final double EDGE_INFLATE = 0.005;
    private static final float EDGE_HALF = 0.015f;
    private static final int EDGE_BRIGHTEN = 40;

    private final FloatSetting radius = settings().steppedFloat("radius", 10.0f, 8.0f, 16.0f, 0.5f);
    private final FloatSetting speed = settings().steppedFloat("speed", 18.0f, 10.0f, 18.0f, 0.5f);
    private final BooleanSetting clientColor = settings().bool("clientcolor", false);
    private final ColorSetting color = settings().when(() -> !clientColor.get()).color("color", 0xFFFFFFFF);
    private final BooleanSetting outline = settings().bool("outline", true);

    private final List<Wave> waves = new ArrayList<>();
    private WorldRender world;
    private Attacks attacks;
    private ClientTheme theme;
    private ClientLevel level;

    public HitWavesFeature() {
        super("hitwaves", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
        world.addListener(this);
        attacks.addListener(this);
        waves.clear();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        world = null;
        attacks = null;
        waves.clear();
        level = null;
    }

    /** A wave starts as the attack is sent, from where the target stands. */
    @Override
    public void beforeAttack(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel current = minecraft.level;
        var player = minecraft.player;
        if (target == null || current == null || player == null || target.level() != current
            || target.isRemoved() || target.isSpectator() || target.isInvisible() || target.isInvisibleTo(player)
            || !player.hasLineOfSight(target)) {
            return;
        }
        if (current != level) {
            waves.clear();
            level = current;
        }
        int argb = clientColor.get() ? theme.accent() : color.get();
        float r = radius.get();
        waves.add(Wave.collect(current, target.position(), r, speed.get(), argb, System.currentTimeMillis()));
    }

    /** Seconds a wave lives: the time its band takes to reach the radius. */
    static float duration(float radius, float speed) {
        return radius / Math.max(0.1f, speed);
    }

    /** How far the band has run after {@code seconds}, in blocks. */
    static float front(float seconds, float speed, float radius) {
        return Math.min(seconds * speed, radius);
    }

    /** The whole wave's fade: 1 until the last 35% of its life, then down to 0. */
    static float fadeOut(float seconds, float duration) {
        float window = Math.max(duration * END_FADE_PORTION, 0.001f);
        return Mth.clamp((duration - seconds) / window, 0.0f, 1.0f);
    }

    /** A block's strength at {@code distance} from the centre while the band is at {@code front}. */
    static float blockStrength(int colorAlpha, float distance, float front) {
        float base = Math.min(colorAlpha / 255.0f, MAX_STRENGTH);
        float off = Math.abs(distance - front);
        return off > BAND_HALF_WIDTH ? 0.0f : base * (1.0f - off / BAND_HALF_WIDTH);
    }

    static int fillAlpha(float strength) {
        return Mth.clamp((int) (FILL_ALPHA * strength * FILL_SHARE), 0, 255);
    }

    static int edgeAlpha(float strength) {
        return Mth.clamp((int) (255.0f * strength), 0, 255);
    }

    /** The edges' colour: each channel 40 brighter, at most 255. */
    static int edgeRgb(int argb) {
        int red = Math.min((argb >> 16 & 0xFF) + EDGE_BRIGHTEN, 255);
        int green = Math.min((argb >> 8 & 0xFF) + EDGE_BRIGHTEN, 255);
        int blue = Math.min((argb & 0xFF) + EDGE_BRIGHTEN, 255);
        return red << 16 | green << 8 | blue;
    }

    /** Ground that shows: a block with a collision shape and air above it; plants stand for the block below. */
    static boolean surface(BlockState above, BlockState state, boolean solid) {
        return !state.isAir() && (above.isAir() || above.getBlock() instanceof VegetationBlock) && solid;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (waves.isEmpty()) {
            return;
        }
        if (Minecraft.getInstance().level != level) {
            waves.clear();
            return;
        }
        long now = System.currentTimeMillis();
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        boolean edges = outline.get();
        for (int w = 0; w < waves.size(); w++) {
            Wave wave = waves.get(w);
            float seconds = (now - wave.start) / 1000.0f;
            if (seconds > wave.duration) {
                waves.remove(w--);
                continue;
            }
            float front = front(seconds, wave.speed, wave.radius);
            float fade = fadeOut(seconds, wave.duration);
            int colorAlpha = wave.argb >>> 24;
            int rgb = wave.argb & 0xFFFFFF;
            int edgeRgb = edgeRgb(wave.argb);
            for (int i = 0; i < wave.count; i++) {
                float strength = blockStrength(colorAlpha, wave.distance[i], front) * fade;
                if (strength <= 0.0f) {
                    continue;
                }
                double x = wave.x[i] - camera.x;
                double y = wave.y[i] - camera.y;
                double z = wave.z[i] - camera.z;
                WorldBoxOutline.fillBox(quads, pose, fillAlpha(strength) << 24 | rgb, x - FILL_INFLATE, y - FILL_INFLATE,
                    z - FILL_INFLATE, x + 1 + FILL_INFLATE, y + 1 + FILL_INFLATE, z + 1 + FILL_INFLATE);
                if (edges) {
                    edgesOf(quads, pose, edgeAlpha(strength) << 24 | edgeRgb, x - EDGE_INFLATE, y - EDGE_INFLATE,
                        z - EDGE_INFLATE, x + 1 + EDGE_INFLATE, y + 1 + EDGE_INFLATE, z + 1 + EDGE_INFLATE);
                }
            }
        }
    }

    /** The twelve edges of a box, each a thin box 0.03 across. */
    private static void edgesOf(VertexConsumer quads, PoseStack.Pose pose, int color, double x1, double y1, double z1,
                                double x2, double y2, double z2) {
        double e = EDGE_HALF;
        WorldBoxOutline.fillBox(quads, pose, color, x1 - e, y1, z1 - e, x1 + e, y2, z1 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x2 - e, y1, z1 - e, x2 + e, y2, z1 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1 - e, y1, z2 - e, x1 + e, y2, z2 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x2 - e, y1, z2 - e, x2 + e, y2, z2 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1, y1 - e, z1 - e, x2, y1 + e, z1 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1, y1 - e, z2 - e, x2, y1 + e, z2 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1, y2 - e, z1 - e, x2, y2 + e, z1 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1, y2 - e, z2 - e, x2, y2 + e, z2 + e);
        WorldBoxOutline.fillBox(quads, pose, color, x1 - e, y1 - e, z1, x1 + e, y1 + e, z2);
        WorldBoxOutline.fillBox(quads, pose, color, x2 - e, y1 - e, z1, x2 + e, y1 + e, z2);
        WorldBoxOutline.fillBox(quads, pose, color, x1 - e, y2 - e, z1, x1 + e, y2 + e, z2);
        WorldBoxOutline.fillBox(quads, pose, color, x2 - e, y2 - e, z1, x2 + e, y2 + e, z2);
    }

    /** One wave: its ground blocks, their distances from the centre, and its timing. */
    private static final class Wave {

        final float radius;
        final float speed;
        final float duration;
        final int argb;
        final long start;
        final int[] x;
        final int[] y;
        final int[] z;
        final float[] distance;
        final int count;

        private Wave(float radius, float speed, float duration, int argb, long start, int[] x, int[] y, int[] z, float[] distance,
                     int count) {
            this.radius = radius;
            this.duration = duration;
            this.speed = speed;
            this.argb = argb;
            this.start = start;
            this.x = x;
            this.y = y;
            this.z = z;
            this.distance = distance;
            this.count = count;
        }

        /** The ground blocks whose centres lie within {@code radius} of {@code center}. */
        static Wave collect(ClientLevel level, Vec3 center, float radius, float speed, int argb, long start) {
            int reach = (int) Math.ceil(radius);
            int[] xs = new int[256];
            int[] ys = new int[256];
            int[] zs = new int[256];
            float[] distances = new float[256];
            int count = 0;
            BlockPos origin = BlockPos.containing(center);
            double limit = (double) radius * radius;
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            BlockPos.MutableBlockPos above = new BlockPos.MutableBlockPos();
            for (int dx = -reach; dx <= reach; dx++) {
                for (int dy = -reach; dy <= reach; dy++) {
                    for (int dz = -reach; dz <= reach; dz++) {
                        pos.set(origin.getX() + dx, origin.getY() + dy, origin.getZ() + dz);
                        double cx = pos.getX() + 0.5 - center.x;
                        double cy = pos.getY() + 0.5 - center.y;
                        double cz = pos.getZ() + 0.5 - center.z;
                        if (cx * cx + cy * cy + cz * cz > limit) {
                            continue;
                        }
                        BlockState state = level.getBlockState(pos);
                        // A plant is passed over; the ground under it lights as its own block.
                        if (state.getBlock() instanceof VegetationBlock) {
                            continue;
                        }
                        above.set(pos.getX(), pos.getY() + 1, pos.getZ());
                        if (!surface(level.getBlockState(above), state, !state.getCollisionShape(level, pos).isEmpty())) {
                            continue;
                        }
                        if (count == xs.length) {
                            xs = Arrays.copyOf(xs, count * 2);
                            ys = Arrays.copyOf(ys, count * 2);
                            zs = Arrays.copyOf(zs, count * 2);
                            distances = Arrays.copyOf(distances, count * 2);
                        }
                        xs[count] = pos.getX();
                        ys[count] = pos.getY();
                        zs[count] = pos.getZ();
                        distances[count] = (float) Math.sqrt(cx * cx + cy * cy + cz * cz);
                        count++;
                    }
                }
            }
            return new Wave(radius, Math.max(0.1f, speed), duration(radius, speed), argb, start, xs, ys, zs, distances, count);
        }
    }
}
