package dev.kuruma.features.visuals.lightwear;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Arrays;
import org.joml.Vector3f;

/**
 * The quads of one frame of worn light, kept per layer until the game asks for them (ADR-0191).
 * Shading that depends on the viewer is worked out here, once, when a quad is added: a solid
 * surface grows denser where it is seen edge-on and where it faces a fixed light, a rim glows where
 * the surface turns away from the eye, and a sheet gets one such density for the whole quad.
 *
 * <p>Shapes are written in the body frame (feet at the origin, facing +z). A crown is written in its
 * own frame turned about the vertical axis; {@link #turn} sets that turn, and positions, normals and
 * the light are turned with it so the shading stays what it would be in the crown's own frame.
 * Arrays grow only when a frame needs more room than any frame before it.
 */
public final class WearMesh {

    /** Where a quad is drawn; see the feature for the render type of each. */
    public enum Layer {
        /** Translucent, writing depth. */
        SOLID,
        /** Translucent, depth tested only. */
        SHEET,
        /** Added onto the scene, depth tested only. */
        GLOW
    }

    private static final float LIGHT_X;
    private static final float LIGHT_Y;
    private static final float LIGHT_Z;

    static {
        Vector3f light = new Vector3f(-0.42f, 0.78f, -0.46f).normalize();
        LIGHT_X = light.x;
        LIGHT_Y = light.y;
        LIGHT_Z = light.z;
    }

    private static final int LAYERS = Layer.values().length;
    private static final float DENSEST = 2.7f;
    private static final float EDGE_ON = 0.17f;
    private static final double RIM_POWER = 2.2;

    private final float[][] positions = new float[LAYERS][];
    private final int[][] colors = new int[LAYERS][];
    private final int[] used = new int[LAYERS];
    private final Vector3f eye = new Vector3f();
    private final Vector3f light = new Vector3f();
    private final Vector3f[] corner = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
    private final Vector3f[] facing = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
    private final Vector3f side = new Vector3f();
    private final Vector3f across = new Vector3f();
    private final Vector3f plane = new Vector3f();
    private final Vector3f look = new Vector3f();
    private float cos = 1.0f;
    private float sin;

    public WearMesh() {
        for (int layer = 0; layer < LAYERS; layer++) {
            positions[layer] = new float[3 * 1024];
            colors[layer] = new int[1024];
        }
    }

    /** Empties every layer for a new frame; {@code viewer} is the eye in the body frame. */
    public void clear(Vector3f viewer) {
        Arrays.fill(used, 0);
        eye.set(viewer);
        turn(0.0f);
    }

    /** Turns what follows by {@code radians} about the vertical axis, as {@code PoseStack.mulPose(rotationY)} would. */
    public void turn(float radians) {
        cos = (float) Math.cos(radians);
        sin = (float) Math.sin(radians);
        rotate(light.set(LIGHT_X, LIGHT_Y, LIGHT_Z));
    }

    /** Vertices written to {@code layer} this frame. */
    public int vertices(Layer layer) {
        return used[layer.ordinal()];
    }

    /** A solid quad with a normal and a colour per corner; the alpha of each corner thickens with the shading there. */
    public void solid(Vector3f a, Vector3f b, Vector3f c, Vector3f d, Vector3f na, Vector3f nb, Vector3f nc,
                      Vector3f nd, int ca, int cb, int cc, int cd) {
        load(a, b, c, d);
        loadNormals(na, nb, nc, nd);
        int slot = Layer.SOLID.ordinal();
        put(slot, corner[0], denser(ca, cornerDensity(corner[0], facing[0])));
        put(slot, corner[1], denser(cb, cornerDensity(corner[1], facing[1])));
        put(slot, corner[2], denser(cc, cornerDensity(corner[2], facing[2])));
        put(slot, corner[3], denser(cd, cornerDensity(corner[3], facing[3])));
    }

    /** The glowing rim of the same quad: {@code rgb} at a strength that rises where the surface turns from the eye. */
    public void rim(Vector3f a, Vector3f b, Vector3f c, Vector3f d, Vector3f na, Vector3f nb, Vector3f nc,
                    Vector3f nd, int rgb, float strength) {
        load(a, b, c, d);
        loadNormals(na, nb, nc, nd);
        int slot = Layer.GLOW.ordinal();
        for (int i = 0; i < 4; i++) {
            float turned = 1.0f - cosineToEye(corner[i], facing[i]);
            put(slot, corner[i], WearTone.withAlpha(rgb, (float) Math.pow(turned, RIM_POWER) * strength));
        }
    }

