package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * The style 2 faces measure as HarfBuzz shapes them. The expected em widths are the sums of
 * HarfBuzz advances (uharfbuzz 0.57, font scale = units per em) for the same strings.
 */
class Style2FontMetricsTest {

    private static final String[] TEXTS = {
        "Kuruma Visual", "AVATAR Tower", "Модули Таргет худ", "Кулдауны", "WAVE 1234 FPS", "Yo, To Ta Vy",
        "Координаты: 12, 64"};

    @Test
    void rubikMediumMatchesHarfBuzz() {
        check(FontFamily.RUBIK_MEDIUM, 6.866, 6.875, 9.347, 4.916, 7.449, 5.459, 9.536);
    }

    @Test
    void interMediumMatchesHarfBuzz() {
        check(FontFamily.INTER_MEDIUM, 6.818537, 6.974432, 9.410511, 4.857955, 7.625355, 5.856179, 9.587003);
    }

    @Test
    void style1FacesKeepTheirRoundedUnkernedAdvances() {
        float width = Fonts.width(FontFamily.INTER_BOLD, 7.0f, "AVATAR");
        assertEquals(0.0f, width * 2.0f % 1.0f, 1.0e-6f);
    }

    private static void check(FontFamily family, double... expected) {
        for (int index = 0; index < TEXTS.length; index++) {
            assertEquals(expected[index], Fonts.width(family, 1.0f, TEXTS[index]), 2.0e-5, TEXTS[index]);
        }
    }
}
