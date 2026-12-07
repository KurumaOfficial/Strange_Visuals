package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldPipelines;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

/**
 * Style 2's JumpHit: when the player jumps (or, if chosen, lands), the outlines of the
 * blocks around it light up in a pattern spreading from its feet - a wave, a pulse, three rings or
 * a spiky burst - and fade.
 *
 * <p>The outlines are the collision boxes of the ground blocks (leaves and logs skipped), lifted a
 * little, one pixel wide, added onto the scene. The reference draws each outline five times - once
 * plain and four times paler for a glow - asking for wider lines each time; the game draws lines
 * of this kind one pixel wide whatever is asked, so the five land on the same pixels and add up,
 * and so they do here.
 */
public final class JumpHitFeature extends Feature implements WorldRender.Listener {

    /** The pattern of lit blocks. */
    public enum Mode { WAVE, PULSE, CIRCLES, EXPLOSION }

    private static final float BAND_HALF = 0.58f;
    private static final float SOFTNESS = 0.80f;
    private static final int GLOW_LAYERS = 4;
    private static final float GLOW_INTENSITY = 1.7f;
    private static final float LIFT = 0.02f;
    private static final double OUTLINE_PADDING = 0.002;

    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.WAVE);
    private final FloatSetting size = settings().floating("size", 3.2f, 1.5f, 8.0f);
    private final FloatSetting speed = settings().floating("speed", 1.0f, 0.4f, 2.2f);
    private final ColorSetting color = settings().color("color", 0xFF83A6E8);
    private final BooleanSetting rainbow = settings().bool("rainbow", false);
    private final BooleanSetting onLanding = settings().bool("onlanding", false);
    private final BooleanSetting thirdPersonOnly = settings().bool("thirdpersononly", false);

    private final List<Effect> effects = new ArrayList<>();
    private WorldRender world;
    private ClientLevel effectLevel;
    private boolean wasInAir;
    private boolean wasOnGround;

    private record Effect(GroundColumn[] ground, float[] alphas, float radius, long duration, long spawned) {

        float progress(long now) {
            return Mth.clamp((float) (now - spawned) / (float) duration, 0.0f, 1.0f);
        }
    }

    /** Collision boxes in world coordinates, sampled once when the jump or landing triggers. */
    record GroundColumn(double dist, float distNorm, float angNorm, List<AABB> boxes) {}

    @FunctionalInterface
    interface Pattern {
        float alpha(double dist, float distNorm, float angNorm);
    }

    public JumpHitFeature() {
        super("jumphit", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        effectLevel = null;
        effects.clear();
        wasInAir = false;
        wasOnGround = false;
    }

    private static boolean thirdPerson(Minecraft minecraft) {
        return !minecraft.options.getCameraType().isFirstPerson();
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (player == null || level == null || level != effectLevel) {
            return;
        }
        long now = System.currentTimeMillis();
        if (effects.isEmpty() || thirdPersonOnly.get() && !thirdPerson(minecraft)) {
            return;
        }
        Vec3 camera = context.camera();
        Matrix4f matrix = context.pose().last().pose();
        float time = (player.tickCount + context.partialTick()) * 0.05f;
        VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
        for (int i = 0; i < effects.size(); i++) {
            Effect effect = effects.get(i);
            float progress = effect.progress(now);
            if (progress >= 1.0f) {
                effects.remove(i--);
                continue;
            }
            draw(lines, matrix, camera, effect, progress, time);
        }
    }

    /**
     * Looks for the jump or the landing. The reference looks each frame as it draws, and at a low
     * frame rate the rise is already slowing by the next frame and the jump is missed; the ground
     * state changes by ticks, so each tick is looked at here.
     */
    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (level != effectLevel || player == null) {
            effectLevel = level;
            effects.clear();
            wasInAir = false;
            wasOnGround = false;
        }
        if (player == null || level == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if (thirdPersonOnly.get() && !thirdPerson(minecraft)) {
            effects.clear();
            return;
        }
        boolean onGround = player.onGround();
        effects.removeIf(effect -> effect.progress(now) >= 1.0f);
        boolean spawn = onLanding.get()
            ? wasInAir && onGround
            : wasOnGround && !onGround && player.getDeltaMovement().y > 0.05;
        if (spawn) {
            double surface = groundY(player, level);
            long duration = (long) (1200.0f / Math.max(0.25f, speed.get()));
            float radius = size.get();
            GroundColumn[] ground = captureGround(level, player.getX(), player.getZ(), surface, radius);
            effects.add(new Effect(ground, new float[ground.length], radius, duration, now));
        }
        wasInAir = !onGround;
        wasOnGround = onGround;
    }

    private static double groundY(LocalPlayer player, ClientLevel level) {
        Vec3 start = new Vec3(player.getX(), player.getBoundingBox().minY + 0.05, player.getZ());
        BlockHitResult hit = level.clip(new ClipContext(start, start.subtract(0.0, 6.0, 0.0), ClipContext.Block.COLLIDER,
            ClipContext.Fluid.NONE, player));
        if (hit.getType() == HitResult.Type.BLOCK) {
            return hit.getLocation().y;
        }
        return player.blockPosition().below().getY() + 1.0;
    }

    private void draw(VertexConsumer lines, Matrix4f matrix, Vec3 camera, Effect effect, float progress,
                      float time) {
        if (!lightColumns(effect.ground(), effect.alphas(), pattern(effect, progress, time))) {
            return;
        }
        // The plain outline, then four paler, weaker ones: the reference's glow passes.
        pass(lines, matrix, camera, effect, time, 1.0f, 0.0f);
        for (int i = 1; i <= GLOW_LAYERS; i++) {
            float t = i / (float) (GLOW_LAYERS + 1);
            float alphaMul = (float) Math.pow(1.0f - t, 2.1f) * 0.6f * GLOW_INTENSITY;
            pass(lines, matrix, camera, effect, time, alphaMul, 0.08f + 0.5f * t);
        }
    }

    private Pattern pattern(Effect e, float progress, float time) {
        return switch (mode.value()) {
            case PULSE -> {
                float pulse = (float) Math.sin(progress * Math.PI);
                float fade = 1.0f - progress;
                float base = (float) Math.pow(pulse, 1.25f) * (float) Math.pow(fade, 1.25f);
                yield (dist, distNorm, angNorm) -> {
                    float core = (float) Math.pow(smoothStep(1.0f - distNorm), 1.3f);
                    float swirl = 0.9f + 0.1f * (float) Math.sin((angNorm + distNorm) * (float) Math.PI * 2.0f + time * 3.0f);
                    return base * core * swirl;
                };
            }
            case CIRCLES -> (dist, distNorm, angNorm) -> {
                float out = 0.0f;
                for (int i = 0; i < 3; i++) {
                    float lp = progress - i * 0.15f;
                    if (lp <= 0.0f || lp >= 1.0f) {
                        continue;
                    }
                    float radius = e.radius() * (float) Math.pow(lp, 0.83f);
                    float ringFade = (1.0f - lp) * (1.0f - lp);
                    out += band((float) dist, radius, BAND_HALF, SOFTNESS) * ringFade;
                }
                return out;
            };
            case EXPLOSION -> {
                float radius = e.radius() * (float) Math.pow(progress, 0.55f);
                float fade = (float) Math.pow(1.0f - progress, 2.0f);
                yield (dist, distNorm, angNorm) -> {
                    float ring = band((float) dist, radius, BAND_HALF, SOFTNESS);
                    float noise = sectorNoise((int) (angNorm * 20.0f), e.spawned());
                    float spikes = smoothStep((noise - 0.4f) / 0.6f) * 0.95f;
                    float spikeLength = (0.25f + 0.55f * spikes) * (0.25f + 0.08f * e.radius());
                    float spiky = band((float) dist, radius + spikeLength, BAND_HALF * 0.55f, SOFTNESS * 1.15f);
                    float flash = 0.0f;
                    if (progress < 0.22f) {
                        float t = Mth.clamp(1.0f - (float) (dist / Math.max(0.8, e.radius() * 0.40)), 0.0f, 1.0f);
                        flash = (float) Math.pow(t, 2.0f) * 0.50f * (1.0f - progress / 0.22f);
                    }
                    return (ring + spiky) * fade + flash;
                };
            }
            case WAVE -> {
                float radius = e.radius() * easeOutExpo(progress);
                float fade = (1.0f - progress) * (1.0f - progress);
                yield (dist, distNorm, angNorm) -> {
                    float wobble = 0.9f + 0.1f * (float) Math.sin(angNorm * Math.PI * 2.0f + time * 2.5f);
                    return band((float) dist, radius, BAND_HALF, SOFTNESS) * fade * wobble;
                };
            }
        };
    }

    static GroundColumn[] captureGround(BlockGetter level, double originX, double originZ, double surfaceY, float radius) {
        List<GroundColumn> columns = new ArrayList<>();
        int scan = Mth.ceil(radius + 3.5f);
        int cx = Mth.floor(originX);
        int cz = Mth.floor(originZ);
        int top = Mth.floor(surfaceY + 1.25);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = cx - scan; x <= cx + scan; x++) {
            for (int z = cz - scan; z <= cz + scan; z++) {
                double dx = x + 0.5 - originX;
                double dz = z + 0.5 - originZ;
                double dist = Math.sqrt(dx * dx + dz * dz);
                if (dist > radius + 3.5) {
                    continue;
                }
                VoxelShape shape = ground(level, pos, x, z, top, surfaceY + 1.05);
                if (shape.isEmpty()) {
                    continue;
                }
                float distNorm = (float) Mth.clamp(dist / radius, 0.0, 1.0);
                double turn = Math.atan2(dz, dx) / (Math.PI * 2.0);
                float angNorm = (float) (turn - Math.floor(turn));
                List<AABB> boxes = new ArrayList<>(1);
                shape.forAllBoxes((x1, y1, z1, x2, y2, z2) -> boxes.add(new AABB(
                    x1 + pos.getX() - OUTLINE_PADDING, y1 + pos.getY() - OUTLINE_PADDING, z1 + pos.getZ() - OUTLINE_PADDING,
                    x2 + pos.getX() + OUTLINE_PADDING, y2 + pos.getY() + OUTLINE_PADDING, z2 + pos.getZ() + OUTLINE_PADDING)));
                columns.add(new GroundColumn(dist, distNorm, angNorm, boxes));
            }
        }
        return columns.toArray(GroundColumn[]::new);
    }

    /** All passes share the same per-frame pattern without allocating a list of lit columns. */
    static boolean lightColumns(GroundColumn[] ground, float[] alphas, Pattern pattern) {
        boolean visible = false;
        for (int i = 0; i < ground.length; i++) {
            GroundColumn column = ground[i];
            float alpha = pattern.alpha(column.dist(), column.distNorm(), column.angNorm());
            alphas[i] = alpha;
            visible |= alpha >= 0.01f;
        }
        return visible;
    }

    /** The highest solid block of the column not above the jump's ground, leaves and logs skipped. */
    private static VoxelShape ground(BlockGetter level, BlockPos.MutableBlockPos pos, int x, int z, int top, double limit) {
        for (int y = top; y >= top - 16; y--) {
            pos.set(x, y, z);
            BlockState state = level.getBlockState(pos);
            if (state.isAir() || state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS)) {
                continue;
            }
            VoxelShape shape = state.getCollisionShape(level, pos, CollisionContext.empty());
            if (!shape.isEmpty() && shape.max(Direction.Axis.Y) + y <= limit) {
                return shape;
            }
        }
        return net.minecraft.world.phys.shapes.Shapes.empty();
    }

    private void pass(VertexConsumer lines, Matrix4f matrix, Vec3 camera, Effect effect, float time, float alphaMul,
                      float mixToWhite) {
        for (int i = 0; i < effect.ground().length; i++) {
            float strength = effect.alphas()[i];
            int alpha = (int) (255.0f * strength * alphaMul);
            if (strength < 0.01f || alpha <= 0) {
                continue;
            }
            GroundColumn column = effect.ground()[i];
            int rgb = colorOf(column.distNorm(), column.angNorm(), time);
            if (mixToWhite > 0.0f) {
                rgb = mixWhite(rgb, mixToWhite);
            }
            // The reference sends an alpha above 255 on to the vertex, where its low byte is kept;
            // overlapping rings and the burst's flash then dimmed instead of brightening. Held at 255.
            float a = Math.min(alpha, 255) / 255.0f;
            float r = (rgb >> 16 & 0xFF) / 255.0f;
            float g = (rgb >> 8 & 0xFF) / 255.0f;
            float b = (rgb & 0xFF) / 255.0f;
            List<AABB> boxes = column.boxes();
            for (int j = 0; j < boxes.size(); j++) {
                AABB box = boxes.get(j);
                outline(lines, matrix,
                    (float) (box.minX - camera.x), (float) (box.minY + (LIFT - camera.y)), (float) (box.minZ - camera.z),
                    (float) (box.maxX - camera.x), (float) (box.maxY + (LIFT - camera.y)), (float) (box.maxZ - camera.z), r, g, b, a);
            }
        }
    }

    static void outline(VertexConsumer lines, Matrix4f matrix, AABB bb, float r, float g, float b, float a) {
        outline(lines, matrix, (float) bb.minX, (float) bb.minY, (float) bb.minZ,
            (float) bb.maxX, (float) bb.maxY, (float) bb.maxZ, r, g, b, a);
    }

    private static void outline(VertexConsumer lines, Matrix4f matrix, float x1, float y1, float z1,
                                float x2, float y2, float z2, float r, float g, float b, float a) {
        line(lines, matrix, x1, y1, z1, x2, y1, z1, r, g, b, a);
        line(lines, matrix, x2, y1, z1, x2, y1, z2, r, g, b, a);
        line(lines, matrix, x2, y1, z2, x1, y1, z2, r, g, b, a);
        line(lines, matrix, x1, y1, z2, x1, y1, z1, r, g, b, a);
        line(lines, matrix, x1, y2, z1, x2, y2, z1, r, g, b, a);
        line(lines, matrix, x2, y2, z1, x2, y2, z2, r, g, b, a);
        line(lines, matrix, x2, y2, z2, x1, y2, z2, r, g, b, a);
        line(lines, matrix, x1, y2, z2, x1, y2, z1, r, g, b, a);
        line(lines, matrix, x1, y1, z1, x1, y2, z1, r, g, b, a);
        line(lines, matrix, x2, y1, z1, x2, y2, z1, r, g, b, a);
        line(lines, matrix, x2, y1, z2, x2, y2, z2, r, g, b, a);
        line(lines, matrix, x1, y1, z2, x1, y2, z2, r, g, b, a);
    }

    private static void line(VertexConsumer lines, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2,
                             float z2, float r, float g, float b, float a) {
        // Colours go through the float form, as the reference's do, for the same bytes.
        lines.addVertex(matrix, x1, y1, z1).setColor(r, g, b, a);
        lines.addVertex(matrix, x2, y2, z2).setColor(r, g, b, a);
    }

    private int colorOf(float distNorm, float angNorm, float time) {
        if (rainbow.get()) {
            float hue = (time * 0.18f + distNorm * 0.22f + angNorm * 0.35f) % 1.0f;
            return Color.HSBtoRGB(hue, 0.85f, 1.0f);
        }
        float mul = Mth.clamp(0.75f + 0.25f * (1.0f - distNorm), 0.0f, 2.0f);
        int base = color.get();
        int r = Mth.clamp((int) ((base >> 16 & 0xFF) * mul), 0, 255);
        int g = Mth.clamp((int) ((base >> 8 & 0xFF) * mul), 0, 255);
        int b = Mth.clamp((int) ((base & 0xFF) * mul), 0, 255);
        return r << 16 | g << 8 | b;
    }

    static int mixWhite(int color, float k) {
        k = Mth.clamp(k, 0.0f, 1.0f);
        int r = (int) Mth.lerp(k, (float) (color >> 16 & 0xFF), 255.0f);
        int g = (int) Mth.lerp(k, (float) (color >> 8 & 0xFF), 255.0f);
        int b = (int) Mth.lerp(k, (float) (color & 0xFF), 255.0f);
        return r << 16 | g << 8 | b;
    }

    private static float band(float dist, float center, float halfWidth, float softness) {
        float d = Math.abs(dist - center);
        float inner = Math.max(0.0f, halfWidth);
        float outer = inner + Math.max(0.0001f, softness);
        if (d >= outer) {
            return 0.0f;
        }
        if (d <= inner) {
            return 1.0f;
        }
        return smoothStep(1.0f - (d - inner) / (outer - inner));
    }

    static float smoothStep(float t) {
        t = Mth.clamp(t, 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    static float easeOutExpo(float t) {
        return t >= 1.0f ? 1.0f : 1.0f - (float) Math.pow(2.0, -10.0 * t);
    }

    /** The reference's per-sector noise (a SplitMix64 finaliser), 0..1. */
    private static float sectorNoise(int sector, long seed) {
        long h = seed ^ sector * 0x9E3779B97F4A7C15L;
        h ^= h >>> 30;
        h *= 0xBF58476D1CE4E5B9L;
        h ^= h >>> 27;
        h *= 0x94D049BB133111EBL;
        h ^= h >>> 31;
        return (h >>> 40 & 0xFFFFFF) / (float) 0xFFFFFF;
    }
}
