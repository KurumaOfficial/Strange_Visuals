package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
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
    private boolean overflowWarned;

    GlowMesh(int solidQuads, int sheetQuads, int lightQuads) {
        // A clear quad of the solid layer still hides what is drawn behind it later, so it is kept.
        solid = new Layer(solidQuads, false);
        sheet = new Layer(sheetQuads, true);
        light = new Layer(lightQuads, true);
    }

    /** A sheet with {@code near} on its first two corners and {@code far} on the last two. */
    void body(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int near, int far) {
        float gain = surface(a, b, c, d);
        put(sheet, a, b, c, d, gain(near, gain), gain(near, gain), gain(far, gain), gain(far, gain));
    }

    void bodyQuad(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int colorA, int colorB, int colorC, int colorD) {
        float gain = surface(a, b, c, d);
        put(sheet, a, b, c, d, gain(colorA, gain), gain(colorB, gain), gain(colorC, gain), gain(colorD, gain));
    }

    /** Light with {@code near} on the first two corners and {@code far} on the last two. */
    void light(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int near, int far) {
        put(light, a, b, c, d, near, near, far, far);
    }

    void lightQuad(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int colorA, int colorB, int colorC, int colorD) {
        put(light, a, b, c, d, colorA, colorB, colorC, colorD);
    }

    /** A depth-writing surface with a normal per corner. */
    void bodySmooth(Vector3f a, Vector3f b, Vector3f c, Vector3f d, Vector3f na, Vector3f nb, Vector3f nc,
                    Vector3f nd, int colorA, int colorB, int colorC, int colorD) {
        put(solid, a, b, c, d, gain(colorA, corner(a, na)), gain(colorB, corner(b, nb)),
            gain(colorC, corner(c, nc)), gain(colorD, corner(d, nd)));
    }

    /** Light on the silhouette of a smooth surface, strongest where it turns away from the eye. */
    void rimSmooth(Vector3f a, Vector3f b, Vector3f c, Vector3f d, Vector3f na, Vector3f nb, Vector3f nc,
                   Vector3f nd, int rgb, float strength) {
        put(light, a, b, c, d, argb(rgb, rim(a, na) * strength), argb(rgb, rim(b, nb) * strength),
            argb(rgb, rim(c, nc) * strength), argb(rgb, rim(d, nd) * strength));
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

    private float surface(Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        edge.set(b).sub(a);
        across.set(d).sub(a);
        edge.cross(across, normal);
        float length = normal.length();
        if (length < 1.0e-6f) {
            return 1.0f;
        }
        normal.div(length);
        middle.set(a).add(b).add(c).add(d).mul(0.25f);
        float distance = middle.length();
        if (distance < 1.0e-6f) {
            return 1.0f;
        }
        float facing = Math.abs(normal.dot(middle) / distance);
        return Math.min(2.7f, 1.0f / Math.max(0.17f, facing)) * (0.6f + 0.4f * Math.abs(normal.dot(KEY_LIGHT)));
    }

    /** How directly the surface at {@code at} faces the eye, 0..1. */
    private static float facing(Vector3f at, Vector3f normal) {
        float distance = at.length();
        if (distance < 1.0e-6f) {
            return 1.0f;
        }
        // The eye is at the origin: the direction to it is -at.
        return Math.abs(-normal.dot(at) / distance);
    }

    private static float corner(Vector3f at, Vector3f normal) {
        float facing = facing(at, normal);
        return Math.min(2.7f, 1.0f / Math.max(0.17f, facing)) * (0.6f + 0.4f * Math.abs(normal.dot(KEY_LIGHT)));
    }

    private static float rim(Vector3f at, Vector3f normal) {
        return (float) Math.pow(1.0f - facing(at, normal), 2.2);
    }

    private static int gain(int argb, float amount) {
        return Math.min(255, Math.round((argb >>> 24) * amount)) << 24 | argb & 0xFFFFFF;
    }

    private void put(Layer layer, Vector3f a, Vector3f b, Vector3f c, Vector3f d, int ca, int cb, int cc, int cd) {
        if (layer.quads == layer.capacity) {
            if (!overflowWarned) {
                overflowWarned = true;
                LOGGER.warn("A glow mesh is full at {} quads; further quads this frame are left out", layer.capacity);
            }
            return;
        }
        int vertex = layer.quads++ * 4;
        layer.store(vertex, a, ca);
        layer.store(vertex + 1, b, cb);
        layer.store(vertex + 2, c, cc);
        layer.store(vertex + 3, d, cd);
    }

    /** {@code rgb} with an alpha of {@code alpha} (0..1, clamped), rounded to the nearest step. */
    static int argb(int rgb, float alpha) {
        int clamped = Math.max(0, Math.min(255, Math.round(alpha * 255.0f)));
        return clamped << 24 | rgb & 0xFFFFFF;
    }

    /** Linear blend of two RGB colours, each channel rounded. */
    static int mix(int from, int to, float amount) {
        float t = Math.max(0.0f, Math.min(1.0f, amount));
        int r = Math.round((from >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * t);
        int g = Math.round((from >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * t);
        int b = Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * t);
        return r << 16 | g << 8 | b;
    }

    static int lift(int rgb, float amount) {
        return mix(rgb, 0xFFFFFF, amount);
    }

    static int deepen(int rgb, float amount) {
        return mix(rgb, 0x000000, amount);
    }

    static float smoothstep(float from, float to, float x) {
        float t = Math.max(0.0f, Math.min(1.0f, (x - from) / (to - from)));
        return t * t * (3.0f - 2.0f * t);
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

        Layer(int capacity, boolean skipClear) {
            this.capacity = capacity;
            this.skipClear = skipClear;
            positions = new float[capacity * 12];
            colors = new int[capacity * 4];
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
