/**
 * Базовая реализация FeatureSettings.
 *
 * <p>Расширяйте этот класс для создания настроек фичи:</p>
 * <pre>{@code
 * public class MyFeatureSettings extends AbstractFeatureSettings {
 *     private final ColorSetting backgroundColor = new ColorSettingImpl("bg_color", "Background", 0x80000000);
 *     private final FloatSettingImpl scale = new FloatSettingImpl("scale", "Scale", 1.0f, 0.5f, 2.0f);
 *
 *     public MyFeatureSettings() {
 *         register(backgroundColor);
 *         register(scale);
 *     }
 *
 *     public ColorSetting backgroundColor() { return backgroundColor; }
 *     public ValueSetting<Float> scale() { return scale; }
 * }
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.Setting;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public abstract class AbstractFeatureSettings implements FeatureSettings {

    private final BooleanSetting enabled;
    private final Map<String, Setting<?>> settingsMap = new LinkedHashMap<>();
    private List<Setting<?>> settingsList;

    /**
     * Создаёт настройки с дефолтным enabled=true.
     */
    protected AbstractFeatureSettings() {
        this(true);
    }

    /**
     * Создаёт настройки с указанным дефолтным значением enabled.
     *
     * @param enabledByDefault дефолт для enabled
     */
    protected AbstractFeatureSettings(boolean enabledByDefault) {
        this.enabled = new BooleanSettingImpl("enabled", "Enabled", enabledByDefault);
        register(this.enabled);
    }

    /**
     * Регистрирует настройку.
     *
     * <p>Вызывайте в конструкторе для каждой настройки.</p>
     *
     * @param setting настройка
     * @param <T> тип настройки
     * @return зарегистрированная настройка (для цепочки)
     */
    @NotNull
    protected <T extends Setting<?>> T register(@NotNull T setting) {
        Objects.requireNonNull(setting, "setting cannot be null");

        if (settingsMap.containsKey(setting.id())) {
            throw new IllegalArgumentException("Setting already registered: " + setting.id());
        }

        settingsMap.put(setting.id(), setting);
        settingsList = null; // Инвалидируем кэш

        return setting;
    }

    @Override
    @NotNull
    public BooleanSetting enabled() {
        return enabled;
    }

    @Override
    @NotNull
    public List<Setting<?>> all() {
        if (settingsList == null) {
            settingsList = List.copyOf(settingsMap.values());
        }
        return settingsList;
    }

    @Override
    @NotNull
    public Optional<Setting<?>> get(@NotNull String id) {
        return Optional.ofNullable(settingsMap.get(id));
    }

    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public <T extends Setting<?>> Optional<T> get(@NotNull String id, @NotNull Class<T> type) {
        Setting<?> setting = settingsMap.get(id);
        if (setting != null && type.isInstance(setting)) {
            return Optional.of((T) setting);
        }
        return Optional.empty();
    }

    @Override
    public void resetAll() {
        for (Setting<?> setting : settingsMap.values()) {
            setting.reset();
        }
    }
}
