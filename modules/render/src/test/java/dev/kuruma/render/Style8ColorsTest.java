package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The eighth style's sky colours and hand-trail colour (ADR-0216, ADR-0218). */
class Style8ColorsTest {

    @Test
    void theSkyColourIsNeverDarkerThanAValueOf45Percent() {
        assertEquals(0xAFC6FF, ProceduralSky.style8Accent(0xAFC6FF));
        // The value is lifted to 0.45 (115 of 255), the hue and saturation kept.
        assertEquals(0x737373, ProceduralSky.style8Accent(0x101010));
        assertEquals(0x730000, ProceduralSky.style8Accent(0x100000));
        assertEquals(0x737373, ProceduralSky.style8Accent(0x000000));
        assertEquals(0xFF0000, ProceduralSky.style8Accent(0xFF0000));
    }

    @Test
    void theSecondSkyColourSitsBesideTheFirstOnTheWheel() {
        // Red's second colour is hue 0.085 (a little into orange), the same saturation 0.9 and full value.
        int red = ProceduralSky.style8Secondary(0xFF0000);
        assertEquals(0xFF, red >> 16 & 0xFF);
        assertEquals(Math.round(255 * (1 - 0.9f)), red & 0xFF, 1);
        float hue = (red >> 8 & 0xFF) - (red & 0xFF);
        assertEquals(255 * 0.9f * 0.085f * 6.0f, hue, 1.5f);
        // The default colour: a lavender beside the pale blue.
        assertEquals(0xC7B7FF, ProceduralSky.style8Secondary(0xAFC6FF), "lavender");
    }

    @Test
    void theTrailTakesTheOutlinesColourTurnedBy30Degrees() {
        int orange = Style8HandFx.trailColor(0xFF0000);
        assertEquals(0xFF, orange >> 16 & 0xFF);
        assertEquals(127.5f, orange >> 8 & 0xFF, 1.0f);
        assertEquals(0, orange & 0xFF);
        assertEquals(0xFFFFFF, Style8HandFx.trailColor(0xFFFFFF));
    }

    @Test
    void trailsAreFourWithTheReferencesFadeBlurRiseAndSway() {
        assertEquals(0.93f, Style8HandFx.Trail.SOFT.fade);
        assertEquals(0.966f, Style8HandFx.Trail.LONG.fade);
        assertEquals(0.975f, Style8HandFx.Trail.SMOKE.fade);
        assertEquals(3.1f, Style8HandFx.Trail.SMOKE.blur);
        assertEquals(1.4f, Style8HandFx.Trail.SMOKE.rise);
        assertEquals(3.2f, Style8HandFx.Trail.SMOKE.sway);
        assertEquals(0.0f, Style8HandFx.Trail.SOFT.rise);
    }
}
