package dev.kuruma.features.visuals.emote;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4d;
import org.joml.Matrix4f;

/**
 * Reads the rig text format of the emotes: an OBJ mesh with an armature and per-vertex bone
 * weights, and keyframed actions.
 *
 * <ul>
 *   <li>{@code arm_bone <name> [parent] <head x y z> <16 numbers>}: a bone and its rest matrix, row
 *       by row; a parent that is not a bone of the file makes the bone a root;
 *   <li>{@code v}, {@code vt}, {@code vn}, {@code f}: OBJ positions, texture corners (v counted
 *       from the bottom), normals and faces (fanned into triangles, indices from 1, missing ones
 *       giving the corner (0, 0) and the normal (0, 1, 0));
 *   <li>{@code vw <bone> <weight>}: a weight of the last position; the four heaviest known bones
 *       are kept and scaled to a sum of one;
 *   <li>{@code an <name>}, {@code ao <bone>}, {@code ag <location|rotation|scale> <axis>},
 *       {@code kf <frame> <value> [mode [left x y right x y]]}: an action, its bone, its channel and
 *       the channel's keys. The first channel given for a bone and slot is the one used.
 * </ul>
 */
final class RigReader {

    private RigReader() {
    }

    /** The rig of a player model file. */
    static RiggedMesh mesh(String text) {
        List<String> boneNames = new ArrayList<>();
        List<String> boneParents = new ArrayList<>();
        List<float[]> rests = new ArrayList<>();
        Corners corners = new Corners();
        for (String line : text.split("\\R")) {
            String[] t = tokens(line);
            if (t == null) {
                continue;
            }
            if (t[0].equals("arm_bone")) {
                boolean parented = !number(t[2]);
                int first = parented ? 3 : 2;
                float[] rest = new float[16];
                for (int i = 0; i < 16; i++) {
                    rest[i] = Float.parseFloat(t[first + 3 + i]);
                }
                boneNames.add(t[1]);
                boneParents.add(parented ? t[2] : null);
                rests.add(rest);
            } else {
                corners.read(t);
            }
        }
        int count = boneNames.size();
        Map<String, Integer> index = new LinkedHashMap<>();
        for (int bone = 0; bone < count; bone++) {
            index.put(boneNames.get(bone), bone);
        }
        int[] parents = new int[count];
        Matrix4f[] relative = new Matrix4f[count];
        Matrix4f[] inverse = new Matrix4f[count];
        for (int bone = 0; bone < count; bone++) {
            String parent = boneParents.get(bone);
            parents[bone] = parent == null ? -1 : index.getOrDefault(parent, -1);
            Matrix4d rest = rowMajor(rests.get(bone));
            inverse[bone] = new Matrix4f(invert(rest));
            relative[bone] = parents[bone] < 0 ? new Matrix4f(rest)
                : new Matrix4f(invert(rowMajor(rests.get(parents[bone]))).mul(rest));
        }
        return corners.build(boneNames.toArray(String[]::new), parents, relative, inverse, index, true);
    }

    /** A prop's triangles, each corner held fully by its first named bone of {@code rig}. */
    static RiggedMesh prop(String text, RiggedMesh rig) {
        Corners corners = new Corners();
        for (String line : text.split("\\R")) {
            String[] t = tokens(line);
            if (t != null) {
                corners.read(t);
            }
        }
        Map<String, Integer> index = new HashMap<>();
        for (int bone = 0; bone < rig.boneCount(); bone++) {
            index.put(rig.boneName(bone), bone);
        }
        return corners.build(null, null, null, null, index, false);
    }

    /** The action {@code name} of {@code text}, played for {@code length} frames. */
    static BoneClip clip(String text, String name, float length, boolean loop) {
        Map<String, BoneClip.Channel[]> bones = new LinkedHashMap<>();
        boolean inside = false;
        BoneClip.Channel[] bone = null;
        BoneClip.Channel channel = null;
        for (String line : text.split("\\R")) {
            String[] t = tokens(line);
            if (t == null) {
                continue;
            }
            switch (t[0]) {
                case "an" -> {
                    if (inside) {
                        return new BoneClip(name, length, loop, bones);
                    }
                    inside = t[1].equals(name);
                    bone = null;
                    channel = null;
                }
                case "ao" -> {
                    bone = inside ? bones.computeIfAbsent(t[1], ignored -> new BoneClip.Channel[BoneClip.CHANNELS]) : null;
                    channel = null;
                }
                case "ag" -> channel = bone == null ? null : slot(bone, t[1], Integer.parseInt(t[2]));
                case "kf" -> {
                    if (channel != null) {
                        key(channel, t);
                    }
                }
                default -> {
                }
            }
        }
        if (!inside) {
            throw new IllegalArgumentException("No action named " + name);
        }
        return new BoneClip(name, length, loop, bones);
    }

    /** The channel for this type and axis, or a throwaway one when the slot is taken or unknown. */
    private static BoneClip.Channel slot(BoneClip.Channel[] bone, String type, int axis) {
        int base = switch (type) {
            case "location" -> 0;
            case "rotation" -> BoneClip.ROTATION;
            case "scale" -> BoneClip.SCALE;
            default -> -1;
        };
        BoneClip.Channel channel = new BoneClip.Channel();
        if (base >= 0 && axis >= 0 && axis < 3 && bone[base + axis] == null) {
            bone[base + axis] = channel;
        }
        return channel;
    }

