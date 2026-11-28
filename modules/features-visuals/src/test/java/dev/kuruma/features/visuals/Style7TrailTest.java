package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

/** The seventh style's movement trail: how its points are kept and how they fade. */
class Style7TrailTest {

    @Test
    void aPointFadesFromAlpha150ToNothingOverTheLength() {
        assertEquals(150, Style7Trail.alpha(1_000, 1_000, 0.3));
        assertEquals(75, Style7Trail.alpha(1_000, 1_150, 0.3));
        assertEquals(0, Style7Trail.alpha(1_000, 1_300, 0.3));
        assertEquals(0, Style7Trail.alpha(1_000, 5_000, 0.3));
        assertEquals(150, Style7Trail.alpha(1_000, 900, 0.3), "never above the top");
        assertEquals(0, Style7Trail.alpha(0, 0, 0.0));
    }

    @Test
    void thePathGainsAPointOnlyWhenThePlayerHasMovedAndDropsTheOldOnes() {
        Style7Trail trail = new Style7Trail();
        trail.record(0, new Vec3(0, 0, 0), 0.3f);
        trail.record(10, new Vec3(0.005, 0, 0), 0.3f);
        assertEquals(1, trail.points().size(), "a step under a hundredth of a block adds nothing");
        trail.record(20, new Vec3(0.2, 0, 0), 0.3f);
        trail.record(30, new Vec3(0.4, 0, 0), 0.3f);
        assertEquals(3, trail.points().size());
        trail.record(310, new Vec3(0.6, 0, 0), 0.3f);
        assertEquals(3, trail.points().size(), "the first point is 310 ms old, past the 300");
        assertEquals(20, trail.points().get(0).millis());
        trail.record(1_000, new Vec3(0.6, 0, 0), 0.3f);
        assertTrue(trail.points().isEmpty() || trail.points().size() == 1);
    }

    @Test
    void theNumberOfPointsFollowsTheLengthWithAFloorOf120() {
        assertEquals(120, Style7Trail.capacity(0.3f));
        assertEquals(120, Style7Trail.capacity(0.5f));
        assertEquals(480, Style7Trail.capacity(2.0f));
        Style7Trail trail = new Style7Trail();
        for (int i = 0; i < 400; i++) {
            trail.record(i, new Vec3(i, 0, 0), 2.0f);
        }
        assertEquals(400, trail.points().size());
        for (int i = 400; i < 600; i++) {
            trail.record(i, new Vec3(i, 0, 0), 0.5f);
        }
        assertEquals(120, trail.points().size());
        assertEquals(599, trail.points().get(119).millis());
    }
}
