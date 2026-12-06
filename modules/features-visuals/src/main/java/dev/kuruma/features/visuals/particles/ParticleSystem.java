package dev.kuruma.features.visuals.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * A set of particles: ticked on game ticks, drawn each frame. Particles face the camera as the
 * reference draws them (its billboard leaves textures mirrored and upside down, which a random
 * turn hides; flames stay upright). Every textured particle adds light onto the scene and is
 * depth tested; shapes are thin lines in a soft glow; network particles are joined by lines that
 * fade with distance. Each render type is filled once a frame.
 */
public final class ParticleSystem {

    /** The reference draws particles at 7 hundredths of a block per unit of scale. */
    private static final float UNIT = 0.07f;
    private static final float SQRT_3 = (float) Math.sqrt(3);
    private static final float SQRT_6 = (float) Math.sqrt(6);
    private static final float SHAPE_LINE_WIDTH = 1;
    /** Cube corners are numbered (x>0)*4 + (y>0)*2 + (z>0): the twelve edges, then the four long diagonals. */
    private static final int[] CUBE_EDGES = {0, 4, 4, 5, 5, 1, 1, 0, 2, 6, 6, 7, 7, 3, 3, 2, 0, 2, 4, 6, 5, 7, 1, 3,
        0, 7, 4, 3, 1, 6, 5, 2};
    /** Tetrahedron: apex 0 towards the viewer, base 1-2-3. */
    private static final int[] PYRAMID_EDGES = {1, 2, 2, 3, 3, 1, 0, 1, 0, 2, 0, 3};
    private static final float[] STYLE4_TRIANGLE = {0, 0.35f, 0, 0, -0.35f, 0.5f,
        -0.433f, -0.35f, -0.25f, 0.433f, -0.35f, -0.25f};

    /** Emits the wire geometry in a supplied model matrix into a position-colour line buffer. */
    public static void style4Wireframe(VertexConsumer lines, org.joml.Matrix4f model, boolean cube, int color) {
        if (cube) {
            for (int index : CUBE_EDGES) {
                lines.addVertex(model, (index & 4) == 0 ? -0.5f : 0.5f, (index & 2) == 0 ? -0.5f : 0.5f,
                    (index & 1) == 0 ? -0.5f : 0.5f).setColor(color);
            }
        } else {
            for (int index : PYRAMID_EDGES) {
                int vertex = index * 3;
                lines.addVertex(model, STYLE4_TRIANGLE[vertex], STYLE4_TRIANGLE[vertex + 1], STYLE4_TRIANGLE[vertex + 2])
                    .setColor(color);
            }
        }
    }

    private final List<Particle> particles = new ArrayList<>();
    private final Map<WorldTexture, List<Particle>> byTexture = new IdentityHashMap<>();
    private final List<Particle> shapes = new ArrayList<>();
    private final List<Particle> network = new ArrayList<>();
    private final Quaternionf camera = new Quaternionf();
    /** The billboard's axes this frame, in world space and scaled to the reference's unit. */
    private final Vector3f right = new Vector3f();
    private final Vector3f up = new Vector3f();
    private final Vector3f back = new Vector3f();
    private final Quaternionf turn = new Quaternionf();
    private final Vector3f offset = new Vector3f();
    private final Vector3f normal = new Vector3f();
    private final Vector3f[] vertices = new Vector3f[8];
    private float linkDistance = 3;
    private int maxLinks = Integer.MAX_VALUE;
    private boolean distanceFade;
    private final it.unimi.dsi.fastutil.longs.LongOpenHashSet linked = new it.unimi.dsi.fastutil.longs.LongOpenHashSet();
    private final it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap<List<Particle>> cells =
        new it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap<>();
    private final List<Particle> near = new ArrayList<>();
    private final List<List<Particle>> spareCells = new ArrayList<>();

    public ParticleSystem() {
        for (int i = 0; i < vertices.length; i++) {
            vertices[i] = new Vector3f();
        }
    }

    public void add(Particle particle) {
        particles.add(particle);
    }

