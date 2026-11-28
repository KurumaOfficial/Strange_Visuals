package dev.kuruma.features.visuals.bedrock;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Bedrock entity geometry, read once and kept as textured quads ready to draw.
 *
 * <p>Both forms of the file are read: {@code "minecraft:geometry"} (format 1.12.0 and later) and the
 * older {@code "geometry.<name>"} object (1.8.0, 1.10.0); of several geometries the first is used.
 * Bones come out parent first, each with its pivot and rest rotation, its cubes already turned into
 * quads: per-face UV ({@code uv_rotation} included) or box UV, {@code inflate} and {@code mirror}
 * from the cube or else from its bone. A cube's own rotation about its pivot is applied to its
 * vertices here, once.
 *
 * <p>Coordinates are in blocks, in the frame the cosmetic draws in: Bedrock's x axis is mirrored
 * (x becomes −x), and with it the rotations about x and y change sign. A face whose UV has no area,
 * or that the per-face UV leaves out, is not drawn. Mirroring applies to box UV, as in Bedrock: the
 * east and west faces swap their rectangles and every face is flipped horizontally.
 */
public final class BedrockGeometry {

    /** Floats per vertex: position x, y, z; texture u, v; normal x, y, z. */
    public static final int VERTEX = 8;
    /** Floats per quad: four vertices. */
    public static final int QUAD = 4 * VERTEX;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final float FLAT = 5.0E-4f;
    private static final float FLAT_HALF = 0.001f;
    private static final float NO_AREA = 0.001f;

    /**
     * One bone. Pivot in model pixels, rest rotation in radians (applied z, then y, then x), both in
     * the mirrored frame; {@code quads} holds {@link #QUAD} floats per quad.
     */
    public record Bone(String name, int[] children, float pivotX, float pivotY, float pivotZ,
                       float pitch, float yaw, float roll, boolean hidden, float[] quads) {}

    private final List<Bone> bones;
    private final int[] roots;
    private final Map<String, Integer> index;

    private BedrockGeometry(List<Bone> bones, int[] roots) {
        this.bones = List.copyOf(bones);
        this.roots = roots;
        this.index = new HashMap<>();
        for (int i = 0; i < bones.size(); i++) {
            index.put(bones.get(i).name(), i);
        }
    }

    /** Bones, every parent before its children. */
    public List<Bone> bones() {
        return bones;
    }

    /** Indices of the bones without a parent, in file order. */
    public int[] roots() {
        return roots.clone();
    }

    /** The bone's index, or −1 when the model has no bone of that name. */
    public int bone(String name) {
        Integer found = index.get(name);
        return found == null ? -1 : found;
    }

    /**
     * Reads a geometry file.
     *
     * @throws IllegalArgumentException when the file is not a Bedrock geometry, or two bones share a name
     */
    public static BedrockGeometry read(JsonObject file) {
        if (!file.has("format_version")) {
            throw new IllegalArgumentException("Not a Bedrock geometry: no format_version");
        }
        JsonObject geometry;
        int width;
        int height;
        if (file.has("minecraft:geometry")) {
            JsonArray all = file.getAsJsonArray("minecraft:geometry");
            if (all.isEmpty()) {
                throw new IllegalArgumentException("The file declares no geometry");
            }
            geometry = all.get(0).getAsJsonObject();
            JsonObject description = geometry.has("description") ? geometry.getAsJsonObject("description") : new JsonObject();
            width = whole(description, "texture_width", 64);
            height = whole(description, "texture_height", 64);
        } else {
            geometry = legacy(file);
            width = whole(geometry, "texturewidth", 64);
            height = whole(geometry, "textureheight", 64);
        }
        JsonArray list = geometry.has("bones") ? geometry.getAsJsonArray("bones") : new JsonArray();
        return new Reader(width, height).bones(list);
    }

    private static JsonObject legacy(JsonObject file) {
        for (var entry : file.entrySet()) {
            if (entry.getKey().startsWith("geometry.") && entry.getValue().isJsonObject()) {
                return entry.getValue().getAsJsonObject();
            }
        }
        throw new IllegalArgumentException("The file declares no geometry");
    }

