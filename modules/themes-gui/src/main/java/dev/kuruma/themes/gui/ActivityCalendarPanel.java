package dev.kuruma.themes.gui;

import dev.kuruma.api.activity.ActivityDay;
import dev.kuruma.api.activity.ActivityService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.GuiSolidBatchRenderState;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Soup-compatible yearly activity calendar.
 *
 * <p>52 weeks of 4×4 cells with Soup's five intensity levels, month/day labels, legend and total
 * playtime. All cells are submitted as one solid batch; the calendar data is rebuilt at most once
 * per second, never per cell or per frame.</p>
 */
final class ActivityCalendarPanel {
    private static final int WEEKS = 52;
    private static final int DAYS = WEEKS * 7 + 7;
    private static final float CELL = 4.0f;
    private static final float STEP = CELL + 1.15f;
    private static final float[] LEVELS = {0.0f, 0.25f, 0.40f, 0.60f, 0.85f};
    private static final DateTimeFormatter TOOLTIP_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final ActivityService activity;
    private final LocalizationService localization;
    private final Map<LocalDate, ActivityDay> byDate = new HashMap<>();
    private final ActivityDay[] days = new ActivityDay[DAYS];
    private int x;
    private int y;
    private int width;
    private int height;
    private LocalDate today;
    private LocalDate start;
    private long maxScore;
    private long lastRefresh;
    private LocalDate hovered;
    private String totalText = "";

    ActivityCalendarPanel(ActivityService activity, LocalizationService localization) {
        this.activity = activity;
        this.localization = localization;
    }

    void position(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = 112;
    }

    void render(GuiGraphics graphics, int mouseX, int mouseY, ThemePalette palette, int accent) {
        refresh();
        drawFrame(graphics, palette);
        int gridX = x + 17;
        int gridY = y + 32;
        drawLabels(graphics, gridX, gridY, palette);
        drawCells(graphics, gridX, gridY, mouseX, mouseY, palette, accent);
        drawLegend(graphics, gridX, gridY + 7 * STEP + 5, palette, accent);
        GuiPaint.centeredText(
            graphics,
            totalText,
            x + width / 2,
            y + 88,
            palette.descriptionColor(),
            11
        );
    }

    void renderTooltip(GuiGraphics graphics, int mouseX, int mouseY, ThemePalette palette) {
        if (hovered == null) {
            return;
        }
        ActivityDay day = byDate.getOrDefault(hovered, new ActivityDay(hovered, 0L, 0));
        String dateText = hovered.format(TOOLTIP_DATE);
        String timeText = day.millis() == 0L
            ? localization.get("calendar.no_activity")
            : playedText(day.millis());
        float dateWidth = KurumaFonts.width(dateText, 12);
        float timeWidth = KurumaFonts.width(timeText, 11);
        int tooltipWidth = Math.round(Math.max(dateWidth, timeWidth)) + 12;
        int tooltipHeight = 26;
        int tooltipX = mouseX + 10;
        int tooltipY = mouseY - tooltipHeight - 10;
        if (tooltipX + tooltipWidth > x + width) {
            tooltipX = mouseX - tooltipWidth - 10;
        }
        if (tooltipY < y) {
            tooltipY = mouseY + 16;
        }
        GuiPaint.outlinedRoundedRect(
            graphics,
            tooltipX,
            tooltipY,
            tooltipWidth,
            tooltipHeight,
            4,
            GuiPaint.SOFTNESS,
            GuiPaint.withAlpha(palette.mainGuiColor(), 0.95f),
            palette.outlineColor()
        );
        GuiPaint.centeredText(graphics, dateText, tooltipX + tooltipWidth / 2, tooltipY + 5,
            palette.descriptionColor(), 12);
        GuiPaint.centeredText(graphics, timeText, tooltipX + tooltipWidth / 2, tooltipY + 16,
            palette.textColor(), 11);
    }

