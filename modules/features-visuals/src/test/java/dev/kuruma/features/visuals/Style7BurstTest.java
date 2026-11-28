package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The seventh style's hit particles: the two physics, the collision response and the look over a life. */
class Style7BurstTest {

    private static final long SECOND = 1_000_000_000L;
    /** A floor at y = 0 and nothing else. */
    private static final Style7Burst.Ground FLOOR = (x0, y0, z0, x1, y1, z1) -> {
        if (y0 > 0.0 && y1 <= 0.0) {
            double along = y0 / (y0 - y1);
            return new Style7Burst.Hit(x0 + (x1 - x0) * along, 0.0, z0 + (z1 - z0) * along, 0, 1, 0);
        }
        return null;
    };
    private static final Style7Burst.Ground OPEN = (x0, y0, z0, x1, y1, z1) -> null;

    @Test
    void aBurstThrowsEveryParticleOutFromThePointAndTheOthersGoSlowerOverTime() {
        Style7Burst burst = new Style7Burst();
        burst.spawn(Style7Burst.Physics.BURST, 0L, 0.0, 10.0, 0.0, 20, 1.5, 4.0, 0.8f, 0.15f, 1, 8);
        assertEquals(20, burst.particles().size());
        double[] speed = new double[20];
        int i = 0;
        for (Style7Burst.Particle p : burst.particles()) {
            assertEquals(1, p.texture);
            assertEquals(0.0, p.gravity);
            assertTrue(Math.abs(p.x) < 0.2 && Math.abs(p.y - 10.0) < 0.2 && Math.abs(p.z) < 0.2);
            speed[i++] = Math.sqrt(p.vx * p.vx + p.vy * p.vy + p.vz * p.vz);
            assertTrue(speed[i - 1] > 1.5 * 1.5 - 0.3, "thrown at 1.5 to 2.25 times the force");
        }
        burst.update(SECOND / 10, OPEN);
        i = 0;
        for (Style7Burst.Particle p : burst.particles()) {
            assertTrue(Math.sqrt(p.vx * p.vx + p.vy * p.vy + p.vz * p.vz) < speed[i++], "drag slows the flight");
        }
    }

    @Test
    void particlesEndWithTheirLifeAndNoMoreThan800AreKept() {
        Style7Burst burst = new Style7Burst();
        burst.spawn(Style7Burst.Physics.BURST, 0L, 0.0, 0.0, 0.0, 40, 1.5, 4.0, 0.8f, 0.15f, 0, 8);
        // Burst life: 0.8 s times 0.88 times 0.88 to 1.12 at most.
        burst.update((long) (0.8 * 0.88 * 1.13 * SECOND) + 1, OPEN);
        assertTrue(burst.isEmpty());
        for (int i = 0; i < 30; i++) {
            burst.spawn(Style7Burst.Physics.BOUNCE, 0L, 0.0, 0.0, 0.0, 40, 1.5, 4.0, 0.8f, 0.15f, 0, 8);
        }
        assertEquals(Style7Burst.CAPACITY, burst.particles().size());
    }

    @Test
    void aRandomStyleGivesEachParticleItsOwnPicture() {
        Style7Burst burst = new Style7Burst();
        burst.spawn(Style7Burst.Physics.BURST, 0L, 0.0, 0.0, 0.0, 40, 1.5, 4.0, 0.8f, 0.15f, -1, 8);
        assertTrue(burst.particles().stream().map(p -> p.texture).distinct().count() > 3);
        assertTrue(burst.particles().stream().allMatch(p -> p.texture >= 0 && p.texture < 8));
    }

    @Test
    void theLookRisesThenFallsAndTheSizePopsInAndShrinks() {
        Style7Burst burst = new Style7Burst();
        burst.spawn(Style7Burst.Physics.BURST, 0L, 0.0, 0.0, 0.0, 1, 1.5, 4.0, 1.0f, 0.15f, 0, 8);
        Style7Burst.Particle p = burst.particles().get(0);
        long life = p.lifeNanos;
        burst.update(life / 100, OPEN);
        assertTrue(p.alpha > 0f && p.alpha < 0.1f, "it appears over the first tenth");
        burst.update(life / 4, OPEN);
        assertEquals(1.0f, p.alpha, 1.0e-6f);
        float middle = p.size;
        assertTrue(middle > p.initialSize * 0.7f && middle < p.initialSize * 1.1f);
        burst.update(life * 9 / 10, OPEN);
        assertTrue(p.alpha < 0.3f, "it has faded well before the end");
        assertTrue(p.size < middle, "and it has shrunk");
        assertEquals(1.0, Style7Burst.easeOutBack(1.0), 1.0e-12);
        assertEquals(0.0, Style7Burst.easeOutBack(0.0), 1.0e-12);
        assertEquals(0.5, Style7Burst.smooth(0.5), 1.0e-12);
    }

