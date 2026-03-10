/**
 * Контент-область страницы PERSONAL INFO.
 *
 * <h2>1:1 порт оригинала ({@code CategoryComponent.renderStatsContent})</h2>
 *
 * <h3>Layout:</h3>
 * <pre>
 *   activityCalendarComponent.x = menuX + 33
 *   activityCalendarComponent.y = menuY + 35
 * </pre>
 *
 * <p>Нет box-обёртки, нет заголовка "Activity" — только сам компонент.
 * Scissors применяются снаружи — в {@code DefaultGuiThemeRenderer}.
 * Tooltip рендерится снаружи (ПОСЛЕ scissors.pop()) через {@link #renderTooltip}.</p>
 *
 * <h3>Fallback-TODO:</h3>
 * <p>Сервис активности — {@code ActivityServiceFileImpl} (FALLBACK, только счётчик сессий).
 * TODO P2: заменить на серверный ActivityService с реальным playtime.</p>
 *
 * @author Kuruma (1:1 порт оригинала)
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.activity.ActivityService;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.Nullable;

public final class PersonalInfoPageComponent extends BaseComponent {

    // ── Layout (1:1 оригинал) ────────────────────────────────────────────────
    // contentX = menuX + 36, activityCalendar.x = contentX - 3 = menuX + 33
    // contentY = menuY - 40, activityCalendar.y = contentY + 75 = menuY + 35
    private static final float CALENDAR_X_OFFSET = 33.0f;
    private static final float CALENDAR_Y_OFFSET = 35.0f;

    // ── Sub-компонент ────────────────────────────────────────────────────────
    /** 52-недельная GitHub-style сетка (1:1 порт оригинала). */
    final ActivityCalendarComponent activityCalendar = new ActivityCalendarComponent();

    // ── Инжекция сервиса ─────────────────────────────────────────────────────

    /**
     * Устанавливает сервис активности.
     *
     * <p><b>FALLBACK:</b> {@code ActivityServiceFileImpl} — только счётчик сессий
     * ({@code totalPlayTime=0}), tooltip показывает "N sessions".</p>
     * <p><b>TODO P2:</b> серверный {@code ActivityService} с реальным playtime.</p>
     *
     * @param service сервис активности; {@code null} — пустая сетка
     */
    public void setActivityService(@Nullable ActivityService service) {
        activityCalendar.setActivityService(service);
    }

    // ── Render ────────────────────────────────────────────────────────────────

    /**
     * Рендерит ActivityCalendarComponent по позиции 1:1 с оригиналом.
     *
     * <p><b>Scissor должен быть уже push'ен родителем</b> (DefaultGuiThemeRenderer)
     * до вызова этого метода.
     * {@link #renderTooltip} должен вызываться родителем ПОСЛЕ scissor.pop().</p>
     */
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        activityCalendar.position(x + CALENDAR_X_OFFSET, y + CALENDAR_Y_OFFSET);
        activityCalendar.render(context, mouseX, mouseY, delta);
    }

    /**
     * Рендерит floating tooltip если есть hover на ячейке.
     * 1:1 с оригиналом {@code CategoryComponent.renderStatsTooltips()}.
     *
     * <p><b>Вызывать ПОСЛЕ scissors.pop()</b> — tooltip может выходить за scissor-область.</p>
     *
     * @param context контекст рисования
     * @param mouseX  X курсора
     * @param mouseY  Y курсора
     */
    public void renderTooltip(DrawContext context, int mouseX, int mouseY) {
        if (activityCalendar.hoveredDate != null) {
            activityCalendar.renderTooltip(context, mouseX, mouseY);
        }
    }
}