    private void drawFrame(GuiGraphics graphics, ThemePalette palette) {
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            5,
            GuiPaint.SOFTNESS,
            palette.mainGuiColor(),
            palette.outlineColor()
        );
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x + 1.0f,
            y + 1.0f,
            width - 2.0f,
            18.0f,
            4,
            GuiPaint.SOFTNESS,
            SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT,
            palette.guiRectColor2(),
            palette.guiRectColor2(),
            palette.guiRectColor2(),
            palette.guiRectColor2()
        );
        GuiPaint.centeredText(
            graphics,
            localization.get("ui.activity"),
            x + width / 2,
            y + 5,
            palette.textColor(),
            14
        );
        GuiPaint.fill(graphics, x + 1, y + 18, width - 2, 1,
            GuiPaint.withAlpha(palette.outlineColor(), 0.6f));
    }

    private void drawLabels(GuiGraphics graphics, int gridX, int gridY, ThemePalette palette) {
        String[] labels = {
            "", localization.get("calendar.day.mon"), "", localization.get("calendar.day.wed"),
            "", localization.get("calendar.day.fri"), ""
        };
        for (int day = 0; day < labels.length; day++) {
            if (!labels[day].isEmpty()) {
                GuiPaint.text(
                    graphics,
                    labels[day],
                    gridX - 12,
                    gridY + Math.round(day * STEP) + 1,
                    palette.descriptionColor(),
                    8
                );
            }
        }
        int lastLabelX = Integer.MIN_VALUE;
        int firstMonthWeek = -1;
        int secondMonthWeek = -1;
        LocalDate month = null;
        for (int week = 0; week < WEEKS; week++) {
            LocalDate weekStart = start.plusWeeks(week);
            if (month == null || weekStart.getMonth() != month.getMonth()) {
                if (firstMonthWeek < 0) {
                    firstMonthWeek = week;
                } else {
                    secondMonthWeek = week;
                    break;
                }
                month = weekStart;
            }
        }
        boolean skipFirstMonth = firstMonthWeek >= 0 && secondMonthWeek > firstMonthWeek
            && (secondMonthWeek - firstMonthWeek) * STEP < 18.0f;
        month = null;
        for (int week = 0; week < WEEKS; week++) {
            LocalDate weekStart = start.plusWeeks(week);
            if (month == null || weekStart.getMonth() != month.getMonth()) {
                month = weekStart;
                if (week == firstMonthWeek && skipFirstMonth) {
                    continue;
                }
                int labelX = gridX + Math.round(week * STEP);
                if (lastLabelX == Integer.MIN_VALUE || labelX - lastLabelX >= 18) {
                    GuiPaint.text(
                        graphics,
                        localization.get(monthKey(weekStart)),
                        labelX,
                        gridY - 11,
                        palette.descriptionColor(),
                        8
                    );
                    lastLabelX = labelX;
                }
            }
        }
    }

    private void drawCells(
        GuiGraphics graphics,
        int gridX,
        int gridY,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent
    ) {
        GuiSolidBatchRenderState.Builder batch = KurumaRender.solidBatch(graphics, DAYS);
        if (batch == null) {
            return;
        }
        hovered = null;
        int base = GuiPaint.mix(palette.mainGuiColor(), palette.descriptionColor(), 0.28f);
        for (int index = 0; index < days.length; index++) {
            ActivityDay day = days[index];
            if (day == null) {
                continue;
            }
            int week = index / 7;
            int row = index % 7;
            float cellX = gridX + week * STEP;
            float cellY = gridY + row * STEP;
            boolean isHovered = mouseX >= cellX && mouseX < cellX + CELL
                && mouseY >= cellY && mouseY < cellY + CELL;
            if (isHovered) {
                hovered = day.date();
            }
            int color = colorFor(day, base, accent);
            if (isHovered) {
                color = GuiPaint.mix(color, 0xFFFFFFFF, 0.25f);
            }
            batch.addRect(cellX, cellY, CELL, CELL, color);
        }
        KurumaRender.submitSolidBatch(graphics, batch);
    }

    private void drawLegend(
        GuiGraphics graphics,
        float legendX,
        float legendY,
        ThemePalette palette,
        int accent
    ) {
        String less = localization.get("ui.less");
        String more = localization.get("ui.more");
        float lessWidth = KurumaFonts.width(less, 8);
        float moreWidth = KurumaFonts.width(more, 8);
        float squaresWidth = 5 * CELL + 4.0f;
        float totalWidth = lessWidth + 5 + squaresWidth + 5 + moreWidth;
        float startX = legendX + (WEEKS * STEP - totalWidth) / 2.0f;
        GuiPaint.text(graphics, less, Math.round(startX), Math.round(legendY), palette.descriptionColor(), 8);
        float squareX = startX + lessWidth + 5;
        int base = GuiPaint.mix(palette.mainGuiColor(), palette.descriptionColor(), 0.28f);
        for (int level = 0; level <= 4; level++) {
            int color = level == 0
                ? base
                : GuiPaint.mix(base, accent, LEVELS[level]);
            GuiPaint.fill(
                graphics,
                Math.round(squareX + level * (CELL + 1.0f)),
                Math.round(legendY - 2),
                (int) CELL,
                (int) CELL,
                color
            );
        }
        GuiPaint.text(
            graphics,
            more,
            Math.round(squareX + squaresWidth + 5),
            Math.round(legendY),
            palette.descriptionColor(),
            8
        );
    }

    private int colorFor(ActivityDay day, int base, int accent) {
        long score = score(day);
        if (score <= 0L || maxScore <= 0L) {
            return base;
        }
        double ratio = (double) score / maxScore;
        int level = ratio <= 0.25 ? 1 : ratio <= 0.5 ? 2 : ratio <= 0.75 ? 3 : 4;
        return GuiPaint.mix(base, accent, LEVELS[level]);
    }

    private void refresh() {
        long now = System.currentTimeMillis();
        LocalDate current = LocalDate.now();
        if (current.equals(today) && now - lastRefresh < 1_000L) {
            return;
        }
        if (!current.equals(today)) {
            today = current;
            start = today.minusWeeks(WEEKS - 1);
            while (start.getDayOfWeek() != DayOfWeek.SUNDAY) {
                start = start.minusDays(1);
            }
        }
        lastRefresh = now;
        byDate.clear();
        for (ActivityDay day : activity.days()) {
            byDate.put(day.date(), day);
        }
        maxScore = 0L;
        for (int index = 0; index < days.length; index++) {
            LocalDate date = start.plusDays(index);
            if (date.isAfter(today)) {
                days[index] = null;
                continue;
            }
            ActivityDay day = byDate.get(date);
            days[index] = day == null ? new ActivityDay(date, 0L, 0) : day;
            maxScore = Math.max(maxScore, score(days[index]));
        }
        totalText = localization.get("ui.total_playtime")
            .replace("%s", formatDuration(activity.totalMillis()));
    }

    private static long score(ActivityDay day) {
        return day.millis() / 60_000L + day.sessions() * 5L;
    }

    private static String monthKey(LocalDate date) {
        return "calendar.month." + date.getMonth().name().substring(0, 3).toLowerCase(Locale.ROOT);
    }

    private String formatDuration(long millis) {
        long hours = millis / 3_600_000L;
        long minutes = (millis % 3_600_000L) / 60_000L;
        if (hours > 0L) {
            return hours + "h " + minutes + "m";
        }
        return minutes + "m";
    }

    private String playedText(long millis) {
        long hours = millis / 3_600_000L;
        long minutes = (millis % 3_600_000L) / 60_000L;
        if (hours > 0L) {
            return String.format(
                Locale.ROOT,
                localization.get("calendar.hours_minutes_played"),
                hours,
                minutes
            );
        }
        return String.format(Locale.ROOT, localization.get("calendar.minutes_played"), minutes);
    }
}
