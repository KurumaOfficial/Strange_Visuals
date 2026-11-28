package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * The fifth style's kill effects (ADR-0222): where something the player hurt in the last 4.5 s
 * dies, a light in the client's accent - a forked bolt rising from the spot (lightning), a bolt
 * from the sky with thunder (storm), two strands of light winding fifteen blocks up (spiral), a
 * sphere of glowing points flying apart (burst), a ring of light spreading on the ground
 * (shockwave) or souls rising and swaying (ascension).
 *
 * <p>Formulas, constants and timings are the reference's, written anew; the bolts' shapes are
 * worked out once from their seed instead of every frame, which gives the same shapes.
 */
final class Style5KillEffect {

    enum Mode { LIGHTNING, STORM, SPIRAL, BURST, SHOCKWAVE, ASCENSION }

    static final long DAMAGE_MILLIS = 4_500L;
    static final double MAX_DISTANCE_SQUARED = 110.0 * 110.0;
    static final float BURST_RADIUS = 1.65f;
    static final float BURST_SIZE = 0.85f;
    static final int BURST_PARTICLES = 48;
    static final float BURST_TICKS = 18.0f;
    static final float SPIRAL_HEIGHT = 15.0f;
    static final float SPIRAL_RADIUS = 0.1f;
    static final float SPIRAL_SIZE = 0.96f;
    static final int SPIRAL_SEGMENTS = 107;
    static final float SPIRAL_TICKS = 53.0f;
    static final float SPIRAL_TURNS = 3.5f;
    static final float SHOCK_TICKS = 16.0f;
    static final float ASCEND_TICKS = 34.0f;
    static final int SOULS = 9;
    static final int BOLT_TICKS = 8;
    static final float BOLT_HEIGHT = 9.0f;
    static final int BOLT_SEGMENTS = 9;
    static final int STORM_TICKS = 16;
    static final float STORM_HEIGHT = 120.0f;
    private static final int RING_POINTS = 30;

    /** A bolt's channel and branches, camera-independent. */
    record Bolt(double[] points, double[] branches) {
    }

    /** One effect under way. */
    static final class Effect {
        final Mode mode;
        final long start;
        final double x;
        final double y;
        final double z;
        final long seed;
        final float baseAngle;
        final Bolt bolt;

        Effect(Mode mode, long start, double x, double y, double z, long seed, float baseAngle, Bolt bolt) {
            this.mode = mode;
            this.start = start;
            this.x = x;
            this.y = y;
            this.z = z;
            this.seed = seed;
            this.baseAngle = baseAngle;
            this.bolt = bolt;
        }

        /** Ticks the effect lasts. */
        float duration() {
            return switch (mode) {
                case LIGHTNING -> BOLT_TICKS;
                case STORM -> STORM_TICKS;
                case SPIRAL -> SPIRAL_TICKS;
                case BURST -> BURST_TICKS;
                case SHOCKWAVE -> SHOCK_TICKS;
                case ASCENSION -> ASCEND_TICKS;
            };
        }
    }

    private static final class Tracked {
        long lastDamage;
        double x;
        double y;
        double z;
        DamageSource source;
    }

    private final Map<LivingEntity, Tracked> tracked = new IdentityHashMap<>();
    private final List<Effect> effects = new ArrayList<>();
    private final Matrix4f billboard = new Matrix4f();
    private ClientLevel level;

    void clear() {
        tracked.clear();
        effects.clear();
        level = null;
    }

    boolean isEmpty() {
        return effects.isEmpty();
    }

