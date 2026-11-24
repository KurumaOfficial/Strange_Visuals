package dev.kuruma.features.client;

import dev.kuruma.api.anim.Style4Curves;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.PanelTheme;
import org.junit.jupiter.api.Test;

/** The style 4 panel themes blend as the reference blends them. */
class PanelBlendTest {

    private static final float[] STANDARD = PanelTheme.STANDARD.colors();

    @Test
    void theStandardThemeShowsAtOnce() {
        PanelBlend blend = new PanelBlend();
        assertArrayEquals(STANDARD, blend.step(1000, ThemeFeature.PanelPreset.STANDARD, STANDARD).clone());
    }

    @Test
    void aChangeOfThemeBlendsOverFourSecondsAndLandsOnTheTheme() {
        PanelBlend blend = new PanelBlend();
        float[] silver = ThemeFeature.SILVER_PANELS;
        float first = blend.step(1000, ThemeFeature.PanelPreset.SILVER, silver)[0];
        // The first step of a change moves nothing: the eased fraction starts at 0.
        assertEquals(STANDARD[0], first, 1e-6);
        float previous = first;
        for (long now = 1016; now < 1000 + PanelBlend.DURATION_MILLIS; now += 16) {
            float red = blend.step(now, ThemeFeature.PanelPreset.SILVER, silver)[0];
            assertTrue(red >= previous - 1e-6, "the blend only moves towards the theme");
            previous = red;
        }
        float[] done = blend.step(1000 + PanelBlend.DURATION_MILLIS, ThemeFeature.PanelPreset.SILVER, silver);
        assertArrayEquals(silver, done.clone(), 1e-6f);
    }

    @Test
    void theSameMillisecondDoesNotStepTwice() {
        PanelBlend blend = new PanelBlend();
        float[] silver = ThemeFeature.SILVER_PANELS;
        blend.step(1000, ThemeFeature.PanelPreset.SILVER, silver);
        float once = blend.step(2000, ThemeFeature.PanelPreset.SILVER, silver)[0];
        float again = blend.step(2000, ThemeFeature.PanelPreset.SILVER, silver)[0];
        assertEquals(once, again);
    }

    @Test
    void easingIsTheReferenceCurve() {
        assertEquals(0.0f, Style4Curves.easeInOutCubic(0.0f));
        assertEquals(0.5f, Style4Curves.easeInOutCubic(0.5f), 1e-6);
        assertEquals(1.0f, Style4Curves.easeInOutCubic(1.0f), 1e-6);
        assertEquals(4.0f * 0.25f * 0.25f * 0.25f, Style4Curves.easeInOutCubic(0.25f), 1e-6);
    }
}
