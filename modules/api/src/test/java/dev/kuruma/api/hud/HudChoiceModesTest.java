package dev.kuruma.api.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The two choices every HUD layout reads: the boss bar's colour (ADR-0355) and the lists' category icons (ADR-0356). */
final class HudChoiceModesTest {

    @Test
    void theBossBarColourFollowsTheLayoutUnlessTheChoiceOverridesIt() {
        assertTrue(BossBarColorMode.STYLE.bossColor(true));
        assertFalse(BossBarColorMode.STYLE.bossColor(false));
        for (boolean styleDefault : new boolean[] {true, false}) {
            assertFalse(BossBarColorMode.THEME.bossColor(styleDefault));
            assertTrue(BossBarColorMode.BOSS.bossColor(styleDefault));
        }
    }

    @Test
    void theCategoryIconFollowsTheLayoutUnlessTheChoiceOverridesIt() {
        assertTrue(CategoryIconMode.STYLE.shown(true));
        assertFalse(CategoryIconMode.STYLE.shown(false));
        for (boolean styleDefault : new boolean[] {true, false}) {
            assertTrue(CategoryIconMode.ON.shown(styleDefault));
            assertFalse(CategoryIconMode.OFF.shown(styleDefault));
        }
    }

    @Test
    void theDefaultIsTheLayoutsOwnLookAndTheFirstConstant() {
        assertEquals(BossBarColorMode.STYLE, BossBarColorMode.values()[0]);
        assertEquals(CategoryIconMode.STYLE, CategoryIconMode.values()[0]);
    }
}
