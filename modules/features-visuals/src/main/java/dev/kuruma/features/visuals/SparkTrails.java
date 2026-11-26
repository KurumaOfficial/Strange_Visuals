package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The sixth style's star sparks (ADR-0126), used by World Particles'
 * stars: each spark drifts a tick at a time, jittering, and in its last 12 ticks speeds up or slows
 * down a little; it fades in over its first ticks and out over its last. Half of the sparks, chosen
 * at birth, leave a streak: a glowing line through their last four positions to where they are,
 * brightening toward the head. A sparkling spark sheds three small sparks every tick instead of a
 * streak of its own.
 *
 * <p>The reference also builds a glowing flare for every spark but never draws it (its renderer
 * draws flares only for another kind of particle, of which there is none), so only the streaks show;
 * so it is here. At most 4000 sparks live at once; more are not born.
 */
final class SparkTrails {

    static final int CAPACITY = 4000;
    static final int TRAIL = 4;

    /** One spark. Positions are in the world. */
    static final class Spark {
        final Vector3f position = new Vector3f();
        final Vector3f previous = new Vector3f();
        final Vector3f velocity = new Vector3f();
        /** Up to {@link #TRAIL} past positions, oldest first. */
        final float[] trail = new float[TRAIL * 3];
        int trailed;
        final int color;
        final float size;
        final boolean sparkling;
        final boolean streak;
        final int life;
        final int fadeIn;
        final int fadeOut;
        int age;

        Spark(Vector3f at, Vector3f velocity, int color, float size, boolean sparkling, int life, int fadeIn, int fadeOut,
              boolean streak) {
            position.set(at);
            previous.set(at);
            this.velocity.set(velocity);
            this.color = (color >>> 24) == 0 ? color | 0xFF000000 : color;
            this.size = size;
            this.sparkling = sparkling;
            this.life = life;
            this.fadeIn = fadeIn;
            this.fadeOut = fadeOut;
            this.streak = streak;
        }

        /** In and out at {@code partial} of the tick: a ramp over the first and over the last ticks. */
        float shown(float partial) {
            float lived = age - 1 + partial;
            float in = fadeIn <= 0 ? 1.0f : Math.clamp(lived / fadeIn, 0.0f, 1.0f);
            float out = fadeOut <= 0 ? 1.0f : Math.clamp((life - lived) / fadeOut, 0.0f, 1.0f);
            return in * out;
        }

        private void remember() {
            if (trailed == TRAIL) {
                System.arraycopy(trail, 3, trail, 0, (TRAIL - 1) * 3);
                trailed--;
            }
            trail[trailed * 3] = position.x;
            trail[trailed * 3 + 1] = position.y;
            trail[trailed * 3 + 2] = position.z;
            trailed++;
        }
    }

    private final List<Spark> live = new ArrayList<>();
    private final List<Spark> born = new ArrayList<>();
    private final float[] points = new float[(TRAIL + 1) * 3];

    static float between(float from, float to) {
        return from + ThreadLocalRandom.current().nextFloat() * (to - from);
    }

    static int between(int from, int to) {
        return ThreadLocalRandom.current().nextInt(from, to + 1);
    }

    /** A spark of 50 to 70 ticks fading in over 6 and out over 20; whether it streaks is chosen at random. */
    void add(Vector3f at, Vector3f velocity, int color, float size, boolean sparkling) {
        add(at, velocity, color, size, sparkling, between(50, 70), 6, 20);
    }

    void add(Vector3f at, Vector3f velocity, int color, float size, boolean sparkling, int life, int fadeIn, int fadeOut) {
        boolean quiet = between(0, 1) == 0;
        if (live.size() + born.size() < CAPACITY) {
            born.add(new Spark(at, velocity, color, size, sparkling, life, fadeIn, fadeOut, !quiet));
        }
    }

    int size() {
        return live.size() + born.size();
    }

    void clear() {
        live.clear();
        born.clear();
    }

    /** A game tick: the newly born join, every spark moves, the spent leave. */
    void tick() {
        live.addAll(born);
        born.clear();
        for (int i = 0; i < live.size(); i++) {
            Spark spark = live.get(i);
            spark.previous.set(spark.position);
            spark.age++;
            step(spark);
        }
        live.removeIf(spark -> spark.age >= spark.life);
    }

    private void step(Spark spark) {
        spark.remember();
        spark.position.add(spark.velocity);
        spark.velocity.add(between(-0.007f, 0.007f), between(-0.002f, 0.002f), between(-0.007f, 0.007f));
        if (spark.age > spark.life - 12) {
            float speed = spark.velocity.length();
            if (speed > 1.0e-6f) {
                float change = between(-0.01f, 0.01f);
                spark.velocity.add(spark.velocity.x / speed * change, spark.velocity.y / speed * change,
                    spark.velocity.z / speed * change);
            }
        }
        if (spark.sparkling) {
            for (int i = 0; i < 3; i++) {
                Vector3f at = new Vector3f(spark.position).add(between(-0.03f, 0.03f), between(-0.03f, 0.03f), between(-0.03f, 0.03f));
                Vector3f drift = new Vector3f(-spark.velocity.x * 0.1f + between(-0.03f, 0.03f),
                    -spark.velocity.y * 0.1f + between(-0.03f, 0.03f), -spark.velocity.z * 0.1f + between(-0.03f, 0.03f));
                add(at, drift, spark.color, spark.size * 0.45f * spark.shown(1.0f), false, between(12, 20), 2, 8);
            }
        }
    }

    /** Draws the streaks: glowing lines added onto the scene, depth tested. */
    void render(WorldRender.Context context, Vec3 origin) {
        if (live.isEmpty()) {
            return;
        }
        Vec3 eye = context.camera();
        double eyeX = eye.x - origin.x;
        double eyeY = eye.y - origin.y;
        double eyeZ = eye.z - origin.z;
        float partial = context.partialTick();
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
        for (Spark spark : live) {
            if (!spark.streak || spark.sparkling || spark.trailed == 0) {
                continue;
            }
            float shown = spark.shown(partial);
            if (shown <= 0.0f) {
                continue;
            }
            int count = spark.trailed + 1;
            for (int i = 0; i < spark.trailed; i++) {
                points[i * 3] = (float) (spark.trail[i * 3] - eyeX);
                points[i * 3 + 1] = (float) (spark.trail[i * 3 + 1] - eyeY);
                points[i * 3 + 2] = (float) (spark.trail[i * 3 + 2] - eyeZ);
            }
            points[spark.trailed * 3] = (float) ((spark.previous.x + (spark.position.x - spark.previous.x) * partial) - eyeX);
            points[spark.trailed * 3 + 1] = (float) ((spark.previous.y + (spark.position.y - spark.previous.y) * partial) - eyeY);
            points[spark.trailed * 3 + 2] = (float) ((spark.previous.z + (spark.position.z - spark.previous.z) * partial) - eyeZ);
            int alpha = (int) (shown * (spark.color >>> 24));
            int segments = Math.max(1, count - 1);
            for (int i = 0; i < count - 1; i++) {
                for (int end = i; end <= i + 1; end++) {
                    float along = (float) end / segments;
                    int a = Math.clamp((int) (alpha * along * along), 0, 255);
                    lines.addVertex(pose, points[end * 3], points[end * 3 + 1], points[end * 3 + 2])
                        .setColor(spark.color >> 16 & 255, spark.color >> 8 & 255, spark.color & 255, a);
                }
            }
        }
        context.flush(WorldPipelines.GLOW_LINES);
    }
}
