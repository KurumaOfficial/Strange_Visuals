/**
 * Базовый интерфейс настройки фичи.
 *
 * <p>Типы настроек (соответствуют оригиналу 1:1):</p>
 * <ul>
 *   <li>{@link BooleanSetting} — вкл/выкл</li>
 *   <li>{@link ValueSetting} — числовое значение (int/float/double)</li>
 *   <li>{@link ColorSetting} — цвет (ARGB)</li>
 *   <li>{@link MultiColorSetting} — несколько цветов</li>
 *   <li>{@link SelectSetting} — выбор одного из вариантов</li>
 *   <li>{@link MultiSelectSetting} — выбор нескольких вариантов</li>
 *   <li>{@link TextSetting} — текстовое поле</li>
 *   <li>{@link BindSetting} — привязка клавиши</li>
 *   <li>{@link GroupSetting} — группа настроек</li>
 *   <li>{@link ButtonSetting} — кнопка-действие</li>
 * </ul>
 *
 * @param <T> тип значения настройки
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public interface Setting<T> {

    /**
     * Уникальный ID настройки в пределах фичи.
     *
     * @return ID настройки
     */
    @NotNull
    String id();

    /**
     * Отображаемое имя для GUI.
     *
     * @return имя настройки
     */
    @NotNull
    String displayName();

    /**
     * Описание/подсказка для GUI.
     *
     * @return описание или null
     */
    @Nullable
    String description();

    /**
     * Текущее значение.
     *
     * @return значение настройки
     */
    @NotNull
    T value();

    /**
     * Устанавливает значение.
     *
     * @param value новое значение
     */
    void setValue(@NotNull T value);

    /**
     * Значение по умолчанию.
     *
     * <p>ВАЖНО: Дефолты должны совпадать с оригиналом 1:1!</p>
     *
     * @return дефолтное значение
     */
    @NotNull
    T defaultValue();

    /**
     * Сбрасывает к значению по умолчанию.
     */
    default void reset() {
        setValue(defaultValue());
    }

    /**
     * Проверяет, изменено ли значение от дефолта.
     *
     * @return true если значение отличается от дефолта
     */
    default boolean isModified() {
        return !value().equals(defaultValue());
    }

    /**
     * Добавляет слушателя изменений.
     *
     * @param listener слушатель
     */
    void addChangeListener(@NotNull Consumer<T> listener);

    /**
     * Удаляет слушателя изменений.
     *
     * @param listener слушатель
     */
    void removeChangeListener(@NotNull Consumer<T> listener);

    /**
     * Проверяет видимость настройки в GUI.
     *
     * <p>Может зависеть от других настроек.</p>
     *
     * @return true если настройка видима
     */
    default boolean isVisible() {
        return true;
    }

    /**
     * Тип настройки для сериализации и GUI.
     *
     * @return тип настройки
     */
    @NotNull
    SettingType type();
}
