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

    @Test
    void theFinsStandAboveTheWingAndTheBackFacesTheSky() {
        // ADR-0493: a fin hanging only below read as a drone on its back
        float up = 0.0f;
        float down = 0.0f;
        float[] v = DroneShape.body().vertices();
        int n = ModelForms.DRONE_FLOATS;
        for (int i = 0; i < v.length; i += n) {
            if (v[i + 6] == 3.0f) {
                up = Math.max(up, v[i + 1]);
                down = Math.min(down, v[i + 1]);
            }
        }
        assertTrue(up > 0.3f && up > 2.0f * -down, "fins stand mostly above the wing: up " + up + ", down " + down);
        ShahedRig rig = rig();
        for (float t : new float[] {0.2f, 1.4f, ShahedRig.HIT - 0.05f}) {
            rig.update(t);
            Matrix4f m = rig.pieces[0];
            assertTrue(m.m11() > 0.5f, "the drone's up is the sky's at " + t + ": " + m.m11());
            Vector3f forward = new Vector3f(m.m00(), m.m01(), m.m02());
            Vector3f wing = new Vector3f(m.m20(), m.m21(), m.m22());
            Vector3f top = new Vector3f(m.m10(), m.m11(), m.m12());
            assertEquals(1.0f, forward.cross(top, new Vector3f()).dot(wing), 1.0e-3f, "right-handed, not mirrored");
        }
    }

    @Test
    void theTargetRunsOffFasterAfterTheBlast() {
        assertEquals(0.0f, ShahedRunner.distance(0.1f), 1.0e-6f);
        assertEquals(0.0f, ShahedRunner.speed(ShahedRunner.STARTLE), 1.0e-6f);
        assertEquals(ShahedRunner.RUN_SPEED, ShahedRunner.speed(ShahedRig.HIT - 0.01f), 1.0e-4f);
        assertEquals(ShahedRunner.PANIC_SPEED, ShahedRunner.speed(ShahedRunner.GONE - 0.01f), 1.0e-4f);
        float previous = 0.0f;
        for (float t = 0.0f; t < ShahedRunner.GONE; t += 0.05f) {
            float d = ShahedRunner.distance(t);
            assertTrue(d >= previous - 1.0e-5f, "it never steps back");
            // the distance is the speed's integral
            float numeric = (ShahedRunner.distance(t + 0.001f) - d) / 0.001f;
            assertEquals(ShahedRunner.speed(t + 0.0005f), numeric, 0.05f);
            previous = d;
        }
        float atHit = ShahedRunner.distance(ShahedRig.HIT);
        assertTrue(atHit > 5.0f && atHit < 8.0f, "a few blocks off when the drone hits: " + atHit);
        assertTrue(ShahedRunner.distance(ShahedRunner.GONE) <= ShahedRunner.MAX_REACH, "the path holds the whole run");
        assertEquals(0.0f, ShahedRunner.yaw(0.0f, 1.0f), 1.0e-4f);
        assertEquals(90.0f, ShahedRunner.yaw(-1.0f, 0.0f), 1.0e-4f);
        assertEquals(-1.0f, ShahedRunner.dirX(90.0f), 1.0e-3f);
        assertEquals(1.0f, ShahedRunner.dirZ(0.0f), 1.0e-3f);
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
