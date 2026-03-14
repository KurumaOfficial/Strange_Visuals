package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.ButtonSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

/**
 * Реализация {@link ButtonSetting}.
 *
 * <p>Портировано 1:1 из {@code padej.holo.api.feature.module.setting.implement.ButtonSetting}.</p>
 *
 * <p>Особенности:</p>
 * <ul>
 *   <li>Не хранит пользовательское значение (value всегда {@code false})</li>
 *   <li>{@code isModified()} → всегда {@code false}</li>
 *   <li>{@code reset()} → no-op</li>
 *   <li>Fluent API: {@code setRunnable()}, {@code setButtonName()}, {@code visible()}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class ButtonSettingImpl extends AbstractSetting<Boolean> implements ButtonSetting {

    // ═══════════════════════════════════════════════════════════════
    // Поля (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /** Действие при нажатии */
    private Runnable runnable;

    /** Текст кнопки */
    private String buttonName;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт настройку-кнопку.
     *
     * @param id          уникальный идентификатор
     * @param displayName отображаемое имя
     * @param description описание (nullable)
     */
    public ButtonSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description
    ) {
        // value = false, т.к. ButtonSetting не хранит значение (1:1 оригинал)
        super(id, displayName, description, Boolean.FALSE, SettingType.BUTTON);
    }

    // ═══════════════════════════════════════════════════════════════
    // ButtonSetting API (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    @Override
    @Nullable
    public Runnable getRunnable() {
        return runnable;
    }

    @Override
    @NotNull
    public ButtonSetting setRunnable(@NotNull Runnable runnable) {
        this.runnable = runnable;
        return this;
    }

    @Override
    @Nullable
    public String getButtonName() {
        return buttonName;
    }

    @Override
    @NotNull
    public ButtonSetting setButtonName(@NotNull String buttonName) {
        this.buttonName = buttonName;
        return this;
    }

    // ═══════════════════════════════════════════════════════════════
    // Setting overrides (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Кнопка никогда не считается изменённой.
     *
     * @return всегда {@code false}
     */
    @Override
    public boolean isModified() {
        return false;
    }

    /**
     * Сброс — no-op для кнопки (нечего сбрасывать).
     */
    @Override
    public void reset() {
        // 1:1 с оригиналом: пустой метод
    }

    // ═══════════════════════════════════════════════════════════════
    // Fluent API (расширение — для удобства создания)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Устанавливает условие видимости.
     * <p>1:1 с оригиналом: {@code visible(Supplier<Boolean>)}</p>
     *
     * @param visible поставщик значения видимости
     * @return this для цепочки вызовов
     */
    @NotNull
    public ButtonSettingImpl visible(@NotNull Supplier<Boolean> visible) {
        this.visibleWhen(visible);
        return this;
    }
}
