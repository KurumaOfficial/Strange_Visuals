package dev.kuruma.features.visuals.companion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

/** Where the companions go, and the list of what can follow one's player. */
final class CompanionMotionTest {

    private static JsonObject lang(String code) throws IOException {
        try (InputStream in = CompanionMotionTest.class.getResourceAsStream(
            "/assets/kuruma/lang/kuruma_features_visuals/" + code + ".json")) {
            assertNotNull(in, code);
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }

    @Test
    void everyKindHasAnIdAnItemIdAndNames() throws IOException {
        Set<String> ids = new HashSet<>();
        JsonObject ru = lang("ru_ru");
        JsonObject en = lang("en_us");
        for (CompanionKind kind : CompanionKind.values()) {
            assertTrue(ids.add(kind.id()), kind.id());
            assertTrue(("companion_" + kind.id()).matches("[a-z][a-z0-9_]*"), kind.id());
            assertEquals(kind, CompanionKind.of(kind.id()));
            assertTrue(ru.has("cosmetics.companion." + kind.id()) && en.has("cosmetics.companion." + kind.id()), kind.id());
        }
        assertEquals(12, ids.size());
        assertNotNull(CompanionMotionTest.class.getResource(CompanionKind.RAVEN.picture()), "the raven's picture is bundled");
        assertNull(CompanionKind.PARROT.picture());
        assertEquals(CompanionKind.Gait.FLY, CompanionKind.PUFFERFISH.gait());
        assertNull(CompanionKind.of(""));
        assertNull(CompanionKind.of("nothing"));
        assertTrue(ru.has("cosmetics.category.companions") && en.has("cosmetics.category.companions"));
    }

    @Test
    void thePufferfishPuffsThroughAllThreeStatesAndBackInAboutFiveSeconds() {
        // sin = -1 at 3π/2 / 1.35 s, +1 at π/2 / 1.35 s, 0 at 0 s.
        assertEquals(0, CompanionMotion.puff(3 * Math.PI / 2 / 1.35));
        assertEquals(1, CompanionMotion.puff(0.0));
        assertEquals(2, CompanionMotion.puff(Math.PI / 2 / 1.35));
        int[] seen = new int[3];
        int changes = 0;
        int last = CompanionMotion.puff(0.0);
        for (int tick = 1; tick <= 93; tick++) {
            int now = CompanionMotion.puff(tick * 0.05);
            seen[now]++;
            if (now != last) {
                changes++;
                // Never from flat to full at once.
                assertEquals(1, Math.abs(now - last));
            }
            last = now;
        }
        assertTrue(seen[0] > 0 && seen[1] > 0 && seen[2] > 0);
        // One period (2π / 1.35 ≈ 4.65 s = 93 ticks) passes each of the two band edges twice.
        assertEquals(4, changes);
    }

    @Test
    void aFlyerCirclesAtItsRadiusAndHeightAndFacesWhereItGoes() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.FLY, 10, 64, -5, 0, true, 0.65f, 0.95f, 1.15f);
        assertTrue(motion.placed());
        assertEquals(10 + 0.65, motion.x + 0.0, 0.1, "put at its place on the first tick");
        double turned = 0;
        double lastAngle = Math.atan2(motion.z + 5, motion.x - 10);
        for (int i = 0; i < 200; i++) {
            motion.step(CompanionKind.Gait.FLY, 10, 64, -5, 0, true, 0.65f, 0.95f, 1.15f);
            double dx = motion.x - 10;
            double dz = motion.z + 5;
            assertTrue(Math.hypot(dx, dz) < 0.65 + 0.2, "stays near its circle: " + Math.hypot(dx, dz));
            assertEquals(64 + 0.95, motion.y, 0.1, "keeps its height");
            double angle = Math.atan2(dz, dx);
            double step = angle - lastAngle;
            turned += step > Math.PI ? step - 2 * Math.PI : step < -Math.PI ? step + 2 * Math.PI : step;
            lastAngle = angle;
            assertFalse(Double.isNaN(motion.yaw));
        }
        assertTrue(turned > 8.0, "it goes round, more than a turn in ten seconds: " + turned);
    }

    @Test
    void aFlyerFollowsAPlayerWhoRunsOffWithinABoundedStep() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.FLY, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.0f);
        for (int i = 0; i < 40; i++) {
            motion.step(CompanionKind.Gait.FLY, i * 0.28, 64, 0, 0, true, 0.65f, 0.95f, 1.0f);
            assertTrue(Math.sqrt(motion.moveX * motion.moveX + motion.moveY * motion.moveY + motion.moveZ * motion.moveZ) <= 0.9 + 1.0e-9);
        }
        assertEquals(40 * 0.28 - 0.28, motion.x, 1.6, "it keeps up");
    }

    @Test
    void aWalkerStandsBehindAndToTheSideThenStaysStillWhenNear() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.WALK, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.15f);
        assertTrue(Math.hypot(motion.x, motion.z) > 1.0, "behind the player, not on them");
        assertTrue(motion.z < 0, "behind a player facing south (yaw 0) is north: z " + motion.z);
        for (int i = 0; i < 60; i++) {
            motion.step(CompanionKind.Gait.WALK, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.15f);
        }
        assertEquals(0.0, motion.moveX, 1.0e-9);
        assertEquals(0.0, motion.moveZ, 1.0e-9);
    }

    @Test
    void aWalkerWalksAfterAPlayerAtItsOwnPaceAndCatchesUpWhenFarBehind() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.WALK, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.15f);
        for (int i = 0; i < 100; i++) {
            motion.step(CompanionKind.Gait.WALK, 0, 64, i * 0.2, 0, true, 0.65f, 0.95f, 1.15f);
            assertTrue(Math.hypot(motion.moveX, motion.moveZ) <= 0.4 + 1.0e-9, "never faster than the cap");
        }
        assertTrue(Math.hypot(motion.x, motion.z - 99 * 0.2) < 6.0, "it is back near the player after the run");
        motion.step(CompanionKind.Gait.WALK, 500, 70, 500, 0, true, 0.65f, 0.95f, 1.15f);
        assertTrue(Math.hypot(motion.x - 500, motion.z - 500) < 3.0, "far away, it is put at the player's side at once");
        assertEquals(70.0, motion.y, 1.0e-9);
    }

    @Test
    void aWalkerKeepsItsHeightWhileThePlayerIsInTheAir() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.WALK, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.15f);
        for (int i = 0; i < 10; i++) {
            motion.step(CompanionKind.Gait.WALK, 0, 66, 0, 0, false, 0.65f, 0.95f, 1.15f);
        }
        assertEquals(64.0, motion.y, 1.0e-9);
        for (int i = 0; i < 30; i++) {
            motion.step(CompanionKind.Gait.WALK, 0, 66, 0, 0, true, 0.65f, 0.95f, 1.15f);
        }
        assertEquals(66.0, motion.y, 0.01);
    }

    @Test
    void aHopperHopsWhileMovingAndSettlesWhenItStops() {
        var motion = new CompanionMotion();
        motion.step(CompanionKind.Gait.HOP, 0, 64, 0, 0, true, 0.65f, 0.95f, 1.15f);
        double highest = 0;
        for (int i = 0; i < 60; i++) {
            motion.step(CompanionKind.Gait.HOP, 0, 64, i * 0.3, 0, true, 0.65f, 0.95f, 1.15f);
            assertTrue(motion.hop >= 0 && motion.hop <= 0.4 + 1.0e-9);
            highest = Math.max(highest, motion.hop);
        }
        assertTrue(highest > 0.3, "it leaves the ground: " + highest);
        for (int i = 0; i < 200; i++) {
            motion.step(CompanionKind.Gait.HOP, 0, 64, 17.7, 0, true, 0.65f, 0.95f, 1.15f);
        }
        assertEquals(0.0, motion.hop, 1.0e-9);
        assertTrue(motion.grounded(CompanionKind.Gait.HOP));
        assertFalse(motion.grounded(CompanionKind.Gait.FLY));
    }

    @Test
    void turningTakesTheShorterWayRound() {
        assertEquals(-170.0f, CompanionMotion.approach(-180.0f, 170.0f, 0.5f) - 0.0f, 20.0f);
        assertEquals(175.0f, CompanionMotion.approach(170.0f, -170.0f, 0.25f), 1.0e-4f);
        assertEquals(10.0f, CompanionMotion.approach(0.0f, 20.0f, 0.5f), 1.0e-4f);
    }
}
