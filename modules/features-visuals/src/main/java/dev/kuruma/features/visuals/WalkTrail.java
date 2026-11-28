package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

/**
 * The sixth style's Trails (ADR-0100) inside Trails: behind the player, a band from the feet to the
 * head through the last few ticks' positions, its feet and head edges drawn as glowing lines, fading
 * from the newest point back; and particles from the feet or along the body while moving. Only for
 * the local player, and in first person only if wanted.
 */
final class WalkTrail {

    /** What walking leaves. */
    enum Mode { TRAIL, PARTICLES, TRAIL_AND_PARTICLES }

    /** Where the particles start. */
    enum Spread { FEET, BODY }

    /** The band as one piece, in dashes, fading by time, or the ribbons (ADR-0242). */
    enum Shape { SOLID, DASHED, FADING, RIBBONS, ECHO }

    /** Width of the band's edge lines. */
    static final float EDGE_WIDTH = 2.0f;

    private final BooleanSupplier active;
    private final IntSupplier accent;
    private final EnumSetting<Mode> mode;
    private final BooleanSetting firstPerson;
    private final EnumSetting<Shape> shape;
    private final FloatSetting length;
    private final FloatSetting fadeTime;
    private final FloatSetting echoDuration;
    private final FloatSetting echoInterval;
    private final TrailEchoes echoes = new TrailEchoes();
    private final FloatSetting ribbonDuration;
    private final FloatSetting ribbonSize;
    private final FloatSetting ribbonGlow;
    private final BooleanSetting trailClient;
    private final ColorSetting trailColor;
    private final EnumSetting<Spread> spread;
    private final EnumSetting<TexturedParticles.Texture> texture;
    private final EnumSetting<TexturedParticles.Motion> motion;
    private final BooleanSetting gradient;
    private final ColorSetting endColor;
    private final FloatSetting count;
    private final FloatSetting size;
    private final FloatSetting lifetime;
    private final FloatSetting force;
    private final BooleanSetting particleClient;
    private final ColorSetting particleColor;
    private final ArrayDeque<double[]> points = new ArrayDeque<>();
    private final TrailRibbons ribbons = new TrailRibbons();
    private final TexturedParticles particles = new TexturedParticles();
    private final TexturedParticles.Spawn spawn = new TexturedParticles.Spawn();
    private double[] corners = new double[0];
    private int[] colors = new int[0];
    private long[] ticksOf = new long[0];
    private double[] ageOf = new double[0];
    private long ticks;
    private boolean placed;
    private ClientLevel level;
    private LocalPlayer owner;
    private double lastX;
    private double lastY;
    private double lastZ;