    /** A flat translucent sheet: {@code near} at a and b, {@code far} at c and d, with one density for the quad. */
    public void sheet(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int near, int far) {
        load(a, b, c, d);
        float density = sheetDensity();
        int slot = Layer.SHEET.ordinal();
        int first = denser(near, density);
        int second = denser(far, density);
        put(slot, corner[0], first);
        put(slot, corner[1], first);
        put(slot, corner[2], second);
        put(slot, corner[3], second);
    }

    /** Light added onto the scene: {@code near} at a and b, {@code far} at c and d. */
    public void glow(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int near, int far) {
        glow(a, b, c, d, near, near, far, far);
    }

    /** Light added onto the scene, one colour per corner. */
    public void glow(Vector3f a, Vector3f b, Vector3f c, Vector3f d, int ca, int cb, int cc, int cd) {
        load(a, b, c, d);
        int slot = Layer.GLOW.ordinal();
        put(slot, corner[0], ca);
        put(slot, corner[1], cb);
        put(slot, corner[2], cc);
        put(slot, corner[3], cd);
    }

    /** Streams the layer's vertices, already in the body frame, through {@code pose}. */
    public void emit(Layer layer, PoseStack.Pose pose, VertexConsumer consumer) {
        int slot = layer.ordinal();
        float[] at = positions[slot];
        int[] tint = colors[slot];
        for (int i = 0, count = used[slot]; i < count; i++) {
            consumer.addVertex(pose, at[3 * i], at[3 * i + 1], at[3 * i + 2]).setColor(tint[i]);
        }
    }

    private void load(Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
        rotate(corner[0].set(a));
        rotate(corner[1].set(b));
        rotate(corner[2].set(c));
        rotate(corner[3].set(d));
    }

    private void loadNormals(Vector3f na, Vector3f nb, Vector3f nc, Vector3f nd) {
        rotate(facing[0].set(na));
        rotate(facing[1].set(nb));
        rotate(facing[2].set(nc));
        rotate(facing[3].set(nd));
    }

    private void rotate(Vector3f v) {
        if (sin != 0.0f || cos != 1.0f) {
            float x = cos * v.x + sin * v.z;
            float z = cos * v.z - sin * v.x;
            v.x = x;
            v.z = z;
        }
    }

    /** |cos| of the angle between a normal and the way to the eye; 1 when the eye sits on the point. */
    private float cosineToEye(Vector3f at, Vector3f normal) {
        look.set(eye).sub(at);
        float distance = look.length();
        return distance < 1.0e-6f ? 1.0f : Math.abs(normal.dot(look) / distance);
    }

    private float density(float cosine, Vector3f normal) {
        float thickness = Math.min(DENSEST, 1.0f / Math.max(EDGE_ON, cosine));
        return thickness * (0.6f + 0.4f * Math.abs(normal.dot(light)));
    }

    private float cornerDensity(Vector3f at, Vector3f normal) {
        return density(cosineToEye(at, normal), normal);
    }

    /** The flat density of the loaded quad, from its plane normal (b − a) × (d − a) and its centre. */
    private float sheetDensity() {
        side.set(corner[1]).sub(corner[0]);
        across.set(corner[3]).sub(corner[0]);
        side.cross(across, plane);
        float size = plane.length();
        if (size < 1.0e-6f) {
            return 1.0f;
        }
        plane.div(size);
        look.set(corner[0]).add(corner[1]).add(corner[2]).add(corner[3]).mul(0.25f).sub(eye);
        float distance = look.length();
        if (distance < 1.0e-6f) {
            return 1.0f;
        }
        return density(Math.abs(plane.dot(look) / distance), plane);
    }

    private static int denser(int argb, float density) {
        return Math.min(255, Math.round((argb >>> 24) * density)) << 24 | argb & 0xFFFFFF;
    }

    private void put(int slot, Vector3f at, int argb) {
        int index = used[slot];
        if (index == colors[slot].length) {
            colors[slot] = Arrays.copyOf(colors[slot], index * 2);
            positions[slot] = Arrays.copyOf(positions[slot], index * 6);
        }
        float[] xyz = positions[slot];
        xyz[3 * index] = at.x;
        xyz[3 * index + 1] = at.y;
        xyz[3 * index + 2] = at.z;
        colors[slot][index] = argb;
        used[slot] = index + 1;
    }
}
