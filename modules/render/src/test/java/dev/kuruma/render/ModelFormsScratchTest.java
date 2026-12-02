package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/** The buffers of a draw made at once are reused, not allocated every frame (ADR-0319). */
class ModelFormsScratchTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    private static long allocated() {
        return THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
    }

    private static BufferPoolMXBean direct() {
        return ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class).stream()
            .filter(pool -> pool.getName().equals("direct")).findFirst().orElseThrow();
    }

    @Test
    void uniformBlockIsClearedAndLimitedLikeAFreshBuffer() {
        ByteBuffer first = ModelForms.scratchUniforms(256);
        assertTrue(first.isDirect());
        assertEquals(ByteOrder.nativeOrder(), first.order());
        assertEquals(0, first.position());
        assertEquals(256, first.limit());
        first.putFloat(1.0f).putFloat(2.0f);
        ByteBuffer second = ModelForms.scratchUniforms(128);
        assertSame(first, second);
        assertEquals(0, second.position());
        assertEquals(128, second.limit());
    }

    @Test
    void blockWrittenIntoTheScratchEqualsTheOneWrittenIntoAFreshBuffer() {
        Matrix4f pose = new Matrix4f().rotateY(0.7f).translate(1.0f, 2.0f, 3.0f);
        ByteBuffer fresh = ByteBuffer.allocateDirect(256).order(ByteOrder.nativeOrder());
        ByteBuffer expected = Std140Builder.intoBuffer(fresh).putMat4f(pose).putFloat(0.25f).putVec3(1f, 2f, 3f).get();
        // Dirty the scratch first: what an earlier draw left in it must not show.
        ModelForms.scratchUniforms(256).putLong(0x1234567890ABCDEFL).putLong(-1L);
        ByteBuffer actual = Std140Builder.intoBuffer(ModelForms.scratchUniforms(256)).putMat4f(pose).putFloat(0.25f)
            .putVec3(1f, 2f, 3f).get();
        assertEquals(expected.remaining(), actual.remaining());
        assertEquals(expected, actual);
    }

    @Test
    void vertexScratchGrowsAndKeepsTheLimitOfTheRequest() {
        ModelForms.Shader shader = ModelForms.Shader.SCANNER;
        ByteBuffer small = ModelForms.scratchVertices(shader, 6);
        assertEquals(6 * shader.stride(), small.limit());
        ByteBuffer large = ModelForms.scratchVertices(shader, 6000);
        assertEquals(6000 * shader.stride(), large.limit());
        assertTrue(large.capacity() >= large.limit());
        ByteBuffer again = ModelForms.scratchVertices(shader, 1200);
        assertSame(large, again);
        assertEquals(1200 * shader.stride(), again.limit());
        assertEquals(0, again.position());
    }

    @Test
    void asFrameLoopMakesNoDirectBufferAndNoGarbage() {
        Matrix4f pose = new Matrix4f();
        ModelForms.Shader shader = ModelForms.Shader.SCANNER;
        // Warm up: the scratch reaches its size and the JIT its code.
        for (int i = 0; i < 20_000; i++) {
            fillFrame(pose, shader);
        }
        BufferPoolMXBean pool = direct();
        long buffers = pool.getCount();
        long before = allocated();
        int frames = 5_000;
        for (int i = 0; i < frames; i++) {
            fillFrame(pose, shader);
        }
        long perFrame = (allocated() - before) / frames;
        // A few from other threads would not matter; one per frame (5000) is what this guards against.
        assertTrue(pool.getCount() - buffers < 50, "direct buffers made while drawing: " + (pool.getCount() - buffers));
        // The builder object is the only heap garbage of a block; a fresh direct buffer was 160 more.
        assertTrue(perFrame <= 64, "heap bytes per frame: " + perFrame);
    }

    @Test
    void scratchPackIsTheBytesOfPackAndOfPackReversed() {
        ModelForms.Shader shader = ModelForms.Shader.PRISON;
        int per = shader.stride() / 4;
        java.util.Random random = new java.util.Random(7);
        // 600 whole triangles, a count that is not a multiple of three, and an array longer than the vertices drawn
        for (int count : new int[] {1800, 1801, 1802, 7, 3, 0}) {
            float[] floats = new float[(count + 40) * per];
            for (int i = 0; i < floats.length; i++) {
                floats[i] = random.nextFloat() * 100.0f - 50.0f;
            }
            // The draw used to be given an array of exactly its vertices; the scratch path reads the longer one.
            float[] exact = java.util.Arrays.copyOf(floats, count * per);
            ByteBuffer solid = ModelForms.pack(shader, exact, count);
            ByteBuffer hull = ModelForms.pack(shader, ModelForms.reversed(exact, per), count);
            solid.flip();
            hull.flip();
            ByteBuffer scratchSolid = ModelForms.packScratch(shader, floats, count);
            assertEquals(count * shader.stride(), scratchSolid.position());
            scratchSolid.flip();
            assertEquals(solid, scratchSolid, "solid, " + count);
            ByteBuffer scratchHull = ModelForms.packScratchReversed(shader, floats, count);
            assertEquals(count * shader.stride(), scratchHull.position());
            scratchHull.flip();
            assertEquals(hull, scratchHull, "reversed, " + count);
        }
    }

    @Test
    void scratchPackMakesNoDirectBufferAndNoGarbageOnceItHasItsSize() {
        ModelForms.Shader shader = ModelForms.Shader.PRISON;
        float[] floats = new float[6000 * shader.stride() / 4];
        for (int i = 0; i < 20_000; i++) {
            ModelForms.packScratch(shader, floats, 6000);
            ModelForms.packScratchReversed(shader, floats, 6000);
        }
        BufferPoolMXBean pool = direct();
        long buffers = pool.getCount();
        long before = allocated();
        int frames = 2_000;
        for (int i = 0; i < frames; i++) {
            ModelForms.packScratch(shader, floats, 6000);
            ModelForms.packScratchReversed(shader, floats, 6000);
        }
        long perFrame = (allocated() - before) / frames;
        assertTrue(pool.getCount() - buffers < 20, "direct buffers made: " + (pool.getCount() - buffers));
        // Two views of the buffer and nothing proportional to the 6000 vertices (576 KB each in the old path).
        assertTrue(perFrame <= 256, "heap bytes per frame: " + perFrame);
    }

    /** What one scanner frame does with its buffers: a vertex run of a model and one uniform block. */
    private static void fillFrame(Matrix4f pose, ModelForms.Shader shader) {
        ByteBuffer vertices = ModelForms.scratchVertices(shader, 1200);
        vertices.putFloat(1.0f).putFloat(2.0f);
        Std140Builder.intoBuffer(ModelForms.scratchUniforms(128)).putMat4f(pose).putVec4(1f, 2f, 3f, 4f).get();
    }
}