    @Test
    void aBouncingParticleFallsHitsTheFloorLosesSpeedAndSettlesOnIt() {
        Style7Burst burst = new Style7Burst();
        burst.spawn(Style7Burst.Physics.BOUNCE, 0L, 0.0, 1.0, 0.0, 1, 1.5, 4.0, 2.0f, 0.15f, 0, 8);
        Style7Burst.Particle p = burst.particles().get(0);
        assertTrue(p.gravity > 0.0 && p.restitution >= 0.52 && p.restitution <= 0.68);
        double lowest = Double.MAX_VALUE;
        int bouncesSeen = 0;
        long life = p.lifeNanos;
        for (long t = SECOND / 60; t < life; t += SECOND / 60) {
            burst.update(t, FLOOR);
            if (burst.isEmpty()) {
                break;
            }
            lowest = Math.min(lowest, p.y);
            assertTrue(p.y >= 0.0, "never below the floor, y = " + p.y);
            bouncesSeen = p.bounces;
        }
        assertTrue(bouncesSeen >= 1, "it hit the floor");
        assertTrue(lowest > 0.0, "and was kept off it by a margin");
        assertTrue(p.grounded, "and came to rest");
        assertEquals(0.0, p.vy);
        assertTrue(p.bounces <= 4 || p.vy == 0.0);
    }

    @Test
    void aBounceTakesTheNormalSpeedTimesRestitutionAndTheSlideWithFriction() {
        Style7Burst.Particle p = new Style7Burst.Particle(Style7Burst.Physics.BOUNCE, 0L, SECOND, 0.1f, 0, 0.0, 0.0, 0f,
            0.7, 0.24, 0.6, new double[] {0.0, 0.02, 0.0}, new double[] {1.0, -3.0, 0.0}, 0f);
        Style7Burst.advance(p, 1.0 / 120.0, FLOOR);
        assertEquals(1, p.bounces);
        assertEquals((float) Math.exp(-9.0 / 120.0), p.impact, 1.0e-6f, "set to 1, then decayed by the step");
        assertEquals(0.74, p.vx, 1.0e-9, "the slide along the floor loses a quarter");
        assertEquals(3.0 * 0.6, p.vy, 1.0e-9, "the rebound is the fall times the restitution");
        assertEquals(Math.max(0.012, 0.1 * 0.58), p.y, 1.0e-9, "and it is set off the face by its size");
        assertFalse(p.grounded);
        // A slow touch of the floor settles it at once.
        Style7Burst.Particle slow = new Style7Burst.Particle(Style7Burst.Physics.BOUNCE, 0L, SECOND, 0.1f, 0, 0.0, 0.0, 0f,
            0.7, 0.24, 0.5, new double[] {0.0, 0.001, 0.0}, new double[] {2.0, -0.2, 0.0}, 0f);
        Style7Burst.advance(slow, 1.0 / 120.0, FLOOR);
        assertTrue(slow.grounded);
        assertEquals(2.0 * 0.74 * 0.72, slow.vx, 1.0e-9);
        assertEquals(0.0, slow.vy);
        double x = slow.x;
        Style7Burst.advance(slow, 1.0 / 120.0, FLOOR);
        assertTrue(slow.x > x && slow.vx < 2.0 * 0.74 * 0.72, "it keeps sliding, ever slower");
    }

    @Test
    void aWallIsHitAndSlidAlongWithoutSettling() {
        Style7Burst.Ground wall = (x0, y0, z0, x1, y1, z1) ->
            x0 < 1.0 && x1 >= 1.0 ? new Style7Burst.Hit(1.0, y0, z0, -1, 0, 0) : null;
        Style7Burst.Particle p = new Style7Burst.Particle(Style7Burst.Physics.BOUNCE, 0L, SECOND, 0.1f, 0, 0.0, 0.0, 0f,
            0.7, 0.24, 0.6, new double[] {0.99, 5.0, 0.0}, new double[] {4.0, 0.5, 1.0}, 0f);
        Style7Burst.advance(p, 1.0 / 120.0, wall);
        assertTrue(p.vx < 0.0 && !p.grounded);
        assertEquals(0.74, p.vz, 1.0e-9);
        assertNull(wall.clip(0.0, 0.0, 0.0, 0.5, 0.0, 0.0));
    }
}
