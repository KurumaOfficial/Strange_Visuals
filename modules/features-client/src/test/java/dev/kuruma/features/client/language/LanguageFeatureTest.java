package dev.kuruma.features.client.language;

import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LanguageFeatureTest {
    @Test
    void exposesLanguageSetting() {
        LanguageFeature feature = new LanguageFeature(new FakeLocalization());

        assertEquals(LanguageFeature.ID, feature.id());
        assertTrue(feature.isEnabledByDefault());
        assertEquals(1, feature.settings().size());

        Setting<?> setting = feature.settings().get(0);
        assertEquals(LanguageFeature.LANGUAGE_SETTING, setting.id());
        assertEquals(KurumaLocale.EN_US, setting.defaultValue());
    }

    @Test
    void appliesAndRemovesLocaleListener() {
        FakeLocalization localization = new FakeLocalization();
        LanguageFeature feature = new LanguageFeature(localization);
        feature.onEnable();

        assertEquals(KurumaLocale.EN_US, localization.locale());

        Setting<?> setting = feature.settings().get(0);
        setLocale(setting, KurumaLocale.RU_RU);
        assertEquals(KurumaLocale.RU_RU, localization.locale());

        feature.onDisable();
        setLocale(setting, KurumaLocale.EN_US);
        assertEquals(KurumaLocale.RU_RU, localization.locale());
    }

    @SuppressWarnings("unchecked")
    private static void setLocale(Setting<?> setting, KurumaLocale locale) {
        ((Setting<KurumaLocale>) setting).set(locale);
    }

    private static final class FakeLocalization implements LocalizationService {
        private KurumaLocale locale = KurumaLocale.EN_US;

        @Override
        public KurumaLocale locale() {
            return locale;
        }

        @Override
        public void setLocale(KurumaLocale locale) {
            this.locale = locale;
        }

        @Override
        public String get(String key, Object... args) {
            return key;
        }

        @Override
        public String get(KurumaLocale locale, String key, Object... args) {
            return key;
        }

        @Override
        public boolean hasTranslation(String key) {
            return false;
        }
    }
}
