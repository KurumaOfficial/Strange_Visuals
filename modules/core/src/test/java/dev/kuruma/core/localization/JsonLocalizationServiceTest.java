package dev.kuruma.core.localization;

import dev.kuruma.api.localization.KurumaLocale;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonLocalizationServiceTest {
    @Test
    void loadsBundledLanguages() {
        JsonLocalizationService service = new JsonLocalizationService();

        assertEquals("Language", service.get(KurumaLocale.EN_US, "module.language.name"));
        assertEquals("Язык", service.get(KurumaLocale.RU_RU, "module.language.name"));
        assertEquals("Select client language", service.get(KurumaLocale.EN_US, "setting.language.language.desc"));
        assertEquals("Theme", service.get(KurumaLocale.EN_US, "module.theme.name"));
        assertEquals("Тема", service.get(KurumaLocale.RU_RU, "module.theme.name"));
    }

    @Test
    void activeLocaleAndFallback() {
        JsonLocalizationService service = new JsonLocalizationService();

        assertEquals(KurumaLocale.EN_US, service.locale());
        service.setLocale(KurumaLocale.RU_RU);
        assertEquals(KurumaLocale.RU_RU, service.locale());
        assertEquals("Язык", service.get("module.language.name"));
        assertTrue(service.hasTranslation("module.language.name"));
    }

    @Test
    void missingKeyFallsBackToKey() {
        JsonLocalizationService service = new JsonLocalizationService();

        assertEquals("missing.key", service.get("missing.key"));
    }

    @Test
    void formattingUsesArguments() {
        JsonLocalizationService service = new JsonLocalizationService(Map.of(
            KurumaLocale.EN_US, Map.of("greeting", "Hello %s"),
            KurumaLocale.RU_RU, Map.of("greeting", "Привет %s")
        ));

        assertEquals("Hello world", service.get(KurumaLocale.EN_US, "greeting", "world"));
        assertEquals("Привет world", service.get(KurumaLocale.RU_RU, "greeting", "world"));
    }
}
