package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.ShahedVolume;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/** The blast's numbers for the volume shader (ADR-0375): finite, held by their bounds, over by the end, no garbage in a frame. */
final class ShahedBlastTest {

    private static final float[] TIMES = {0.0f, 0.02f, 0.1f, 0.25f, 0.5f, 1.0f, 1.5f, 2.0f, 3.0f, 4.0f, 4.6f, 5.0f, 5.2f};

    private static float distance(float x, float y, float z, ShahedVolume.Params p) {
        return (float) Math.sqrt((x - p.boundX) * (x - p.boundX) + (y - p.boundY) * (y - p.boundY) + (z - p.boundZ) * (z - p.boundZ));
    }

    @Test
    void everyNumberIsFiniteAndTheBlastEndsBeforeTheSceneDoes() {
        for (float seed : new float[] {0.05f, 0.31f, 0.77f}) {
            ShahedBlast blast = new ShahedBlast(seed);
            for (float tau : TIMES) {
                blast.update(tau);
                ShahedVolume.Params p = blast.params;
                ByteBuffer block = ByteBuffer.allocateDirect(ShahedVolume.FIRE_BYTES).order(ByteOrder.nativeOrder());
                ShahedVolume.writeFire(block, p, new Matrix4f(), 2.0f);
                for (int i = 0; i < ShahedVolume.FIRE_BYTES; i += 4) {
                    assertTrue(Float.isFinite(block.getFloat(i)), "seed " + seed + " tau " + tau + " word " + i / 4);
                }
            }
            blast.update(ShahedRig.DURATION - ShahedRig.HIT);
            assertFalse(blast.params.visible(), "nothing is left when the scene ends");
            blast.update(-0.5f);
            assertFalse(blast.params.visible(), "nothing before the hit");
            assertFalse(ShahedBlast.running(ShahedRig.DURATION - ShahedRig.HIT));
        }
    }

    @Test
    void theBoundingSphereHoldsTheDomeTheCloudTheNeedlesAndTheColumn() {
        for (float seed : new float[] {0.05f, 0.31f, 0.77f}) {
            ShahedBlast blast = new ShahedBlast(seed);
            ShahedVolume.Params p = blast.params;
            for (float tau = 0.0f; tau < 5.2f; tau += 0.05f) {
                blast.update(tau);
                if (!p.visible()) {
                    continue;
                }
                assertTrue(distance(p.domeX, p.domeY, p.domeZ, p) + p.domeR * 1.3f <= p.boundR + 1.0e-3f, "dome at " + tau);
                assertTrue(distance(p.puffX, p.puffY, p.puffZ, p) + p.puffR * 1.35f <= p.boundR + 1.0e-3f, "puff at " + tau);
                if (p.jetDensity > 0.0f) {
                    for (int i = 0; i < 8; i++) {
                        assertTrue(distance(p.jet[i * 4], p.jet[i * 4 + 1], p.jet[i * 4 + 2], p) + 0.9f * p.jet[i * 4 + 3]
                            <= p.boundR + 1.0e-3f, "needle " + i + " at " + tau);
                    }
                }
                if (p.column > 0.0f) {
                    for (float h : new float[] {0.0f, p.puffY * 0.5f, p.puffY}) {
                        float radius = 1.6f * (0.25f + 0.14f * h);
                        float lean = h * 0.8f * Math.max(Math.abs(p.windX), Math.abs(p.windZ));
                        assertTrue(distance(radius + lean, h, 0.0f, p) <= p.boundR + 1.0e-3f, "column at " + h + " tau " + tau);
                    }
                }
            }
        }
    }

    @Test
    void theDomeIsBigAndFierceAtFirstAndTheFireIsOutLater() {
        ShahedBlast blast = new ShahedBlast(0.31f);
        ShahedVolume.Params p = blast.params;
        blast.update(0.05f);
        assertTrue(p.domeFlash > 0.5f && p.domeFire > 0.9f);
        blast.update(0.5f);
        assertTrue(p.domeR > 5.0f && p.domeR < 9.0f, "dome radius " + p.domeR);
        assertEquals(0.0f, p.domeFlash, 1.0e-6f);
        blast.update(4.5f);
        assertTrue(p.domeFire < 0.01f && p.puffFire < 0.1f, "fire " + p.domeFire + " " + p.puffFire);
        assertTrue(p.erode > 0.7f);
    }

    @Test
    void theSphereMergeHoldsBothSpheres() {
        float[] s = {0.0f, 0.0f, 0.0f, 2.0f};
        ShahedBlast.merge(s, 6.0f, 0.0f, 0.0f, 1.0f);
        assertEquals(4.5f, s[3], 1.0e-5f);
        assertEquals(2.5f, s[0], 1.0e-5f);
        ShahedBlast.merge(s, 3.0f, 0.0f, 0.0f, 0.5f);
        assertEquals(4.5f, s[3], 1.0e-5f);
        ShahedBlast.merge(s, 0.0f, 0.0f, 0.0f, 20.0f);
        assertEquals(20.0f, s[3], 1.0e-5f);
    }

    @Test
    void aFrameOfTheBlastMakesNoGarbageOnTheHost() {
        com.sun.management.ThreadMXBean threads = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        ShahedBlast blast = new ShahedBlast(0.31f);
        ByteBuffer block = ByteBuffer.allocateDirect(ShahedVolume.FIRE_BYTES).order(ByteOrder.nativeOrder());
        Matrix4f inverse = new Matrix4f();
        for (int i = 0; i < 20_000; i++) {
            blast.update(0.1f + (i % 500) * 0.01f);
            ShahedVolume.writeFire(block, blast.params, inverse, 2.0f);
        }
        long before = threads.getThreadAllocatedBytes(Thread.currentThread().threadId());
        int frames = 10_000;
        for (int i = 0; i < frames; i++) {
            blast.update(0.1f + (i % 500) * 0.01f);
            ShahedVolume.writeFire(block, blast.params, inverse, 2.0f);
        }
        long per = (threads.getThreadAllocatedBytes(Thread.currentThread().threadId()) - before) / frames;
        assertTrue(per < 256, "bytes of garbage per frame: " + per);
    }

    /** With KURUMA_BLAST_DUMP set to a directory, writes the blocks for tools/verify/style6_kill_shader_port_check.py. */
    @Test
    void dumpsTheBlocksForTheOffscreenChecksWhenAsked() throws IOException {
        String directory = System.getenv("KURUMA_BLAST_DUMP");
        if (directory == null) {
            return;
        }
        for (float seed : new float[] {0.31f, 0.77f}) {
            ShahedBlast blast = new ShahedBlast(seed);
            for (float tau : new float[] {0.03f, 0.12f, 0.3f, 0.7f, 1.2f, 2.0f, 3.0f, 4.0f, 4.8f}) {
                blast.update(tau);
                blast.params.ambient = 0.9f;
                blast.params.lightX = 0.3f;
                blast.params.lightY = 0.9f;
                blast.params.lightZ = 0.3f;
                ByteBuffer block = ByteBuffer.allocateDirect(ShahedVolume.FIRE_BYTES).order(ByteOrder.nativeOrder());
                ShahedVolume.writeFire(block, blast.params, new Matrix4f(), 2.0f);
                byte[] bytes = new byte[ShahedVolume.FIRE_BYTES];
                block.get(bytes);
                Files.write(Path.of(directory, String.format("blast_%03d_%04d.bin", Math.round(seed * 100), Math.round(tau * 100))),
                    bytes);
            }
        }
    }
}
