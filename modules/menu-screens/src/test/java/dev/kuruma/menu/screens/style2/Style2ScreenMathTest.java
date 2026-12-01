package dev.kuruma.menu.screens.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.localization.LocalizationService;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class Style2ScreenMathTest {

    @Test
    void theVignetteCoversAnEighthOfTheScreenWithinItsLimits() {
        assertEquals(18, Style2Backdrop.vignetteRows(100));
        assertEquals(30, Style2Backdrop.vignetteRows(240));
        assertEquals(96, Style2Backdrop.vignetteRows(1080));
        assertEquals(24, Style2Backdrop.vignetteColumns(100));
        assertEquals(60, Style2Backdrop.vignetteColumns(480));
        assertEquals(128, Style2Backdrop.vignetteColumns(1920));
    }

    @Test
    void colourHelpersCutToTheirRangesAndKeepTheColour() {
        assertEquals(0x48040B0B, Style2Backdrop.rgba(4, 11, 11, 72));
        assertEquals(0xFF000000, Style2Backdrop.rgba(-5, 0, 0, 999));
        assertEquals(0x80123456, Style2Kit.at(0x123456, 0.5019608f));
        assertEquals(0x00FFFFFF, Style2Kit.at(0xFFFFFF, -3));
        assertEquals(0xFFABCDEF, Style2Kit.at(0xABCDEF, 7));
        assertEquals(0x7BABCDEF, Style2Kit.replace(0xFFABCDEF, 123));
    }

    @Test
    void theLoadingLayoutKeepsEverythingInsideTheScreen() {
        for (int[] size : new int[][] {{427, 240}, {480, 270}, {960, 540}, {320, 240}, {100, 400}}) {
            Style2Loading.Layout l = Style2Loading.layout(size[0], size[1]);
            assertTrue(l.logo().x() >= 0, "left " + size[0]);
            assertTrue(l.logo().right() + l.logo().w() <= size[0], "right " + size[0]);
            assertTrue(l.bar().x() >= 0 && l.bar().right() <= size[0], "bar " + size[0]);
            assertEquals(10, l.bar().h());
            assertTrue(l.percentY() >= l.bar().bottom() || size[1] < 60, "percent below the bar " + size[1]);
            assertEquals(l.logo().h(), l.logo().w() / 2);
        }
        Style2Loading.Layout l = Style2Loading.layout(960, 540);
        assertEquals(135, l.logo().h());
        assertEquals(270, l.logo().w());
        assertEquals(210, l.logo().x());
        assertEquals(480, l.logo().right());
        assertEquals(444, l.bar().y());
        assertEquals(458, l.percentY());
    }

    @Test
    void devlogsAreReadFromTheLanguageInOrderAndStopAtTheFirstGap() {
        Map<String, String> strings = Map.of(
            "startscreen.style2.devlog.1.date", "01.01.2026", "startscreen.style2.devlog.1.line1", "a",
            "startscreen.style2.devlog.1.line2", "b", "startscreen.style2.devlog.2.date", "02.01.2026",
            "startscreen.style2.devlog.4.date", "skipped");
        LocalizationService lang = new LocalizationService() {
            @Override
            public String get(String key) {
                return strings.getOrDefault(key, key);
            }

            @Override
            public boolean has(String key) {
                return strings.containsKey(key);
            }

            @Override
            public String language() {
                return "en_us";
            }

            @Override
            public boolean setLanguage(String language) {
                return true;
            }

            @Override
            public void addListener(Runnable listener) {
            }

            @Override
            public void removeListener(Runnable listener) {
            }
        };
        List<Style2Devlogs> entries = Style2Devlogs.read(lang);
        assertEquals(2, entries.size());
        assertEquals("01.01.2026", entries.get(0).date());
        assertEquals(List.of("a", "b"), entries.get(0).lines());
        assertEquals(List.of(), entries.get(1).lines());
        assertEquals(42.0f, entries.get(0).height());
        assertEquals(42.0f + 18.0f + 20.0f, Style2Devlogs.total(entries));
    }
}