    private static int whole(JsonObject object, String key, int fallback) {
        return object.has(key) ? object.get(key).getAsInt() : fallback;
    }

    /** One file's bones and their cubes, with the texture size the UVs are divided by. */
    private static final class Reader {

        private final float width;
        private final float height;
        private final Matrix4f turn = new Matrix4f();
        private final Vector3f point = new Vector3f();

        Reader(int width, int height) {
            this.width = width;
            this.height = height;
        }

        BedrockGeometry bones(JsonArray list) {
            Map<String, Integer> order = new HashMap<>();
            for (int i = 0; i < list.size(); i++) {
                String name = list.get(i).getAsJsonObject().get("name").getAsString();
                if (order.putIfAbsent(name, i) != null) {
                    throw new IllegalArgumentException("Two bones are named '" + name + "'");
                }
            }
            List<List<Integer>> children = new ArrayList<>();
            List<Integer> roots = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                children.add(new ArrayList<>());
            }
            for (int i = 0; i < list.size(); i++) {
                JsonObject bone = list.get(i).getAsJsonObject();
                Integer parent = bone.has("parent") ? order.get(bone.get("parent").getAsString()) : null;
                if (bone.has("parent") && parent == null) {
                    LOGGER.warn("Bone '{}': parent '{}' not found; drawn from the root", bone.get("name").getAsString(),
                        bone.get("parent").getAsString());
                }
                if (parent == null) {
                    roots.add(i);
                } else {
                    children.get(parent).add(i);
                }
            }
            List<Integer> sorted = new ArrayList<>();
            for (int root : roots) {
                walk(root, children, sorted);
            }
            if (sorted.size() != list.size()) {
                throw new IllegalArgumentException("The bones' parents form a loop");
            }
            int[] position = new int[list.size()];
            for (int i = 0; i < sorted.size(); i++) {
                position[sorted.get(i)] = i;
            }
            List<Bone> bones = new ArrayList<>(sorted.size());
            for (int file : sorted) {
                int[] kids = children.get(file).stream().mapToInt(child -> position[child]).toArray();
                bones.add(bone(list.get(file).getAsJsonObject(), kids));
            }
            return new BedrockGeometry(bones,
                roots.stream().mapToInt(root -> position[root]).toArray());
        }

        private static void walk(int bone, List<List<Integer>> children, List<Integer> out) {
            out.add(bone);
            for (int child : children.get(bone)) {
                walk(child, children, out);
            }
        }

        private Bone bone(JsonObject bone, int[] children) {
            float[] pivot = vector(bone, "pivot");
            float[] rotation = vector(bone, "rotation");
            float inflate = bone.has("inflate") ? bone.get("inflate").getAsFloat() : 0.0f;
            boolean mirror = bone.has("mirror") && bone.get("mirror").getAsBoolean();
            boolean hidden = bone.has("neverRender") && bone.get("neverRender").getAsBoolean();
            QuadList quads = new QuadList();
            if (bone.has("cubes")) {
                for (JsonElement cube : bone.getAsJsonArray("cubes")) {
                    cube(cube.getAsJsonObject(), inflate, mirror, quads);
                }
            }
            return new Bone(bone.get("name").getAsString(), children, -pivot[0], pivot[1], pivot[2],
                (float) Math.toRadians(-rotation[0]), (float) Math.toRadians(-rotation[1]), (float) Math.toRadians(rotation[2]),
                hidden, quads.toArray());
        }