    private static void key(BoneClip.Channel channel, String[] t) {
        float frame = Float.parseFloat(t[1]);
        if (channel.size() > 0 && frame < channel.lastFrame()) {
            throw new IllegalArgumentException("Keys out of order at frame " + frame);
        }
        byte mode = t.length < 4 ? BoneClip.LINEAR : switch (t[3]) {
            case "CONSTANT" -> BoneClip.CONSTANT;
            case "BEZIER" -> BoneClip.BEZIER;
            default -> BoneClip.LINEAR;
        };
        float value = Float.parseFloat(t[2]);
        boolean handles = t.length >= 8;
        channel.add(frame, value, mode, handles,
            handles ? Float.parseFloat(t[4]) : frame, handles ? Float.parseFloat(t[5]) : value,
            handles ? Float.parseFloat(t[6]) : frame, handles ? Float.parseFloat(t[7]) : value);
    }

    private static String[] tokens(String line) {
        String trimmed = line.trim();
        return trimmed.isEmpty() || trimmed.startsWith("#") ? null : trimmed.split("\\s+");
    }

    private static boolean number(String token) {
        try {
            Float.parseFloat(token);
            return true;
        } catch (NumberFormatException notANumber) {
            return false;
        }
    }

    private static Matrix4d rowMajor(float[] m) {
        return new Matrix4d(m[0], m[4], m[8], m[12], m[1], m[5], m[9], m[13], m[2], m[6], m[10], m[14], m[3], m[7], m[11], m[15]);
    }

    private static Matrix4d invert(Matrix4d m) {
        if (Math.abs(m.determinant()) < 1.0e-10) {
            throw new IllegalArgumentException("A bone's rest matrix cannot be inverted");
        }
        return new Matrix4d(m).invert();
    }

    /** OBJ positions, corners and faces gathered line by line. */
    private static final class Corners {

        private final List<float[]> positions = new ArrayList<>();
        private final List<List<String>> weightNames = new ArrayList<>();
        private final List<List<Float>> weightValues = new ArrayList<>();
        private final List<float[]> uvs = new ArrayList<>();
        private final List<float[]> normals = new ArrayList<>();
        private final List<int[]> faces = new ArrayList<>();

        void read(String[] t) {
            switch (t[0]) {
                case "v" -> {
                    positions.add(new float[] {Float.parseFloat(t[1]), Float.parseFloat(t[2]), Float.parseFloat(t[3])});
                    weightNames.add(new ArrayList<>());
                    weightValues.add(new ArrayList<>());
                }
                case "vw" -> {
                    float weight = Float.parseFloat(t[2]);
                    if (!positions.isEmpty() && weight > 0) {
                        weightNames.getLast().add(t[1]);
                        weightValues.getLast().add(weight);
                    }
                }
                case "vt" -> uvs.add(new float[] {Float.parseFloat(t[1]), 1.0f - Float.parseFloat(t[2])});
                case "vn" -> normals.add(new float[] {Float.parseFloat(t[1]), Float.parseFloat(t[2]), Float.parseFloat(t[3])});
                case "f" -> {
                    int[] first = corner(t[1]);
                    for (int i = 2; i < t.length - 1; i++) {
                        faces.add(first);
                        faces.add(corner(t[i]));
                        faces.add(corner(t[i + 1]));
                    }
                }
                default -> {
                }
            }
        }

        RiggedMesh build(String[] names, int[] parents, Matrix4f[] relative, Matrix4f[] inverse,
                         Map<String, Integer> bones, boolean blend) {
            int count = faces.size();
            float[] p = new float[count * 3];
            float[] uv = new float[count * 2];
            float[] n = new float[count * 3];
            int[] wb = new int[count * 4];
            float[] w = new float[count * 4];
            java.util.Arrays.fill(wb, -1);
            for (int c = 0; c < count; c++) {
                int[] face = faces.get(c);
                float[] position = positions.get(face[0]);
                float[] texture = face[1] >= 0 ? uvs.get(face[1]) : new float[] {0, 0};
                float[] normal = face[2] >= 0 ? normals.get(face[2]) : new float[] {0, 1, 0};
                System.arraycopy(position, 0, p, c * 3, 3);
                System.arraycopy(texture, 0, uv, c * 2, 2);
                System.arraycopy(normal, 0, n, c * 3, 3);
                weigh(face[0], bones, blend, wb, w, c * 4);
            }
            return new RiggedMesh(names, parents, relative, inverse, p, uv, n, wb, w);
        }

        private void weigh(int vertex, Map<String, Integer> bones, boolean blend, int[] wb, float[] w, int at) {
            List<String> named = weightNames.get(vertex);
            List<Float> values = weightValues.get(vertex);
            if (!blend) {
                Integer bone = named.isEmpty() ? null : bones.get(named.getFirst());
                wb[at] = bone == null ? -1 : bone;
                w[at] = 1.0f;
                return;
            }
            Integer[] heaviest = new Integer[named.size()];
            for (int i = 0; i < heaviest.length; i++) {
                heaviest[i] = i;
            }
            java.util.Arrays.sort(heaviest, (a, b) -> Float.compare(values.get(b), values.get(a)));
            float total = 0;
            int kept = 0;
            for (int i = 0; i < heaviest.length && kept < 4; i++) {
                Integer bone = bones.get(named.get(heaviest[i]));
                if (bone != null) {
                    wb[at + kept] = bone;
                    w[at + kept] = values.get(heaviest[i]);
                    total += w[at + kept];
                    kept++;
                }
            }
            if (total > 0) {
                for (int i = 0; i < kept; i++) {
                    w[at + i] /= total;
                }
            }
        }

        private static int[] corner(String token) {
            String[] parts = token.split("/", -1);
            return new int[] {index(parts, 0), index(parts, 1), index(parts, 2)};
        }

        private static int index(String[] parts, int at) {
            return at < parts.length && !parts[at].isEmpty() ? Integer.parseInt(parts[at]) - 1 : -1;
        }
    }
}
