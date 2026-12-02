package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.ModelForms;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

final class PrisonRigTest {

    private static final float[] TIMES = {0.3f, 1.0f, 1.6f, 2.4f, 3.0f, 3.6f, 4.2f, 4.7f, 5.2f, 5.7f, 6.5f, 7.0f, 7.9f, 8.5f};

    private static PrisonRig rig() {
        return new PrisonRig(0.37f, 0.0f, 1.0f);
    }

    private static float[] build(PrisonRig rig, float t) {
        rig.build(t, new Vector3f(0.0f, 1.6f, -6.0f));
        return rig.vertices();
    }

    @Test
    void everyFrameHasWholeTrianglesOfFiniteNumbers() {
        PrisonRig rig = rig();
        for (float t : TIMES) {
            float[] v = build(rig, t);
            assertEquals(0, v.length % (ModelForms.PRISON_FLOATS * 3), "triangles at " + t);
            assertTrue(v.length > 0, "something is drawn at " + t);
            for (float f : v) {
                assertTrue(Float.isFinite(f), "finite at " + t);
            }
        }
    }

    @Test
    void theShadersFieldsStayInTheirRanges() {
        PrisonRig rig = rig();
        for (float t : TIMES) {
            float[] v = build(rig, t);
            int n = ModelForms.PRISON_FLOATS;
            for (int i = 0; i < v.length; i += n) {
                float material = v[i + 10];
                assertTrue(material >= 0.0f && material <= 5.0f && material == Math.rint(material),
                    "a whole material number at " + t + ": " + material);
                float normal = (float) Math.sqrt(v[i + 3] * v[i + 3] + v[i + 4] * v[i + 4] + v[i + 5] * v[i + 5]);
                assertEquals(1.0f, normal, 1.0e-3f, "unit normal of material " + material + " at " + t);
                assertTrue(Math.abs(v[i + 6]) <= Math.max(v[i + 8], 5.0f) + 1.0e-3f);
                if (material == 2.0f) {
                    assertTrue(v[i + 12] >= 1.0f && v[i + 12] <= 6.0f, "dots 1 to 6");
                    assertTrue(Math.abs(v[i + 21]) <= 1.001f && Math.abs(v[i + 22]) <= 1.001f && Math.abs(v[i + 23]) <= 1.001f,
                        "local coordinates of the cube");
                }
                if (material == 3.0f) {
                    assertTrue(v[i + 12] == 1.0f || v[i + 12] == 0.0f || v[i + 12] == -1.0f, "face, back or edge");
                }
            }
        }
    }

    @Test
    void theSceneRunsInOrder() {
        PrisonRig rig = rig();
        build(rig, 0.5f);
        assertEquals(0.0f, rig.tearing);
        assertEquals(0.0f, rig.crackAlpha);
        build(rig, 3.4f);
        assertEquals(1.0f, rig.tearing, 1.0e-6f);
        build(rig, 6.0f);
        assertTrue(rig.crackReach > 3.0f && rig.crackAlpha > 0.9f && rig.crater > 0.9f);
        build(rig, 8.5f);
        assertTrue(rig.dissolve > 0.95f);
        assertTrue(rig.crackAlpha < 0.1f);
        for (int i = 1; i < PrisonRig.WEDGES; i++) {
            assertTrue(rig.seams[i] > rig.seams[i - 1], "seams ascend");
        }
        assertTrue(rig.seams[PrisonRig.WEDGES - 1] < rig.seams[0] + 2.0f * Math.PI);
    }

    @Test
    void theGateTearsIntoRibbonsAndTheCubeStandsAlone() {
        PrisonRig rig = rig();
        boolean sawGate = false;
        boolean sawRibbon = false;
        boolean sawDie = false;
        for (float t = 0.2f; t < PrisonRig.DURATION; t += 0.2f) {
            float[] v = build(rig, t);
            for (int i = 0; i < v.length; i += ModelForms.PRISON_FLOATS) {
                float material = v[i + 10];
                sawGate |= material == 3.0f && t < 3.0f;
                sawRibbon |= material == 1.0f;
                sawDie |= material == 2.0f;
            }
        }
        assertTrue(sawGate && sawRibbon && sawDie);
        float[] last = build(rig, 8.55f);
        for (int i = 0; i < last.length; i += ModelForms.PRISON_FLOATS) {
            assertFalse(last[i + 10] == 3.0f || last[i + 10] == 1.0f, "no gate or ribbons at the end");
        }
    }

    /** With KURUMA_SCENE_DUMP set to a directory, writes the frames for tools/verify/style6_kill_scene_preview.py. */
    @Test
    void dumpsFramesForThePreviewWhenAsked() throws IOException {
        String directory = System.getenv("KURUMA_SCENE_DUMP");
        if (directory == null) {
            return;
        }
        PrisonRig rig = rig();
        for (float t : new float[] {0.6f, 1.5f, 2.6f, 3.4f, 3.9f, 4.4f, 4.8f, 5.3f, 5.8f, 6.8f, 7.6f, 8.2f}) {
            float[] v = build(rig, t);
            ByteBuffer bytes = ByteBuffer.allocate(v.length * 4).order(ByteOrder.LITTLE_ENDIAN);
            for (float f : v) {
                bytes.putFloat(f);
            }
            Path file = Path.of(directory, String.format("prison_%04d.bin", Math.round(t * 100)));
            Files.write(file, bytes.array());
            Files.writeString(Path.of(directory, String.format("prison_%04d.json", Math.round(t * 100))),
                String.format(java.util.Locale.ROOT,
                    "{\"time\":%f,\"tearing\":%f,\"dissolve\":%f,\"crater\":%f,\"crackReach\":%f,\"crackAlpha\":%f,\"seed\":%f,"
                        + "\"seams\":%s}", t, rig.tearing, rig.dissolve, rig.crater, rig.crackReach, rig.crackAlpha, 0.37f,
                    java.util.Arrays.toString(rig.seams)));
        }
    }
}
