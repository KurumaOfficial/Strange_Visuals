package dev.kuruma.core.localization;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.localization.LocalizationService;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class ClasspathLocalizationTest {

    private static final String DIRECTORY = "/assets/kuruma/lang";
    private static final List<String> MODULES = List.of("kuruma_core", "kuruma_other", "kuruma_absent");

    private final LocalizationService localization = new ClasspathLocalization(DIRECTORY, "test", MODULES);

    @Test
    void aKnownKeyIsTranslated() {
        assertEquals("Simple", localization.get("test.simple"));
        assertTrue(localization.has("test.simple"));
    }

    @Test
    void anUnknownKeyIsReturnedAsIsSoItIsVisibleInTheInterface() {
        assertEquals("test.ghost", localization.get("test.ghost"));
        assertFalse(localization.has("test.ghost"));
    }

    @Test
    void aMissingFileLeavesEveryKeyUntranslated() {
        LocalizationService missing = new ClasspathLocalization(DIRECTORY, "does-not-exist", MODULES);

        assertEquals("test.simple", missing.get("test.simple"));
        assertFalse(missing.has("test.simple"));
    }

    @Test
    void switchingALanguageReplacesEveryKeyAndNotifiesOnce() {
        AtomicInteger notifications = new AtomicInteger();
        localization.addListener(notifications::incrementAndGet);

        assertTrue(localization.setLanguage("test2"));

        assertEquals("Second", localization.get("test.simple"));
        assertEquals("Zweite", localization.get("test.changed"));
        assertEquals("test2", localization.language());
        assertEquals(1, notifications.get());
    }

    @Test
    void anUnknownLanguageKeepsTheCurrentOne() {
        assertFalse(localization.setLanguage("does-not-exist"));

        assertEquals("Simple", localization.get("test.simple"));
        assertEquals("test", localization.language());
    }

    @Test
    void selectingTheActiveLanguageDoesNothing() {
        AtomicInteger notifications = new AtomicInteger();
        localization.addListener(notifications::incrementAndGet);

        assertTrue(localization.setLanguage("test"));

        assertEquals(0, notifications.get());
    }

    @Test
    void aRemovedListenerIsNotCalled() {
        AtomicInteger notifications = new AtomicInteger();
        Runnable listener = notifications::incrementAndGet;
        localization.addListener(listener);
        localization.removeListener(listener);

        assertTrue(localization.setLanguage("test2"));

        assertEquals(0, notifications.get());
    }

    @Test
    void everyModuleContributesItsOwnFileAndTheEarlierModuleWins() {
        assertEquals("From B", localization.get("split.b"));
        assertEquals("Simple", localization.get("test.simple"));
    }
}
