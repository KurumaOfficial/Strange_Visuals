/**
 * Интерфейс HUD темы.
 *
 * <p>HUD тема определяет визуальный стиль всех HUD элементов:
 * индикаторы здоровья, брони, хотбар и т.д.</p>
 *
 * <h2>Рендереры элементов (S014+):</h2>
 * <p>Тема может предоставить рендерер для любого HUD элемента через
 * {@link #getRenderer(String)}. Если рендерер не предоставлен — {@code HudManager}
 * использует vanilla fallback {@link Holo.Project.api.hud.HudElement#render}.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <p>{@code DefaultHudStyle} / {@code HudStyleHelper} из оригинала → {@code holo_hud_theme_1}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

import Holo.Project.api.hud.HudElementRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HudTheme {

    /**
     * Уникальный ID темы.
     *
     * <p>Используется для сохранения выбора пользователя.</p>
     *
     * @return ID темы
     */
    @NotNull
    String id();

    /**
     * Отображаемое имя темы.
     *
     * @return имя для UI
     */
    @NotNull
    String displayName();

    /**
     * Описание темы (опционально).
     *
     * @return описание или пустая строка
     */
    @NotNull
    default String description() {
        return "";
    }

    /**
     * Возвращает рендерер для заданного HUD элемента.
     *
     * <p>Аналог {@code HudStyle.getRenderer(elementId)} из оригинала.</p>
     *
     * <p>Если тема не предоставляет рендерер для данного элемента,
     * возвращает {@code null} — в этом случае {@code HudManager} использует
     * {@link Holo.Project.api.hud.HudElement#render} (vanilla fallback).</p>
     *
     * <h2>Пример переопределения:</h2>
     * <pre>{@code
     * private final Map<String, HudElementRenderer> renderers = Map.of(
     *     "armor", new ArmorHudRenderer(),
     *     "watermark", new WatermarkHudRenderer()
     * );
     *
     * @Override
     * public HudElementRenderer getRenderer(String elementId) {
     *     return renderers.get(elementId);
     * }
     * }</pre>
     *
     * @param elementId ID элемента (см. {@link Holo.Project.api.hud.HudElement#elementId()})
     * @return рендерер или {@code null} если тема не поддерживает этот элемент
     */
    @Nullable
    default HudElementRenderer getRenderer(@NotNull String elementId) {
        return null;
    }
}
