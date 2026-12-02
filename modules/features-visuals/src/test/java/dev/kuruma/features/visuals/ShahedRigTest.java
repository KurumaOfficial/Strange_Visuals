package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.ModelForms;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

final class ShahedRigTest {

    private static ShahedRig rig() {
        return new ShahedRig(0.31f, 0.0f, 1.0f, DroneShape.body());
    }

    @Test
    void theModelHasWholeTrianglesOfEveryPieceAndMaterial() {
        DroneShape.Model model = DroneShape.body();
        float[] v = model.vertices();
        int n = ModelForms.DRONE_FLOATS;
        assertEquals(0, v.length % (n * 3));
        boolean[] pieces = new boolean[DroneShape.PIECES];
        boolean[] materials = new boolean[5];
        for (int i = 0; i < v.length; i += n) {
            for (int k = 0; k < n; k++) {
                assertTrue(Float.isFinite(v[i + k]));
            }
            assertEquals(1.0f, Math.sqrt(v[i + 3] * v[i + 3] + v[i + 4] * v[i + 4] + v[i + 5] * v[i + 5]), 1.0e-3);
            pieces[(int) v[i + 7]] = true;
            materials[(int) v[i + 6]] = true;
            assertTrue(v[i + 8] >= 0.0f && v[i + 8] <= 1.0f, "edge share");
        }
        for (int p = 1; p < DroneShape.PIECES; p++) {
            assertTrue(pieces[p], "piece " + p + " has triangles (0 and 3 hold the fuselage)");
        }
        assertTrue(pieces[0] && pieces[3]);
        for (int m = 0; m < 5; m++) {
            assertTrue(m == 4 || materials[m], "material " + m);
        }
        assertEquals(8, model.plateCentres().length);
        assertEquals(6 * (ModelForms.DRONE_FLOATS), DroneShape.propeller().length);
    }

    @Test
    void theDroneFliesInThenBreaksApart() {
        ShahedRig rig = rig();
        rig.update(0.5f);
        assertTrue(rig.tau < 0.0f);
        assertTrue(rig.pieces[4].m00() == 0.0f && rig.pieces[4].m33() == 0.0f, "fragments are hidden before the hit");
        Vector3f early = rig.position(0.0f, new Vector3f());
        Vector3f late = rig.position(ShahedRig.HIT - 0.1f, new Vector3f());
        assertTrue(early.y > 15.0f && late.y < 1.5f, "it dives");
        assertEquals(44.0f, Math.hypot(early.x, early.z), 0.1);
        rig.update(ShahedRig.HIT + 0.01f);
        assertTrue(rig.tau >= 0.0f && rig.pieces[0].m33() == 0.0f, "the front fuselage is gone");
        assertTrue(rig.pieces[5].m33() != 0.0f, "fragments fly");
        rig.update(ShahedRig.DURATION - 0.01f);
        for (Matrix4f m : rig.pieces) {
            assertTrue(Float.isFinite(m.m30()) && Float.isFinite(m.m31()) && Float.isFinite(m.m32()));
        }
        for (int i = 1; i < DroneShape.PIECES; i++) {
            assertTrue(rig.pieces[i].m31() > -1.0f && rig.pieces[i].m31() < 3.0f, "piece " + i + " lies near the ground");
        }
        assertEquals(0.0f, rig.groundAlpha, 0.02f);
    }

    /** With KURUMA_SCENE_DUMP set to a directory, writes the frames for tools/verify/style6_kill_scene_preview.py. */
    @Test
    void dumpsFramesForThePreviewWhenAsked() throws IOException {
        String directory = System.getenv("KURUMA_SCENE_DUMP");
        if (directory == null) {
            return;
        }
        ShahedRig rig = rig();
        DroneShape.Model model = DroneShape.body();
        write(Path.of(directory, "drone_body.bin"), model.vertices());
        write(Path.of(directory, "drone_prop.bin"), DroneShape.propeller());
        for (float t : new float[] {0.4f, 1.4f, 2.4f, 2.75f, 2.95f, 3.4f, 4.5f, 6.0f, 7.5f}) {
            rig.update(t);
            float[] matrices = new float[DroneShape.PIECES * 16];
            for (int i = 0; i < DroneShape.PIECES; i++) {
                rig.pieces[i].get(matrices, i * 16);
            }
            write(Path.of(directory, String.format("drone_%04d.bin", Math.round(t * 100))), matrices);
            Files.writeString(Path.of(directory, String.format("drone_%04d.json", Math.round(t * 100))),
                String.format(Locale.ROOT,
                    "{\"time\":%f,\"tau\":%f,\"appear\":%f,\"paint\":%f,\"propAngle\":%f,\"glow\":%f,\"debris\":%f,\"alpha\":%f,"
                        + "\"scorch\":%f,\"crater\":%f,\"seed\":%f}", t, rig.tau, rig.appear, rig.paint, rig.propAngle,
                    rig.glow, rig.debris, rig.groundAlpha, rig.scorchRadius, rig.craterRadius, 0.31f));
        }
    }

    private static void write(Path file, float[] values) throws IOException {
        ByteBuffer bytes = ByteBuffer.allocate(values.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        for (float f : values) {
            bytes.putFloat(f);
        }
        Files.write(file, bytes.array());
    }
}
