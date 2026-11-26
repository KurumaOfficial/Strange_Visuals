package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Style 2's Trails, for the local player: particles - small cube pictures, many of them
 * animated, left behind as it moves, each with a bloom and, when lit, a flash that shrinks as it
 * lives - or a strip - a glowing see-through wall along its path with a bright outline, fading at
 * both ends and with age.
 *
 * <p>Pictures are added onto the scene (one, one) and depth tested; the strip's soft glow pass is
 * drawn over everything and its core depth tested, as the reference draws them.
 */
final class Style2Trails {

    enum Mode { PARTICLES, STRIP }

    /** The particles' colour: the chosen one, a random hue each, or a hue cycling every second. */
    enum Colors { CLIENT, RANDOM, ASTOLFO }

    record Look(Mode mode, int color, Colors colors, Style2ShaderTheme theme, float length, float size, float smoothing,
                boolean lighting, boolean firstPerson, float stripHeight, float stripLength, float stripAlpha,
                float stripLifetime, boolean outline, boolean limitWorld, boolean skipBloom) {
    }

    private static final String DIR = "/assets/kuruma/textures/trails/style2/";
    private static final WorldTexture BLOOM = WorldTexture.classpath("/assets/kuruma/textures/cubes/dashbloom.png");
    private static final List<Frame> SINGLE = frames(DIR, 21);
    private static final List<List<Frame>> ANIMATED = animations();

    private static List<List<Frame>> animations() {
        int[] sizes = {11, 23, 32, 16, 32};
        List<List<Frame>> animation = new ArrayList<>(sizes.length);
        for (int index = 0; index < sizes.length; index++) {
            animation.add(frames(DIR + "group" + (index + 1) + "/", sizes[index]));
        }
        return animation;
    }

    private static List<Frame> frames(String directory, int count) {
        List<Frame> frames = new ArrayList<>(count);
        for (int frame = 1; frame <= count; frame++) {
            frames.add(new Frame(directory + "dashcubic" + frame + ".png"));
        }
        return frames;
    }

    /** One picture and its size in pixels, read from the PNG header. */
    private static final class Frame {
        final WorldTexture texture;
        final int width;
        final int height;

        Frame(String resource) {
            texture = WorldTexture.classpath(resource);
            int[] size = {16, 16};
            try (InputStream in = Style2Trails.class.getResourceAsStream(resource)) {
                if (in != null) {
                    byte[] head = in.readNBytes(24);
                    if (head.length == 24) {
                        size[0] = (head[16] & 0xFF) << 24 | (head[17] & 0xFF) << 16 | (head[18] & 0xFF) << 8 | head[19] & 0xFF;
                        size[1] = (head[20] & 0xFF) << 24 | (head[21] & 0xFF) << 16 | (head[22] & 0xFF) << 8 | head[23] & 0xFF;
                    }
                }
            } catch (IOException e) {
                // The reference falls back to 16 by 16 too.
            }
            width = size[0];
            height = size[1];
        }
    }

    /** Test seams (ADR-0133): the clock, both random sources, the player, the camera and the textures. */
    interface Mover {
        /** Whether there is a player in a world. */
        boolean present();

        double x();

        double y();

        double z();

        double xo();

        double yo();

        double zo();

        float height();

        boolean swimming();

        double horizontalSpeedSq();

        Vec3 position(float partialTick);

        boolean firstPerson();

        Quaternionf cameraRotation();

        /** The texture added onto the scene, depth tested; {@code null} when it cannot be loaded. */
        RenderType additive(WorldTexture texture);

        /** The strip's render types: glowing quads and wide lines, drawn over everything or depth tested. */
        default RenderType quads(boolean through) {
            return through ? WorldPipelines.GLOW_QUADS_THROUGH : WorldPipelines.GLOW_QUADS;
        }

        default RenderType wideLines(boolean through) {
            return through ? WorldPipelines.GLOW_WIDE_LINES_THROUGH : WorldPipelines.GLOW_WIDE_LINES;
        }
    }

