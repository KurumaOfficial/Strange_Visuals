package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.Shapes;
import org.junit.jupiter.api.Test;

class Style4BlockOutlineTest {

    @Test
    void easesBetweenBlockBoundsAndFadesAfterLosingTheTarget() {
        Style4BlockOutline.Motion motion = new Style4BlockOutline.Motion();
        motion.target(new BlockPos(1, 1, 2), Shapes.block());
        motion.advance(0.1f, 8, true);
        assertEquals(0.5f, motion.opacity);
        assertEquals(1.0, motion.min.x);
        assertEquals(2.0, motion.max.y);

        motion.target(new BlockPos(2, 1, 2), Shapes.box(0, 0, 0, 1, 0.5, 1));
        motion.advance(0.05f, 8, true);
        assertEquals(1.4, motion.min.x, 1e-6);
        assertEquals(1.8, motion.max.y, 1e-6);
        assertEquals(0.75f, motion.opacity);
        motion.advance(0.1f, 8, false);
        assertEquals(0.25f, motion.opacity);
        motion.advance(0.1f, 8, false);
        assertEquals(0.0f, motion.opacity);
    }

    @Test
    void clipsAStaleOutlineToThePlayersInteractionRange() {
        Style4BlockOutline.Motion motion = new Style4BlockOutline.Motion();
        motion.target(new BlockPos(1, 3, 4), Shapes.block());
        assertTrue(motion.withinReach(1.5, 3.5, 0.0, 4.0));
        assertFalse(motion.withinReach(1.5, 3.5, -0.001, 4.0));
    }
}
