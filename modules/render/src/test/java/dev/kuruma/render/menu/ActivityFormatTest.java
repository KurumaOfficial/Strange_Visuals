package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.localization.LocalizationService;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ActivityFormatTest {

    private static final Map<String, String> EN = Map.ofEntries(
        Map.entry("activity.duration.none", "No play"),
        Map.entry("activity.duration.under_minute", "Under a minute"),
        Map.entry("activity.duration.minutes", "%d min"),
        Map.entry("activity.duration.hours", "%d h %02d min"),
        Map.entry("activity.date", "%2$s %1$d, %3$d"),
        Map.entry("activity.month.11", "Nov"),
        Map.entry("activity.weekday.6", "Sat"),
        Map.entry("activity.days", "%d d"));

    private static final LocalizationService LANG = new LocalizationService() {
        @Override
        public String get(String key) {
            return EN.getOrDefault(key, key);
        }

        @Override
        public boolean has(String key) {
            return EN.containsKey(key);
        }

        @Override
        public String language() {
            return "en_us";
        }

        @Override
        public boolean setLanguage(String language) {
            return false;
        }

        @Override
        public void addListener(Runnable listener) {
        }

        @Override
        public void removeListener(Runnable listener) {
        }
    };

    @Test
    void durationsPickTheUnitByLength() {
        assertEquals("No play", ActivityFormat.duration(LANG, 0));
        assertEquals("Under a minute", ActivityFormat.duration(LANG, 59));
        assertEquals("1 min", ActivityFormat.duration(LANG, 60));
        assertEquals("59 min", ActivityFormat.duration(LANG, 59 * 60 + 59));
        assertEquals("1 h 00 min", ActivityFormat.duration(LANG, 3600));
        assertEquals("27 h 05 min", ActivityFormat.duration(LANG, 27 * 3600 + 5 * 60 + 30));
    }

    @Test
    void datesAndLabelsUseTheLanguagePatterns() {
        assertEquals("Nov 28, 2026", ActivityFormat.date(LANG, LocalDate.of(2026, 11, 28)));
        assertEquals("Nov", ActivityFormat.month(LANG, 11));
        assertEquals("Sat", ActivityFormat.weekday(LANG, 6));
        assertEquals("5 d", ActivityFormat.days(LANG, 5));
    }
}