        private void cube(JsonObject cube, float boneInflate, boolean boneMirror, QuadList quads) {
            float[] origin = vector(cube, "origin");
            float[] size = vector(cube, "size");
            float grow = (cube.has("inflate") ? cube.get("inflate").getAsFloat() : boneInflate) / 16.0f;
            boolean mirror = cube.has("mirror") ? cube.get("mirror").getAsBoolean() : boneMirror;
            float left = -(origin[0] + size[0]) / 16.0f;
            float bottom = origin[1] / 16.0f;
            float back = origin[2] / 16.0f;
            float[] x = span(left - grow, left + size[0] / 16.0f + grow);
            float[] y = span(bottom - grow, bottom + size[1] / 16.0f + grow);
            float[] z = span(back - grow, back + size[2] / 16.0f + grow);
            int start = quads.size();
            JsonElement uv = cube.get("uv");
            for (Face face : Face.values()) {
                if (uv != null && uv.isJsonObject()) {
                    faceUv(uv.getAsJsonObject(), face, x, y, z, size, quads);
                } else {
                    float[] at = uv != null && uv.isJsonArray() ? pair(uv.getAsJsonArray()) : new float[2];
                    boxUv(at, face, mirror, x, y, z, size, quads);
                }
            }
            float[] rotation = vector(cube, "rotation");
            if (rotation[0] != 0.0f || rotation[1] != 0.0f || rotation[2] != 0.0f) {
                float[] pivot = vector(cube, "pivot");
                turn.translation(-pivot[0] / 16.0f, pivot[1] / 16.0f, pivot[2] / 16.0f)
                    .rotateZYX((float) Math.toRadians(rotation[2]), (float) Math.toRadians(-rotation[1]),
                        (float) Math.toRadians(-rotation[0]))
                    .translate(pivot[0] / 16.0f, -pivot[1] / 16.0f, -pivot[2] / 16.0f);
                quads.transform(start, turn, point);
            }
        }

        private void faceUv(JsonObject faces, Face face, float[] x, float[] y, float[] z, float[] size, QuadList quads) {
            if (!faces.has(face.key)) {
                return;
            }
            JsonObject spec = faces.getAsJsonObject(face.key);
            if (!spec.has("uv") || !spec.has("uv_size")) {
                return;
            }
            float[] at = pair(spec.getAsJsonArray("uv"));
            float[] span = pair(spec.getAsJsonArray("uv_size"));
            if (Math.abs(span[0]) < NO_AREA || Math.abs(span[1]) < NO_AREA) {
                return;
            }
            int turns = spec.has("uv_rotation") ? spec.get("uv_rotation").getAsInt() : 0;
            quads.add(face, x, y, z, size, at[0] + span[0], at[0], at[1] / height, (at[1] + span[1]) / height,
                width, turns);
        }

        private void boxUv(float[] at, Face face, boolean mirror, float[] x, float[] y, float[] z, float[] size,
                           QuadList quads) {
            float w = (float) Math.floor(size[0]);
            float h = (float) Math.floor(size[1]);
            float d = (float) Math.floor(size[2]);
            Face rectangle = mirror ? face.mirrored() : face;
            float u;
            float v = at[1] + d;
            float du;
            float dv = h;
            switch (rectangle) {
                case WEST -> { u = at[0] + d + w; du = d; }
                case EAST -> { u = at[0]; du = d; }
                case NORTH -> { u = at[0] + d; du = w; }
                case SOUTH -> { u = at[0] + d + w + d; du = w; }
                case UP -> { u = at[0] + d; v = at[1]; du = w; dv = d; }
                default -> { u = at[0] + d + w; du = w; dv = -d; }
            }
            float right = mirror ? u : u + du;
            float leftU = mirror ? u + du : u;
            quads.add(face, x, y, z, size, right, leftU, v / height, (v + dv) / height, width, 0);
        }

        /** A cube's extent on one axis; one too thin to see is widened to a sliver about its middle. */
        private static float[] span(float min, float max) {
            if (max - min < FLAT) {
                float middle = (min + max) * 0.5f;
                return new float[] {middle - FLAT_HALF, middle + FLAT_HALF};
            }
            return new float[] {min, max};
        }

        private static float[] vector(JsonObject object, String key) {
            if (!object.has(key) || !object.get(key).isJsonArray()) {
                return new float[3];
            }
            JsonArray array = object.getAsJsonArray(key);
            if (array.size() < 3) {
                return new float[3];
            }
            return new float[] {array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat()};
        }

