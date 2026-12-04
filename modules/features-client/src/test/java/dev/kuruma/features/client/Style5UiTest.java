package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

/** Style 5's UI module outside the HUD panels (ADR-0445): the reference's ranges, defaults and the scale's motion. */
class Style5UiTest {

    /** The reference's {@code UI.updateScaleAnimation}, one call per frame, written out as it is. */
    private static float referenceStep(float current, float applied, double seconds) {
        if (Math.abs(current - applied) <= 0.0005f) {
            return applied;
        }
        float factor = (float) (1.0 - Math.exp(-10.0 * Math.max(0.0, seconds)));
        float clamped = Math.max(0.0f, Math.min(1.0f, factor));
        return current + (applied - current) * clamped;
    }

    @Test
    void scaleMovesLikeTheReferenceFrameByFrame() {
        for (float target : new float[] {0.75f, 0.9f, 1.25f, 1.5f}) {
            Style5Ui.Smoother smoother = new Style5Ui.Smoother();
            long now = 1_000_000_000L;
            float shown = smoother.follow(1.0f, now);
            float expected = 1.0f;
            assertEquals(1.0f, shown, 0);
            for (int frame = 0; frame < 600; frame++) {
                long step = 4_000_000L + (frame * 7_919L % 30_000_000L);
                now += step;
                shown = smoother.follow(target, now);
                expected = referenceStep(expected, target, step / 1e9);
                assertEquals(expected, shown, 1e-5f, "frame " + frame + " target " + target);
            }
            assertEquals(target, shown, 0.0005f);
        }
    }

    @Test
    void scaleDoesNotDependOnHowOftenItIsRead() {
        Style5Ui.Smoother once = new Style5Ui.Smoother();
        Style5Ui.Smoother many = new Style5Ui.Smoother();
        once.follow(1f, 0);
        many.follow(1f, 0);
        float a = once.follow(1.5f, 100_000_000L);
        float b = 1f;
        for (int read = 1; read <= 10; read++) {
            b = many.follow(1.5f, read * 10_000_000L);
        }
        assertEquals(a, b, 1e-5f);
        assertEquals(1f + 0.5f * (1f - (float) Math.exp(-1.0)), a, 1e-5f);
    }

    @Test
    void scaleStaysInTheReferencesRange() {
        Style5Ui.Smoother smoother = new Style5Ui.Smoother();
        assertEquals(0.75f, smoother.follow(0.1f, 0), 0);
        assertEquals(0.75f, smoother.follow(0.1f, 5_000_000_000L), 0);
        assertEquals(1.5f, new Style5Ui.Smoother().follow(9f, 0), 0);
    }

    @Test
    void transparencyIsAMultiplierBetweenThirtyAndOneHundredPercent() {
        assertEquals(0.3f, Style5Ui.opacity(0), 0);
        assertEquals(0.3f, Style5Ui.opacity(30), 0);
        assertEquals(0.55f, Style5Ui.opacity(55), 1e-6f);
        assertEquals(1f, Style5Ui.opacity(100), 0);
        assertEquals(1f, Style5Ui.opacity(400), 0);
    }

    @Test
    @SuppressWarnings("unchecked")
    void settingsShowOnlyOnAStyle5SurfaceAndHaveTheReferencesDefaults() {
        ThemeFeature theme = new ThemeFeature();
        var group = theme.setting("style5ui").orElseThrow();
        var scale = (FloatSetting) theme.setting("style5scale").orElseThrow();
        var transparency = (IntSetting) theme.setting("style5transparency").orElseThrow();
        var customScoreboard = (BooleanSetting) theme.setting("style5customscoreboard").orElseThrow();
        var radius = (FloatSetting) theme.setting("style5scoreboardradius").orElseThrow();
        var background = (ColorSetting) theme.setting("style5scoreboardbackground").orElseThrow();
        var customTab = (BooleanSetting) theme.setting("style5customtab").orElseThrow();
        var tabColor = (ColorSetting) theme.setting("style5tabcolor").orElseThrow();

        assertFalse(group.isVisible());
        assertEquals(1.0f, theme.style5MenuScale(), 0);
        assertEquals(1.0f, theme.style5HudScale(), 0);
        assertEquals(1.0f, theme.style5MenuOpacity(), 0);
        assertFalse(theme.style5CustomScoreboard());

        assertEquals(1.0f, scale.get(), 0);
        assertEquals(0.75f, scale.min(), 0);
        assertEquals(1.5f, scale.max(), 0);
        assertEquals(100, transparency.get());
        assertEquals(30, transparency.min());
        assertEquals(100, transparency.max());
        assertEquals(9.0f, radius.get(), 0);
        assertEquals(0f, radius.min(), 0);
        assertEquals(18f, radius.max(), 0);
        assertEquals(0xB9 << 24 | 18 << 16 | 20 << 8 | 26, background.get());
        assertEquals(0xCD << 24 | 15 << 16 | 17 << 8 | 22, tabColor.get());
        assertFalse(customScoreboard.get());
        assertFalse(customTab.get());

        // The menu design alone offers the scale and the transparency, not the HUD's scoreboard and list.
        ((EnumSetting<DesignPreset>) theme.setting("guidesign").orElseThrow()).set(DesignPreset.STYLE5);
        assertTrue(group.isVisible());
        assertTrue(transparency.isVisible());
        assertFalse(customScoreboard.isVisible());
        transparency.set(55);
        scale.set(1.5f);
        assertEquals(0.55f, theme.style5MenuOpacity(), 1e-6f);
        assertEquals(1.5f, theme.style5MenuScale(), 0);
        assertEquals(1.0f, theme.style5HudScale(), 0);

        // The HUD design offers the scale and the custom cards.
        ((EnumSetting<DesignPreset>) theme.setting("guidesign").orElseThrow()).set(DesignPreset.NATIVE);
        ((EnumSetting<DesignPreset>) theme.setting("huddesign").orElseThrow()).set(DesignPreset.STYLE5);
        assertTrue(group.isVisible());
        assertFalse(transparency.isVisible());
        assertTrue(customScoreboard.isVisible());
        assertFalse(radius.isVisible());
        customScoreboard.set(true);
        assertTrue(radius.isVisible());
        assertTrue(background.isVisible());
        assertTrue(theme.style5CustomScoreboard());
        assertEquals(1.0f, theme.style5MenuOpacity(), 0);
        assertEquals(1.5f, theme.style5HudScale(), 0);
        assertFalse(theme.style5CustomTab());
        customTab.set(true);
        assertTrue(tabColor.isVisible());
        assertTrue(theme.style5CustomTab());

        // Another HUD design hides it all again and leaves the values to come back to.
        ((EnumSetting<DesignPreset>) theme.setting("huddesign").orElseThrow()).set(DesignPreset.STYLE2);
        assertFalse(group.isVisible());
        assertFalse(theme.style5CustomScoreboard());
        assertFalse(theme.style5CustomTab());
        assertEquals(1.0f, theme.style5HudScale(), 0);
        assertTrue(customScoreboard.get());
    }
}
