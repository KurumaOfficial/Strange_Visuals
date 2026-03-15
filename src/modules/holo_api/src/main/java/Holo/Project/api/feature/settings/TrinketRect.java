/**
 * Прямоугольник для системы коллизий Trinket.
 *
 * <p>Используется {@code TrinketRenderService} для передачи UI-границ
 * из {@code MixinInventoryScreen} в физический движок Trinket.</p>
 *
 * @param x      левая граница (пикселей от начала экрана)
 * @param y      верхняя граница
 * @param width  ширина
 * @param height высота
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public record TrinketRect(float x, float y, float width, float height) {
}
