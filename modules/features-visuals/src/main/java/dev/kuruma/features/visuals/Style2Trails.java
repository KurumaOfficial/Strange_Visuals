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
    private static final List<Frame> SINGLE = new ArrayList<>();
    private static final List<List<Frame>> ANIMATED = new ArrayList<>();

    static {
        for (int i = 1; i <= 21; i++) {
            SINGLE.add(new Frame(DIR + "dashcubic" + i + ".png"));
        }
        int[] groups = {11, 23, 32, 16, 32};
        for (int group = 0; group < groups.length; group++) {
            List<Frame> frames = new ArrayList<>();
            for (int i = 1; i <= groups[group]; i++) {
                frames.add(new Frame(DIR + "group" + (group + 1) + "/dashcubic" + i + ".png"));
            }
            ANIMATED.add(frames);
        }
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
    }

    private static Vec3 sample(Mover player, float partial) {
        Vec3 at = player.position(partial);
        return new Vec3(at.x, at.y + BASE_OFFSET, at.z);
    }

    private void begin(Vec3 start, long time, int color, boolean resetSampling) {
        Segment segment = new Segment();
        segment.points.add(new Point(start, time, color));
        segments.add(segment);
        active = segment;
        lastDirection = null;
        if (resetSampling) {
            lastPosition = start;
            lastSample = time;
        }
    }

    private void trim(long now, Look look) {
        long maxAge = (long) (look.stripLifetime() * 1000L);
        for (int i = segments.size() - 1; i >= 0; i--) {
            Segment segment = segments.get(i);
            segment.points.removeIf(point -> now - point.time() >= maxAge);
            if (segment.points.isEmpty()) {
                if (segment == active) {
                    active = null;
                }
                segments.remove(i);
            }
        }
    }

    private boolean split(Vec3 position, Vec3 direction) {
        if (direction == null || segments.isEmpty()) {
            return false;
        }
        if (lastDirection != null && direction.dot(lastDirection) > SPLIT_DOT) {
            return false;
        }
        for (Segment segment : segments) {
            int limit = segment == active ? Math.max(0, segment.points.size() - RECENT_SKIP) : segment.points.size();
            for (int i = 0; i < limit; i++) {
                if (segment.points.get(i).at().distanceToSqr(position) <= RETRACE_RADIUS_SQ) {
                    return true;
                }
            }
        }
        return false;
    }

    private void update(Mover player, Look look, long now, Vec3 position) {
        trim(now, look);
        double speedSq = player.horizontalSpeedSq();
        if (lastPosition == null) {
            begin(position, now, color(look, now), true);
            return;
        }
        double distance = lastPosition.distanceTo(position);
        if (distance > 6.0) {
            begin(position, now, color(look, now), true);
            return;
        }
        long elapsed = now - lastSample;
        boolean movedEnough = distance >= SAMPLE_DISTANCE;
        boolean keepSampling = speedSq > 0.00002 && elapsed >= MIN_INTERVAL && distance >= MIN_DISTANCE;
        if (!movedEnough && !keepSampling) {
            return;
        }
        Vec3 delta = position.subtract(lastPosition);
        Vec3 direction = delta.lengthSqr() > 1.0E-6 ? delta.normalize() : lastDirection;
        int color = color(look, now);
        if (elapsed > 400L || split(position, direction)) {
            begin(position, now, color, true);
        }
        int steps = Math.max(1, Math.min(32, (int) Math.ceil(distance / SAMPLE_DISTANCE)));
        if (active == null || !segments.contains(active)) {
            begin(lastPosition, now, color(look, now), false);
        }
        Segment target = active;
        for (int i = 1; i <= steps; i++) {
            double t = i / (double) steps;
            Vec3 point = lastPosition.add(position.subtract(lastPosition).scale(t));
            if (!target.points.isEmpty()
                && target.points.get(target.points.size() - 1).at().distanceToSqr(point) < MIN_DISTANCE * MIN_DISTANCE) {
                continue;
            }
            long time = now - (steps - i) * Math.max(1L, elapsed) / steps;
            target.points.add(new Point(point, time, color));
        }
        shorten(look);
        lastPosition = position;
        lastDirection = direction;
        lastSample = now;
    }

    /** Keeps the newest part of the active segment no longer than the chosen length. */
    private void shorten(Look look) {
        if (active == null || active.points.size() < 2) {
            return;
        }
        double max = Math.max(3.0, look.stripLength());
        double total = 0;
        List<Point> points = active.points;
        for (int i = points.size() - 1; i > 0; i--) {
            total += points.get(i).at().distanceTo(points.get(i - 1).at());
            if (total > max) {
                int keepFrom = Math.max(0, i - 1);
                if (keepFrom > 0) {
                    points.subList(0, keepFrom).clear();
                }
                break;
            }
        }
    }

    /** Faded at both ends of the path and with age, a little stronger in the middle. */
    private static float alpha(int index, int count, long age, long maxAge, float max) {
        float path = count <= 1 ? 1.0f : index / (float) (count - 1);
        float tail = Math.max(0, Math.min(1, path / 0.18f));
        float tailFade = tail * tail * (3.0f - 2.0f * tail);
        float head = Math.max(0, Math.min(1, (1.0f - path) / 0.24f));
        float headFade = head * head * (3.0f - 2.0f * head);
        float middle = 0.88f + 0.12f * (1.0f - Math.abs(path - 0.5f) * 2.0f);
        float aged = Math.max(0, Math.min(1, age / (float) maxAge));
        float ageFade = 1.0f - aged * aged * (1.0f + 0.35f * aged);
        return max * Math.min(tailFade, headFade) * ageFade * middle;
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

    /** Whether the piece from {@code from} to {@code to} of the active segment is too near the player to show. */
    private boolean hidden(Segment segment, Point from, Point to, Vec3 base) {
        if (segment != active) {
            return false;
        }
        double fx = from.at().x - base.x;
        double fz = from.at().z - base.z;
        double tx = to.at().x - base.x;
        double tz = to.at().z - base.z;
        return fx * fx + fz * fz < HIDE_RADIUS_SQ || tx * tx + tz * tz < HIDE_RADIUS_SQ;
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
            if (points.size() < 2) {
                continue;
            }
            Point first = null;
            Point last = null;
            int firstColor = 0;
            int lastColor = 0;
            for (int i = 1; i < points.size(); i++) {
                Point from = points.get(i - 1);
                Point to = points.get(i);
                float fromAlpha = alpha(i - 1, points.size(), now - from.time(), maxAge, max);
                float toAlpha = alpha(i, points.size(), now - to.time(), maxAge, max);
                if (fromAlpha < 0.02f && toAlpha < 0.02f || hidden(segment, from, to, base)) {
                    continue;
                }
                int fromColor = withAlpha(from.color(), Math.min(1.0f, fromAlpha * multiplier));
                int toColor = withAlpha(to.color(), Math.min(1.0f, toAlpha * multiplier));
                line(lines, pose, from.at(), 0, to.at(), 0, camera, fromColor, toColor, width);
                line(lines, pose, from.at(), body, to.at(), body, camera, fromColor, toColor, width);
                if (first == null) {
                    first = from;
                    firstColor = fromColor;
                }
                last = to;
                lastColor = toColor;
            }
            if (first != null) {
                line(lines, pose, first.at(), 0, first.at(), body, camera, firstColor, firstColor, width);
            }
            if (last != null) {
                line(lines, pose, last.at(), 0, last.at(), body, camera, lastColor, lastColor, width);
            }
        }
    }
}
