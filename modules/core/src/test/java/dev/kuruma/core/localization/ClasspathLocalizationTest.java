package dev.kuruma.core.localization;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.localization.LocalizationService;
import org.junit.jupiter.api.Test;

class ClasspathLocalizationTest {

    private final LocalizationService localization = new ClasspathLocalization("/assets/kuruma/lang/test.json");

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
        LocalizationService missing = new ClasspathLocalization("/assets/kuruma/lang/does-not-exist.json");

        assertEquals("test.simple", missing.get("test.simple"));
        assertFalse(missing.has("test.simple"));
    }
}
