package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.AABB;
import org.junit.jupiter.api.Test;

class BreakHighlightFeatureTest {

    @Test
    void coverageGrowsWithTheStageToTheWholeFace() {
        assertEquals(0.1, BreakHighlightFeature.coverage(0), 1e-9);
        assertEquals(0.5, BreakHighlightFeature.coverage(4), 1e-9);
        assertEquals(1.0, BreakHighlightFeature.coverage(9), 1e-9);
        assertEquals(1.0, BreakHighlightFeature.coverage(15), 1e-9);
        assertEquals(0.1, BreakHighlightFeature.coverage(-3), 1e-9);
    }

    @Test
    void theCoveredPartIsCentred() {
        assertArrayEquals(new double[] {0.25, 0.75}, BreakHighlightFeature.centred(0, 1, 0.5), 1e-9);
        assertArrayEquals(new double[] {0, 1}, BreakHighlightFeature.centred(0, 1, 1), 1e-9);
    }

    @Test
    void marksReachNoFurtherThanTwentyBlocks() {
        assertTrue(BreakHighlightFeature.near(19.9 * 19.9, 20));
        assertFalse(BreakHighlightFeature.near(20.5 * 20.5, 20));
        assertFalse(BreakHighlightFeature.near(20.5 * 20.5, 99));
        assertFalse(BreakHighlightFeature.near(13 * 13, 12));
    }

    @Test
    void aFaceIsFlatAndOutsideTheBlock() {
        AABB box = new AABB(0, 0, 0, 1, 1, 1);
        AABB top = BreakHighlightFeature.face(box, 1, true, 0.5);
        assertEquals(top.minY, top.maxY, 0);
        assertTrue(top.minY > 1.0 && top.minY < 1.01);
        assertEquals(0.5, top.maxX - top.minX, 1e-9);
        assertEquals(0.5, top.maxZ - top.minZ, 1e-9);
        AABB west = BreakHighlightFeature.face(box, 0, false, 1.0);
        assertTrue(west.minX < 0.0);
        assertEquals(1.0, west.maxY - west.minY, 1e-9);
    }
}
