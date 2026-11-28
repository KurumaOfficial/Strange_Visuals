package dev.kuruma.features.visuals.emote;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

final class RiggedMeshTest {

    // A root at y = 1 and an arm parented to it at x = 1, y = 2, each with an identity basis.
    private static final String RIG = """
        # rig
        arm_bone root  0 1 0 1 0 0 0 0 1 0 1 0 0 1 0 0 0 0 1
        arm_bone arm root 1 2 0 1 0 0 1 0 1 0 2 0 0 1 0 0 0 0 1
        v 2 2 0
        vw arm 0.6
        vw root 0.2
        vw ghost 0.9
        v 0 0 0
        vt 0.25 0.75
        vn 0 0 1
        f 1/1/1 2 1/1/1 2
        """;

    @Test
    void fansFacesKeepsKnownHeaviestWeightsAndFlipsTextureRows() {
        RiggedMesh rig = RigReader.mesh(RIG);
        assertEquals(2, rig.boneCount());
        assertEquals(6, rig.corners);
        assertArrayEquals(new int[] {1, 0, -1, -1}, java.util.Arrays.copyOfRange(rig.weightBones, 0, 4));
        assertEquals(0.75f, rig.weights[0], 1.0e-6f);
        assertEquals(0.25f, rig.weights[1], 1.0e-6f);
        assertEquals(0.25f, rig.uvs[0]);
        assertEquals(0.25f, rig.uvs[1]);
        assertEquals(0.0f, rig.uvs[2], "a corner without texture index gets (0, 0)");
        assertEquals(1.0f, rig.normals[4], "a corner without normal index gets (0, 1, 0)");
    }

    @Test
    void restPoseLeavesCornersWhereTheyAre() {
        RiggedMesh rig = RigReader.mesh(RIG);
        Matrix4f[] world = rig.matrices();
        Matrix4f[] skin = rig.matrices();
        rig.pose(new BoneClip.Channel[2][], 3, world, skin);
        float[] at = new float[rig.corners * 3];
        float[] normal = new float[rig.corners * 3];
        rig.skin(skin, at, normal);
        assertArrayEquals(new float[] {2, 2, 0}, java.util.Arrays.copyOfRange(at, 0, 3), 1.0e-6f);
        assertArrayEquals(new float[] {0, 0, 1}, java.util.Arrays.copyOfRange(normal, 0, 3), 1.0e-6f);
    }

    @Test
    void childBonesTurnWithTheirParentAboutTheirRestPivot() {
        RiggedMesh rig = RigReader.mesh(RIG);
        BoneClip clip = RigReader.clip("an turn\nao root\nag rotation 2\nkf 0 0\nkf 10 3.14159265\n", "turn", 10, false);
        Matrix4f[] world = rig.matrices();
        Matrix4f[] skin = rig.matrices();
        rig.pose(clip.bind(rig), 5, world, skin);
        // Root turns 90 degrees about z at (0, 1, 0): the arm's pivot (1, 2) goes to (-1, 2).
        float[] arm = new float[3];
        org.joml.Vector3f pivot = skin[1].transformPosition(1, 2, 0, new org.joml.Vector3f());
        arm[0] = pivot.x;
        arm[1] = pivot.y;
        assertEquals(-1.0f, arm[0], 1.0e-5f);
        assertEquals(2.0f, arm[1], 1.0e-5f);
        float[] at = new float[rig.corners * 3];
        rig.skin(skin, at, new float[rig.corners * 3]);
        // (2, 2) blends 0.75 of the arm (to (-1, 3)) and 0.25 of the root (to (-1, 3)).
        assertEquals(-1.0f, at[0], 1.0e-5f);
        assertEquals(3.0f, at[1], 1.0e-5f);
    }

    @Test
    void shippedEmotesAllLoadAndStayFinite() {
        EmoteLibrary library = EmoteLibrary.load();
        assertEquals(14, library.emotes().size());
        for (boolean slim : new boolean[] {false, true}) {
            RiggedMesh rig = library.rig(slim);
            assertEquals(22, rig.boneCount());
            assertTrue(rig.corners > 10000 && rig.corners % 3 == 0);
            Matrix4f[] world = rig.matrices();
            Matrix4f[] skin = rig.matrices();
            float[] at = new float[rig.corners * 3];
            float[] normal = new float[rig.corners * 3];
            for (EmoteLibrary.Emote emote : library.emotes()) {
                for (float frame = 0; frame <= emote.clip().length(); frame += 0.5f) {
                    rig.pose(slim ? emote.slim() : emote.wide(), frame, world, skin);
                    rig.skin(skin, at, normal);
                    for (float value : at) {
                        assertTrue(Float.isFinite(value) && Math.abs(value) < 8, emote.key() + " at " + frame);
                    }
                }
            }
        }
        EmoteLibrary.Emote sixSeven = library.emote("sixseven");
        assertEquals(2, sixSeven.props().size());
        assertEquals(46.0f, sixSeven.clip().length());
        assertEquals("emote/mog", library.emote("mog").sound());
        assertTrue(library.emote("floss").clip().loop());
    }
}
