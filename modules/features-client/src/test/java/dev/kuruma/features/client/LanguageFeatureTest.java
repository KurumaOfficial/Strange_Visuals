package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.localization.LocalizationService;
import org.junit.jupiter.api.Test;

class LanguageFeatureTest {

    private static final class StubLocalization implements LocalizationService {
        private String language = "en_us";

        @Override
        public String get(String key) {
            return key;
        }

        @Override
        public boolean has(String key) {
            return false;
        }

        @Override
        public String language() {
            return language;
        }

        @Override
        public boolean setLanguage(String language) {
            this.language = language;
            return true;
        }

        @Override
        public void addListener(Runnable listener) {
        }

        @Override
        public void removeListener(Runnable listener) {
        }
    }

    private final StubLocalization localization = new StubLocalization();
    private final TestServices registry = new TestServices();
    private final LanguageFeature feature = new LanguageFeature();

    private void enable() {
        registry.put(LocalizationService.class, localization);
        feature.onEnable(registry);
    }

    @Test
    void enablingAppliesTheStoredLanguage() {
        feature.language().set(Language.RU_RU);

        enable();

        assertEquals(Language.RU_RU, feature.language().value());
        assertEquals("ru_ru", localization.language());
        assertTrue(feature.alwaysEnabled());
        assertFalse(feature.bindable());
    }

    @Test
    void theSettingSwitchesTheLanguage() {
        enable();

        feature.language().set(Language.RU_RU);
        assertEquals("ru_ru", localization.language());

        feature.language().set(Language.EN_US);
        assertEquals("en_us", localization.language());
    }

    @Test
    void disablingRestoresEnglish() {
        enable();
        feature.language().set(Language.RU_RU);

        feature.onDisable(registry);

        assertEquals("en_us", localization.language());
    }
}