    public void clear() {
        particles.clear();
    }

    public int size() {
        return particles.size();
    }

    public boolean isEmpty() {
        return particles.isEmpty();
    }

    /** How far apart network particles may be and still be joined. */
    public void linkDistance(float distance) {
        linkDistance = distance;
    }

    /** One game tick for every particle; spent ones are removed. */
    public void tick() {
        particles.removeIf(Particle::tick);
    }

    /**
     * One game tick, particles out of the last frame's sight ticking slowly (see
     * {@link Particle#tick(boolean)}) and skipped when drawing. With no frame seen yet all count as seen.
     */
    public void tick(net.minecraft.client.renderer.culling.Frustum sight) {
        if (sight == null) {
            tick();
            return;
        }
        particles.removeIf(particle -> {
            float size = particle.scale * UNIT;
            return particle.tick(sight.isVisible(new net.minecraft.world.phys.AABB(particle.x - size, particle.y - size,
                particle.z - size, particle.x + size, particle.y + size, particle.z + size)));
        });
    }

    /**
     * Network links as the ambient particles draw them: each particle joins at most {@code maxLinks}
     * of its nearest neighbours (fewer when far from the camera), and far links fade.
     */
    public void linkLimit(int maxLinks, boolean distanceFade) {
        this.maxLinks = maxLinks;
        this.distanceFade = distanceFade;
    }

    public void render(WorldRender.Context context, ParticleColors colors) {
        if (particles.isEmpty()) {
            return;
        }
        float partial = context.partialTick();
        Vec3 view = context.camera();
        PoseStack.Pose pose = context.pose().last();
        camera.set(Minecraft.getInstance().gameRenderer.getMainCamera().rotation());
        // The reference's billboard mirrors x and z; its axes are worked out once a frame, not per corner.
        camera.transform(right.set(-UNIT, 0, 0));
        camera.transform(up.set(0, UNIT, 0));
        camera.transform(back.set(0, 0, -UNIT));
        for (List<Particle> list : byTexture.values()) {
            list.clear();
        }
        shapes.clear();
        network.clear();
        for (Particle particle : particles) {
            if (!particle.visible) {
                continue;
            }
            switch (particle.look) {
                case NETWORK -> network.add(particle);
                case CUBE, PYRAMID -> shapes.add(particle);
                default -> byTexture.computeIfAbsent(particle.texture, key -> new ArrayList<>()).add(particle);
            }
        }
        for (Map.Entry<WorldTexture, List<Particle>> entry : byTexture.entrySet()) {
            if (entry.getValue().isEmpty()) {
                continue;
            }
            RenderType type = entry.getKey().type(WorldPipelines.Blend.ADD, true);
            if (type == null) {
                continue;
            }
            VertexConsumer consumer = context.buffers().getBuffer(type);
            for (Particle particle : entry.getValue()) {
                sprite(consumer, pose, particle, view, partial, colors);
            }
        }
        if (!shapes.isEmpty()) {
            RenderType glow = ParticleLook.GLOW.type(WorldPipelines.Blend.ADD, true);
            if (glow != null) {
                VertexConsumer consumer = context.buffers().getBuffer(glow);
                for (Particle particle : shapes) {
                    halo(consumer, pose, particle, view, partial, colors);
                }
            }
        }
        if (!shapes.isEmpty() || network.size() > 1) {
            VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
            for (Particle particle : shapes) {
                shape(lines, pose, particle, view, partial, colors);
            }
            links(lines, pose, view, partial, colors);
        }
    }

    private static float lerp(float from, float to, float t) {
        return from + (to - from) * t;
    }

    /** The camera-relative world offset of a point in the particle's billboard plane, into {@link #offset}. */
    private Vector3f facing(float x, float y, float z) {
        return offset.set(right.x * x + up.x * y + back.x * z, right.y * x + up.y * y + back.y * z,
            right.z * x + up.z * y + back.z * z);
    }

