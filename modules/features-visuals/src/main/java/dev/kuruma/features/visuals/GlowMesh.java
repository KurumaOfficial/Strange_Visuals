package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.Argb;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lit glass-and-light quads for camera-relative effects, collected over a frame and drawn in three
 * passes: a depth-writing translucent surface lit per corner, a translucent sheet whose opacity grows
 * where it is seen edge-on, and light added onto the scene. The camera is at the origin.
 *
 * <p>Sheet opacity is multiplied by {@code min(2.7, 1 / max(0.17, facing))} times
 * {@code 0.6 + 0.4 * |normal . key light|}; rim light is {@code (1 - facing)^2.2}.
 */
final class GlowMesh {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/glowmesh");
    private static final Vector3f KEY_LIGHT = new Vector3f(-0.42f, 0.78f, -0.46f).normalize();

    private final Layer solid;
    private final Layer sheet;
    private final Layer light;
    private final Vector3f edge = new Vector3f();
    private final Vector3f across = new Vector3f();
    private final Vector3f normal = new Vector3f();
    private final Vector3f middle = new Vector3f();

    GlowMesh(int solidQuads, int sheetQuads, int lightQuads) {
        // A clear quad of the solid layer still hides what is drawn behind it later, so it is kept.
        solid = new Layer(solidQuads, false);
        sheet = new Layer(sheetQuads, true);
        light = new Layer(lightQuads, true);
    }

    /** Glass with {@code near} on corners a and b and {@code far} on c and d. */
    void glassBand(int near, int far, Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        glass(near, near, far, far, a, b, c, d);
    }

    /** Glass coloured per corner; its opacity grows where the eye sees it edge-on. */
    void glass(int colorA, int colorB, int colorC, int colorD, Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        float boost = surface(a, b, c, d);
        sheet.add(a, b, c, d, scaleAlpha(colorA, boost), scaleAlpha(colorB, boost), scaleAlpha(colorC, boost),
            scaleAlpha(colorD, boost));
    }

    /** Light with {@code near} on corners a and b and {@code far} on c and d. */
    void glowBand(int near, int far, Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        light.add(a, b, c, d, near, near, far, far);
    }

    void glow(int colorA, int colorB, int colorC, int colorD, Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        light.add(a, b, c, d, colorA, colorB, colorC, colorD);
    }

    /** A depth-writing surface lit at each corner by that corner's unit normal. */
    void solid(int colorA, int colorB, int colorC, int colorD, Vector3f a, Vector3f b, Vector3f c, Vector3f d,
               Vector3f normalA, Vector3f normalB, Vector3f normalC, Vector3f normalD) {
        solid.add(a, b, c, d, scaleAlpha(colorA, lighting(normalA, a, false)), scaleAlpha(colorB, lighting(normalB, b, false)),
            scaleAlpha(colorC, lighting(normalC, c, false)), scaleAlpha(colorD, lighting(normalD, d, false)));
    }

    /** Light on the silhouette of a smooth surface, strongest where it turns away from the eye. */
    void rim(int rgb, float strength, Vector3f a, Vector3f b, Vector3f c, Vector3f d, Vector3f normalA, Vector3f normalB,
             Vector3f normalC, Vector3f normalD) {
        light.add(a, b, c, d, argb(rgb, strength * edgeLight(a, normalA)), argb(rgb, strength * edgeLight(b, normalB)),
            argb(rgb, strength * edgeLight(c, normalC)), argb(rgb, strength * edgeLight(d, normalD)));
    }

    boolean isEmpty() {
        return solid.quads == 0 && sheet.quads == 0 && light.quads == 0;
    }

    void clear() {
        solid.quads = 0;
        sheet.quads = 0;
        light.quads = 0;
    }

    /** Draws what was collected - solid, then sheet, then light - and empties the mesh. */
    void draw(WorldRender.Context context) {
        Matrix4f pose = context.pose().last().pose();
        // The render types are read here, not kept: they exist only once the game is running.
        solid.draw(context, pose, WorldPipelines.TRANSLUCENT_QUADS_DEPTH);
        sheet.draw(context, pose, WorldPipelines.TRANSLUCENT_QUADS);
        light.draw(context, pose, WorldPipelines.GLOW_QUADS);
        clear();
    }

    /** The sheet gain of a quad, from the normal of its first corner's two edges and its middle. */
    private float surface(Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        edge.set(b).sub(a);
        across.set(d).sub(a);
        edge.cross(across, normal);
        middle.set(a).add(b).add(c).add(d).mul(0.25f);
        return lighting(normal, middle, true);
    }

