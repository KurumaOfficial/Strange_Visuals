package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** Style 5's kill streak against the reference's counting (ADR-0187). */
final class KillStreakFeatureTest {

    private static final long WINDOW = 10_000;

    @Test
    void theSettingsFollowTheReference() {
        KillStreakFeature feature = new KillStreakFeature();
        FloatSetting window = (FloatSetting) feature.setting("window").orElseThrow();
        assertEquals(10, window.get());
        assertEquals(2, window.min());
        assertEquals(60, window.max());
        assertTrue(((BooleanSetting) feature.setting("countmobs").orElseThrow()).get());
        assertTrue(((BooleanSetting) feature.setting("combotimer").orElseThrow()).get());
        assertTrue(((BooleanSetting) feature.setting("themeaccent").orElseThrow()).get());
        BooleanSetting voice = (BooleanSetting) feature.setting("voice").orElseThrow();
        FloatSetting volume = (FloatSetting) feature.setting("voicevolume").orElseThrow();
        assertEquals(130, volume.get());
        assertEquals(200, volume.max());
        assertTrue(volume.isVisible());
        voice.set(false);
        assertFalse(volume.isVisible());
        assertEquals(5, KillStreakFeature.VOICES.length);
        assertFalse(feature.hasContent());
    }

    @Test
    void tiersRiseFromTheSecondKillAndStopAtRampage() {
        KillStreakFeature.Streak streak = new KillStreakFeature.Streak();
        assertEquals(-1, streak.kill(1_000, WINDOW));
        assertEquals(1, streak.kills);
        assertEquals(0, streak.kill(2_000, WINDOW));
        assertEquals(-1, streak.previousTier);
        assertEquals(2_000, streak.appeared);
        assertEquals(1, streak.kill(3_000, WINDOW));
        assertEquals(0, streak.previousTier);
        assertEquals(2, streak.kill(4_000, WINDOW));
        assertEquals(3, streak.kill(5_000, WINDOW));
        assertEquals(4, streak.kill(6_000, WINDOW));
        // Past rampage the tier stays and is not announced again.
        assertEquals(-1, streak.kill(7_000, WINDOW));
        assertEquals(4, streak.tier);
        assertEquals(7, streak.kills);
    }

    @Test
    void theWindowAndTheCardAreSeparateTimes() {
        KillStreakFeature.Streak streak = new KillStreakFeature.Streak();
        streak.kill(0, WINDOW);
        streak.kill(1_000, WINDOW);
        // Six seconds later the card has gone but the streak goes on: the card comes back with the
        // same tier, which is not announced again, and its dots stand still.
        streak.kill(1_000 + 6_000, WINDOW);
        assertEquals(1, streak.tier);
        streak.kill(1_000 + 6_000 + 5_000, WINDOW);
        assertEquals(2, streak.tier);
        // A kill after the window starts a new streak.
        assertEquals(-1, streak.kill(30_000, WINDOW));
        assertEquals(1, streak.kills);
        streak.expire(50_000, WINDOW);
        assertEquals(0, streak.kills);
        assertEquals(-1, streak.tier);
    }

    @Test
    void aReturningCardOfTheSameTierKeepsItsDotsStill() {
        KillStreakFeature.Streak streak = new KillStreakFeature.Streak();
        streak.kill(0, 60_000);
        streak.kill(1_000, 60_000);
        streak.kill(2_000, 60_000);
        assertEquals(1, streak.tier);
        assertEquals(0, streak.previousTier);
        // The card hid after 3.35 s; at tier 1 the fourth kill is tier 2, so check a repeat at the top.
        for (int kill = 3; kill < 8; kill++) {
            streak.kill(kill * 1_000L, 60_000);
        }
        assertEquals(4, streak.tier);
        streak.kill(20_000, 60_000);
        assertEquals(4, streak.previousTier);
        assertEquals(20_000, streak.appeared);
    }
}
