/**
 * Абстрактная базовая реализация Setting.
 *
 * <p>Предоставляет общую логику для всех типов настроек:</p>
 * <ul>
 *   <li>Хранение id, displayName, description</li>
 *   <li>Управление значением и дефолтом</li>
 *   <li>Слушатели изменений</li>
 * </ul>
 *
 * @param <T> тип значения
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.SettingType;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class AbstractSetting<T> implements Setting<T> {

    private final String id;
    private final String displayName;
    private final String description;
    private final T defaultValue;
    private final SettingType type;

    private volatile T value;
    private final List<Consumer<T>> changeListeners = new CopyOnWriteArrayList<>();
    private Supplier<Boolean> visibilitySupplier;

    protected AbstractSetting(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull T defaultValue,
        @NotNull SettingType type
    ) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
        this.displayName = Objects.requireNonNull(displayName, "displayName cannot be null");
        this.description = description;
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue cannot be null");
        this.type = Objects.requireNonNull(type, "type cannot be null");
        this.value = defaultValue;
    }

    @Override
    @NotNull
    public String id() {
        return id;
    }

    @Override
    @NotNull
    public String displayName() {
        return displayName;
    }

    @Override
    @Nullable
    public String description() {
        return description;
    }

    @Override
    @NotNull
    public T value() {
        return value;
    }

    @Override
    public void setValue(@NotNull T value) {
        Objects.requireNonNull(value, "value cannot be null");

        T validated = validate(value);
        if (!Objects.equals(this.value, validated)) {
            this.value = validated;
            notifyListeners(validated);
        }
    }

    @Override
    @NotNull
    public T defaultValue() {
        return defaultValue;
    }

    @Override
    @NotNull
    public SettingType type() {
        return type;
    }

    @Override
    public void addChangeListener(@NotNull Consumer<T> listener) {
        Objects.requireNonNull(listener, "listener cannot be null");
        changeListeners.add(listener);
    }

    @Override
    public void removeChangeListener(@NotNull Consumer<T> listener) {
        changeListeners.remove(listener);
    }

    @Override
    public boolean isVisible() {
        if (visibilitySupplier != null) {
            return visibilitySupplier.get();
        }
        return true;
    }

    /**
     * Устанавливает условие видимости.
     *
     * @param supplier поставщик значения видимости
     * @return this для цепочки вызовов
     */
    @NotNull
    public AbstractSetting<T> visibleWhen(@NotNull Supplier<Boolean> supplier) {
        this.visibilitySupplier = Objects.requireNonNull(supplier);
        return this;
    }

    /**
     * Валидирует значение перед установкой.
     *
     * <p>Переопределите для добавления валидации (например, clamp для чисел).</p>
     *
     * @param value входное значение
     * @return валидированное значение
     */
    @NotNull
    protected T validate(@NotNull T value) {
        return value;
    }

    private void notifyListeners(T newValue) {
        for (Consumer<T> listener : changeListeners) {
            try {
                listener.accept(newValue);
            } catch (Exception e) {
                // Изолируем ошибки слушателей, но не скрываем их от production-логов.
                HoloLogger.error("Setting '" + id + "' listener error", e);
            }
        }
    }

    @Override
    public String toString() {
        return type.name() + "Setting[" + id + "=" + value + "]";
    }
}