    /**
     * {@code min(2.7, 1 / max(0.17, facing)) * (0.6 + 0.4 |n . key|)} for the surface with normal
     * {@code n} at {@code at}; {@code normalise} when {@code n} is not yet of unit length. A degenerate
     * surface, or one at the eye, gains nothing.
     */
    private static float lighting(Vector3f n, Vector3f at, boolean normalise) {
        float size = normalise ? n.length() : 1.0f;
        float away = at.length();
        if (size < 1.0e-6f || away < 1.0e-6f) {
            return 1.0f;
        }
        float facing = Math.abs(n.dot(at)) / size / away;
        float thickness = 1.0f / Math.max(0.17f, facing);
        float diffuse = 0.6f + 0.4f * Math.abs(n.dot(KEY_LIGHT)) / size;
        return Math.min(2.7f, thickness) * diffuse;
    }

    /** Light on a silhouette: {@code (1 - facing)^2.2}; at the eye itself, none. */
    private static float edgeLight(Vector3f at, Vector3f unitNormal) {
        float away = at.length();
        float facing = away < 1.0e-6f ? 1.0f : Math.abs(unitNormal.dot(at)) / away;
        return (float) Math.pow(1.0f - facing, 2.2);
    }

    private static int scaleAlpha(int argb, float factor) {
        int alpha = Math.round((argb >>> 24) * factor);
        return (alpha > 255 ? 255 : alpha) << 24 | argb & 0xFFFFFF;
    }

    /** {@code rgb} with an alpha of {@code alpha} (0..1, clamped), rounded to the nearest step. */
    static int argb(int rgb, float alpha) {
        return Math.clamp(Math.round(alpha * 255.0f), 0, 255) << 24 | rgb & 0xFFFFFF;
    }

    /** Linear blend of two RGB colours, each channel rounded; {@code amount} clamped to 0..1. */
    static int mix(int from, int to, float amount) {
        return Argb.mix(from | 0xFF000000, to | 0xFF000000, amount) & 0xFFFFFF;
    }

    static int lift(int rgb, float amount) {
        return mix(rgb, 0xFFFFFF, amount);
    }

    static int deepen(int rgb, float amount) {
        return mix(rgb, 0x000000, amount);
    }

    /** Hermite ease of {@code x} between two edges, clamped to 0..1. */
    static float smoothstep(float from, float to, float x) {
        float share = Math.clamp((x - from) / (to - from), 0.0f, 1.0f);
        return (3.0f - 2.0f * share) * share * share;
    }

    /** A repeatable value in 0..1 for an integer seed. */
    static float noise(int seed) {
        int mixed = seed * 0x9E3779B1;
        mixed = (mixed ^ mixed >>> 15) * 0x85EBCA6B;
        return ((mixed ^ mixed >>> 13) >>> 8 & 0xFFFF) / 65535.0f;
    }

    private static final class Layer {

        final int capacity;
        final boolean skipClear;
        final float[] positions;
        final int[] colors;
        int quads;
        boolean overflowWarned;

        Layer(int capacity, boolean skipClear) {
            this.capacity = capacity;
            this.skipClear = skipClear;
            positions = new float[capacity * 12];
            colors = new int[capacity * 4];
        }

        /** Adds one quad, or leaves it out with one warning when the layer is full. */
        void add(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int colorA, int colorB, int colorC, int colorD) {
            if (quads >= capacity) {
                if (!overflowWarned) {
                    overflowWarned = true;
                    LOGGER.warn("A glow mesh layer is full at {} quads; further quads this frame are left out", capacity);
                }
                return;
            }
            int first = 4 * quads++;
            store(first, a, colorA);
            store(first + 1, b, colorB);
            store(first + 2, c, colorC);
            store(first + 3, d, colorD);
        }

        void store(int vertex, Vector3f at, int color) {
            int index = vertex * 3;
            positions[index] = at.x;
            positions[index + 1] = at.y;
            positions[index + 2] = at.z;
            colors[vertex] = color;
        }

        void draw(WorldRender.Context context, Matrix4f pose, RenderType type) {
            if (quads == 0) {
                return;
            }
            VertexConsumer vertices = null;
            for (int quad = 0; quad < quads; quad++) {
                int first = quad * 4;
                if (skipClear && (colors[first] | colors[first + 1] | colors[first + 2] | colors[first + 3]) >>> 24 == 0) {
                    continue;
                }
                if (vertices == null) {
                    vertices = context.buffers().getBuffer(type);
                }
                for (int vertex = first; vertex < first + 4; vertex++) {
                    int p = vertex * 3;
                    vertices.addVertex(pose, positions[p], positions[p + 1], positions[p + 2]).setColor(colors[vertex]);
                }
            }
        }
    }
}
