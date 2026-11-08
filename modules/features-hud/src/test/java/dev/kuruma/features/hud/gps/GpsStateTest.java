package dev.kuruma.features.hud.gps;

import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GpsStateTest {
    @Test
    void setAndClearTarget() {
        GpsState state = new GpsState();

        state.set(10, 64, -20, false);
        assertEquals(new BlockPos(10, 64, -20), state.target());
        assertFalse(state.ignoreY());

        state.clear();
        assertNull(state.target());
        assertFalse(state.ignoreY());
    }

    @Test
    void ignoreYIsStoredForTwoArgumentCommands() {
        GpsState state = new GpsState();

        state.set(10, 0, -20, true);

        assertTrue(state.ignoreY());
        assertEquals(0, state.target().getY());
    }

    @Test
    void horizontalDistanceIgnoresHeight() {
        BlockPos target = new BlockPos(3, 200, 4);

        assertEquals(5.0f, GpsState.horizontalDistance(0.0, 0.0, target));
        assertEquals(0.0f, GpsState.horizontalDistance(3.0, 4.0, target));
        assertEquals(5.0f, GpsState.horizontalDistance(6.0, 8.0, target));
    }
}
