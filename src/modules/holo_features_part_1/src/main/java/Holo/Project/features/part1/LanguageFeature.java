/**
 * Language Feature — выбор языка интерфейса мода.
 *
 * <h2>Перенос оригинала 1:1:</h2>
 * <ul>
 *   <li>Одна настройка {@code language} — SelectSetting с вариантами {@code ["Русский","English"]},
 *       дефолт {@code "English"} — точное совпадение с оригиналом.</li>
 *   <li>При изменении немедленно вызывается {@link Holo.Project.api.system.localization.LocalizationService#setLanguage}.</li>
 *   <li>При старте применяет сохранённое значение (S004 Config Persistence):
 *       S004 вызывает {@code setting.setValue()} после {@code onRegister}, что триггерит listener.</li>
 * </ul>
 *
 * <h2>Отличия от оригинала (допустимые улучшения):</h2>
 * <ul>
 *   <li>Оригинал использовал отдельный {@code CurrentLanguageFile} для хранения —
 *       в RECODE персистентность обеспечивается S004 (FeatureStatePersistence).</li>
 *   <li>Оригинал: {@code enabled=false} по умолчанию (модуль "выключен" в UI,
 *       но язык всё равно применялся) — в RECODE {@code enabled=true}, что семантически
 *       корректно: Language — это всегда активная системная настройка.</li>
 * </ul>
 *
 * <h2>Lifecycle:</h2>
 * <pre>
 * onRegister:
 *   1. Получаем LocalizationService из ServiceRegistry
 *   2. Добавляем listener на setting.language → applyLanguage()
 *   3. Применяем текущее (дефолтное) значение — "English" → "en_us"
 *
 * loadDefaultOnStartup (S004):
 *   → setting.setValue("Русский") → listener → applyLanguage("Русский") → setLanguage("ru_ru")
 * </pre>
 *
 * <h2>Интеграция:</h2>
 * <ul>
 *   <li>Зарегистрирован в {@link Part1FeatureProvider#provideFeatures()}</li>
 *   <li>FeatureManager → onRegister → ServiceRegistry → LocalizationService.setLanguage()</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Holo.Project.api.system.localization.LocalizationService#setLanguage(String)
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.system.localization.LocalizationService;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class LanguageFeature implements Feature {

    // ── Оригинал: .value("Русский", "English").selected("English") — 1:1 ──
    private static final List<String> OPTIONS  = List.of("Русский", "English");
    private static final String       DEFAULT  = "English";

    // Маппинг: отображаемое имя UI → код локали Minecraft
    private static final String LOCALE_RU = "ru_ru";
    private static final String LOCALE_EN = "en_us";

    private final LanguageSettings settings = new LanguageSettings();

    @Nullable
    private LocalizationService localization;

    // ═══════════════════════════════════════════════════════════════════════════════
    // Feature interface
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "language";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Language";
    }

    @Override
    @NotNull
    public String description() {
        return "Change client language";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    /**
     * Выполняется при регистрации в FeatureManager.
     *
     * <p>Порядок:</p>
     * <ol>
     *   <li>Получаем {@link LocalizationService} из ServiceRegistry — fail-fast если отсутствует.</li>
     *   <li>Подписываемся на изменение {@code language} → немедленно применяем язык при загрузке из S004.</li>
     *   <li>Применяем текущее (дефолтное) значение — до загрузки конфига это "English".</li>
     * </ol>
     */
    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        localization = ctx.services().get(LocalizationService.class).orElse(null);

        if (localization == null) {
            // DEV fail-fast: без LocalizationService языковой switcher бессмысленен
            HoloLogger.error(
                "[LanguageFeature] INTEGRATION_ERROR: LocalizationService not found in ServiceRegistry! " +
                "Language switching will NOT work. Ensure holo_core registers LocalizationService before features.");
            return;
        }

        // Listener: срабатывает как при ручном изменении в GUI, так и при загрузке из конфига (S004)
        settings.language().addChangeListener(this::applyLanguage);

        // Применяем текущее значение (до загрузки S004 это дефолт "English")
        applyLanguage(settings.language().value());

        HoloLogger.info("[LanguageFeature] Registered. Current language: '{}' → locale: '{}'",
            settings.language().value(), toLocaleCode(settings.language().value()));
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Language — системная настройка, применяется независимо от enabled.
        // onEnable может быть вызван при ручном включении из GUI — re-apply для consistency.
        applyLanguage(settings.language().value());
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Выключение Language feature не откатывает язык — он остаётся активным.
        // Это соответствует поведению оригинала (язык сохраняется).
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Language не требует per-tick обновлений — вся логика в onChange listener.
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Language не рендерит ничего на экране.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (localization == null) {
            return HealthStatus.failed("LocalizationService not available in ServiceRegistry");
        }
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // Private
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Переключает язык в {@link LocalizationService}.
     *
     * @param displayName отображаемое имя из SelectSetting ("Русский" / "English")
     */
    private void applyLanguage(@NotNull String displayName) {
        if (localization == null) {
            return; // ошибка уже залогирована в onRegister
        }
        String locale = toLocaleCode(displayName);
        localization.setLanguage(locale);
        HoloLogger.debug("[LanguageFeature] Language applied: '{}' → '{}'", displayName, locale);
    }

    /**
     * Переводит отображаемое имя языка в код локали Minecraft.
     *
     * @param displayName имя из UI ("Русский" / "English")
     * @return код локали Minecraft ("ru_ru" / "en_us")
     */
    @NotNull
    private static String toLocaleCode(@NotNull String displayName) {
        return switch (displayName) {
            case "Русский" -> LOCALE_RU;
            default        -> LOCALE_EN;
        };
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // Settings — 1:1 с оригиналом
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки Language Feature.
     *
     * <h2>Settings 1:1 vs оригинал:</h2>
     * <pre>
     * | settingId | тип            | дефолт оригинал | дефолт RECODE | статус |
     * |-----------|----------------|-----------------|---------------|--------|
     * | language  | SelectSetting  | "English"       | "English"     | ✅ OK  |
     * |           | варианты       | Русский,English | Русский,Engl. | ✅ OK  |
     * </pre>
     */
    public static final class LanguageSettings extends AbstractFeatureSettings {

        private final SelectSetting<String> language;

        public LanguageSettings() {
            // enabled=true — Language всегда активна (системная настройка)
            super(true);

            // Оригинал: .value("Русский", "English").selected("English") — 1:1
            language = register(new SelectSettingImpl<>(
                "language",
                "Language",
                "Language of the Holo Visuals interface (Русский / English)",
                DEFAULT,
                OPTIONS
            ));
        }

        /** @return настройка языка (SelectSetting: Русский / English, дефолт: English) */
        @NotNull
        public SelectSetting<String> language() {
            return language;
        }
    }
}
