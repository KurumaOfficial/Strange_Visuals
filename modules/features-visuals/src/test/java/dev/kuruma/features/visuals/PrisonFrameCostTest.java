package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.ModelForms;
import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/**
 * What a prison frame does on the host before the graphics card (ADR-0351, rule 4 of ADR-0323): the model of the frame
 * reaches the draw through the shared scratch, without a direct buffer, a copy of the array or garbage proportional to the
 * 6000 vertices (it was two direct buffers and two arrays of 576 KB, 0.4-0.65 ms, a frame).
 */
final class PrisonFrameCostTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    private static long allocated() {
        return THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
    }

    private static void frame(PrisonRig rig, Matrix4f world, Vector3f camera) {
        int count = rig.count();
        float[] vertices = rig.data();
        ByteBuffer solid = ModelForms.packScratch(ModelForms.Shader.PRISON, vertices, count);
        solid.flip();
        new SceneBlock(240).matAt(0, world).intAt(64, 0).vec3At(80, camera).get();
        ByteBuffer hull = ModelForms.packScratchReversed(ModelForms.Shader.PRISON, vertices, count);
        hull.flip();
        new SceneBlock(240).matAt(0, world).intAt(64, 1).vec3At(80, camera).get();
        new SceneBlock(240).matAt(0, world).intAt(64, 2).vec3At(80, camera).get();
    }

    @Test
    void theModelOfAFrameReachesTheDrawWithoutBuffersOrCopies() {
        PrisonRig rig = new PrisonRig(0.37f, 0.0f, 1.0f);
        Vector3f viewer = new Vector3f(0.0f, 1.6f, -6.0f);
        rig.build(2.0f, viewer);
        assertTrue(rig.count() >= 3000, "a frame with the whole gate: " + rig.count());
        Matrix4f world = new Matrix4f();
        Vector3f camera = new Vector3f(1, 2, 3);
        for (int i = 0; i < 5_000; i++) {
            frame(rig, world, camera);
        }
        BufferPoolMXBean pool = ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class).stream()
            .filter(candidate -> candidate.getName().equals("direct")).findFirst().orElseThrow();
        long buffers = pool.getCount();
        long before = allocated();
        long cpu = THREADS.getCurrentThreadCpuTime();
        int frames = 2_000;
        for (int i = 0; i < frames; i++) {
            frame(rig, world, camera);
        }
        long perFrame = (allocated() - before) / frames;
        System.out.println("MEASURE prison frame host work after: " + (THREADS.getCurrentThreadCpuTime() - cpu) / frames
            + " ns, " + perFrame + " heap B, " + (pool.getCount() - buffers) + " direct buffers in " + frames + " frames");
        assertTrue(pool.getCount() - buffers < 20, "direct buffers made: " + (pool.getCount() - buffers));
        assertTrue(perFrame <= 1024, "heap bytes per frame: " + perFrame);
    }

    private static final float[] MOMENTS = {0.5f, 2.0f, 3.5f, 5.0f, 6.0f, 7.0f};

    @Test
    void buildingTheModelOfAFrameMakesNoGarbageProportionalToIt() {
        PrisonRig rig = new PrisonRig(0.37f, 0.0f, 1.0f);
        Vector3f viewer = new Vector3f(0.0f, 1.6f, -6.0f);
        for (int i = 0; i < 4_000; i++) {
            rig.build(MOMENTS[i % MOMENTS.length], viewer);
        }
        long before = allocated();
        long cpu = THREADS.getCurrentThreadCpuTime();
        int frames = 3_000;
        for (int i = 0; i < frames; i++) {
            rig.build(MOMENTS[i % MOMENTS.length], viewer);
        }
        long perFrame = (allocated() - before) / frames;
        System.out.println("MEASURE PrisonRig.build after: " + (THREADS.getCurrentThreadCpuTime() - cpu) / frames + " ns, "
            + perFrame + " heap B per frame");
        // 181 KB a frame before the slab grids, quad temporaries and the cube's corner tables were reused (ADR-0351).
        assertTrue(perFrame <= 8 * 1024, "heap bytes per frame: " + perFrame);
    }

    @Test
    void theRigsOwnArrayHoldsTheVerticesOfThisFrameWithoutACopy() {
        PrisonRig rig = new PrisonRig(0.37f, 0.0f, 1.0f);
        rig.build(3.0f, new Vector3f(0.0f, 1.6f, -6.0f));
        float[] copy = rig.vertices();
        float[] raw = rig.data();
        assertEquals(rig.count() * ModelForms.PRISON_FLOATS, copy.length);
        assertTrue(raw.length >= copy.length);
        for (int i = 0; i < copy.length; i++) {
            assertEquals(Float.floatToRawIntBits(copy[i]), Float.floatToRawIntBits(raw[i]), "at " + i);
        }
    }
}
