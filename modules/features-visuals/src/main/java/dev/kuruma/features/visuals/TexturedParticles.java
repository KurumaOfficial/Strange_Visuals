package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;

/**
 * The sixth style's particles (ADR-0100), shared by its hit, totem, jump, trail and projectile
 * effects: textured squares moved once a game tick by one of eight motions, fading in over the
 * first fifth of their life and out over the last, scaled along a start-peak-end curve, optionally
 * shifting from one colour to another. They are drawn a quarter block above where they move,
 * turned by a random angle about the view, faded out between 48 and 64 blocks from the camera.
 * Dark ones (brightness under 0.2) are blended, back to front; the rest are added onto the scene.
 * At most 2000 live at once; the oldest give way.
 */
final class TexturedParticles {

    /** The four textures in the reference's order, then the 2.0 Halloween set (ADR-0202). */
    enum Texture {
        STAR, CIRCLE, TWIRL, FLARE, BAT, CANDY, GHOST, PUMPKIN, SPARKLE, LENS_FLARE;

        final WorldTexture texture = WorldTexture.classpath(
            "/assets/kuruma/textures/style6_particles/" + name().toLowerCase(java.util.Locale.ROOT) + ".png");
    }

    /** How a particle moves each tick, in the reference's order. */
    enum Motion { REALISTIC, NO_COLLISION, NONE, ATTRACT, REPEL, ORBIT, TURBULENCE, SPIRAL }

    /** Most particles alive at once. */
    static final int LIMIT = 2000;
    /** Drag on the velocity each tick for the falling motions. */
    static final double DRAG = 0.98;
    /** Default pull down per tick. */
    static final double GRAVITY = 0.02;
    /** How far above its position a particle is drawn. */
    static final double LIFT = 0.25;
    private static final double JITTER = 0.01;
    private static final double FAR = 64.0;
    private static final double FADE_FROM = 48.0;
    private static final float DARK = 0.2f;
    private static final Texture[] TEXTURES = Texture.values();

    private final ArrayDeque<Particle> particles = new ArrayDeque<>();
    /** Gone particles kept for reuse, so a burst every frame does not allocate. */
    private final ArrayDeque<Particle> spare = new ArrayDeque<>();
    private long lastTick = Long.MIN_VALUE;
    private long worldTick;
    private Item[] items = new Item[64];
    private int itemCount;
    private ParticleWireframe wireframes;

    /** What to spawn; every field as the reference's builder defaults it. */
    static final class Spawn {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        int lifetime = 20;
        float size = 0.3f;
        Texture texture = Texture.STAR;
        ParticleWireframe.Shape wireframe;
        float spin;
        int from = -1;
        int to = -1;
        boolean gradient;
        double gravity = GRAVITY;
        Motion motion = Motion.REALISTIC;
        float scaleStart = 1.0f;
        float scalePeak = 1.0f;
        float scaleEnd = 1.0f;

        Spawn at(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
            return this;
        }

        Spawn velocity(double vx, double vy, double vz) {
            this.vx = vx;
            this.vy = vy;
            this.vz = vz;
            return this;
        }

        Spawn color(int argb) {
            from = argb;
            to = argb;
            gradient = false;
            return this;
        }

        Spawn colors(int start, int end) {
            from = start;
            to = end;
            gradient = true;
            return this;
        }

        Spawn scales(float start, float peak, float end) {
            scaleStart = start;
            scalePeak = peak;
            scaleEnd = end;
            return this;
        }
    }

    /** Adds a particle as {@code spawn} describes; the spawn may be reused afterwards. */
    void spawn(Spawn spawn) {
        while (particles.size() >= LIMIT) {
            spare.addLast(particles.pollFirst());
        }
        Particle particle = spare.pollLast();
        particles.addLast((particle == null ? new Particle() : particle).reset(spawn));
    }

    int size() {
        return particles.size();
    }

    boolean isEmpty() {
        return particles.isEmpty();
    }

    void clear() {
        spare.addAll(particles);
        particles.clear();
    }

