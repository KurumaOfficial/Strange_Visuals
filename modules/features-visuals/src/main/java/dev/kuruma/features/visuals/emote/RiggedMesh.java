package dev.kuruma.features.visuals.emote;

import org.joml.Matrix4f;

/**
 * A player rig: bones with rest matrices and a triangle list whose corners each follow up to four
 * bones by weight.
 *
 * <p>A bone's pose is its rest matrix relative to its parent, times the clip's location, then its
 * rotation about z, y and x, then its scale; the parent's pose comes first. A corner is moved by
 * each bone's pose times the inverse of that bone's rest matrix, weighted. Rig space has y up and
 * the feet at 0; the entity model's space is y down from 1.5 blocks and faces the other way on z.
 */
final class RiggedMesh {

    private final String[] names;
    private final int[] parents;
    private final int[] order;
    private final Matrix4f[] relativeRest;
    private final Matrix4f[] inverseRest;
    /** Per corner: x, y, z. */
    final float[] positions;
    /** Per corner: u, v (v already flipped to the texture's top-down order). */
    final float[] uvs;
    /** Per corner: x, y, z. */
    final float[] normals;
    /** Per corner: four bone indices, -1 for none. */
    final int[] weightBones;
    /** Per corner: four weights summing to one, or all zero when no bone holds the corner. */
    final float[] weights;
    final int corners;

    /** Names, parents and rest matrices are null for a prop, which only borrows its rig's bones. */
    RiggedMesh(String[] names, int[] parents, Matrix4f[] relativeRest, Matrix4f[] inverseRest, float[] positions,
               float[] uvs, float[] normals, int[] weightBones, float[] weights) {
        this.names = names;
        this.parents = parents;
        this.relativeRest = relativeRest;
        this.inverseRest = inverseRest;
        this.positions = positions;
        this.uvs = uvs;
        this.normals = normals;
        this.weightBones = weightBones;
        this.weights = weights;
        this.corners = positions.length / 3;
        this.order = parents == null ? new int[0] : parentsFirst(parents);
    }

    int boneCount() {
        return names.length;
    }

    String boneName(int bone) {
        return names[bone];
    }

    /** The index of the first bone named {@code name}, or -1. */
    int bone(String name) {
        for (int bone = 0; bone < names.length; bone++) {
            if (names[bone].equals(name)) {
                return bone;
            }
        }
        return -1;
    }

    /** A fresh array of identity matrices, one per bone, for {@link #pose}. */
    Matrix4f[] matrices() {
        Matrix4f[] out = new Matrix4f[names.length];
        for (int bone = 0; bone < out.length; bone++) {
            out[bone] = new Matrix4f();
        }
        return out;
    }

    /**
     * Poses every bone at {@code frame}: {@code world} gets each bone's pose, {@code skin} its pose
     * times its inverse rest matrix. Both arrays come from {@link #matrices()}.
     */
    void pose(BoneClip.Channel[][] clip, float frame, Matrix4f[] world, Matrix4f[] skin) {
        for (int bone : order) {
            BoneClip.Channel[] channels = clip[bone];
            Matrix4f local = world[bone];
            if (parents[bone] >= 0) {
                local.set(world[parents[bone]]).mul(relativeRest[bone]);
            } else {
                local.set(relativeRest[bone]);
            }
            if (channels != null) {
                local.translate(value(channels, 0, frame, 0), value(channels, 1, frame, 0), value(channels, 2, frame, 0))
                    .rotateZ(value(channels, BoneClip.ROTATION + 2, frame, 0))
                    .rotateY(value(channels, BoneClip.ROTATION + 1, frame, 0))
                    .rotateX(value(channels, BoneClip.ROTATION, frame, 0))
                    .scale(value(channels, BoneClip.SCALE, frame, 1), value(channels, BoneClip.SCALE + 1, frame, 1),
                        value(channels, BoneClip.SCALE + 2, frame, 1));
            }
            skin[bone].set(local).mul(inverseRest[bone]);
        }
    }

    private static float value(BoneClip.Channel[] channels, int slot, float frame, float rest) {
        return BoneClip.sample(channels[slot], frame, rest);
    }

    /**
     * Writes the skinned corners into {@code outPositions} and {@code outNormals} (three floats per
     * corner, normals unit length), in rig space.
     */
    void skin(Matrix4f[] skin, float[] outPositions, float[] outNormals) {
        for (int corner = 0; corner < corners; corner++) {
            int p = corner * 3;
            int w = corner * 4;
            float x = positions[p];
            float y = positions[p + 1];
            float z = positions[p + 2];
            float nx = normals[p];
            float ny = normals[p + 1];
            float nz = normals[p + 2];
            float sx = 0;
            float sy = 0;
            float sz = 0;
            float tx = 0;
            float ty = 0;
            float tz = 0;
            float total = 0;
            for (int i = 0; i < 4; i++) {
                int bone = weightBones[w + i];
                float weight = weights[w + i];
                if (bone < 0 || weight <= 0) {
                    continue;
                }
                Matrix4f m = skin[bone];
                sx += (m.m00() * x + m.m10() * y + m.m20() * z + m.m30()) * weight;
                sy += (m.m01() * x + m.m11() * y + m.m21() * z + m.m31()) * weight;
                sz += (m.m02() * x + m.m12() * y + m.m22() * z + m.m32()) * weight;
                tx += (m.m00() * nx + m.m10() * ny + m.m20() * nz) * weight;
                ty += (m.m01() * nx + m.m11() * ny + m.m21() * nz) * weight;
                tz += (m.m02() * nx + m.m12() * ny + m.m22() * nz) * weight;
                total += weight;
            }
            if (total == 0) {
                sx = x;
                sy = y;
                sz = z;
                tx = nx;
                ty = ny;
                tz = nz;
            }
            float length = (float) Math.sqrt(tx * tx + ty * ty + tz * tz);
            if (length > 1.0e-6f) {
                tx /= length;
                ty /= length;
                tz /= length;
            }
            outPositions[p] = sx;
            outPositions[p + 1] = sy;
            outPositions[p + 2] = sz;
            outNormals[p] = tx;
            outNormals[p + 1] = ty;
            outNormals[p + 2] = tz;
        }
    }

    /** Bone indices ordered so that each parent comes before its children. */
    private static int[] parentsFirst(int[] parents) {
        int[] out = new int[parents.length];
        boolean[] placed = new boolean[parents.length];
        int count = 0;
        while (count < parents.length) {
            int before = count;
            for (int bone = 0; bone < parents.length; bone++) {
                if (!placed[bone] && (parents[bone] < 0 || placed[parents[bone]])) {
                    placed[bone] = true;
                    out[count++] = bone;
                }
            }
            if (count == before) {
                throw new IllegalArgumentException("The rig's bones form a cycle");
            }
        }
        return out;
    }
}
