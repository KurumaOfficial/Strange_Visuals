/**
 * 1:1 порт оригинального {@code ActivityCalendarComponent}.
 *
 * <h2>Описание</h2>
 * <p>GitHub-style activity grid: 52 недели × 7 дней.
 * Колонки = недели, строки = дни недели.
 * Интенсивность ячейки = относительный score за день
 * ({@code totalPlayTime / 60000 + sessionsCount * 5}),
 * нормализованный по максимуму за год.</p>
 *
 * <h3>Layout оригинала</h3>
 * <ul>
 *   <li>Day labels (Mon/Wed/Fri) слева: {@code calendarX - 12, calendarY + day * 5.15}</li>
 *   <li>Month labels сверху: {@code calendarY - 10}</li>
 *   <li>Legend справа внизу: {@code calendarX + 103.5, calendarY + 36.05 + 5}</li>
 *   <li>Total playtime: {@code x + 4, y + 55}</li>
 *   <li>{@code CELL_SIZE = 4.0}, {@code CELL_SPACING = 1.15}, шаг сетки = {@code 5.15}</li>
 * </ul>
 *
 * <h3>Fallback-данные</h3>
 * <p>При использовании {@code ActivityServiceFileImpl}: {@code totalPlayTime = 0},
 * {@code sessionsCount = N}. Интенсивность ячейки всё равно вычисляется из
 * {@code sessionsCount * 5}, поэтому визуал остаётся корректным.</p>
 *
 * <h3>Вызов renderTooltip</h3>
 * <p>Родитель ({@code PersonalInfoPageComponent}) обязан вызвать {@link #renderTooltip}
 * после снятия scissor, если {@link #hoveredDate} != null.</p>
 *
 * @author Kuruma (1:1 порт оригинала)
 * @since 4.0.0
 * @see Holo.Project.api.activity.ActivityService
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.activity.ActivityData;
import Holo.Project.api.activity.ActivityService;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.Nullable;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public final class ActivityCalendarComponent extends BaseComponent {

    // ── Геометрия (1:1 оригинал) ───────────────────────────────────────────
    /** Размер одной ячейки в пикселях. */
    private static final float CELL_SIZE = 4.0f;
    /** Промежуток между ячейками. */
    private static final float CELL_SPACING = 1.15f;
    /** Шаг сетки ({@code CELL_SIZE + CELL_SPACING}). */
    private static final float CELL_SPACING_TOTAL = CELL_SIZE + CELL_SPACING;

    /** Форматтер для ключей кэша ({@code yyyy-MM-dd}). */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    /** Форматтер заголовка tooltip. */
    private static final DateTimeFormatter TOOLTIP_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Уровни интенсивности (0.0 = нет, 0.25/0.4/0.6/0.85 = 1/2/3/4 уровень).
     * 1:1 с оригинальным {@code INTENSITY_LEVELS}.
     */
    private static final float[] INTENSITY_LEVELS = { 0.0f, 0.25f, 0.4f, 0.6f, 0.85f };

    // ── Состояние кэша ─────────────────────────────────────────────────────
    /** Максимальный score за год для нормализации интенсивности. */
    private long cachedMaxActivity = -1L;
    private LocalDate cachedStatsDate = null;
    private Map<String, ActivityData> cachedCalendarData = null;
    private LocalDate cachedCalendarDate = null;
    private LocalDate cachedStartDate = null;
    /** Строковые ключи для всех {@code cachedDates} в формате ISO 8601. */
    private String[] cachedDateStrings = null;
    /** Массив дат для всего периода ({@code 52 недель × 7 = 364 ячейки}). */
    private LocalDate[] cachedDates = null;

    // ── Hover-состояние (читается родителем для renderTooltip) ─────────────
    /** Дата под курсором (строка ISO 8601) или {@code null}. */
    @Nullable public String hoveredDate = null;
    /** Данные активности под курсором или {@code null}. */
    @Nullable public ActivityData hoveredActivity = null;

    // ── Сервис (инжектируется через setter) ─────────────────────────────────
    @Nullable private ActivityService activityService;

    // ── weeksToShow (1:1 оригинал) ──────────────────────────────────────────
    private int weeksToShow;

    // ── Constructor ─────────────────────────────────────────────────────────
    public ActivityCalendarComponent() {}

    /**
     * Устанавливает сервис активности и сбрасывает кэш.
     *
     * @param service сервис активности; {@code null} — отображается пустая сетка
     */
    public void setActivityService(@Nullable ActivityService service) {
        this.activityService = service;
        // Сброс кэша: данные могли измениться
        this.cachedStatsDate = null;
        this.cachedCalendarDate = null;
    }

    // ── Render ──────────────────────────────────────────────────────────────

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        MatrixStack matrix = context.getMatrices();
        renderCalendarGrid(context, mouseX, mouseY);
        // Total playtime строка — 1:1 оригинал: y+55, Fonts.getSize(12), DESCRIPTION_COLOR
        if (activityService != null) {
            String totalTime = activityService.getFormattedTotalPlayTime();
            String label = GuiLocalization.get("ui.total_playtime").replace("%s", totalTime);
            Fonts.getSize(12).drawString(matrix, label, x + 4.0f, y + 55.0f, GuiColors.DESCRIPTION_COLOR);
        }
    }

    // ── Calendar grid ───────────────────────────────────────────────────────

    /**
     * Основная отрисовка сетки активности.
     * 1:1 с оригинальным {@code renderCalendarGrid()}.
     */
    private void renderCalendarGrid(DrawContext context, int mouseX, int mouseY) {
        MatrixStack matrix = context.getMatrices();
        LocalDate today = LocalDate.now();
        this.weeksToShow = 52;

        // Стартовая дата: (52 - 1) недели назад, выровненная на SUNDAY
        LocalDate startDate = today.minusWeeks(this.weeksToShow - 1);
        while (startDate.getDayOfWeek() != DayOfWeek.SUNDAY) {
            startDate = startDate.minusDays(1);
        }

        // Обновляем кэш при необходимости (1:1 условие оригинала)
        if (cachedStatsDate == null || !cachedStatsDate.equals(today)
                || cachedCalendarDate == null || !cachedCalendarDate.equals(today)
                || cachedStartDate == null || !cachedStartDate.equals(startDate)) {

            cachedMaxActivity = calculateYearlyMaxActivity(today);
            cachedStatsDate = today;
            cachedCalendarData = new HashMap<>();
            cachedCalendarDate = today;
            cachedStartDate = startDate;

            int totalDays = this.weeksToShow * 7;
            cachedDates = new LocalDate[totalDays];
            cachedDateStrings = new String[totalDays];
            LocalDate date = startDate;
            for (int index = 0; !date.isAfter(today) && index < totalDays; index++) {
                cachedDates[index] = date;
                cachedDateStrings[index] = date.format(DATE_FORMATTER);
                ActivityData activity = fetchActivity(cachedDateStrings[index], date);
                cachedCalendarData.put(cachedDateStrings[index], activity);
                date = date.plusDays(1);
            }
        }

        float calendarX = x + 15.0f;
        float calendarY = y + 15.0f;

        // Day labels: только Mon/Wed/Fri (1:1 оригинал, индекс = день недели, 0 = Sun)
        String[] dayLabelKeys = { "", "calendar.day.mon", "", "calendar.day.wed", "", "calendar.day.fri", "" };
        for (int day = 0; day < 7; day++) {
            if (!dayLabelKeys[day].isEmpty()) {
                String dayLabel = GuiLocalization.get(dayLabelKeys[day]);
                Fonts.getSize(8).drawString(matrix, dayLabel,
                        calendarX - 12.0f, calendarY + day * CELL_SPACING_TOTAL + 2.0f,
                        GuiColors.DESCRIPTION_COLOR);
            }
        }

        // Month labels
        renderMonthLabels(matrix, startDate, calendarX, calendarY - 10.0f);

        // Сброс hover перед рендером ячеек
        hoveredDate = null;
        hoveredActivity = null;

        boolean hasActiveSession = activityService != null && activityService.getSessionStartTime() > 0L;
        int baseRectColor = GuiColors.RECT_DARKER_COLOR;
        int accentColor = GuiColors.CLIENT_COLOR;
        int validDays = cachedDates != null ? cachedDates.length : 0;

        for (int i = 0; i < validDays; i++) {
            LocalDate currentDate = cachedDates[i];
            if (currentDate == null || currentDate.isAfter(today)) break;

            int week = i / 7;
            int dayx = i % 7;
            float cellX = calendarX + week * CELL_SPACING_TOTAL;
            float cellY = calendarY + dayx * CELL_SPACING_TOTAL;

            String dateString = cachedDateStrings[i];
            ActivityData activity = cachedCalendarData.getOrDefault(dateString, makeEmpty(dateString, currentDate));

            // "Живая" активность текущего дня — добавляем текущую сессию (1:1 оригинал)
            if (currentDate.equals(today) && hasActiveSession) {
                activity = getCurrentDayActivityWithSession(dateString, currentDate, activity);
            }

            boolean isHovered = isOver(mouseX, mouseY, cellX, cellY);
            if (isHovered) {
                hoveredDate = dateString;
                hoveredActivity = activity;
            }

            int color = getIntensityColorOptimized(activity, isHovered, baseRectColor, accentColor);
            ShapeRenderer.drawRoundedRect(matrix, cellX, cellY, CELL_SIZE, CELL_SIZE, 1.0f, color);
        }

        // Legend (1:1 оригинал)
        renderLegend(context, calendarX + 103.5f, calendarY + 36.05f + 5.0f);
    }

    // ── Legend ──────────────────────────────────────────────────────────────

    /** 1:1 с оригинальным {@code renderLegend()}. */
    private void renderLegend(DrawContext context, float legendX, float legendY) {
        MatrixStack matrix = context.getMatrices();
        String lessText = GuiLocalization.get("ui.less");
        String moreText = GuiLocalization.get("ui.more");
        float lessTextWidth = Fonts.getSize(8).getStringWidth(lessText);
        float moreTextWidth = Fonts.getSize(8).getStringWidth(moreText);
        float squaresWidth = 24.0f;
        float totalWidth = lessTextWidth + 5.0f + squaresWidth + 5.0f + moreTextWidth;
        float startX = legendX + (this.weeksToShow * CELL_SPACING_TOTAL - totalWidth) / 2.0f;
        Fonts.getSize(8).drawString(matrix, lessText, startX, legendY, GuiColors.DESCRIPTION_COLOR);
        float squareStartX = startX + lessTextWidth + 5.0f;

        int baseRectColor = GuiColors.RECT_DARKER_COLOR;
        int accentColor = GuiColors.CLIENT_COLOR;
        for (int i = 0; i <= 4; i++) {
            float cellX = squareStartX + i * 5.0f;
            int color;
            if (i == 0) {
                color = baseRectColor;
            } else {
                float intensity = INTENSITY_LEVELS[i];
                color = GuiColors.lerp(baseRectColor, accentColor, intensity);
            }
            ShapeRenderer.drawRoundedRect(matrix, cellX, legendY - 2.0f, CELL_SIZE, CELL_SIZE, 1.0f, color);
        }

        float moreX = squareStartX + squaresWidth + 5.0f;
        Fonts.getSize(8).drawString(matrix, moreText, moreX, legendY, GuiColors.DESCRIPTION_COLOR);
    }

    // ── Tooltip (вызывается родителем после scissor.pop()) ─────────────────

    /**
     * Рендерит floating tooltip под курсором.
     * 1:1 с оригинальным {@code renderTooltip(DrawContext, int, int)}.
     *
     * <p><b>Вызывать после {@code scissorStack.pop()}</b> — tooltip может выходить за область.</p>
     *
     * @param context контекст рисования
     * @param mouseX X курсора
     * @param mouseY Y курсора
     */
    public void renderTooltip(DrawContext context, int mouseX, int mouseY) {
        if (hoveredDate == null || hoveredActivity == null) return;
        MatrixStack matrix = context.getMatrices();
        String dateText = formatDateForTooltip(hoveredDate);
        String timeText = formatPlayTimeForTooltip(hoveredActivity);
        int textWidth = (int) Math.max(
                Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(dateText),
                Fonts.getSize(11).getStringWidth(timeText));
        int tooltipWidth = textWidth + 12;
        int tooltipHeight = 26;
        int tooltipX = mouseX + 10;
        int tooltipY = mouseY - tooltipHeight - 10;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && tooltipX + tooltipWidth > mc.getWindow().getScaledWidth()) {
            tooltipX = mouseX - tooltipWidth - 10;
        }
        if (tooltipY < 0) {
            tooltipY = mouseY + 20;
        }
        ShapeRenderer.drawRoundedRectOutline(matrix,
                tooltipX, tooltipY, tooltipWidth, tooltipHeight,
                4.0f, 2.0f, 1.0f,
                GuiColors.getGuiRectColor(0.9f),
                GuiColors.OUTLINE_COLOR);
        int dateCenterX = tooltipX + (tooltipWidth - (int) Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(dateText)) / 2;
        int timeCenterX = tooltipX + (tooltipWidth - (int) Fonts.getSize(11).getStringWidth(timeText)) / 2;
        Fonts.getSize(12, Fonts.Type.INTER_BOLD).drawString(matrix, dateText, dateCenterX, tooltipY + 6, GuiColors.DESCRIPTION_COLOR);
        Fonts.getSize(11).drawString(matrix, timeText, timeCenterX, tooltipY + 18, GuiColors.TEXT_COLOR);
    }

    // ── Интенсивность ───────────────────────────────────────────────────────

    /**
     * 1:1 с оригинальным {@code getIntensityColorOptimized()}.
     * Hover добавляет небольшое осветление ячейки.
     */
    private int getIntensityColorOptimized(
            ActivityData activity, boolean hovered,
            int baseRectColor, int accentColor) {
        int level = getRelativeIntensityLevel(activity);
        int baseColor;
        if (level == 0) {
            baseColor = baseRectColor;
        } else {
            float intensity = INTENSITY_LEVELS[Math.max(0, Math.min(4, level))];
            baseColor = GuiColors.lerp(baseRectColor, accentColor, intensity);
        }
        if (hovered) {
            // 1:1: ColorUtil.lighter(baseColor, 2) ≈ +30% яркости
            baseColor = GuiColors.brighter(baseColor, 1.3f);
        }
        return baseColor;
    }

    /**
     * 1:1 с оригинальным {@code getRelativeIntensityLevel()}.
     * Score = {@code totalPlayTime/60000 + sessionsCount*5}, нормализуется по {@code cachedMaxActivity}.
     */
    private int getRelativeIntensityLevel(ActivityData activity) {
        if (activity.totalPlayTime() == 0L && activity.sessionsCount() == 0) {
            return 0;
        }
        if (cachedMaxActivity == 0L) {
            return 0;
        }
        long currentScore = activity.totalPlayTime() / 60000L + activity.sessionsCount() * 5L;
        double intensity = (double) currentScore / cachedMaxActivity;
        if (intensity <= 0.0) return 0;
        if (intensity <= 0.25) return 1;
        if (intensity <= 0.5)  return 2;
        if (intensity <= 0.75) return 3;
        return 4;
    }

    /**
    * Вычисляет максимальный score за год для нормализации интенсивности.
    * 1:1 с оригинальным {@code calculateYearlyMaxActivity()}.
     */
    private long calculateYearlyMaxActivity(LocalDate today) {
        if (activityService == null) return 0L;
        long maxActivity = 0L;
        LocalDate startDate = today.minusYears(1);
        for (LocalDate date = startDate; !date.isAfter(today); date = date.plusDays(1)) {
            ActivityData dayActivity = activityService.getActivityForDate(date);
            if (dayActivity.sessionsCount() > 0 || dayActivity.totalPlayTime() > 0L) {
                long dayScore = dayActivity.totalPlayTime() / 60000L + dayActivity.sessionsCount() * 5L;
                maxActivity = Math.max(maxActivity, dayScore);
            }
        }
        return maxActivity;
    }

    // ── "Живая" активность текущего дня ────────────────────────────────────

    /**
     * Добавляет текущую сессию к активности сегодняшнего дня.
     * 1:1 с оригинальным {@code getCurrentDayActivityWithSession()}.
     */
    private ActivityData getCurrentDayActivityWithSession(
            String dateString, LocalDate date, ActivityData base) {
        long sessionStart = activityService != null ? activityService.getSessionStartTime() : 0L;
        if (sessionStart <= 0L) return base;
        long currentTime = System.currentTimeMillis();
        long currentSessionTime = currentTime - sessionStart;
        return new ActivityData(date,
                base.sessionsCount() + 1,
                base.totalPlayTime() + currentSessionTime);
    }

    // ── Month labels ────────────────────────────────────────────────────────

    /**
     * Рендерит названия месяцев над сеткой.
     * 1:1 с оригинальным {@code renderMonthLabels()}.
     */
    private void renderMonthLabels(MatrixStack matrix, LocalDate startDate,
                                   float calendarX, float monthLabelY) {
        LocalDate currentMonth = null;
        for (int week = 0; week < this.weeksToShow; week++) {
            LocalDate weekStart = startDate.plusWeeks(week);
            if (currentMonth == null
                    || !weekStart.getMonth().equals(currentMonth.getMonth())
                    || weekStart.getYear() != currentMonth.getYear()) {
                currentMonth = weekStart;
                String monthKey = "calendar.month." + weekStart.getMonth()
                        .name().substring(0, 3).toLowerCase();
                String monthName = GuiLocalization.get(monthKey);
                Fonts.getSize(8).drawString(matrix, monthName,
                        calendarX + week * CELL_SPACING_TOTAL, monthLabelY + 5.0f,
                        GuiColors.DESCRIPTION_COLOR);
            }
        }
    }

    // ── Утилиты ─────────────────────────────────────────────────────────────

    /** Возвращает {@link ActivityData} для даты из сервиса или пустую запись. */
    private ActivityData fetchActivity(String dateString, LocalDate date) {
        if (activityService == null) return makeEmpty(dateString, date);
        return activityService.getActivityForDate(date);
    }

    /** Пустая запись: 0 сессий, 0 времени. */
    private static ActivityData makeEmpty(String dateString, LocalDate date) {
        return ActivityData.forCount(date, 0);
    }

    /** Проверяет, находится ли курсор над ячейкой. */
    private static boolean isOver(double mx, double my, float cellX, float cellY) {
        return mx >= cellX && mx < cellX + CELL_SIZE && my >= cellY && my < cellY + CELL_SIZE;
    }

    /** 1:1 с оригинальным {@code formatDateForTooltip()}. */
    private static String formatDateForTooltip(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return date.format(TOOLTIP_DATE_FORMATTER);
    }

    /**
     * 1:1 с оригинальным {@code formatPlayTimeForTooltip()}.
     * FALLBACK: если {@code totalPlayTime == 0} и {@code sessionsCount > 0}, показывает {@code "N sessions"}.
     */
    private static String formatPlayTimeForTooltip(ActivityData activity) {
        long playTimeMs = activity.totalPlayTime();
        if (playTimeMs == 0L) {
            // FALLBACK: нет playtime, но есть счётчик сессий
            if (activity.sessionsCount() > 0) {
                int s = activity.sessionsCount();
                return s + (s == 1 ? " session" : " sessions");
            }
            return GuiLocalization.get("calendar.no_activity");
        }
        long hours = playTimeMs / 3600000L;
        long minutes = playTimeMs % 3600000L / 60000L;
        return hours > 0L
                ? String.format(GuiLocalization.get("calendar.hours_minutes_played"), hours, minutes)
                : String.format(GuiLocalization.get("calendar.minutes_played"), minutes);
    }
}
