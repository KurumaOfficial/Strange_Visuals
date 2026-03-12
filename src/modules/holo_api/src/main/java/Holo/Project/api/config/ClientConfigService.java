/**
 * Сервис управления клиентскими конфигами (пресетами настроек фич).
 *
 * <p><b>Основная система конфигов</b> ещё не реализована.</p>
 *
 * <p>Текущая реализация в {@code holo_core} — запасная persistence-backed реализация:
 * она сохраняет полное состояние фич и позиции HUD в JSON-конфиги и использует
 * runtime-менеджеры для безопасного применения enable/disable lifecycle, пока
 * основная система не заменит её в ServiceRegistry.</p>
 *
 * <p>Будущее требование к реализации: загрузка обязана применять enabled-state через
 * runtime-менеджер фич ({@code FeatureManagerService}), а не прямой мутацией settings,
 * чтобы сохранялись lifecycle-контракты {@code onEnable}/{@code onDisable}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.config;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface ClientConfigService {

    /**
     * Возвращает список сохранённых конфигов.
     *
     * @return неизменяемый список {@link ClientConfig}
     */
    @NotNull
    List<ClientConfig> getConfigs();

    /**
     * Сохраняет текущие настройки всех фич под указанным именем.
     *
     * @param name имя конфига (без расширения)
     */
    void saveConfig(@NotNull String name);

    /**
     * Загружает конфиг и применяет настройки к фичам.
     *
     * @param name имя конфига (без расширения)
     */
    void loadConfig(@NotNull String name);

    /**
     * Удаляет сохранённый конфиг.
     *
     * @param name имя конфига (без расширения)
     */
    void deleteConfig(@NotNull String name);

    /**
     * Авто-сохранение (вызывается из GUI Theme 1 каждые 4 секунды пока меню открыто).
     * 1:1 с оригиналом: {@code lastConfigSaveTime} каждые 4000мс.
     */
    void autoSave();

    /**
     * Возвращает время последней завершённой попытки авто-сохранения (Unix millis).
     *
     * @return 0 если авто-сохранение ещё ни разу не запускалось для активного конфига
     */
    long getLastAutoSaveTime();

    /**
     * Переименовывает конфиг.
     *
     * @param oldName текущее имя конфига
     * @param newName новое имя конфига
     */
    void renameConfig(@NotNull String oldName, @NotNull String newName);

    /**
     * Возвращает имя активного (загруженного) конфига.
     *
     * @return имя конфига или {@code null} если ни один не загружен
     */
    @org.jetbrains.annotations.Nullable
    String getActiveConfigName();

    /**
     * Проверяет, является ли конфиг активным (загруженным).
     *
     * @param name имя конфига
     * @return {@code true} если этот конфиг сейчас активен
     */
    boolean isActiveConfig(@NotNull String name);
}