    WalkTrail(Settings settings, BooleanSupplier active, IntSupplier accent) {
        this.active = active;
        this.accent = accent;
        GroupSetting group = settings.when(active).group("style6");
        Settings scope = settings.in(group);
        mode = scope.enumValue("style6mode", Mode.class, Mode.TRAIL);
        firstPerson = scope.bool("style6firstperson", false);
        Settings trail = scope.when(this::trail);
        shape = trail.enumValue("style6trailtype", Shape.class, Shape.SOLID);
        length = trail.when(() -> shape.value() == Shape.SOLID || shape.value() == Shape.DASHED)
            .steppedFloat("style6length", 8, 2, 16, 1);
        echoDuration = trail.when(() -> shape.value() == Shape.ECHO).steppedFloat("style6echoduration", 1.6f, 0.5f, 4.0f, 0.1f);
        echoInterval = trail.when(() -> shape.value() == Shape.ECHO).steppedFloat("style6echointerval", 0.35f, 0.1f, 1.5f, 0.05f);
        fadeTime = trail.when(() -> shape.value() == Shape.FADING).steppedFloat("style6fadetime", 1.2f, 0.3f, 3.0f, 0.1f);
        Settings ribbonsOnly = trail.when(() -> shape.value() == Shape.RIBBONS);
        ribbonDuration = ribbonsOnly.steppedFloat("style6ribbonduration", 0.7f, 0.3f, 1.5f, 0.05f);
        ribbonSize = ribbonsOnly.steppedFloat("style6ribbonsize", 0.35f, 0.1f, 1.2f, 0.05f);
        ribbonGlow = ribbonsOnly.steppedFloat("style6ribbonglow", 40.0f, 0.0f, 100.0f, 5.0f);
        shape.addListener(ignored -> {
            points.clear();
            ribbons.clear();
        });
        trailClient = trail.bool("style6clientcolor", true);
        trailColor = trail.when(() -> !trailClient.get()).color("style6color", 0xFF00FF88);
        Settings dust = scope.when(this::dust);
        spread = dust.enumValue("style6particlemode", Spread.class, Spread.FEET);
        texture = dust.enumValue("style6particletexture", TexturedParticles.Texture.class, TexturedParticles.Texture.FLARE);
        motion = dust.enumValue("style6particlemotion", TexturedParticles.Motion.class, TexturedParticles.Motion.NO_COLLISION);
        gradient = dust.bool("style6particlegradient", true);
        endColor = dust.when(gradient::get).color("style6particleendcolor", 0xFFFF0088);
        count = dust.steppedFloat("style6particlecount", 4, 1, 20, 1);
        size = dust.steppedFloat("style6particlesize", 0.3f, 0.1f, 0.75f, 0.05f);
        lifetime = dust.steppedFloat("style6particlelifetime", 20, 10, 50, 5);
        force = dust.steppedFloat("style6particlespread", 0.3f, 0.15f, 0.35f, 0.01f);
        particleClient = dust.bool("style6particleclientcolor", true);
        particleColor = dust.when(() -> !particleClient.get()).color("style6particlecolor", 0xFF00FF88);
    }

    private boolean trail() {
        return mode.value() != Mode.PARTICLES;
    }

    private boolean dust() {
        return mode.value() != Mode.TRAIL;
    }

    private boolean shown(Minecraft minecraft) {
        return !minecraft.options.getCameraType().isFirstPerson() || firstPerson.get();
    }

    /** The opacity of point {@code index} of {@code last + 1}: full for the newest, fading back by the partial tick. */
    static int alphaAt(int index, int last, float partial, int alpha) {
        if (index == last) {
            return alpha;
        }
        float span = Math.max(1, last - 1);
        return (int) (alpha * Math.clamp((index - partial) / span, 0.0f, 1.0f));
    }

    void tick(Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (!active.getAsBoolean() || player == null || minecraft.level == null) {
            clear();
            return;
        }
        if (level != minecraft.level || owner != player) {
            clear();
            level = minecraft.level;
            owner = player;
        }
        boolean trailVisible = trail() && shown(minecraft) && !player.isSpectator();
        if (!trailVisible || shape.value() != Shape.RIBBONS) {
            ribbons.clear();
        }
        if (shape.value() != Shape.ECHO) {
            echoes.clear();
        }
        if (trailVisible && shape.value() == Shape.ECHO) {
            echoes.capture(player, echoInterval.get(), System.nanoTime());
        }
        boolean band = trailVisible && shape.value() != Shape.RIBBONS && shape.value() != Shape.ECHO;
        if (band) {
            ticks++;
            double seconds = System.nanoTime() / 1.0e9;
            if (shape.value() == Shape.FADING) {
                boolean moved = points.isEmpty() || distanceSquared(points.peekLast(), player) > 1.0e-4;
                if (moved) {
                    points.addLast(new double[] {player.getX(), player.getY(), player.getZ(), player.getBbHeight(), ticks,
                        seconds});
                }
                while (!points.isEmpty() && seconds - points.peekFirst()[5] > fadeTime.get()) {
                    points.pollFirst();
                }
            } else {
                points.addLast(new double[] {player.getX(), player.getY(), player.getZ(), player.getBbHeight(), ticks,
                    seconds});
                while (points.size() > Math.round(length.get())) {
                    points.pollFirst();
                }
            }
        } else {
            points.clear();
        }
        if (EffectLimits.of(overrides).particles(1) == 0) {
            particles.clear();
        } else {
            particles.tick(minecraft.level, player);
            if (dust() && shown(minecraft)) {
                walk(player, overrides);
            }
        }
    }