        private static float[] pair(JsonArray array) {
            return new float[] {array.get(0).getAsFloat(), array.get(1).getAsFloat()};
        }
    }

    /**
     * The six faces: their names in the file, their outward normals in the mirrored frame and the
     * cube corners they join, in drawing order ({@link #CORNER} gives each corner's side on x, y
     * and z).
     */
    enum Face {
        WEST("west", -1, 0, 0, 3, 2, 0, 1),
        EAST("east", 1, 0, 0, 4, 5, 7, 6),
        NORTH("north", 0, 0, -1, 2, 4, 6, 0),
        SOUTH("south", 0, 0, 1, 5, 3, 1, 7),
        UP("up", 0, 1, 0, 3, 5, 4, 2),
        DOWN("down", 0, -1, 0, 0, 6, 7, 1);

        /** Corner k's position: x low or high, y low or high, z low or high. */
        private static final int[][] CORNER = {
            {0, 0, 0}, {0, 0, 1}, {0, 1, 0}, {0, 1, 1}, {1, 1, 0}, {1, 1, 1}, {1, 0, 0}, {1, 0, 1}};

        final String key;
        final float normalX;
        final float normalY;
        final float normalZ;
        final int[] corners;

        Face(String key, float normalX, float normalY, float normalZ, int... corners) {
            this.key = key;
            this.normalX = normalX;
            this.normalY = normalY;
            this.normalZ = normalZ;
            this.corners = corners;
        }

        Face mirrored() {
            return this == WEST ? EAST : this == EAST ? WEST : this;
        }
    }

    /** Quads of one bone as they are read, grown in place. */
    private static final class QuadList {

        private float[] data = new float[QUAD * 6];
        private int length;

        int size() {
            return length;
        }

        /**
         * Adds one face. {@code uRight} and {@code uLeft} are in pixels and land on the face's first
         * and second corners; {@code turns} is the UV rotation in degrees, a multiple of 90.
         */
        void add(Face face, float[] x, float[] y, float[] z, float[] size, float uRight, float uLeft, float vTop,
                 float vBottom, float width, int turns) {
            if (length + QUAD > data.length) {
                data = Arrays.copyOf(data, data.length * 2);
            }
            float a = uRight / width;
            float c = uLeft / width;
            float[] u = {a, c, c, a};
            float[] v = {vTop, vTop, vBottom, vBottom};
            int shift = (turns % 360 + 360) % 360 / 90;
            float nx = flat(face.normalX, size[1], size[2]);
            float ny = flat(face.normalY, size[0], size[2]);
            float nz = flat(face.normalZ, size[0], size[1]);
            for (int k = 0; k < 4; k++) {
                int[] corner = Face.CORNER[face.corners[k]];
                int at = length + k * VERTEX;
                data[at] = x[corner[0]];
                data[at + 1] = y[corner[1]];
                data[at + 2] = z[corner[2]];
                data[at + 3] = u[(k + shift) % 4];
                data[at + 4] = v[(k + shift) % 4];
                data[at + 5] = nx;
                data[at + 6] = ny;
                data[at + 7] = nz;
            }
            length += QUAD;
        }

        /**
         * The normal along one axis of a cube with no extent along one of the two other axes never
         * points the negative way; this is how the reference lights such flat cubes.
         */
        private static float flat(float normal, float sizeA, float sizeB) {
            return (sizeA == 0.0f || sizeB == 0.0f) && normal < 0.0f ? -normal : normal;
        }

        void transform(int from, Matrix4f matrix, Vector3f point) {
            for (int at = from; at < length; at += VERTEX) {
                matrix.transformPosition(point.set(data[at], data[at + 1], data[at + 2]));
                data[at] = point.x;
                data[at + 1] = point.y;
                data[at + 2] = point.z;
                matrix.transformDirection(point.set(data[at + 5], data[at + 6], data[at + 7]));
                data[at + 5] = point.x;
                data[at + 6] = point.y;
                data[at + 7] = point.z;
            }
        }

        float[] toArray() {
            return Arrays.copyOf(data, length);
        }
    }
}