    private static final Mover GAME = new Mover() {
        private static LocalPlayer player() {
            return Minecraft.getInstance().player;
        }

        @Override
        public boolean present() {
            return player() != null && Minecraft.getInstance().level != null;
        }

        @Override
        public double x() {
            return player().getX();
        }

        @Override
        public double y() {
            return player().getY();
        }

        @Override
        public double z() {
            return player().getZ();
        }

        @Override
        public double xo() {
            return player().xo;
        }

        @Override
        public double yo() {
            return player().yo;
        }

        @Override
        public double zo() {
            return player().zo;
        }

        @Override
        public float height() {
            return player().getBbHeight();
        }

        @Override
        public boolean swimming() {
            return player().isSwimming();
        }

        @Override
        public double horizontalSpeedSq() {
            return player().getDeltaMovement().horizontalDistanceSqr();
        }

        @Override
        public Vec3 position(float partialTick) {
            return player().getPosition(partialTick);
        }

        @Override
        public boolean firstPerson() {
            return Minecraft.getInstance().options.getCameraType().isFirstPerson();
        }

        @Override
        public Quaternionf cameraRotation() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().rotation();
        }

        @Override
        public RenderType additive(WorldTexture texture) {
            return texture.type(WorldPipelines.Blend.ADDITIVE, true);
        }
    };

    private final LongSupplier millis;
    private final Random random;
    private final Supplier<RandomGenerator> scatter;
    private final Mover game;
    private final List<Cubic> cubics = new ArrayList<>();
    private boolean hasPrevious;
    private double smoothX;
    private double smoothY;
    private double smoothZ;
    private float light;
    private float lightFrom;
    private float lightTo;
    private long lightSince;
    private boolean lightKnown;

    private final List<Segment> segments = new ArrayList<>();
    private Segment active;
    private Vec3 lastPosition;
    private Vec3 lastDirection;
    private long lastSample;

    Style2Trails() {
        this(System::currentTimeMillis, new Random(), ThreadLocalRandom::current, GAME);
    }

    Style2Trails(LongSupplier millis, Random random, Supplier<RandomGenerator> scatter, Mover game) {
        this.millis = millis;
        this.random = random;
        this.scatter = scatter;
        this.game = game;
    }

    void reset() {
        cubics.clear();
        segments.clear();
        active = null;
        hasPrevious = false;
        lastPosition = null;
        lastDirection = null;
        lastSample = 0;
    }

    // --- colours ---------------------------------------------------------------------------------

    private int color(Look look, long now) {
        if (look.theme() != null) {
            return look.theme().color(now, now * 0.002);
        }
        return switch (look.colors()) {
            case RANDOM -> Color.getHSBColor(random.nextInt(255) / 255.0f, 1.0f, 1.0f).getRGB();
            case ASTOLFO -> Color.getHSBColor(now % 1000L / 1000.0f, 0.8f, 1.0f).getRGB();
            case CLIENT -> look.color();
        };
    }

    private static int argb(int r, int g, int b, int a) {
        return clamp(a) << 24 | clamp(r) << 16 | clamp(g) << 8 | clamp(b);
    }

    private static int clamp(int channel) {
        return Math.max(0, Math.min(255, channel));
    }

    private static int multAlpha(int color, float factor) {
        return argb(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF,
            Math.round((color >>> 24) * Math.max(0, Math.min(1, factor))));
    }

    private static int multDark(int color, float factor) {
        float f = Math.max(0, Math.min(1, factor));
        return argb((int) ((color >> 16 & 0xFF) * f), (int) ((color >> 8 & 0xFF) * f), (int) ((color & 0xFF) * f), color >>> 24);
    }

    // --- tick ------------------------------------------------------------------------------------

    /** The reference's light switch: half a second of cubic ease out towards on or off. */
    private void lighting(boolean on, long now) {
        float goal = on ? 1 : 0;
        if (!lightKnown) {
            light = goal;
            lightFrom = goal;
            lightTo = goal;
            lightKnown = true;
        } else if (goal != lightTo) {
            lightFrom = light;
            lightTo = goal;
            lightSince = now;
        }
        float t = Math.min(1, (now - lightSince) / 500f);
        light = lightFrom + (lightTo - lightFrom) * (1 - (1 - t) * (1 - t) * (1 - t));
    }

    void tick(Look look) {
        Mover player = game;
        if (!player.present()) {
            reset();
            return;
        }
        long now = millis.getAsLong();
        lighting(look.lighting(), now);
        cubics.removeIf(cubic -> cubic.dead(now));
        if (!hasPrevious) {
            smoothX = player.x();
            smoothY = player.y();
            smoothZ = player.z();
            hasPrevious = true;
            return;
        }
        smoothX += (player.x() - smoothX) * look.smoothing();
        smoothY += (player.y() - smoothY) * look.smoothing();
        smoothZ += (player.z() - smoothZ) * look.smoothing();
        if (look.mode() == Mode.STRIP) {
            trim(now, look);
        } else {
            spawn(player, look, now);
        }
    }

    private void spawn(Mover player, Look look, long now) {
        double dx = player.x() - smoothX;
        double dy = player.y() - smoothY;
        double dz = player.z() - smoothZ;
        double speedSq = dx * dx + dz * dz;
        if (speedSq < 0.0064) {
            return;
        }
        double speed = Math.sqrt(speedSq + dy * dy);
        int count = Math.max(1, Math.min(16, (int) (speed / 0.08)));
        if (look.limitWorld()) {
            count = Math.min(count, 6);
        }
        for (int i = 0; i < count; i++) {
            cubics.add(new Cubic(player, i / (float) count, lifetime(look), color(look, now), look, now));
        }
    }

    private int lifetime(Look look) {
        return (int) ((550 + random.nextInt(300)) * look.length());
    }

    // --- particles -------------------------------------------------------------------------------

    private final class Cubic {
        final long born;
        final int life;
        final int color;
        final double x;
        final double y;
        final double z;
        final List<Frame> frames;
        final Frame single;
        final long animation;

        Cubic(Mover player, float offset, int life, int color, Look look, long now) {
            this.born = now;
            this.life = life;
            this.color = color;
            RandomGenerator r = scatter.get();
            double mx = player.x() - player.xo();
            double my = player.y() - player.yo();
            double mz = player.z() - player.zo();
            double height = player.height() / (player.swimming() ? 2.4 : 1.0);
            x = player.xo() - mx * offset + r.nextDouble(-0.0875, 0.0875);
            y = player.yo() - my * offset + (height / 3.0 + height / 4.0 * r.nextDouble(0.0, 1.0) * 0.7);
            z = player.zo() - mz * offset + r.nextDouble(-0.0875, 0.0875);
            // As the reference: three in five are animated, from a random group.
            if (random.nextInt(100) > 40) {
                frames = ANIMATED.get(random.nextInt(ANIMATED.size()));
                single = null;
                animation = lifetime(look);
            } else {
                frames = null;
                single = SINGLE.get(random.nextInt(SINGLE.size()));
                animation = 0;
            }
        }

        float time(long now) {
            return (now - born) / (float) life;
        }

        boolean dead(long now) {
            return time(now) >= 1.0f;
        }

        float alpha(long now) {
            float t = time(now);
            if (t < 0.1f) {
                return t / 0.1f;
            }
            if (t > 0.8f) {
                return 1.0f - (t - 0.8f) / 0.2f;
            }
            return 1.0f;
        }

        Frame frame(long now) {
            if (frames == null) {
                return single;
            }
            float t = (int) (now - born) % (int) animation / (float) animation;
            int index = (int) Math.max(0, Math.min(frames.size() - 1, t * frames.size()));
            return frames.get(index);
        }
    }

    private static void quad(VertexConsumer buffer, Matrix4f m, float x, float y, float width, float height, int color) {
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int b = color & 0xFF;
        int a = color >>> 24;
        buffer.addVertex(m, x, y, 0).setUv(0, 1).setColor(r, g, b, a);
        buffer.addVertex(m, x + width, y, 0).setUv(1, 1).setColor(r, g, b, a);
        buffer.addVertex(m, x + width, y + height, 0).setUv(1, 0).setColor(r, g, b, a);
        buffer.addVertex(m, x, y + height, 0).setUv(0, 0).setColor(r, g, b, a);
    }

    void render(WorldRender.Context context, Look look) {
        Mover player = game;
        if (!player.present()) {
            return;
        }
        long now = millis.getAsLong();
        boolean firstPerson = player.firstPerson();
        if (look.mode() == Mode.STRIP) {
            Vec3 base = sample(player, context.partialTick());
            update(player, look, now, base);
            if (!firstPerson || look.firstPerson()) {
                strip(context, player, look, now, base);
            }
            return;
        }
        if (firstPerson && !look.firstPerson() || cubics.isEmpty()) {
            return;
        }
        Vec3 camera = context.camera();
        var rotation = player.cameraRotation();
        PoseStack pose = context.pose();
        // The pictures first, then their blooms, as the reference.
        for (Cubic cubic : cubics) {
            float alpha = cubic.alpha(now);
            Frame frame = cubic.frame(now);
            RenderType type = frame == null ? null : game.additive(frame.texture);
            if (alpha < 0.01f || type == null) {
                continue;
            }
            float scale = look.size() / 100.0f * alpha;
            float width = frame.width * scale;
            float height = frame.height * scale;
            pose.pushPose();
            pose.translate(cubic.x - camera.x, cubic.y - camera.y, cubic.z - camera.z);
            pose.mulPose(rotation);
            pose.scale(-0.1f, -0.1f, 0.1f);
            quad(context.buffers().getBuffer(type), pose.last().pose(), -width / 2, -height / 2, width, height,
                multAlpha(multDark(cubic.color, alpha), alpha));
            pose.popPose();
        }
        RenderType bloom = game.additive(BLOOM);
        if (bloom == null || look.skipBloom()) {
            return;
        }
        VertexConsumer buffer = context.buffers().getBuffer(bloom);
        for (Cubic cubic : cubics) {
            float alpha = cubic.alpha(now);
            Frame frame = cubic.frame(now);
            if (alpha < 0.01f || frame == null) {
                continue;
            }
            float scale = look.size() / 100.0f * alpha;
            float width = frame.width * scale;
            float height = frame.height * scale;
            float diagonal = (float) Math.sqrt(width * width + height * height);
            float left = Math.max(0, Math.min(1, 1.0f - cubic.time(now)));
            pose.pushPose();
            pose.translate(cubic.x - camera.x, cubic.y - camera.y, cubic.z - camera.z);
            pose.mulPose(rotation);
            pose.scale(-0.1f, -0.1f, 0.1f);
            Matrix4f m = pose.last().pose();
            quad(buffer, m, -diagonal / 1.75f, -diagonal / 1.75f, diagonal / 0.875f, diagonal / 0.875f,
                multAlpha(cubic.color, 0.2f * alpha));
            if (light != 0.0f) {
                float lit = alpha * light;
                float flash = diagonal * (1.0f + 6.0f * left * lit);
                quad(buffer, m, -flash / 2, -flash / 2, flash, flash, multAlpha(multDark(cubic.color, lit / 4.0f), 0.35f * lit));
            }
            pose.popPose();
        }
    }

    // --- strip -----------------------------------------------------------------------------------

    private static final double SAMPLE_DISTANCE = 0.036;
    private static final double MIN_DISTANCE = 0.0045;
    private static final long MIN_INTERVAL = 8;
    private static final double HIDE_RADIUS_SQ = 0.09;
    private static final double RETRACE_RADIUS_SQ = 0.035;
    private static final double SPLIT_DOT = -0.12;
    private static final int RECENT_SKIP = 8;
    private static final double BASE_OFFSET = 0.03;
    private static final double TOP_INSET = 0.05;
    private static final float GLOW_WIDTH = 4.9f;
    private static final float CORE_WIDTH = 2.0f;

    private record Point(Vec3 at, long time, int color) {
    }

    private static final class Segment {
        final List<Point> points = new ArrayList<>();

        Segment(Vec3 start, long time, int tint) {
            points.add(new Point(start, time, tint));
        }
    }

    private static Vec3 sample(Mover player, float partial) {
        Vec3 at = player.position(partial);
        return new Vec3(at.x, at.y + BASE_OFFSET, at.z);
    }

    private void begin(Vec3 start, long time, int color, boolean resetSampling) {
        Segment segment = new Segment(start, time, color);
        segments.add(segment);
        active = segment;
        lastDirection = null;
        if (resetSampling) {
            lastPosition = start;
            lastSample = time;
        }
    }

    private void trim(long now, Look look) {
        long lifetime = (long) (1_000 * look.stripLifetime());
        segments.removeIf(segment -> removeExpired(segment, now, lifetime));
    }

    private boolean removeExpired(Segment segment, long now, long lifetime) {
        segment.points.removeIf(sample -> now - sample.time() >= lifetime);
        if (!segment.points.isEmpty()) {
            return false;
        }
        if (segment == active) {
            active = null;
        }
        return true;
    }

    private boolean split(Vec3 position, Vec3 direction) {
        if (direction == null || lastDirection != null && direction.dot(lastDirection) > SPLIT_DOT) {
            return false;
        }

        for (Segment segment : segments) {
            int oldPoints = segment.points.size();
            if (segment == active) {
                oldPoints -= RECENT_SKIP;
            }
            if (crosses(segment.points, oldPoints, position)) {
                return true;
            }
        }
        return false;
    }

    private static boolean crosses(List<Point> points, int count, Vec3 position) {
        for (int i = 0; i < count; i++) {
            if (points.get(i).at().distanceToSqr(position) <= RETRACE_RADIUS_SQ) {
                return true;
            }
        }
        return false;
    }

    private void update(Mover player, Look look, long now, Vec3 position) {
        trim(now, look);
        double speedSq = player.horizontalSpeedSq();
        double distance = lastPosition == null ? Double.POSITIVE_INFINITY : lastPosition.distanceTo(position);
        if (distance > 6.0) {
            begin(position, now, color(look, now), true);
            return;
        }

        long elapsed = now - lastSample;
        boolean regularlyMoving = elapsed >= MIN_INTERVAL && distance >= MIN_DISTANCE && speedSq > 0.00002;
        if (!(distance >= SAMPLE_DISTANCE || regularlyMoving)) {
            return;
        }

        Vec3 delta = position.subtract(lastPosition);
        Vec3 direction = delta.lengthSqr() > 1.0E-6 ? delta.normalize() : lastDirection;
        int color = color(look, now);
        if (elapsed > 400L || split(position, direction)) {
            begin(position, now, color, true);
        }
        if (active == null || !segments.contains(active)) {
            begin(lastPosition, now, color(look, now), false);
        }

        int slices = Math.clamp((int) Math.ceil(distance / SAMPLE_DISTANCE), 1, 32);
        appendSamples(position, now, Math.max(1L, elapsed), color, slices);
        shorten(look);
        lastPosition = position;
        lastDirection = direction;
        lastSample = now;
    }

    private void appendSamples(Vec3 position, long now, long elapsed, int tint, int count) {
        List<Point> vertices = active.points;
        Vec3 step = position.subtract(lastPosition);
        for (int i = 1; i <= count; i++) {
            Vec3 point = lastPosition.add(step.scale(i / (double) count));
            if (vertices.isEmpty() || !(vertices.getLast().at().distanceToSqr(point) < MIN_DISTANCE * MIN_DISTANCE)) {
                long age = (count - i) * elapsed / count;
                vertices.add(new Point(point, now - age, tint));
            }
        }
    }

    private void shorten(Look look) {
        if (active == null) {
            return;
        }
        List<Point> vertices = active.points;
        double remaining = Math.max(3.0, look.stripLength());
        double length = 0;
        int kept = vertices.size() - 1;
        while (kept > 0) {
            length += vertices.get(kept).at().distanceTo(vertices.get(kept - 1).at());
            kept--;
            if (length > remaining) {
                vertices.subList(0, kept).clear();
                return;
            }
        }
    }

    private static float alpha(int index, int count, long age, long maxAge, float max) {
        float point = count <= 1 ? 1f : index / (float) (count - 1);
        float entry = shape(Math.clamp(point / 0.18f, 0f, 1f));
        float exit = shape(Math.clamp((1f - point) / 0.24f, 0f, 1f));
        float center = 0.88f + 0.12f * (1f - Math.abs(point - 0.5f) * 2f);
        float phase = Math.clamp(age / (float) maxAge, 0f, 1f);
        float visible = 1f - phase * phase * (1f + 0.35f * phase);
        return max * Math.min(entry, exit) * visible * center;
    }

    private static float shape(float value) {
        return value * value * (3f - 2f * value);
    }

    private static int withAlpha(int color, float alpha) {
        return (int) Math.max(0, Math.min(255, alpha * 255.0f)) << 24 | color & 0xFFFFFF;
    }

    private void strip(WorldRender.Context context, Mover player, Look look, long now, Vec3 base) {
        if (segments.isEmpty()) {
            return;
        }
        float max = look.stripAlpha() / 100f;
        long maxAge = (long) (look.stripLifetime() * 1000L);
        double body = Math.max(0.2, player.height() * look.stripHeight() - TOP_INSET);
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        int drawn = fill(context.buffers().getBuffer(game.quads(true)), pose.pose(), camera, base,
            now, maxAge, max, body, 0.34f);
        if (drawn == 0) {
            return;
        }
        fill(context.buffers().getBuffer(game.quads(false)), pose.pose(), camera, base, now, maxAge, max, body, 0.2f);
        if (look.outline()) {
            edges(context.buffers().getBuffer(game.wideLines(true)), pose, camera, base, now, maxAge, max,
                body, 0.78f, GLOW_WIDTH);
            edges(context.buffers().getBuffer(game.wideLines(false)), pose, camera, base, now, maxAge, max, body,
                0.62f, CORE_WIDTH);
        }
    }

    private boolean hidden(Segment segment, Point from, Point to, Vec3 base) {
        return segment == active && (nearPlayer(from.at(), base) || nearPlayer(to.at(), base));
    }

    private static boolean nearPlayer(Vec3 point, Vec3 player) {
        double x = point.x - player.x;
        double z = point.z - player.z;
        return x * x + z * z < HIDE_RADIUS_SQ;
    }

    private int fill(VertexConsumer buffer, Matrix4f m, Vec3 camera, Vec3 base, long now, long maxAge, float max, double body,
                     float multiplier) {
        int drawn = 0;
        for (Segment segment : segments) {
            List<Point> points = segment.points;
            for (int i = 1; i < points.size(); i++) {
                Point from = points.get(i - 1);
                Point to = points.get(i);
                float fromAlpha = alpha(i - 1, points.size(), now - from.time(), maxAge, max);
                float toAlpha = alpha(i, points.size(), now - to.time(), maxAge, max);
                if (fromAlpha < 0.02f && toAlpha < 0.02f || hidden(segment, from, to, base)) {
                    continue;
                }
                int fromBottom = withAlpha(from.color(), Math.min(1.0f, fromAlpha * multiplier));
                int toBottom = withAlpha(to.color(), Math.min(1.0f, toAlpha * multiplier));
                int fromTop = withAlpha(from.color(), Math.min(1.0f, fromAlpha * multiplier * 0.92f));
                int toTop = withAlpha(to.color(), Math.min(1.0f, toAlpha * multiplier * 0.92f));
                vertex(buffer, m, from.at(), 0, camera, fromBottom);
                vertex(buffer, m, to.at(), 0, camera, toBottom);
                vertex(buffer, m, to.at(), body, camera, toTop);
                vertex(buffer, m, from.at(), body, camera, fromTop);
                drawn++;
            }
        }
        return drawn;
    }

    private static void vertex(VertexConsumer buffer, Matrix4f m, Vec3 at, double up, Vec3 camera, int color) {
        buffer.addVertex(m, (float) (at.x - camera.x), (float) (at.y + up - camera.y), (float) (at.z - camera.z))
            .setColor(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, color >>> 24);
    }

    private final Vector3f normal = new Vector3f();

    private void line(VertexConsumer lines, PoseStack.Pose pose, Vec3 from, double fromUp, Vec3 to, double toUp, Vec3 camera,
                      int fromColor, int toColor, float width) {
        double dx = to.x - from.x;
        double dy = to.y + toUp - from.y - fromUp;
        double dz = to.z - from.z;
        double lengthSq = dx * dx + dy * dy + dz * dz;
        if (lengthSq < 1.0E-6) {
            return;
        }
        normal.set((float) dx, (float) dy, (float) dz).normalize();
        lines.addVertex(pose, (float) (from.x - camera.x), (float) (from.y + fromUp - camera.y), (float) (from.z - camera.z))
            .setColor(fromColor).setNormal(pose, normal).setLineWidth(width);
        lines.addVertex(pose, (float) (to.x - camera.x), (float) (to.y + toUp - camera.y), (float) (to.z - camera.z))
            .setColor(toColor).setNormal(pose, normal).setLineWidth(width);
    }

    private void edges(VertexConsumer lines, PoseStack.Pose pose, Vec3 camera, Vec3 base, long now, long maxAge, float max,
                       double body, float multiplier, float width) {
        for (Segment segment : segments) {
            List<Point> points = segment.points;
            if (points.size() >= 2) {
                drawEdges(lines, pose, camera, base, now, maxAge, max, body, multiplier, width, segment, points);
            }
        }
    }

    private void drawEdges(VertexConsumer lines, PoseStack.Pose pose, Vec3 camera, Vec3 base, long now, long life, float max,
                           double height, float multiplier, float width, Segment segment, List<Point> points) {
        Point previous = points.getFirst();
        Vec3 beginning = null;
        Vec3 end = null;
        int beginningColor = 0;
        int endColor = 0;
        float previousOpacity = alpha(0, points.size(), now - previous.time(), life, max);
        for (int index = 1; index < points.size(); index++) {
            Point current = points.get(index);
            float opacity = alpha(index, points.size(), now - current.time(), life, max);
            if (!((previousOpacity < 0.02f && opacity < 0.02f) || hidden(segment, previous, current, base))) {
                Vec3 a = previous.at();
                Vec3 b = current.at();
                int aColor = withAlpha(previous.color(), Math.min(1f, previousOpacity * multiplier));
                int bColor = withAlpha(current.color(), Math.min(1f, opacity * multiplier));
                line(lines, pose, a, 0, b, 0, camera, aColor, bColor, width);
                line(lines, pose, a, height, b, height, camera, aColor, bColor, width);
                if (beginning == null) {
                    beginning = a;
                    beginningColor = aColor;
                }
                end = b;
                endColor = bColor;
            }
            previous = current;
            previousOpacity = opacity;
        }
        if (beginning != null) {
            line(lines, pose, beginning, 0, beginning, height, camera, beginningColor, beginningColor, width);
        }
        if (end != null) {
            line(lines, pose, end, 0, end, height, camera, endColor, endColor, width);
        }
    }
}