    private void sprite(VertexConsumer consumer, PoseStack.Pose pose, Particle particle, Vec3 view, float partial,
                        ParticleColors colors) {
        float alpha = particle.alpha(partial);
        float size = particle.scale;
        float half = size / 2;
        float x = (float) (lerp(particle.px, particle.x, partial) - view.x);
        float y = (float) (lerp(particle.py, particle.y, partial) - view.y);
        float z = (float) (lerp(particle.pz, particle.z, partial) - view.z);
        double radians = Math.toRadians(particle.look.upright() ? 180 : lerp(particle.previousAngle, particle.angle, partial));
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        int c1;
        int c2;
        int c3;
        int c4;
        if (colors.cornered()) {
            c1 = colors.corner(0, alpha);
            c2 = colors.corner(90, alpha);
            c3 = colors.corner(180, alpha);
            c4 = colors.corner(270, alpha);
        } else {
            c1 = c2 = c3 = c4 = colors.solid(particle, alpha);
        }
        // The quad spans 0..size and turns about its middle, which stays size/2 off the particle.
        corner(consumer, pose, x, y, z, half, cos, sin, 0, size, 0, 1, c1);
        corner(consumer, pose, x, y, z, half, cos, sin, size, size, 1, 1, c2);
        corner(consumer, pose, x, y, z, half, cos, sin, size, 0, 1, 0, c3);
        corner(consumer, pose, x, y, z, half, cos, sin, 0, 0, 0, 0, c4);
    }

    private void corner(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float half,
                        float cos, float sin, float u, float v, float texU, float texV, int color) {
        float a = u - half;
        float b = v - half;
        Vector3f at = facing(a * cos - b * sin + half, a * sin + b * cos + half, 0);
        consumer.addVertex(pose, x + at.x, y + at.y, z + at.z).setUv(texU, texV).setColor(color);
    }

    /** The soft glow behind a shape, five times its size, centred on it. */
    private void halo(VertexConsumer consumer, PoseStack.Pose pose, Particle particle, Vec3 view, float partial,
                      ParticleColors colors) {
        float alpha = particle.alpha(partial);
        float half = particle.scale / 2;
        float glow = particle.scale * 5;
        float x = (float) (lerp(particle.px, particle.x, partial) - view.x);
        float y = (float) (lerp(particle.py, particle.y, partial) - view.y);
        float z = (float) (lerp(particle.pz, particle.z, partial) - view.z);
        int c1;
        int c2;
        int c3;
        int c4;
        if (colors.cornered()) {
            c1 = colors.corner(particle.colorOffset, alpha);
            c2 = colors.corner(particle.colorOffset + 90, alpha);
            c3 = colors.corner(particle.colorOffset + 180, alpha);
            c4 = colors.corner(particle.colorOffset + 270, alpha);
        } else {
            c1 = c2 = c3 = c4 = colors.palette() == null || colors.own() ? colors.solid(particle, alpha)
                : dev.kuruma.api.anim.ColorCycles.fade(
                    dev.kuruma.api.anim.ColorCycles.wave(colors.palette(), particle.colorOffset, colors.now()), alpha);
        }
        float lo = half - glow / 2;
        float hi = half + glow / 2;
        glowCorner(consumer, pose, x, y, z, lo, hi, half, 0, 1, c1);
        glowCorner(consumer, pose, x, y, z, hi, hi, half, 1, 1, c2);
        glowCorner(consumer, pose, x, y, z, hi, lo, half, 1, 0, c3);
        glowCorner(consumer, pose, x, y, z, lo, lo, half, 0, 0, c4);
    }

    private void glowCorner(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                            float u, float v, float depth, float texU, float texV, int color) {
        Vector3f at = facing(u, v, depth);
        consumer.addVertex(pose, x + at.x, y + at.y, z + at.z).setUv(texU, texV).setColor(color);
    }

