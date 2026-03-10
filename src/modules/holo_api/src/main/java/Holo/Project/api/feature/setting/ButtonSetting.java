/**
 * Настройка-кнопка (действие).
 *
 * <p>Не хранит значение — выполняет {@link Runnable} при клике.
 * Портировано 1:1 из оригинала {@code padej.holo.api.feature.module.setting.implement.ButtonSetting}.</p>
 *
 * <h2>Оригинал:</h2>
 * <ul>
 *   <li>{@code getRunnable()} — действие при клике</li>
 *   <li>{@code getButtonName()} — текст кнопки</li>
 *   <li>{@code setRunnable(Runnable)} — fluent API</li>
 *   <li>{@code setButtonName(String)} — fluent API</li>
 *   <li>{@code isModified()} → всегда {@code false}</li>
 *   <li>{@code reset()} → no-op</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Настройка-кнопка: выполняет действие при нажатии в GUI.
 *
 * <p>В отличие от других настроек, {@code ButtonSetting} не хранит
 * пользовательское значение и всегда возвращает {@code isModified() = false}.</p>
 *
 * <p>Тип: {@link SettingType#BUTTON}</p>
 */
public interface ButtonSetting extends Setting<Boolean> {

    /**
     * Действие, выполняемое при клике на кнопку.
     *
     * @return runnable или null если не установлен
     */
    @Nullable
    Runnable getRunnable();

    /**
     * Устанавливает действие при клике.
     *
     * @param runnable действие
     * @return this для fluent API
     */
    @NotNull
    ButtonSetting setRunnable(@NotNull Runnable runnable);

    /**
     * Текст, отображаемый на кнопке.
     *
     * <p>В оригинале при отсутствии текста используется
     * локализованная строка {@code "module.setting.button_click"}.</p>
     *
     * @return текст кнопки или null (тогда используется локализация)
     */
    @Nullable
    String getButtonName();

    /**
     * Устанавливает текст кнопки.
     *
     * @param buttonName текст
     * @return this для fluent API
     */
    @NotNull
    ButtonSetting setButtonName(@NotNull String buttonName);

    /**
     * Кнопка никогда не считается изменённой.
     *
     * @return всегда {@code false}
     */
    @Override
    default boolean isModified() {
        return false;
    }

    /**
     * Сброс — no-op для кнопки.
     */
    @Override
    default void reset() {
        // Кнопка не хранит значение — нечего сбрасывать (1:1 с оригиналом)
    }
}