    /** Moves every particle once for each new game tick of {@code level}. */
    void tick(ClientLevel level, LocalPlayer player) {
        if (level == null || player == null) {
            clear();
            return;
        }
        long time = level.getGameTime();
        if (time == lastTick) {
            return;
        }
        lastTick = time;
        worldTick = time;
        Iterator<Particle> iterator = particles.iterator();
        while (iterator.hasNext()) {
            Particle particle = iterator.next();
            if (particle.step(level, player)) {
                iterator.remove();
                spare.addLast(particle);
            }
        }
    }

    /** The fade in and out at tick {@code age} of {@code lifetime}: a fifth of the life each way. */
    static float fade(int age, int lifetime) {
        float edge = 0.2f * lifetime;
        if (age <= edge) {
            return age / edge;
        }
        if (age >= lifetime - edge) {
            return (lifetime - age) / edge;
        }
        return 1.0f;
    }

    /** The scale at {@code progress} 0..1: start to peak over the first half, peak to end over the second. */
    static float scale(float progress, float start, float peak, float end) {
        if (progress < 0.5f) {
            return start + (peak - start) * (progress * 2.0f);
        }
        return peak + (end - peak) * ((progress - 0.5f) * 2.0f);
    }

    /** Every channel of {@code from} moved towards {@code to} by {@code t}, rounded. */
    static int mix(int from, int to, float t) {
        int result = 0;
        for (int shift = 24; shift >= 0; shift -= 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (a + Math.round((b - a) * t)) << shift;
        }
        return result;
    }

    /** Opacity left by the distance: whole to 48 blocks, then down to nothing at 64; squared distance in. */
    static float distanceFade(double squared) {
        if (squared > FAR * FAR) {
            return 0.0f;
        }
        if (squared <= FADE_FROM * FADE_FROM) {
            return 1.0f;
        }
        return (float) Math.max(0.0, (FAR - Math.sqrt(squared)) / (FAR - FADE_FROM));
    }

    /** Draws every live particle. */
    void render(WorldRender.Context context, Camera camera) {
        if (particles.isEmpty()) {
            return;
        }
        Vec3 eye = context.camera();
        float partial = context.partialTick();
        itemCount = 0;
        int textured = 0;
        for (Particle particle : particles) {
            Item item = nextItem();
            if (!particle.place(partial, eye, item)) {
                itemCount--;
            } else if (item.wireframe == null) {
                textured++;
            }
        }
        if (itemCount == 0) {
            return;
        }
        MultiBufferSource buffers = context.buffers();
        PoseStack.Pose pose = context.pose().last();
        if (textured > 0) {
            sortFarFirst();
            Vector3fc left = camera.leftVector();
            Vector3fc up = camera.upVector();
            for (Texture texture : TEXTURES) {
                draw(buffers, pose, texture, true, -left.x(), -left.y(), -left.z(), up.x(), up.y(), up.z());
            }
            for (Texture texture : TEXTURES) {
                draw(buffers, pose, texture, false, -left.x(), -left.y(), -left.z(), up.x(), up.y(), up.z());
            }
        }
        if (textured < itemCount) {
            drawWireframes(buffers, pose);
        }
    }

    private void draw(MultiBufferSource buffers, PoseStack.Pose pose, Texture texture, boolean dark,
                      float rx, float ry, float rz, float ux, float uy, float uz) {
        VertexConsumer consumer = null;
        for (int i = 0; i < itemCount; i++) {
            Item item = items[i];
            if (item.texture != texture || item.dark != dark) {
                continue;
            }
            if (consumer == null) {
                RenderType type = texture.texture.type(dark ? WorldPipelines.Blend.TRANSLUCENT : WorldPipelines.Blend.ADD, true);
                if (type == null) {
                    return;
                }
                consumer = buffers.getBuffer(type);
            }
            float ax = rx;
            float ay = ry;
            float az = rz;
            float bx = ux;
            float by = uy;
            float bz = uz;
            if (item.sin != 0.0f) {
                ax = rx * item.cos + ux * item.sin;
                ay = ry * item.cos + uy * item.sin;
                az = rz * item.cos + uz * item.sin;
                bx = -rx * item.sin + ux * item.cos;
                by = -ry * item.sin + uy * item.cos;
                bz = -rz * item.sin + uz * item.cos;
            }
            float s = item.size;
            int color = item.color;
            consumer.addVertex(pose, item.x + (-ax - bx) * s, item.y + (-ay - by) * s, item.z + (-az - bz) * s)
                .setUv(0.0f, 0.0f).setColor(color);
            consumer.addVertex(pose, item.x + (ax - bx) * s, item.y + (ay - by) * s, item.z + (az - bz) * s)
                .setUv(1.0f, 0.0f).setColor(color);
            consumer.addVertex(pose, item.x + (ax + bx) * s, item.y + (ay + by) * s, item.z + (az + bz) * s)
                .setUv(1.0f, 1.0f).setColor(color);
            consumer.addVertex(pose, item.x + (-ax + bx) * s, item.y + (-ay + by) * s, item.z + (-az + bz) * s)
                .setUv(0.0f, 1.0f).setColor(color);
        }
    }

