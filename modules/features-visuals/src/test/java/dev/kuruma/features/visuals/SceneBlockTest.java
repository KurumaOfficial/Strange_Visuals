package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** A scene's uniform block is the scratch block, cleared and limited as a fresh buffer of its size would be (ADR-0323). */
final class SceneBlockTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    private static long allocated() {
        return THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
    }

    private static ByteBuffer fill(SceneBlock block, Matrix4f world, Vector3f camera) {
        return block.matAt(0, world).intAt(64, 2).vec3At(80, camera).floatAt(92, 0.01f).vec4At(144, 0.0f, 0.0f, 3.0f, 0.5f)
            .floatAt(224, 0.25f).get();
    }

    @Test
    void theBlockEqualsTheOneWrittenIntoAFreshBufferEvenAfterADirtyOne() {
        Matrix4f world = new Matrix4f().rotateY(0.4f).translate(1.0f, 2.0f, 3.0f);
        Vector3f camera = new Vector3f(1.5f, -2.0f, 0.25f);
        ByteBuffer expected = ByteBuffer.allocateDirect(240).order(ByteOrder.nativeOrder());
        world.get(0, expected);
        expected.putInt(64, 2).putFloat(80, camera.x).putFloat(84, camera.y).putFloat(88, camera.z).putFloat(92, 0.01f)
            .putFloat(152, 3.0f).putFloat(156, 0.5f).putFloat(224, 0.25f);
        // The bigger drone block dirties the memory first: none of it may show in the smaller one.
        ByteBuffer dirty = new SceneBlock(960).get();
        for (int i = 0; i < 960; i++) {
            dirty.put(i, (byte) 0x5A);
        }
        ByteBuffer actual = fill(new SceneBlock(240), world, camera);
        assertEquals(0, actual.position());
        assertEquals(240, actual.limit());
        assertEquals(expected, actual);
    }

    @Test
    void theBlocksOfAFrameMakeNoDirectBufferAndNoGarbage() {
        Matrix4f world = new Matrix4f();
        Vector3f camera = new Vector3f(1, 2, 3);
        BufferPoolMXBean pool = ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class).stream()
            .filter(candidate -> candidate.getName().equals("direct")).findFirst().orElseThrow();
        for (int i = 0; i < 20_000; i++) {
            fill(new SceneBlock(240), world, camera);
        }
        long buffers = pool.getCount();
        long before = allocated();
        int frames = 5_000;
        for (int i = 0; i < frames; i++) {
            for (int part = 0; part < 3; part++) {
                fill(new SceneBlock(240), world, camera);
            }
        }
        long perFrame = (allocated() - before) / frames;
        assertTrue(pool.getCount() - buffers < 50, "direct buffers made: " + (pool.getCount() - buffers));
        assertTrue(perFrame <= 512, "heap bytes per frame: " + perFrame);
    }
}