    private void shape(VertexConsumer lines, PoseStack.Pose pose, Particle particle, Vec3 view, float partial,
                       ParticleColors colors) {
        float alpha = particle.alpha(partial);
        int color = colors.solid(particle, alpha);
        float size = particle.scale;
        float half = size / 2;
        float x = (float) (lerp(particle.px, particle.x, partial) - view.x);
        float y = (float) (lerp(particle.py, particle.y, partial) - view.y);
        float z = (float) (lerp(particle.pz, particle.z, partial) - view.z);
        float angle = (float) Math.toRadians(lerp(particle.previousAngle, particle.angle, partial));
        if (particle.look == ParticleLook.CUBE) {
            turn.rotationY(angle).rotateX(angle * 0.7f);
            int i = 0;
            for (int sx = -1; sx <= 1; sx += 2) {
                for (int sy = -1; sy <= 1; sy += 2) {
                    for (int sz = -1; sz <= 1; sz += 2) {
                        vertices[i++].set(sx * half, sy * half, sz * half);
                    }
                }
            }
            place(8, x, y, z, half);
            for (int e = 0; e < CUBE_EDGES.length; e += 2) {
                segment(lines, pose, vertices[CUBE_EDGES[e]], vertices[CUBE_EDGES[e + 1]], color);
            }
        } else {
            // the reference spins the tetrahedron about z by the angle, then about y (ADR-0497)
            turn.rotationZ(angle).rotateY(angle);
            vertices[0].set(0, 0, size * SQRT_6 / 4f);
            vertices[1].set(-half, -size * SQRT_3 / 6f, -size * SQRT_6 / 12f);
            vertices[2].set(half, -size * SQRT_3 / 6f, -size * SQRT_6 / 12f);
            vertices[3].set(0, size * SQRT_3 / 3f, -size * SQRT_6 / 12f);
            place(4, x, y, z, half);
            for (int e = 0; e < PYRAMID_EDGES.length; e += 2) {
                segment(lines, pose, vertices[PYRAMID_EDGES[e]], vertices[PYRAMID_EDGES[e + 1]], color);
            }
        }
    }

    /**
     * Turns the first {@code count} vertices in the world's own axes and puts them about the shape's centre, which stands
     * where the reference's does (half a size off the particle in the billboard). The reference turned the shape in the
     * billboard's axes, so it looked the same from every side, a drawing of a cube that followed the camera; turned in the
     * world, it shows its sides as the player walks round it (ADR-0497).
     */
    private void place(int count, float x, float y, float z, float half) {
        Vector3f centre = facing(half, half, half);
        float cx = x + centre.x;
        float cy = y + centre.y;
        float cz = z + centre.z;
        for (int i = 0; i < count; i++) {
            Vector3f v = turn.transform(vertices[i]);
            v.set(cx + v.x * UNIT, cy + v.y * UNIT, cz + v.z * UNIT);
        }
    }

