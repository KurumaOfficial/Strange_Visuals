package dev.kuruma.core.localization;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.localization.KurumaLocale;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;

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
    void bundledLanguagesHaveMatchingKeys() throws IOException {
        Set<String> en = keys("en_us");
        Set<String> ru = keys("ru_ru");

        assertEquals(en, ru);
    }

    private static Set<String> keys(String code) throws IOException {
        String path = "/assets/kuruma/lang/" + code + ".json";
        try (InputStreamReader reader = new InputStreamReader(
            JsonLocalizationServiceTest.class.getResourceAsStream(path),
            StandardCharsets.UTF_8
        )) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            return root.keySet();
        }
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
