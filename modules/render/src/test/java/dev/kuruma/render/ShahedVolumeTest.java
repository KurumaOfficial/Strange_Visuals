package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/** The shader's blocks and the screen rectangle of the blast's bounds (ADR-0374, ADR-0376). */
class ShahedVolumeTest {

    private static ShahedVolume.Params params() {
        ShahedVolume.Params p = new ShahedVolume.Params();
        p.cameraX = 1;
        p.cameraY = 2;
        p.cameraZ = 3;
        p.tau = 4;
        p.seed = 5;
        p.ambient = 6;
        p.lightX = 7;
        p.lightY = 8;
        p.lightZ = 9;
        p.windX = 10;
        p.windZ = 11;
        p.boundX = 12;
        p.boundY = 13;
        p.boundZ = 14;
        p.boundR = 15;
        p.surgeCx = 16;
        p.surgeCz = 17;
        p.surgeR = 18;
        p.surgeH = 19;
        p.craterX = 20;
        p.craterY = 21;
        p.craterZ = 22;
        p.domeX = 23;
        p.domeY = 24;
        p.domeZ = 25;
        p.domeR = 26;
        p.domeDensity = 27;
        p.domeFire = 28;
        p.domeFlash = 29;
        p.puffX = 30;
        p.puffY = 31;
        p.puffZ = 32;
        p.puffR = 33;
        p.puffDensity = 34;
        p.puffFire = 35;
        p.surgeFront = 36;
        p.surgeHeight = 37;
        p.surgeDensity = 38;
        p.surgeWidth = 39;
        for (int i = 0; i < 32; i++) {
            p.jet[i] = 100 + i;
        }
        p.jetRoot = 200;
        p.jetEnd = 201;
        p.jetDensity = 202;
        p.column = 203;
        p.erode = 204;
        return p;
    }

    @Test
    void theFireBlockHasEveryMemberAtItsStd140Offset() {
        ByteBuffer b = ByteBuffer.allocateDirect(ShahedVolume.FIRE_BYTES).order(ByteOrder.nativeOrder());
        Matrix4f inverse = new Matrix4f().scale(2.0f, 3.0f, 4.0f).translate(5.0f, 6.0f, 7.0f);
        ShahedVolume.writeFire(b, params(), inverse, 2.0f);
        assertEquals(0, b.position());
        assertEquals(ShahedVolume.FIRE_BYTES, b.limit());
        float[] m = new float[16];
        inverse.get(m);
        for (int i = 0; i < 16; i++) {
            assertEquals(m[i], b.getFloat(i * 4), "InvViewProj " + i);
        }
        // member: offset, as the reference's std140 block declares it
        int[][] expected = {
            {64, 1}, {68, 2}, {72, 3}, {76, 2 /* scale */}, {80, 4}, {84, 5}, {88, 6},
            {96, 7}, {100, 8}, {104, 9},
            {112, 10}, {120, 11},
            {128, 12}, {132, 13}, {136, 14}, {140, 15},
            {144, 16}, {148, 17}, {152, 18}, {156, 19},
            {160, 20}, {164, 21}, {168, 22},
            {176, 23}, {180, 24}, {184, 25}, {188, 26},
            {192, 27}, {196, 28}, {200, 29},
            {208, 30}, {212, 31}, {216, 32}, {220, 33},
            {224, 34}, {228, 35},
            {240, 36}, {244, 37}, {248, 38}, {252, 39},
            {384, 200}, {388, 201}, {392, 202}, {396, 203}, {400, 204}};
        for (int[] e : expected) {
            assertEquals((float) e[1], b.getFloat(e[0]), "offset " + e[0]);
        }
        assertEquals(0.0f, b.getFloat(116), "wind.y");
        for (int i = 0; i < 32; i++) {
            assertEquals(100.0f + i, b.getFloat(256 + i * 4), "jetTip " + i);
        }
    }

    @Test
    void theUpBlockIsTheMatrixAndTheScale() {
        ByteBuffer b = ByteBuffer.allocateDirect(ShahedVolume.UP_BYTES).order(ByteOrder.nativeOrder());
        Matrix4f inverse = new Matrix4f().rotateY(0.3f);
        ShahedVolume.writeUp(b, inverse, 2.0f);
        float[] m = new float[16];
        inverse.get(m);
        for (int i = 0; i < 16; i++) {
            assertEquals(m[i], b.getFloat(i * 4));
        }
        assertEquals(2.0f, b.getFloat(64));
        assertEquals(0, b.position());
    }

    private static Matrix4f viewProjection(float yaw) {
        return new Matrix4f().perspective((float) Math.toRadians(70.0), 16.0f / 9.0f, 0.05f, 512.0f).rotateY(yaw);
    }