    private static double distanceSquared(double[] point, LocalPlayer player) {
        double dx = point[0] - player.getX();
        double dy = point[1] - player.getY();
        double dz = point[2] - player.getZ();
        return dx * dx + dy * dy + dz * dz;
    }

    /** Whether the band between the points of ticks {@code tick} and the next is drawn: two ticks on, two off. */
    static boolean dash(long tick) {
        return (tick >> 1 & 1L) == 0L;
    }

    /** The opacity of a point {@code age} seconds old among those that live {@code life}: eased out, never negative. */
    static float fadeAlpha(double age, float life) {
        float left = Math.clamp(1.0f - (float) (age / life), 0.0f, 1.0f);
        return left * left;
    }

    private void walk(LocalPlayer player, Overrides overrides) {
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        if (!placed) {
            placed = true;
            lastX = x;
            lastY = y;
            lastZ = z;
            return;
        }
        double moved = Math.sqrt((x - lastX) * (x - lastX) + (y - lastY) * (y - lastY) + (z - lastZ) * (z - lastZ));
        lastX = x;
        lastY = y;
        lastZ = z;
        if (!(moved > 0.01)) {
            return;
        }
        int rgb = particleClient.get() ? accent.getAsInt() : particleColor.get();
        rgb = rgb >>> 24 == 0 ? rgb | 0xFF000000 : rgb;
        Vec3 at = player.getPosition(1.0f);
        if (spread.value() == Spread.FEET) {
            burst(at.x, at.y, at.z, 0.1, rgb, overrides);
        } else {
            double height = player.getBbHeight();
            for (int i = 0; i < 4; i++) {
                burst(at.x, at.y + i * height * 0.25, at.z, 0.08, rgb, overrides);
            }
        }
    }