    /** The player struck {@code entity}. */
    void hit(Entity entity) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (entity instanceof LivingEntity living && living != player) {
            track(living, System.currentTimeMillis());
        }
    }

    private Tracked track(LivingEntity living, long now) {
        Tracked target = tracked.computeIfAbsent(living, key -> new Tracked());
        target.lastDamage = now;
        target.x = living.getX();
        target.y = living.getY();
        target.z = living.getZ();
        return target;
    }

    /** Whether the game says the damage came from {@code player} or a projectile of theirs. */
    static boolean byPlayer(DamageSource source, Player player) {
        if (source == null) {
            return false;
        }
        if (source.getEntity() == player || source.getDirectEntity() == player) {
            return true;
        }
        return source.getDirectEntity() instanceof Projectile projectile && projectile.getOwner() instanceof Player owner
            && owner.getUUID().equals(player.getUUID());
    }

    void tick(Minecraft minecraft, Mode mode) {
        LocalPlayer player = minecraft.player;
        ClientLevel world = minecraft.level;
        if (player == null || world == null) {
            clear();
            return;
        }
        if (world != level) {
            clear();
            level = world;
        }
        long time = world.getGameTime();
        effects.removeIf(effect -> time - effect.start > effect.duration() + (effect.bolt != null ? 1 : 2));
        long now = System.currentTimeMillis();
        // A new damage the game puts down to the player stands for the reference's damage packet.
        for (Entity entity : world.entitiesForRendering()) {
            if (entity instanceof LivingEntity living && living != player && living.isAlive()) {
                DamageSource source = living.getLastDamageSource();
                Tracked known = tracked.get(living);
                if (byPlayer(source, player) && (known == null || known.source != source)) {
                    track(living, now).source = source;
                }
            }
        }
        tracked.entrySet().removeIf(entry -> settle(entry.getKey(), entry.getValue(), world, now, mode));
    }

    /**
     * Follows one wounded target; true when it should be forgotten - its time ran out, it left the
     * client without dying in sight (out of range, logged out, unloaded), or it died and its
     * effect was started.
     */
    private boolean settle(LivingEntity living, Tracked target, ClientLevel world, long now, Mode mode) {
        if (now - target.lastDamage > DAMAGE_MILLIS || living.level() != world || living.isRemoved()) {
            return true;
        }
        if (!living.isAlive() || living.getHealth() <= 0.0f) {
            spawn(world, mode, target.x, target.y, target.z);
            return true;
        }
        target.x = living.getX();
        target.y = living.getY();
        target.z = living.getZ();
        return false;
    }

    /** Starts {@code mode}'s effect at the spot, as the reference seeds it. */
    void spawn(ClientLevel world, Mode mode, double x, double y, double z) {
        long time = world.getGameTime();
        switch (mode) {
            case LIGHTNING -> effects.add(new Effect(mode, time, x, y, z, 0L, 0.0f,
                groundBolt(new Random(seed(x, z, 21, time)), x, y, z)));
            case STORM -> {
                effects.add(new Effect(mode, time, x, y, z, 0L, 0.0f, skyStrike(new Random(seed(x, z, 23, time)), x, y, z)));
                world.playLocalSound(x, y, z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1.0f, 1.0f, false);
            }
            case SPIRAL -> effects.add(new Effect(mode, time, x, y, z, 0L,
                (float) (ThreadLocalRandom.current().nextDouble() * Math.PI * 2.0), null));
            case BURST, SHOCKWAVE, ASCENSION -> effects.add(new Effect(mode, time, x, y, z, seed(x, z, 19, time), 0.0f, null));
        }
    }

    static long seed(double x, double z, int turn, long time) {
        return Double.doubleToLongBits(x) ^ Long.rotateLeft(Double.doubleToLongBits(z), turn) ^ time;
    }

    // Bolts: the reference draws its broken line again from the same seed every frame.

    /** A random offset in {@code (-width / 2, width / 2)}. */
    private static double scatter(Random random, double width) {
        return (random.nextDouble() - 0.5) * width;
    }

    /** A bolt rising 9 to 13 blocks from the spot in nine jittered steps, the top one less spread. */
    static Bolt groundBolt(Random random, double x, double y, double z) {
        double height = BOLT_HEIGHT + random.nextFloat() * 4.0f;
        List<Vec3> chain = new ArrayList<>(BOLT_SEGMENTS + 1);
        chain.add(new Vec3(x, y, z));
        for (int step = 1; step <= BOLT_SEGMENTS; step++) {
            double width = step == BOLT_SEGMENTS ? 0.44 : 1.1;
            double offsetX = scatter(random, width);
            double offsetZ = scatter(random, width);
            chain.add(new Vec3(x + offsetX, y + height * step / BOLT_SEGMENTS, z + offsetZ));
        }
        return bolt(random, chain, 2);
    }

    /** A bolt from 120 blocks up down to the spot in steps of 6 to 16 blocks with a little drift. */
    static Bolt skyStrike(Random random, double x, double y, double z) {
        Vec3 ground = new Vec3(x, y, z);
        Vec3 here = ground.add(0.0, STORM_HEIGHT, 0.0);
        List<Vec3> chain = new ArrayList<>(List.of(here));
        do {
            double driftX = scatter(random, 0.8);
            double fall = 6.0 + random.nextDouble() * 10.0;
            double driftZ = scatter(random, 0.8);
            here = here.add(driftX, -fall, driftZ);
            chain.add(here.y > y ? here : ground);
            here = chain.get(chain.size() - 1);
        } while (here.y > y);
        return bolt(random, chain, 5);
    }

    /** The channel as a flat array, then {@code count} short branches off its middle points. */
    private static Bolt bolt(Random random, List<Vec3> points, int count) {
        List<Vec3> ends = new ArrayList<>();
        int middle = Math.max(1, points.size() - 2);
        for (int branch = 0; branch < count; branch++) {
            Vec3 root = points.get(1 + random.nextInt(middle));
            double sideX = random.nextDouble() - 0.5;
            double down = -0.15 - random.nextDouble() * 0.35;
            double sideZ = random.nextDouble() - 0.5;
            Vec3 heading = new Vec3(sideX, down, sideZ);
            if (heading.lengthSqr() >= 1e-6) {
                ends.add(root);
                ends.add(root.add(heading.normalize().scale(1.2 + random.nextDouble() * 1.6)));
            }
        }
        return new Bolt(flatten(points), flatten(ends));
    }

    private static double[] flatten(List<Vec3> points) {
        double[] flat = new double[points.size() * 3];
        int at = 0;
        for (Vec3 point : points) {
            flat[at++] = point.x;
            flat[at++] = point.y;
            flat[at++] = point.z;
        }
        return flat;
    }

    /** A bolt's brightness at {@code age} ticks of {@code duration}: flickering, then dying away. */
    static float boltFade(float age, float duration) {
        float dying = 1.0f - window((age / duration - 0.35f) / 0.65f);
        float flicker = 0.55f + 0.45f * (float) Math.sin(age * 7.3);
        float shown = age < 1.5f ? Math.max(dying * flicker, 0.9f) : dying * flicker;
        return Mth.clamp(shown, 0.0f, 1.0f);
    }

    void render(WorldRender.Context context, Camera camera, int accent) {
        ClientLevel world = Minecraft.getInstance().level;
        LocalPlayer player = Minecraft.getInstance().player;
        if (world == null || player == null || effects.isEmpty()) {
            return;
        }
        float partial = context.partialTick();
        long time = world.getGameTime();
        int rgb = accent & 0xFFFFFF;
        Vec3 eye = context.camera();
        Vec3 feet = player.position();
        RenderType sprites = Style5TargetEsp.GLOW.type(WorldPipelines.Blend.ADD, true);
        for (Effect effect : effects) {
            float age = (float) (time - effect.start) + partial;
            if (age >= effect.duration() || feet.distanceToSqr(effect.x, effect.y, effect.z) > MAX_DISTANCE_SQUARED) {
                continue;
            }
            if (effect.bolt != null) {
                bolt(context, effect, age, rgb, eye);
                continue;
            }
            if (sprites == null) {
                continue;
            }
            // Asked for each time: a bolt's coloured quads may have come in between.
            VertexConsumer glow = context.buffers().getBuffer(sprites);
            switch (effect.mode) {
                case SPIRAL -> spiral(context, camera, glow, effect, age, rgb, eye);
                case BURST -> burst(context, camera, glow, effect, age, rgb, eye);
                case SHOCKWAVE -> shockwave(context, glow, effect, age, rgb, eye);
                case ASCENSION -> ascension(context, camera, glow, effect, age, rgb, eye);
                default -> {
                }
            }
        }
    }

    private void bolt(WorldRender.Context context, Effect effect, float age, int rgb, Vec3 eye) {
        float fade = boltFade(age, effect.duration());
        if (fade <= 0.02f) {
            return;
        }
        boolean sky = effect.mode == Mode.STORM;
        int core = Mth.clamp((int) (fade * 255.0f), 0, 255) << 24 | 0xFFFFFF;
        int glow = Mth.clamp((int) (fade * 120.0f), 0, 255) << 24 | rgb;
        int halo = Mth.clamp((int) (fade * 45.0f), 0, 255) << 24 | rgb;
        VertexConsumer out = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        Matrix4f pose = context.pose().last().pose();
        double[] p = effect.bolt.points();
        for (int i = 0; i + 5 < p.length; i += 3) {
            if (sky) {
                segment(out, pose, eye, p, i, p, i + 3, 0.6f, halo);
            }
            segment(out, pose, eye, p, i, p, i + 3, 0.26f, glow);
            segment(out, pose, eye, p, i, p, i + 3, 0.075f, core);
        }
        double[] b = effect.bolt.branches();
        for (int i = 0; i + 5 < b.length; i += 6) {
            segment(out, pose, eye, b, i, b, i + 3, 0.15f, glow);
            segment(out, pose, eye, b, i, b, i + 3, 0.05f, core);
        }
    }

    /** A strip from one point to another, as wide as {@code 2 halfWidth}, turned toward the camera. */
    private static void segment(VertexConsumer out, Matrix4f pose, Vec3 eye, double[] from, int a, double[] to, int b,
                                float halfWidth, int color) {
        double ax = from[a];
        double ay = from[a + 1];
        double az = from[a + 2];
        double dx = to[b] - ax;
        double dy = to[b + 1] - ay;
        double dz = to[b + 2] - az;
        if (dx * dx + dy * dy + dz * dz < 1e-9) {
            return;
        }
        double cx = eye.x - (ax + to[b]) * 0.5;
        double cy = eye.y - (ay + to[b + 1]) * 0.5;
        double cz = eye.z - (az + to[b + 2]) * 0.5;
        double px = dy * cz - dz * cy;
        double py = dz * cx - dx * cz;
        double pz = dx * cy - dy * cx;
        double length = px * px + py * py + pz * pz;
        if (length < 1e-9) {
            return;
        }
        length = Math.sqrt(length);
        px = px / length * halfWidth;
        py = py / length * halfWidth;
        pz = pz / length * halfWidth;
        double bx = to[b] - eye.x;
        double by = to[b + 1] - eye.y;
        double bz = to[b + 2] - eye.z;
        ax -= eye.x;
        ay -= eye.y;
        az -= eye.z;
        out.addVertex(pose, (float) (ax + px), (float) (ay + py), (float) (az + pz)).setColor(color);
        out.addVertex(pose, (float) (bx + px), (float) (by + py), (float) (bz + pz)).setColor(color);
        out.addVertex(pose, (float) (bx - px), (float) (by - py), (float) (bz - pz)).setColor(color);
        out.addVertex(pose, (float) (ax - px), (float) (ay - py), (float) (az - pz)).setColor(color);
    }

    // Spiral.

    private void spiral(WorldRender.Context context, Camera camera, VertexConsumer out, Effect effect, float age, int rgb,
                        Vec3 eye) {
        float progress = age / SPIRAL_TICKS;
        float appear = window(progress / 0.08f);
        float fade = envelope(progress, 0.08f, 0.7f, 0.3f);
        float build = window(progress / 0.35f);
        float spin = age * 0.28f * (0.2f + 0.8f * build);
        float head = Math.min(build, 1.0f);
        if (build >= 0.999f) {
            head = 1.0f;
        }
        float scale = 0.85f + 0.15f * appear;
        strand(context, camera, out, effect, eye, spin, SPIRAL_RADIUS, SPIRAL_SIZE * scale, fade, rgb, 0.0f, head);
        strand(context, camera, out, effect, eye, -0.85f * spin, 0.92f * SPIRAL_RADIUS, 0.95f * SPIRAL_SIZE * scale, fade, rgb,
            (float) Math.PI, head);
    }

    private final float[] sprite = new float[5];

    /**
     * Point {@code i} of a strand relative to the spot into {@code out} (x, y, z, size, alpha 0 to
     * 255), or {@code false} when it is too faint.
     */
    static boolean strandPoint(int i, float baseAngle, float spin, float radius, float size, float fade, float phase,
                               float head, float[] out) {
        float along = (float) i / (SPIRAL_SEGMENTS - 1);
        float wave = Mth.sin(along * (float) Math.PI);
        float tail = head < 0.999f ? 1.0f - window((along - head) / 0.06f) : 1.0f;
        int a = alphaByte(fade * tail * (0.35f + 0.65f * wave));
        if (a <= 3) {
            return false;
        }
        double turn = baseAngle + phase + spin + along * SPIRAL_TURNS * (Math.PI * 2.0);
        double reach = radius * (0.35f + (1.0f - along) * 0.65f);
        out[0] = (float) (Math.cos(turn) * reach);
        out[1] = along * SPIRAL_HEIGHT;
        out[2] = (float) (Math.sin(turn) * reach);
        out[3] = Math.max(0.04f, size * (0.75f + wave * 0.35f));
        out[4] = a;
        return true;
    }

    private void strand(WorldRender.Context context, Camera camera, VertexConsumer out, Effect effect, Vec3 eye, float spin,
                        float radius, float size, float fade, int rgb, float phase, float head) {
        if (size <= 0.0f) {
            return;
        }
        for (int i = 0; i < SPIRAL_SEGMENTS; i++) {
            if (strandPoint(i, effect.baseAngle, spin, radius, size, fade, phase, head, sprite)) {
                face(context, camera, effect.x + sprite[0] - eye.x, effect.y + sprite[1] - eye.y, effect.z + sprite[2] - eye.z,
                    sprite[3]);
                quad(out, (int) sprite[4] << 24 | rgb);
            }
        }
    }

    // Burst, shockwave, ascension.

    private static final long[] MIXERS = {0xff51afd7ed558ccdL, 0xc4ceb9fe1a85ec53L};
    private static final long[] LANES = {0L, 0xD1B54A32D192ED03L, 0x94D049BB133111EBL};
    private static final long STRIDE = 0x9E3779B97F4A7C15L;

    /** The reference's 64-bit mix, its low 24 bits as a number from 0 to 1. */
    static float unit(long x) {
        long mixed = x;
        for (long multiplier : MIXERS) {
            mixed = (mixed ^ mixed >>> 33) * multiplier;
        }
        mixed ^= mixed >>> 33;
        return (mixed & 0xFFFFFFL) / (float) 0x1000000;
    }

    /** Number {@code lane} (0 to 2) of the three that point {@code i} of a seed draws. */
    private static float draw(long seed, int i, int lane) {
        return unit(seed + i * STRIDE ^ LANES[lane]);
    }

    /** A colour channel from 0 to 1 as 0 to 255. */
    private static int alphaByte(float value) {
        return Mth.clamp((int) (Mth.clamp(value, 0.0f, 1.0f) * 255.0f), 0, 255);
    }

    /** 0 to 1 along the quintic curve while {@code x} goes from 0 to 1. */
    private static float window(float x) {
        return smootherStep(x);
    }

    /** Rises by {@code inEnd} of the effect's life and falls away over {@code outLen} from {@code outStart}. */
    private static float envelope(float progress, float inEnd, float outStart, float outLen) {
        return window(progress / inEnd) * (1.0f - window((progress - outStart) / outLen));
    }

    /** Burst point {@code i} relative to the spot into {@code out} (x, y, z, size, alpha), or {@code false}. */
    static boolean burstPoint(long seed, int i, float radius, float size, float fade, float[] out) {
        float u = draw(seed, i, 0);
        float v = draw(seed, i, 1);
        float w = draw(seed, i, 2);
        int a = alphaByte(fade * (0.55f + 0.45f * w));
        if (a <= 3) {
            return false;
        }
        float reach = radius * (0.75f + 0.5f * w);
        float height = 1.0f - 2.0f * v;
        float flat = Mth.sqrt(Math.max(0.0f, 1.0f - height * height));
        float turn = u * Mth.TWO_PI;
        out[0] = Mth.cos(turn) * flat * reach;
        out[1] = (height * 0.85f + 0.15f) * reach;
        out[2] = Mth.sin(turn) * flat * reach;
        out[3] = Math.max(0.04f, size * (0.65f + 0.55f * w));
        out[4] = a;
        return true;
    }

    private void burst(WorldRender.Context context, Camera camera, VertexConsumer out, Effect effect, float age, int rgb,
                       Vec3 eye) {
        float progress = age / BURST_TICKS;
        float fade = envelope(progress, 0.12f, 0.55f, 0.45f);
        if (fade <= 0.001f) {
            return;
        }
        float radius = BURST_RADIUS * (0.3f + 0.7f * window(progress / 0.55f));
        float size = Math.max(0.05f, BURST_SIZE * (1.25f - 0.35f * progress));
        for (int i = 0; i < BURST_PARTICLES; i++) {
            if (burstPoint(effect.seed, i, radius, size, fade, sprite)) {
                face(context, camera, effect.x + sprite[0] - eye.x, effect.y + sprite[1] - eye.y, effect.z + sprite[2] - eye.z,
                    sprite[3]);
                quad(out, (int) sprite[4] << 24 | rgb);
            }
        }
    }

    private void shockwave(WorldRender.Context context, VertexConsumer out, Effect effect, float age, int rgb, Vec3 eye) {
        float progress = age / SHOCK_TICKS;
        float fade = window(progress / 0.12f) * (1.0f - window(progress));
        float size = 0.72f * (1.05f - 0.55f * progress);
        int alpha = alphaByte(fade * 0.85f);
        if (fade <= 0.003f || size <= 0.0f || alpha <= 3) {
            return;
        }
        float radius = 3.2f * window(progress);
        Matrix4f pose = context.pose().last().pose();
        float y = (float) (effect.y + 0.06 - eye.y);
        for (int i = 0; i < RING_POINTS; i++) {
            double angle = Math.PI * 2.0 * i / RING_POINTS;
            flat(out, pose, (float) (effect.x + Math.cos(angle) * radius - eye.x), y,
                (float) (effect.z + Math.sin(angle) * radius - eye.z), size / 2.0f, alpha << 24 | rgb);
        }
    }

    /** A square lying flat, facing up, centred on the point. */
    private static void flat(VertexConsumer out, Matrix4f pose, float x, float y, float z, float half, int color) {
        float[][] corners = {{-1, -1, 0, 0}, {-1, 1, 0, 1}, {1, 1, 1, 1}, {1, -1, 1, 0}};
        for (float[] corner : corners) {
            out.addVertex(pose, x + corner[0] * half, y, z + corner[1] * half).setUv(corner[2], corner[3]).setColor(color);
        }
    }

    /** Soul {@code i} relative to the spot into {@code out} (x, y, z, size, alpha), or {@code false}. */
    static boolean soul(long seed, int i, float progress, float fade, float[] out) {
        float u = draw(seed, i, 0);
        float v = draw(seed, i, 1);
        float w = draw(seed, i, 2);
        int a = alphaByte(fade * (0.55f + 0.45f * w));
        if (a <= 3) {
            return false;
        }
        double turn = u * Mth.TWO_PI;
        double reach = 0.2f + v * 0.55f;
        out[0] = (float) (Math.cos(turn) * reach + Mth.sin(progress * 9.0f + u * 12.0f) * 0.14f);
        out[1] = progress * (2.1f + w * 1.0f) + 0.1f;
        out[2] = (float) (Math.sin(turn) * reach);
        out[3] = 0.42f * (0.7f + 0.5f * v);
        out[4] = a;
        return true;
    }

    private void ascension(WorldRender.Context context, Camera camera, VertexConsumer out, Effect effect, float age, int rgb,
                           Vec3 eye) {
        float progress = age / ASCEND_TICKS;
        float fade = envelope(progress, 0.12f, 0.6f, 0.4f);
        if (fade <= 0.003f) {
            return;
        }
        for (int i = 0; i < SOULS; i++) {
            if (soul(effect.seed, i, progress, fade, sprite)) {
                face(context, camera, effect.x + sprite[0] - eye.x, effect.y + sprite[1] - eye.y, effect.z + sprite[2] - eye.z,
                    sprite[3]);
                quad(out, (int) sprite[4] << 24 | rgb);
            }
        }
    }

    // Shared.

    static float smootherStep(float x) {
        float t = Mth.clamp(x, 0.0f, 1.0f);
        return t * t * t * (10.0f + t * (6.0f * t - 15.0f));
    }

    private void face(WorldRender.Context context, Camera camera, double x, double y, double z, float size) {
        billboard.set(context.pose().last().pose()).translate((float) x, (float) y, (float) z).rotate(camera.rotation())
            .scale(size);
    }

    private void quad(VertexConsumer out, int color) {
        out.addVertex(billboard, -0.5f, 0.5f, 0.0f).setUv(0.0f, 0.0f).setColor(color);
        out.addVertex(billboard, -0.5f, -0.5f, 0.0f).setUv(0.0f, 1.0f).setColor(color);
        out.addVertex(billboard, 0.5f, -0.5f, 0.0f).setUv(1.0f, 1.0f).setColor(color);
        out.addVertex(billboard, 0.5f, 0.5f, 0.0f).setUv(1.0f, 0.0f).setColor(color);
    }
}