    private void drawWireframes(MultiBufferSource buffers, PoseStack.Pose pose) {
        if (wireframes == null) {
            wireframes = new ParticleWireframe();
        }
        VertexConsumer edges = buffers.getBuffer(WorldPipelines.GLOW_WIDE_LINES);
        for (int i = 0; i < itemCount; i++) {
            Item item = items[i];
            if (item.wireframe != null) {
                wireframes.draw(edges, pose, item.wireframe, item.x, item.y, item.z, item.size, item.color,
                    item.turn, item.axisX, item.axisY, item.axisZ);
            }
        }
    }

    private Item nextItem() {
        if (itemCount == items.length) {
            items = java.util.Arrays.copyOf(items, items.length * 2);
        }
        Item item = items[itemCount];
        if (item == null) {
            item = new Item();
            items[itemCount] = item;
        }
        itemCount++;
        return item;
    }

    /** Farthest first, in place (a shell sort): dark particles blend back to front. */
    private void sortFarFirst() {
        for (int gap = itemCount / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < itemCount; i++) {
                Item item = items[i];
                int j = i;
                while (j >= gap && items[j - gap].distance < item.distance) {
                    items[j] = items[j - gap];
                    j -= gap;
                }
                items[j] = item;
            }
        }
    }

    /** One particle's place on screen this frame, reused from frame to frame. */
    private static final class Item {
        float x;
        float y;
        float z;
        float size;
        float cos;
        float sin;
        int color;
        boolean dark;
        double distance;
        Texture texture;
        ParticleWireframe.Shape wireframe;
        float turn;
        float axisX;
        float axisY;
        float axisZ;
    }

    private final class Particle {
        int lifetime;
        float size;
        Texture texture;
        ParticleWireframe.Shape wireframe;
        float turn;
        float spin;
        float axisX;
        float axisY;
        float axisZ;
        int from;
        int to;
        boolean gradient;
        double gravity;
        Motion motion;
        float scaleStart;
        float scalePeak;
        float scaleEnd;
        double originX;
        double originZ;
        float cos;
        float sin;
        float phase;
        double px;
        double py;
        double pz;
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        int age;
        float fade;

        /** Takes on {@code spawn}'s values; a particle is reused once it has gone. */
        Particle reset(Spawn spawn) {
            age = 0;
            fade = 0.0f;
            lifetime = Math.max(1, spawn.lifetime);
            size = spawn.size;
            wireframe = spawn.wireframe;
            texture = wireframe == null ? spawn.texture : null;
            from = spawn.from;
            to = spawn.to;
            gradient = spawn.gradient;
            gravity = spawn.gravity;
            motion = spawn.motion;
            scaleStart = spawn.scaleStart;
            scalePeak = spawn.scalePeak;
            scaleEnd = spawn.scaleEnd;
            x = px = spawn.x;
            y = py = spawn.y;
            z = pz = spawn.z;
            originX = spawn.x;
            originZ = spawn.z;
            vx = spawn.vx;
            vy = spawn.vy;
            vz = spawn.vz;
            ThreadLocalRandom random = ThreadLocalRandom.current();
            float angle = random.nextFloat() * (float) (Math.PI * 2);
            cos = (float) Math.cos(angle);
            sin = (float) Math.sin(angle);
            phase = random.nextFloat() * 100.0f;
            if (wireframe != null) {
                axisY = random.nextFloat(-1.0f, 1.0f);
                float horizontal = (float) Math.sqrt(1.0f - axisY * axisY);
                axisX = horizontal * cos;
                axisZ = horizontal * sin;
                turn = random.nextFloat() * (float) Math.TAU;
                float speed = random.nextFloat(0.025f, 0.07f) * spawn.spin;
                spin = random.nextBoolean() ? speed : -speed;
            }
            return this;
        }

        /** One tick; {@code true} when the particle is gone. */
        boolean step(ClientLevel level, LocalPlayer player) {
            age++;
            if (age > lifetime) {
                return true;
            }
            fade = fade(age, lifetime);
            switch (motion) {
                case REALISTIC -> realistic(level, player);
                case NO_COLLISION -> {
                    fall();
                    jitter();
                    move();
                    return buried(level);
                }
                case NONE -> {
                    move();
                    return buried(level);
                }
                case ATTRACT -> attract(player);
                case REPEL -> repel(player);
                case ORBIT -> orbit(player);
                case TURBULENCE -> turbulence();
                case SPIRAL -> spiral();
            }
            return false;
        }

        private void fall() {
            vx *= DRAG;
            vy *= DRAG;
            vz *= DRAG;
            vy -= gravity;
        }

        private void jitter() {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            vx += random.nextDouble(-JITTER, JITTER);
            vy += random.nextDouble(-JITTER, JITTER);
            vz += random.nextDouble(-JITTER, JITTER);
        }

        private void move() {
            px = x;
            py = y;
            pz = z;
            x += vx;
            y += vy;
            z += vz;
        }

        private void realistic(ClientLevel level, LocalPlayer player) {
            fall();
            jitter();
            Vec3 start = new Vec3(x, y, z);
            Vec3 end = new Vec3(x + vx, y + vy, z + vz);
            BlockHitResult hit = level.clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
            if (hit.getType() == HitResult.Type.BLOCK) {
                end = hit.getLocation();
                Direction side = hit.getDirection();
                double dot = vx * side.getStepX() + vy * side.getStepY() + vz * side.getStepZ();
                double rx = vx - side.getStepX() * 2.0 * dot;
                double ry = vy - side.getStepY() * 2.0 * dot;
                double rz = vz - side.getStepZ() * 2.0 * dot;
                if (Math.sqrt(rx * rx + ry * ry + rz * rz) < 0.1) {
                    vx = 0;
                    vy = 0;
                    vz = 0;
                } else {
                    vx = rx * 0.5;
                    vy = ry * 0.5;
                    vz = rz * 0.5;
                    double length = Math.sqrt(vx * vx + vy * vy + vz * vz);
                    end = end.add(vx / length * 0.001, vy / length * 0.001, vz / length * 0.001);
                }
            }
            px = x;
            py = y;
            pz = z;
            x = end.x;
            y = end.y;
            z = end.z;
        }

        private void attract(LocalPlayer player) {
            Vec3 eye = player.getPosition(1.0f).add(0.0, player.getEyeHeight(player.getPose()), 0.0);
            double dx = eye.x - x;
            double dy = eye.y - y;
            double dz = eye.z - z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > 0.1) {
                double pull = 0.02 / Math.max(distance, 1.0) / distance;
                vx += dx * pull;
                vy += dy * pull;
                vz += dz * pull;
            }
            fall();
            move();
        }

        private void repel(LocalPlayer player) {
            Vec3 eye = player.getPosition(1.0f).add(0.0, player.getEyeHeight(player.getPose()), 0.0);
            double dx = x - eye.x;
            double dy = y - eye.y;
            double dz = z - eye.z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > 0.05 && distance < 8.0) {
                double push = 0.04 / (distance * distance) / distance;
                vx += dx * push;
                vy += dy * push;
                vz += dz * push;
            }
            fall();
            move();
        }

        private void orbit(LocalPlayer player) {
            Vec3 eye = player.getPosition(1.0f).add(0.0, player.getEyeHeight(player.getPose()), 0.0);
            double dx = x - eye.x;
            double dy = y - eye.y;
            double dz = z - eye.z;
            double flat = Math.sqrt(dx * dx + dz * dz);
            if (flat > 0.05) {
                vx += dz / flat * 0.04;
                vz += -dx / flat * 0.04;
                double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
                vx -= dx / length * 0.005;
                vy -= dy / length * 0.005;
                vz -= dz / length * 0.005;
            }
            vx *= 0.95;
            vy *= 0.95;
            vz *= 0.95;
            move();
        }

        private void turbulence() {
            double time = ((float) worldTick + phase) * 0.05;
            double sx = x * 0.5;
            double sy = y * 0.5;
            double sz = z * 0.5;
            vx += (Math.sin(sy + time) + Math.cos(sz + time * 1.3)) * 0.012;
            vy += (Math.sin(sz + time * 0.7) + Math.cos(sx + time * 1.1)) * 0.012;
            vz += (Math.sin(sx + time * 1.5) + Math.cos(sy + time * 0.9)) * 0.012;
            vx *= 0.96;
            vy *= 0.96;
            vz *= 0.96;
            vy -= gravity * 0.3;
            move();
        }

        private void spiral() {
            double dx = x - originX;
            double dz = z - originZ;
            double flat = Math.sqrt(dx * dx + dz * dz);
            double radius = 0.05 + (double) age / lifetime * 0.6;
            double ax;
            double az;
            if (flat < 1.0e-4) {
                ax = Math.cos(phase) * 0.04;
                az = Math.sin(phase) * 0.04;
            } else {
                double pull = (radius - flat) * 0.05;
                ax = dz / flat * 0.08 + dx / flat * pull;
                az = -dx / flat * 0.08 + dz / flat * pull;
            }
            vx = vx * 0.9 + ax;
            vy = vy * 0.9;
            vz = vz * 0.9 + az;
            vy += 0.012 - gravity * 0.5;
            move();
        }

        /** Whether the particle sits well inside a full block, clear of its faces by half its size. */
        private boolean buried(ClientLevel level) {
            BlockPos pos = BlockPos.containing(x, y, z);
            if (!level.getBlockState(pos).isRedstoneConductor(level, pos)) {
                return false;
            }
            double margin = size * 0.5;
            double ix = x - pos.getX();
            double iy = y - pos.getY();
            double iz = z - pos.getZ();
            return ix > margin && ix < 1.0 - margin && iy > margin && iy < 1.0 - margin && iz > margin && iz < 1.0 - margin;
        }

        /** Fills {@code item} for this frame; {@code false} when nothing would show. */
        boolean place(float partial, Vec3 eye, Item item) {
            if (fade <= 0.0f) {
                return false;
            }
            double dx = px + (x - px) * partial - eye.x;
            double dy = py + (y - py) * partial + LIFT - eye.y;
            double dz = pz + (z - pz) * partial - eye.z;
            double squared = dx * dx + dy * dy + dz * dz;
            float visibility = fade * distanceFade(squared);
            if (visibility <= 0.0f) {
                return false;
            }
            float progress = Math.min(1.0f, (float) age / lifetime);
            float scale = scale(progress, scaleStart, scalePeak, scaleEnd);
            if (scale <= 0.0f) {
                return false;
            }
            int color = gradient ? mix(from, to, progress) : from;
            int alpha = Math.max(0, Math.min(255, Math.round((color >>> 24) * visibility)));
            if (alpha == 0) {
                return false;
            }
            int r = color >> 16 & 0xFF;
            int g = color >> 8 & 0xFF;
            int b = color & 0xFF;
            item.x = (float) dx;
            item.y = (float) dy;
            item.z = (float) dz;
            item.size = size * scale;
            item.cos = cos;
            item.sin = sin;
            item.color = alpha << 24 | r << 16 | g << 8 | b;
            item.dark = (r + g + b) / 765.0f < DARK;
            item.distance = squared;
            item.texture = texture;
            item.wireframe = wireframe;
            if (wireframe != null) {
                item.turn = ParticleWireframe.turn(turn, spin, age, partial);
                item.axisX = axisX;
                item.axisY = axisY;
                item.axisZ = axisZ;
            }
            return true;
        }
    }
}
