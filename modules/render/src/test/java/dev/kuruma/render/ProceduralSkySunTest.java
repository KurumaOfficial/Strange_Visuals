package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The Sunset sky's sun follows the game's sun (ADR-0496). */
final class ProceduralSkySunTest {

    @Test
    void theSunRisesInTheEastStandsOverheadAtNoonAndSetsInTheWest() {
        Vector3f sun = new Vector3f();
        // The game's sun angle: 0 at noon, a quarter turn at sunset, three quarters at sunrise.
        ProceduralSky.sunDirection(0.0f, sun);
        assertEquals(1.0f, sun.y, 1.0e-6f, "overhead at noon");
        ProceduralSky.sunDirection((float) (Math.PI * 1.5), sun);
        assertEquals(1.0f, sun.x, 1.0e-6f, "east at sunrise");
        assertEquals(0.0f, sun.y, 1.0e-6f);
        ProceduralSky.sunDirection((float) (Math.PI * 0.5), sun);
        assertEquals(-1.0f, sun.x, 1.0e-6f, "west at sunset");
        for (float a = 0.0f; a < 6.3f; a += 0.1f) {
            ProceduralSky.sunDirection(a, sun);
            assertEquals(0.0f, sun.z, 1.0e-6f, "the path lies in the east-west plane, not round the horizon");
            assertEquals(1.0f, sun.length(), 1.0e-5f);
        }
    }

    @Test
    void onlyTheSunsetSkyHasASunOfItsOwn() {
        for (ProceduralSky.Mode mode : ProceduralSky.Mode.values()) {
            if (mode == ProceduralSky.Mode.SUNSET) {
                assertTrue(ProceduralSky.ownsSun(mode.ordinal()));
            } else {
                assertFalse(ProceduralSky.ownsSun(mode.ordinal()), mode.name());
            }
        }
    }
}
