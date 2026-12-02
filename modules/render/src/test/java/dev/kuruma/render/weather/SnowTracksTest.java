package dev.kuruma.render.weather;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import org.junit.jupiter.api.Test;

/** The footprint maps (ADR-0407): what a walk writes, how the shader reads it, the window, the clock and the cost. */
class SnowTracksTest {

    /** A player walking along +x on a straight line, sampled every 0.05 s at 4.3 blocks a second. */
    private static void walk(SnowTracks tracks, int id, double fromX, double z, double blocks, boolean pressing) {
        double step = 4.3 * 0.05;
        tracks.walker(id, fromX, z, 0.6, pressing);
        for (double x = fromX + step; x <= fromX + blocks; x += step) {
            tracks.beginPass();
            tracks.walker(id, x, z, 0.6, pressing);
            tracks.endPass();
        }
    }

    @Test
    void aWalkLeavesAlternatingFeetPitsWithRidgesAndMarksTheBlocksTheyReach() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(100, 100);
        tracks.beginPass();
        walk(tracks, 7, 100.0, 100.5, 8.0, true);
        assertTrue(tracks.prints() >= 10 && tracks.prints() <= 13, "prints " + tracks.prints());
        assertTrue(tracks.live());
        int pits = 0;
        int ridges = 0;
        for (int tz = 98 * 16; tz < 103 * 16; tz++) {
            for (int tx = 99 * 16; tx < 110 * 16; tx++) {
                float shown = tracks.shown(tx, tz);
                if (shown < 0.0f) {
                    pits++;
                } else if (shown > 0.0f) {
                    ridges++;
                }
            }
        }
        assertTrue(pits > 30, "pits " + pits);
        assertTrue(ridges > pits / 2, "ridges " + ridges);
        // The two feet are on two sides of the line z = 100.5 (texel 1608).
        boolean left = false;
        boolean right = false;
        for (int tx = 100 * 16; tx < 108 * 16; tx++) {
            left |= pitIn(tracks, tx, 1604, 1607);
            right |= pitIn(tracks, tx, 1609, 1612);
        }
        assertTrue(left && right);
        // The coarse map says so for the blocks walked over and the ones beside them, and not for far ones.
        assertTrue(tracks.coarseAt(103, 100) > tracks.clock());
        assertTrue(tracks.coarseAt(103, 99) > tracks.clock());
        assertEquals(0.0f, tracks.coarseAt(103, 110));
        assertEquals(0.0f, tracks.coarseAt(130, 100));
    }

    @Test
    void standingStillOrNotPressingOrJumpingLeavesNothing() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        tracks.beginPass();
        for (int i = 0; i < 100; i++) {
            tracks.walker(1, 5.5, 5.5, 0.6, true);
        }
        assertEquals(0, tracks.prints());
        walk(tracks, 2, 0.0, 0.5, 6.0, false);
        assertEquals(0, tracks.prints());
        assertFalse(tracks.live());
        tracks.walker(3, 0.5, 0.5, 0.6, true);
        tracks.walker(3, 30.5, 0.5, 0.6, true);
        assertEquals(0, tracks.prints(), "a jump of place is not a walk");
    }

    @Test
    void aPrintKeepsItsDepthThenFillsWithTheSnowfallAndGoesOnlyWithTheSnowClock() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        walk(tracks, 1, 0.0, 0.5, 3.0, true);
        assertEquals(-1.0f, lowest(tracks), 1.0e-6f);
        // Time without snow does not touch it.
        tracks.advance(10_000.0f, 0.0f);
        assertEquals(0.0f, tracks.clock());
        assertEquals(-1.0f, lowest(tracks), 1.0e-6f);
        // 100 s of full snowfall: past LIFE - FILL = 90, so it is filling.
        tracks.advance(100.0f, 1.0f);
        float filling = lowest(tracks);
        assertTrue(filling > -1.0f && filling < -0.5f, "filling " + filling);
        // Half strength moves the clock half as fast.
        SnowTracks flurry = new SnowTracks();
        flurry.advance(100.0f, 0.5f);
        assertEquals(50.0f, flurry.clock(), 1.0e-4f);
        tracks.advance(60.0f, 1.0f);
        assertEquals(0.0f, lowest(tracks), 1.0e-6f);
        assertFalse(tracks.live());
    }

    /** The deepest pit the shader would see in the first three blocks of the walk. */
    private static float lowest(SnowTracks tracks) {
        float low = 0.0f;
        for (int z = 0; z < 16; z++) {
            for (int x = 0; x < 16 * 3; x++) {
                low = Math.min(low, tracks.shown(x, z));
            }
        }
        return low;
    }

    /** A texel of the first blocks of a walk along z = 0.5 that holds a print. */
    private static int[] printed(SnowTracks tracks) {
        for (int z = 0; z < 16; z++) {
            for (int x = 0; x < 16 * 3; x++) {
                if (tracks.fineAt(x, z) != 0.0f) {
                    return new int[] {x, z};
                }
            }
        }
        throw new AssertionError("nothing printed");
    }

    private static boolean pitIn(SnowTracks tracks, int x, int fromZ, int toZ) {
        for (int z = fromZ; z <= toZ; z++) {
            if (tracks.shown(x, z) < 0.0f) {
                return true;
            }
        }
        return false;
    }

    @Test
    void theFloatsAreWrittenAsTheShaderReadsThemLeastSignificantByteFirst() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        tracks.advance(5.0f, 1.0f);
        walk(tracks, 1, 0.0, 0.5, 2.0, true);
        tracks.markAllDirty();
        ByteBuffer tile = ByteBuffer.allocateDirect(SnowTracks.TILE * SnowTracks.TILE * 4);
        int index = tracks.nextDirty(0, tile);
        assertEquals(0, index);
        boolean found = false;
        for (int i = 0; i < SnowTracks.TILE * SnowTracks.TILE; i++) {
            int b0 = tile.get(i * 4) & 0xFF;
            int b1 = tile.get(i * 4 + 1) & 0xFF;
            int b2 = tile.get(i * 4 + 2) & 0xFF;
            int b3 = tile.get(i * 4 + 3) & 0xFF;
            float value = Float.intBitsToFloat(b0 | b1 << 8 | b2 << 16 | b3 << 24);
            if (value == 5.0f + SnowTracks.LIFE) {
                found = true;
            }
        }
        assertTrue(found, "a pit's float is the clock plus the life, as four bytes");
        // Tiles are handed out once.
        int next = tracks.nextDirty(index + 1, tile);
        assertEquals(1, next);
    }

    @Test
    void theWindowFollowsTheCameraInStepsAndClearsWhatEntersItOnly() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        assertEquals(-32, tracks.originBlockX());
        walk(tracks, 1, 0.0, 0.5, 3.0, true);
        int[] spot = printed(tracks);
        float before = tracks.fineAt(spot[0], spot[1]);
        // A small move inside the step changes nothing; a larger one takes the window on and keeps the print.
        tracks.moveTo(1, 1);
        assertEquals(-32, tracks.originBlockX());
        tracks.moveTo(20, 0);
        assertEquals(-12, tracks.originBlockX());
        assertEquals(before, tracks.fineAt(spot[0], spot[1]));
        // Block 64 shares its address with block 0: when it enters, the old print is not seen there.
        tracks.moveTo(40, 0);
        assertEquals(8, tracks.originBlockX());
        assertEquals(0.0f, tracks.fineAt(64 * 16 + spot[0], spot[1]));
        assertEquals(0.0f, tracks.coarseAt(64, 0));
        // Far away the whole window is cleared, and coming back does not bring the print back.
        tracks.moveTo(200, 0);
        assertEquals(0.0f, tracks.fineAt(spot[0], spot[1]));
        tracks.moveTo(0, 0);
        assertEquals(0.0f, tracks.fineAt(spot[0], spot[1]));
        assertEquals(0.0f, tracks.coarseAt(0, 0));
    }

    @Test
    void aWalkAcrossTheSeamOfTheTorusIsWrittenOnBothSides() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(1020, 0);
        // The addresses wrap at block 1024: 1019 to 1030 crosses it.
        walk(tracks, 1, 1019.0, 0.5, 11.0, true);
        int before = 0;
        int after = 0;
        for (int x = 1019 * 16; x < 1030 * 16; x++) {
            if (pitIn(tracks, x, 3, 13)) {
                if (x < 1024 * 16) {
                    before++;
                } else {
                    after++;
                }
            }
        }
        assertTrue(before > 5 && after > 5, before + " " + after);
    }

    @Test
    void walkersAreFollowedByIdAndForgottenWhenNotSeenForTwoPasses() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        tracks.beginPass();
        tracks.walker(1, 0.0, 0.0, 0.6, true);
        tracks.walker(2, 3.0, 3.0, 0.6, true);
        tracks.endPass();
        assertEquals(2, tracks.walkers());
        tracks.beginPass();
        tracks.walker(1, 0.1, 0.0, 0.6, true);
        tracks.endPass();
        assertEquals(2, tracks.walkers(), "one pass missed is kept");
        tracks.beginPass();
        tracks.walker(1, 0.2, 0.0, 0.6, true);
        tracks.endPass();
        assertEquals(1, tracks.walkers());
        for (int id = 10; id < 100; id++) {
            tracks.walker(id, id, 0.0, 0.6, true);
        }
        assertEquals(SnowTracks.SLOTS, tracks.walkers(), "the most followed at once");
    }

    @Test
    void aBigFootMakesBiggerAndFurtherApartPrintsThanASmallOne() {
        assertTrue(SnowTracks.footLength(1.4) > SnowTracks.footLength(0.4));
        assertTrue(SnowTracks.stride(1.4) > SnowTracks.stride(0.4));
        assertTrue(SnowTracks.footLength(5.0) <= 0.45 && SnowTracks.footLength(0.01) >= 0.14);
    }

    @Test
    void aStepOfTheWalkAllocatesNothing() {
        SnowTracks tracks = new SnowTracks();
        tracks.moveTo(0, 0);
        for (int warm = 0; warm < 2000; warm++) {
            stepOnce(tracks, warm);
        }
        com.sun.management.ThreadMXBean bean = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        long thread = Thread.currentThread().threadId();
        long before = bean.getThreadAllocatedBytes(thread);
        for (int i = 0; i < 20_000; i++) {
            stepOnce(tracks, 2000 + i);
        }
        long after = bean.getThreadAllocatedBytes(thread);
        assertTrue(after - before < 4096, "allocated " + (after - before));
    }

    private static void stepOnce(SnowTracks tracks, int i) {
        tracks.beginPass();
        tracks.walker(1, 0.2 * (i % 300), 0.5, 0.6, true);
        tracks.walker(2, 30.0 - 0.1 * (i % 200), 4.5, 0.9, true);
        tracks.endPass();
        tracks.advance(0.05f, 1.0f);
        if (i % 50 == 0) {
            tracks.moveTo((i / 50) % 40, 0);
        }
    }
}
