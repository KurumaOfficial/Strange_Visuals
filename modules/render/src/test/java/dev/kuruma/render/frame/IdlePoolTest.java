package dev.kuruma.render.frame;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** What one pass gives back the next takes: nothing is made twice, and a size nobody wants is closed (ADR-0359). */
class IdlePoolTest {

    private record Thing(int width, int height, Object kind) implements IdlePool.Sized {
    }

    private final List<Thing> closed = new ArrayList<>();
    private final IdlePool<Thing> pool = new IdlePool<>(Thing::new, closed::add, 3);

    @Test
    void aThingGivenBackIsTheOneTheNextPassTakes() {
        Thing first = pool.take(960, 540, "rgba");
        pool.give(first);
        assertSame(first, pool.take(960, 540, "rgba"), "the same size is shared by the passes of one frame");
        assertEquals(1, pool.created());
    }

    @Test
    void anotherSizeOrKindIsAnotherThing() {
        Thing half = pool.take(960, 540, "rgba");
        pool.give(half);
        assertNotSame(half, pool.take(480, 270, "rgba"));
        assertNotSame(half, pool.take(960, 540, "red"));
        assertEquals(3, pool.created());
        assertEquals(1, pool.idleCount(), "the half-size thing is still waiting for its next taker");
    }

    @Test
    void twoTakenAtOnceAreTwoThings() {
        Thing a = pool.take(8, 8, "k");
        Thing b = pool.take(8, 8, "k");
        assertNotSame(a, b);
        pool.give(a);
        pool.give(b);
        assertEquals(2, pool.idleCount());
        pool.take(8, 8, "k");
        pool.take(8, 8, "k");
        assertEquals(2, pool.created(), "the next frame makes nothing");
    }

    @Test
    void whatNobodyTakesForLongIsClosed() {
        Thing old = pool.take(1, 1, "old");
        pool.give(old);
        pool.give(pool.take(2, 2, "kept"));
        for (int frame = 0; frame < 3; frame++) {
            pool.endFrame();
            assertEquals(2, pool.idleCount(), "idle for " + (frame + 1) + " frames is not yet too long");
        }
        pool.give(pool.take(2, 2, "kept"));
        pool.endFrame();
        assertEquals(List.of(old), closed);
        assertEquals(1, pool.idleCount());
    }

    @Test
    void clearClosesEverythingIdle() {
        pool.give(pool.take(1, 1, "a"));
        pool.give(pool.take(2, 2, "b"));
        pool.clear();
        assertEquals(2, closed.size());
        assertEquals(0, pool.idleCount());
    }
}
