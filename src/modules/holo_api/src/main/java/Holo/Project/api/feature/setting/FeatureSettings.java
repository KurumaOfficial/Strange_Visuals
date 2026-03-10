/**
 * Контейнер настроек фичи.
 *
 * <p>Каждая фича имеет свой набор настроек. ОБЯЗАТЕЛЬНО содержит:</p>
 * <ul>
 *   <li>{@code enabled} — toggle вкл/выкл фичи</li>
 *   <li>Все настройки из оригинала (типы/дефолты 1:1)</li>
 * </ul>
 *
 * <p>Для модулей, которым нужна готовая zero-dependency реализация контейнера,
 * используйте {@link Holo.Project.api.feature.setting.impl.AbstractFeatureSettings}
 * и concrete settings из {@code Holo.Project.api.feature.setting.impl}.</p>
 *
 * <h2>Пример использования:</h2>
 * <pre>{@code
 * public final class TargetHudSettings extends AbstractFeatureSettings {
 *     private final ColorSetting backgroundColor =
 *         register(new ColorSettingImpl("bg_color", "Background", 0x80000000));
 *     private final ValueSetting<Float> scale =
 *         register(new FloatSettingImpl("scale", "Scale", 1.0f, 0.5f, 2.0f));
 *
 *     public ColorSetting backgroundColor() { return backgroundColor; }
 *     public ValueSetting<Float> scale() { return scale; }
 * }
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface FeatureSettings {

    /**
     * Toggle включения/выключения фичи.
     *
     * <p>ОБЯЗАТЕЛЕН для каждой фичи.</p>
     *
     * @return настройка enabled
     */
    @NotNull
    BooleanSetting enabled();

    /**
     * Все настройки фичи (включая enabled).
     *
     * @return неизменяемый список настроек
     */
    @NotNull
    List<Setting<?>> all();

    /**
     * Получает настройку по ID.
     *
     * @param id ID настройки
     * @return настройка или empty если не найдена
     */
    @NotNull
    Optional<Setting<?>> get(@NotNull String id);

    /**
     * Получает настройку по ID с указанным типом.
     *
     * @param id ID настройки
     * @param type класс типа настройки
     * @param <T> тип настройки
     * @return настройка или empty если не найдена или тип не совпадает
     */
    @NotNull
    <T extends Setting<?>> Optional<T> get(@NotNull String id, @NotNull Class<T> type);

    /**
     * Сбрасывает все настройки к дефолтам.
     */
    void resetAll();

    /**
     * Проверяет, что хотя бы одна настройка изменена.
     *
     * @return true если есть изменённые настройки
     */
    default boolean hasModified() {
        return all().stream().anyMatch(Setting::isModified);
    }
}