    private static ShahedVolume.Params small() {
        ShahedVolume.Params p = new ShahedVolume.Params();
        p.boundY = 3.0f;
        p.boundR = 3.0f;
        p.domeDensity = 1.0f;
        return p;
    }

    @Test
    void aBlastAheadCoversARectangleAroundItAndNotTheWholeScreen() {
        ShahedVolume pass = new ShahedVolume();
        int[] rect = new int[4];
        // five blocks ahead (the camera looks down -z), at the camera's height
        assertTrue(pass.screenRect(viewProjection(0.0f), 0.0f, -2.0f, -10.0f, small(), 1920, 1080, rect));
        assertTrue(rect[0] > 600 && rect[2] < 1320, "x " + rect[0] + ".." + rect[2]);
        assertTrue(rect[1] >= 0 && rect[3] > rect[1]);
        assertTrue((rect[2] - rect[0]) * (rect[3] - rect[1]) < 1920 * 1080 / 4);
    }

    @Test
    void aBlastBehindTheViewerIsNotDrawn() {
        ShahedVolume pass = new ShahedVolume();
        int[] rect = new int[4];
        assertFalse(pass.screenRect(viewProjection(0.0f), 0.0f, 0.0f, 30.0f, small(), 1920, 1080, rect));
        assertFalse(pass.screenRect(viewProjection(0.0f), 80.0f, 0.0f, -10.0f, small(), 1920, 1080, rect));
    }

    @Test
    void aViewerInsideTheBoundsGetsTheWholeScreen() {
        ShahedVolume pass = new ShahedVolume();
        int[] rect = new int[4];
        ShahedVolume.Params p = small();
        p.boundR = 8.0f;
        assertTrue(pass.screenRect(viewProjection(0.0f), 0.0f, -3.0f, 0.0f, p, 1920, 1080, rect));
        assertEquals(0, rect[0]);
        assertEquals(0, rect[1]);
        assertEquals(1920, rect[2]);
        assertEquals(1080, rect[3]);
    }

    @Test
    void theRectangleHoldsEverySampleOfTheSphere() {
        ShahedVolume pass = new ShahedVolume();
        Matrix4f vp = viewProjection(0.4f);
        ShahedVolume.Params p = small();
        int[] rect = new int[4];
        float ox = -4.0f;
        float oy = -2.0f;
        float oz = -12.0f;
        assertTrue(pass.screenRect(vp, ox, oy, oz, p, 1920, 1080, rect));
        org.joml.Vector4f v = new org.joml.Vector4f();
        java.util.Random random = new java.util.Random(3);
        for (int i = 0; i < 2000; i++) {
            float x;
            float y;
            float z;
            do {
                x = (random.nextFloat() * 2 - 1) * p.boundR;
                y = (random.nextFloat() * 2 - 1) * p.boundR;
                z = (random.nextFloat() * 2 - 1) * p.boundR;
            } while (x * x + y * y + z * z > p.boundR * p.boundR);
            vp.transform(ox + x, oy + p.boundY + y, oz + z, 1.0f, v);
            float sx = Math.max(0.0f, Math.min(1920.0f, (v.x / v.w * 0.5f + 0.5f) * 1920));
            float sy = Math.max(0.0f, Math.min(1080.0f, (v.y / v.w * 0.5f + 0.5f) * 1080));
            assertTrue(sx >= rect[0] && sx <= rect[2] && sy >= rect[1] && sy <= rect[3], "sample " + i);
        }
    }

    @Test
    void aFrameOfTheRectangleAndBlocksMakesNoGarbage() {
        com.sun.management.ThreadMXBean threads =
            (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean();
        ShahedVolume pass = new ShahedVolume();
        Matrix4f vp = viewProjection(0.4f);
        ShahedVolume.Params p = small();
        p.surgeDensity = 1.0f;
        p.surgeR = 10.0f;
        p.surgeH = 3.0f;
        int[] rect = new int[4];
        for (int i = 0; i < 20_000; i++) {
            pass.screenRect(vp, -4.0f, -2.0f, -12.0f, p, 1920, 1080, rect);
        }
        long before = threads.getThreadAllocatedBytes(Thread.currentThread().threadId());
        for (int i = 0; i < 10_000; i++) {
            pass.screenRect(vp, -4.0f, -2.0f, -12.0f, p, 1920, 1080, rect);
        }
        long per = (threads.getThreadAllocatedBytes(Thread.currentThread().threadId()) - before) / 10_000;
        assertTrue(per < 64, "bytes per frame: " + per);
    }
}