    private void burst(double x, double y, double z, double box, int color, Overrides overrides) {
        int amount = EffectLimits.of(overrides).particles(Math.round(count.get()));
        int life = Math.round(lifetime.get());
        float base = size.get();
        double strength = force.get();
        int end = endColor.get();
        end = end >>> 24 == 0 ? end | 0xFF000000 : end;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < amount; i++) {
            double vx = random.nextDouble(-box, box);
            double vy = random.nextDouble(0.0, box);
            double vz = random.nextDouble(-box, box);
            double reach = Math.sqrt(vx * vx + vy * vy + vz * vz);
            if (reach > 0.0) {
                double scale = random.nextDouble(0.005, strength) / reach;
                vx *= scale;
                vy *= scale;
                vz *= scale;
            }
            spawn.lifetime = random.nextInt(life - 10, life + 10);
            spawn.size = base - 0.05f + random.nextFloat() * 0.1f;
            spawn.texture = texture.value();
            spawn.motion = motion.value();
            spawn.gravity = TexturedParticles.GRAVITY;
            spawn.scales(1.0f, 1.0f, 1.0f);
            spawn.at(x, y, z).velocity(vx, vy, vz);
            if (gradient.get()) {
                spawn.colors(color, end);
            } else {
                spawn.color(color);
            }
            particles.spawn(spawn);
        }
    }

    void render(WorldRender.Context context, boolean showSparks) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (!active.getAsBoolean() || player == null || owner != player || level != minecraft.level) {
            return;
        }
        var cameraView = minecraft.gameRenderer.getMainCamera();
        particles.render(context, cameraView);
        if (!trail() || !shown(minecraft) || player.isSpectator()) {
            ribbons.clear();
            return;
        }
        int color = trailClient.get() ? accent.getAsInt() : trailColor.get();
        if (shape.value() == Shape.ECHO) {
            echoes.render(context, echoDuration.get(), color);
            return;
        }
        if (shape.value() == Shape.RIBBONS) {
            ribbons.render(context, cameraView, player.getPosition(context.partialTick()), player.getBbHeight(),
                ribbonDuration.get(), ribbonSize.get(), ribbonGlow.get() / 100.0f, color, showSparks);
            return;
        }
        if (points.isEmpty()) {
            return;
        }
        float partial = context.partialTick();
        Vec3 camera = context.camera();
        int count = points.size() + 1;
        if (corners.length < count * 4) {
            corners = new double[count * 4];
            colors = new int[count];
        }
        if (ticksOf.length < count) {
            ticksOf = new long[count];
            ageOf = new double[count];
        }
        double nowSeconds = System.nanoTime() / 1.0e9;
        int i = 0;
        for (double[] point : points) {
            ticksOf[i] = (long) point[4];
            ageOf[i] = nowSeconds - point[5];
            corners[i * 4] = point[0] - camera.x;
            corners[i * 4 + 1] = point[1] - camera.y;
            corners[i * 4 + 2] = point[2] - camera.z;
            corners[i * 4 + 3] = point[3];
            i++;
        }
        Vec3 now = player.getPosition(partial);
        corners[i * 4] = now.x - camera.x;
        corners[i * 4 + 1] = now.y - camera.y;
        corners[i * 4 + 2] = now.z - camera.z;
        corners[i * 4 + 3] = player.getBbHeight();
        ticksOf[i] = ticks + 1;
        ageOf[i] = 0.0;
        int alpha = color >>> 24;
        int last = count - 1;
        boolean timed = shape.value() == Shape.FADING;
        boolean dashed = shape.value() == Shape.DASHED;
        for (int k = 0; k < count; k++) {
            int a = timed ? Math.round(alpha * fadeAlpha(ageOf[k], fadeTime.get())) : alphaAt(k, last, partial, alpha);
            colors[k] = Math.clamp(a, 0, 255) << 24 | color & 0xFFFFFF;
        }
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.HALO_LINES);
        for (int edge = 0; edge < 2; edge++) {
            for (int k = 0; k + 1 < count; k++) {
                if (dashed && !dash(ticksOf[k])) {
                    continue;
                }
                double y1 = corners[k * 4 + 1] + (edge == 1 ? corners[k * 4 + 3] : 0.0);
                double y2 = corners[(k + 1) * 4 + 1] + (edge == 1 ? corners[(k + 1) * 4 + 3] : 0.0);
                segment(lines, pose, corners[k * 4], y1, corners[k * 4 + 2], corners[(k + 1) * 4], y2,
                    corners[(k + 1) * 4 + 2], colors[k], colors[k + 1]);
            }
        }
        VertexConsumer band = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        for (int k = 0; k + 1 < count; k++) {
            if (dashed && !dash(ticksOf[k])) {
                continue;
            }
            float x1 = (float) corners[k * 4];
            float y1 = (float) corners[k * 4 + 1];
            float z1 = (float) corners[k * 4 + 2];
            float x2 = (float) corners[(k + 1) * 4];
            float y2 = (float) corners[(k + 1) * 4 + 1];
            float z2 = (float) corners[(k + 1) * 4 + 2];
            band.addVertex(pose, x1, y1, z1).setColor(colors[k]);
            band.addVertex(pose, x1, y1 + (float) corners[k * 4 + 3], z1).setColor(colors[k]);
            band.addVertex(pose, x2, y2 + (float) corners[(k + 1) * 4 + 3], z2).setColor(colors[k + 1]);
            band.addVertex(pose, x2, y2, z2).setColor(colors[k + 1]);
        }
    }

    private static void segment(VertexConsumer lines, PoseStack.Pose pose, double x1, double y1, double z1,
                                double x2, double y2, double z2, int from, int to) {
        float dx = (float) (x2 - x1);
        float dy = (float) (y2 - y1);
        float dz = (float) (z2 - z1);
        float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length < 1.0e-6f) {
            length = 1.0f;
        }
        lines.addVertex(pose, (float) x1, (float) y1, (float) z1).setColor(from)
            .setNormal(pose, dx / length, dy / length, dz / length).setLineWidth(EDGE_WIDTH);
        lines.addVertex(pose, (float) x2, (float) y2, (float) z2).setColor(to)
            .setNormal(pose, dx / length, dy / length, dz / length).setLineWidth(EDGE_WIDTH);
    }

    void clear() {
        points.clear();
        ribbons.clear();
        echoes.clear();
        particles.clear();
        ticks = 0;
        level = null;
        owner = null;
        placed = false;
    }
}