    private void segment(VertexConsumer lines, PoseStack.Pose pose, Vector3f a, Vector3f b, int color) {
        normal.set(b).sub(a);
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, a.x, a.y, a.z).setColor(color).setNormal(pose, normal).setLineWidth(SHAPE_LINE_WIDTH);
        lines.addVertex(pose, b.x, b.y, b.z).setColor(color).setNormal(pose, normal).setLineWidth(SHAPE_LINE_WIDTH);
    }

    private static long cell(int x, int y, int z) {
        return ((long) x & 0x1FFFFF) << 42 | ((long) y & 0x1FFFFF) << 21 | (long) z & 0x1FFFFF;
    }

    /**
     * Joins pairs of network particles closer than the link distance, fading with distance, each pair
     * once. Neighbours come from a grid of link-distance cells, so the cost grows with the particles,
     * not their square.
     */
    private void links(VertexConsumer lines, PoseStack.Pose pose, Vec3 view, float partial, ParticleColors colors) {
        int count = network.size();
        if (count < 2) {
            return;
        }
        float max = linkDistance;
        float maxSquared = max * max;
        for (List<Particle> list : cells.values()) {
            list.clear();
            spareCells.add(list);
        }
        cells.clear();
        for (int i = 0; i < count; i++) {
            Particle particle = network.get(i);
            particle.index = i;
            long key = cell((int) Math.floor(particle.x / max), (int) Math.floor(particle.y / max), (int) Math.floor(particle.z / max));
            List<Particle> list = cells.get(key);
            if (list == null) {
                list = spareCells.isEmpty() ? new ArrayList<>() : spareCells.remove(spareCells.size() - 1);
                cells.put(key, list);
            }
            list.add(particle);
        }
        linked.clear();
        Vector3f a = vertices[0];
        Vector3f b = vertices[1];
        for (int i = 0; i < count; i++) {
            Particle p1 = network.get(i);
            float x1 = lerp(p1.px, p1.x, partial);
            float y1 = lerp(p1.py, p1.y, partial) + 0.1f;
            float z1 = lerp(p1.pz, p1.z, partial);
            float alpha1 = p1.alpha(partial);
            double cameraSquared = (x1 - view.x) * (x1 - view.x) + (y1 - view.y) * (y1 - view.y) + (z1 - view.z) * (z1 - view.z);
            int allowed = maxLinks;
            if (distanceFade && cameraSquared >= 100) {
                allowed = Math.max(1, cameraSquared < 400 ? maxLinks / 2 : maxLinks / 4);
            }
            near.clear();
            int cx = (int) Math.floor(p1.x / max);
            int cy = (int) Math.floor(p1.y / max);
            int cz = (int) Math.floor(p1.z / max);
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        List<Particle> list = cells.get(cell(cx + dx, cy + dy, cz + dz));
                        if (list == null) {
                            continue;
                        }
                        for (Particle other : list) {
                            float ox = other.x - p1.x;
                            float oy = other.y - p1.y;
                            float oz = other.z - p1.z;
                            if (ox * ox + oy * oy + oz * oz <= maxSquared) {
                                near.add(other);
                            }
                        }
                    }
                }
            }
            if (near.size() > allowed) {
                // The nearest first; the particle itself is among them and takes a place, as in the reference.
                near.sort((m, n) -> Float.compare(squared(m, p1), squared(n, p1)));
            }
            int drawn = 0;
            for (int k = 0; k < near.size() && k < allowed && drawn < allowed; k++) {
                Particle p2 = near.get(k);
                if (p2 == p1) {
                    continue;
                }
                long pair = p1.index < p2.index ? (long) p1.index * count + p2.index : (long) p2.index * count + p1.index;
                if (!linked.add(pair)) {
                    continue;
                }
                float dx = lerp(p2.px, p2.x, partial) - x1;
                float dy = lerp(p2.py, p2.y, partial) + 0.1f - y1;
                float dz = lerp(p2.pz, p2.z, partial) - z1;
                float squared = dx * dx + dy * dy + dz * dz;
                if (squared >= maxSquared || squared <= 0.0001f) {
                    continue;
                }
                float alpha = Math.min(1 - (float) Math.sqrt(squared) / max, Math.min(alpha1, p2.alpha(partial)));
                if (distanceFade && cameraSquared > 100) {
                    alpha *= Math.max(0.1f, 1.0f - (float) (cameraSquared - 100) / 300);
                }
                a.set((float) (x1 - view.x), (float) (y1 - view.y), (float) (z1 - view.z));
                b.set(a.x + dx, a.y + dy, a.z + dz);
                int c1 = colors.solid(p1, alpha);
                int c2 = colors.solid(p2, alpha);
                normal.set(dx, dy, dz).normalize();
                lines.addVertex(pose, a.x, a.y, a.z).setColor(c1).setNormal(pose, normal).setLineWidth(SHAPE_LINE_WIDTH);
                lines.addVertex(pose, b.x, b.y, b.z).setColor(c2).setNormal(pose, normal).setLineWidth(SHAPE_LINE_WIDTH);
                drawn++;
            }
        }
    }

    private static float squared(Particle a, Particle b) {
        float dx = a.x - b.x;
        float dy = a.y - b.y;
        float dz = a.z - b.z;
        return dx * dx + dy * dy + dz * dz;
    }
}
