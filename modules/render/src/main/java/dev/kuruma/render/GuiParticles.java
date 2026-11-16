package dev.kuruma.render;

import dev.kuruma.api.anim.ParticleKind;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Flat particles in GUI coordinates, as the reference's screen bursts (TargetHud's hits, the
 * inventory Trinket's bounces). Each one flies out from its spawn point, slowing as it nears the
 * reach limit, spins and fades over its life. Most are glowing textures; cubes and pyramids are
 * spinning wireframes over a glow, and network points are invisible nodes joined by fading lines
 * to their nearest neighbours. Motion advances in fixed steps (the owner says how long: 50 ms for
 * the reference's ticks, 1/60 s for its frames) and is interpolated between them. Render thread.
 */
public final class GuiParticles {

    private static final String ROOT = "/assets/kuruma/textures/particles/";
    private static final String[] GLYPHS = {
        "abs", "arrow", "arrow_line", "circle", "cross", "inf", "line", "quad", "star", "triangle", "zigzag"};
    private static final String[] THINGS = {
        "abs", "arrow", "arrow_line", "blink_outline", "circle", "cross", "flower", "inf", "line", "quad",
        "soupapi", "soupapi_2", "triangle", "zigzag"};
    private static final Map<ParticleKind, GuiTexture> TEXTURES = new EnumMap<>(ParticleKind.class);
    private static final GuiTexture[] GLYPH_TEXTURES = new GuiTexture[GLYPHS.length];
    private static final GuiTexture[] THING_TEXTURES = new GuiTexture[THINGS.length];
    private static final GuiTexture BLOOM = texture("bloom_small");
    private static final float SQRT_3 = (float) Math.sqrt(3);
    private static final float SQRT_6 = (float) Math.sqrt(6);
    private static final float[][] CUBE = {
        {-1, -1, -1}, {1, -1, -1}, {1, -1, 1}, {-1, -1, 1}, {-1, 1, -1}, {1, 1, -1}, {1, 1, 1}, {-1, 1, 1}};
    private static final int[][] CUBE_EDGES = {
        {0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7},
        {0, 6}, {1, 7}, {2, 4}, {3, 5}};
    private static final float[][] PYRAMID = {
        {0, 0, SQRT_6 / 4}, {-0.5f, -SQRT_3 / 6, -SQRT_6 / 12}, {0.5f, -SQRT_3 / 6, -SQRT_6 / 12},
        {0, SQRT_3 / 3, -SQRT_6 / 12}};
    private static final int[][] PYRAMID_EDGES = {{1, 2}, {2, 3}, {3, 1}, {0, 1}, {0, 2}, {0, 3}};

    static {
        TEXTURES.put(ParticleKind.STARS, texture("star"));
        TEXTURES.put(ParticleKind.HEARTS, texture("heart"));
        TEXTURES.put(ParticleKind.BLOOM, texture("firefly"));
        TEXTURES.put(ParticleKind.BLINK, texture("blink"));
        TEXTURES.put(ParticleKind.CORON, texture("coron"));
        TEXTURES.put(ParticleKind.DOLLAR, texture("dollar"));
        TEXTURES.put(ParticleKind.FLAME, texture("flame"));
        TEXTURES.put(ParticleKind.GEOMETRIC, texture("geometric"));
        TEXTURES.put(ParticleKind.SNOWFLAKE, texture("snowflake"));
        TEXTURES.put(ParticleKind.LOGO, texture("soupapi_3"));
        TEXTURES.put(ParticleKind.VIRUS, texture("virus"));
        TEXTURES.put(ParticleKind.SOUPAPI_OLD, texture("soupapi_old"));
        TEXTURES.put(ParticleKind.SWORD, texture("sword"));
        for (int i = 0; i < GLYPHS.length; i++) {
            GLYPH_TEXTURES[i] = texture("glyph/" + GLYPHS[i]);
        }
        for (int i = 0; i < THINGS.length; i++) {
            THING_TEXTURES[i] = texture("glyph_alt/" + THINGS[i]);
        }
    }

    private static GuiTexture texture(String name) {
        return GuiTexture.classpath(ROOT + name + ".png");
    }

    /** One particle; positions are in the element's unscaled units. */
    private static final class Particle {
        final ParticleKind kind;
        final GuiTexture texture;
        final float spawnX;
        final float spawnY;
        final float size;
        final int color;
        final float baseSpeed;
        final float maxRadius;
        final float spin;
        final int life;
        float x;
        float y;
        float prevX;
        float prevY;
        float motionX;
        float motionY;
        float rotation;
        float prevRotation;
        int age;

        Particle(ParticleKind kind, float x, float y, float motionX, float motionY, float size, int color,
                 float lifetime, float baseSpeed, float maxRadius) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            this.kind = kind;
            this.texture = switch (kind) {
                case GLYPH -> GLYPH_TEXTURES[random.nextInt(GLYPH_TEXTURES.length)];
                case THINGS -> THING_TEXTURES[random.nextInt(THING_TEXTURES.length)];
                default -> TEXTURES.get(kind);
            };
            this.x = this.prevX = this.spawnX = x;
            this.y = this.prevY = this.spawnY = y;
            this.motionX = motionX;
            this.motionY = motionY;
            this.size = size;
            this.color = color;
            this.baseSpeed = baseSpeed;
            this.maxRadius = maxRadius;
            int base = (int) (lifetime * 20);
            this.life = base + (int) (random.nextDouble() * (int) (base * 0.2));
            this.age = life;
            this.rotation = this.prevRotation = (float) (random.nextDouble() * 360);
            this.spin = (float) (random.nextDouble() * 4 - 2);
        }

        /** One step; returns whether the particle has died. */
        boolean step() {
            if (--age < 0) {
                return true;
            }
            prevX = x;
            prevY = y;
            float dx = x - spawnX;
            float dy = y - spawnY;
            float distance = (float) Math.sqrt(dx * dx + dy * dy);
            float ratio = Math.min(1, distance / maxRadius);
            float speed = baseSpeed * (1 - ratio * ratio);
            x += motionX * speed;
            y += motionY * speed;
            motionX *= 0.9f;
            motionY *= 0.81f;
            if (distance < maxRadius * 0.8f) {
                motionY += 0.001f;
            }
            prevRotation = rotation;
            rotation += spin;
            return false;
        }

        float alpha() {
            return Math.max(0, (float) age / life);
        }
    }

    private final List<Particle> particles = new ArrayList<>();
    private final long stepNanos;
    private long lastStep;

    /** Particles that advance one step every {@code stepNanos}. */
    public GuiParticles(long stepNanos) {
        if (stepNanos <= 0) {
            throw new IllegalArgumentException("Step must be positive: " + stepNanos);
        }
        this.stepNanos = stepNanos;
    }

    public boolean isEmpty() {
        return particles.isEmpty();
    }

    /** Adds one particle; {@code lifetime} lasts {@code lifetime * 20} steps, give or take a fifth. */
    public void spawn(ParticleKind kind, float x, float y, float motionX, float motionY, float size, int color,
                      float lifetime, float baseSpeed, float maxRadius) {
        if (particles.isEmpty()) {
            // Nothing stepped while there were no particles: start the step clock afresh.
            lastStep = System.nanoTime();
        }
        particles.add(new Particle(kind, x, y, motionX, motionY, size, color, lifetime, baseSpeed, maxRadius));
    }

    /** Advances the particles by the steps due since the last call; returns the part of a step left over. */
    private float advance() {
        long now = System.nanoTime();
        if (lastStep == 0 || particles.isEmpty()) {
            lastStep = now;
            return 0;
        }
        long steps = (now - lastStep) / stepNanos;
        for (int i = 0; i < Math.min(steps, 200); i++) {
            particles.removeIf(Particle::step);
        }
        lastStep += steps * stepNanos;
        return (now - lastStep) / (float) stepNanos;
    }

    /**
     * Steps and draws the particles; network nodes within {@code linkDistance} of each other are
     * joined in {@code linkColor}, at most {@code maxLinks} lines per node.
     */
    public void draw(GuiGraphics graphics, float linkDistance, int maxLinks, int linkColor) {
        float partial = Math.min(1, advance());
        float pixel = (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
        List<Particle> nodes = new ArrayList<>();
        for (Particle particle : particles) {
            float alpha = particle.alpha();
            if (alpha <= 0.01f) {
                continue;
            }
            float px = particle.prevX + (particle.x - particle.prevX) * partial;
            float py = particle.prevY + (particle.y - particle.prevY) * partial;
            float rotation = particle.prevRotation + (particle.rotation - particle.prevRotation) * partial;
            int color = Argb.fade(particle.color | 0xFF000000, alpha);
            switch (particle.kind) {
                case NETWORK2D -> nodes.add(particle);
                case CUBE, PYRAMID -> {
                    Draw.glowSprite(graphics, BLOOM, px, py, particle.size * 5, 0, color);
                    wireframe(graphics, particle.kind == ParticleKind.CUBE, px, py, particle.size, rotation, pixel, color);
                }
                default -> Draw.glowSprite(graphics, particle.texture, px, py, particle.size, rotation, color);
            }
        }
        links(graphics, linkDistance, maxLinks, linkColor, nodes, partial, pixel);
    }

    /** A spinning wireframe: turned about X by 0.7 of {@code degrees}, then about Y by all of it, seen flat. */
    private static void wireframe(GuiGraphics graphics, boolean cube, float x, float y, float size, float degrees,
                                  float pixel, int color) {
        float[][] points = cube ? CUBE : PYRAMID;
        int[][] edges = cube ? CUBE_EDGES : PYRAMID_EDGES;
        float scale = cube ? size / 2 : size;
        double yaw = Math.toRadians(degrees);
        double pitch = Math.toRadians(degrees * 0.7f);
        float[] sx = new float[points.length];
        float[] sy = new float[points.length];
        for (int i = 0; i < points.length; i++) {
            float px = points[i][0];
            float py = points[i][1];
            float pz = points[i][2];
            float ry = (float) (py * Math.cos(pitch) - pz * Math.sin(pitch));
            float rz = (float) (py * Math.sin(pitch) + pz * Math.cos(pitch));
            float rx = (float) (px * Math.cos(yaw) + rz * Math.sin(yaw));
            sx[i] = x + rx * scale;
            sy[i] = y + ry * scale;
        }
        for (int[] edge : edges) {
            Draw.line(graphics, sx[edge[0]], sy[edge[0]], sx[edge[1]], sy[edge[1]], pixel, color);
        }
    }

    /** Joins each node to its nearest neighbours within reach, up to the link limit on both ends. */
    private static void links(GuiGraphics graphics, float reach, int limit, int accent, List<Particle> nodes,
                              float partial, float pixel) {
        if (nodes.size() < 2) {
            return;
        }
        int count = nodes.size();
        float[] xs = new float[count];
        float[] ys = new float[count];
        int[] links = new int[count];
        for (int i = 0; i < count; i++) {
            Particle node = nodes.get(i);
            xs[i] = node.prevX + (node.x - node.prevX) * partial;
            ys[i] = node.prevY + (node.y - node.prevY) * partial;
        }
        boolean[][] joined = new boolean[count][count];
        for (int i = 0; i < count; i++) {
            if (links[i] >= limit) {
                continue;
            }
            List<Integer> near = new ArrayList<>();
            for (int j = 0; j < count; j++) {
                if (j != i) {
                    near.add(j);
                }
            }
            final int from = i;
            near.sort((a, b) -> Float.compare(distance(xs, ys, from, a), distance(xs, ys, from, b)));
            for (Iterator<Integer> it = near.iterator(); it.hasNext() && links[i] < limit; ) {
                int j = it.next();
                float distance = distance(xs, ys, i, j);
                if (distance >= reach) {
                    break;
                }
                if (links[j] >= limit || joined[i][j] || distance <= 0.01f) {
                    continue;
                }
                float alpha = Math.min(1 - distance / reach, Math.min(nodes.get(i).alpha(), nodes.get(j).alpha()));
                Draw.line(graphics, xs[i], ys[i], xs[j], ys[j], pixel, Argb.fade(accent | 0xFF000000, alpha));
                joined[i][j] = joined[j][i] = true;
                links[i]++;
                links[j]++;
            }
        }
    }

    private static float distance(float[] xs, float[] ys, int a, int b) {
        float dx = xs[a] - xs[b];
        float dy = ys[a] - ys[b];
        return (float) Math.sqrt(dx * dx + dy * dy);
    }
}
