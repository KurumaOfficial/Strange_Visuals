/**
 * Контракт для HUD-рендерера конкретного элемента в рамках темы.
 *
 * <p>Каждая HUD-тема (например, {@code holo_hud_theme_1}) реализует набор рендереров —
 * по одному на каждый {@code elementId} который она умеет рисовать.
 * Если активная тема не имеет рендерера для данного элемента, {@link Holo.Project.core.hud.HudManager}
 * автоматически вызывает {@link HudElement#render(net.minecraft.client.gui.DrawContext, int, int, float)}
 * как vanilla fallback.</p>
 *
 * <h2>Архитектура (оригинал → RECODE):</h2>
 * <pre>
 * Оригинал: HudStyleHelper.render(ctx, x, y, delta, data)
 *             → style.getRenderer(elementId).render(ctx, x, y, delta, data)
 *
 * RECODE:   HudManager.onRenderHud()
 *             → theme.getRenderer(elementId).render(ctx, x, y, delta)  ← если есть
 *             → element.render(ctx, x, y, delta)                       ← vanilla fallback
 * </pre>
 *
 * <h2>Получение данных:</h2>
 * <p>Рендерер получает данные самостоятельно через {@code MinecraftClient.getInstance()},
 * не требуя передачи дата-объекта — это упрощает API по сравнению с оригиналом.</p>
 *
 * <h2>Пример реализации:</h2>
 * <pre>{@code
 * public class ArmorHudRenderer implements HudElementRenderer {
 *
 *     @Override
 *     public String elementId() { return "armor"; }
 *
 *     @Override
 *     public void render(DrawContext ctx, int x, int y, float delta) {
 *         MinecraftClient client = MinecraftClient.getInstance();
 *         if (client.player == null) return;
 *         // ... рисуем броню
 *     }
 * }
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudElement
 * @see Holo.Project.api.theme.HudTheme
 */
package Holo.Project.api.hud;

import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public interface HudElementRenderer {

    /**
     * ID элемента, для которого этот рендерер отвечает.
     *
     * <p>1:1 с {@link HudElement#elementId()} того элемента, который этот рендерер
     * заменяет при активной теме.</p>
     *
     * @return id элемента, например {@code "armor"}, {@code "watermark"}
     */
    @NotNull
    String elementId();

    /**
     * Отображаемое название рендерера (для диагностики).
     *
     * @return человекочитаемое имя, по умолчанию — elementId()
     */
    @NotNull
    default String displayName() {
        return elementId();
    }

    /**
     * Рендерит HUD элемент в заданной позиции.
     *
     * <p>Вызывается {@link Holo.Project.core.hud.HudManager} вместо
     * {@link HudElement#render(DrawContext, int, int, float)} когда активная тема
     * предоставляет этот рендерер.</p>
     *
     * <p>Рендерер отвечает за рисование всего элемента: фон, контент, эффекты.
     * Данные берутся из {@code MinecraftClient.getInstance()} — не передаются параметром.</p>
     *
     * @param ctx   контекст рендера Minecraft, не null
     * @param x     позиция X (из {@link Holo.Project.api.hud.HudPosition})
     * @param y     позиция Y (из {@link Holo.Project.api.hud.HudPosition})
     * @param delta tick delta для интерполяции
     */
    void render(@NotNull DrawContext ctx, int x, int y, float delta);
}
