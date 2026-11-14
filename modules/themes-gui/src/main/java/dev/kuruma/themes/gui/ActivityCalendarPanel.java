package dev.kuruma.themes.gui;

import dev.kuruma.api.activity.ActivityDay;
import dev.kuruma.api.activity.ActivityService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.SdfPanelBatchRenderState;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Soup-compatible yearly activity calendar.
 *
 * <p>Matches Soup's frameless Personal Info layout: a 52×7 grid of 4×4 rounded cells on the menu
 * background, month/day labels, legend and the total-playtime line. Cell data is rebuilt at most
 * once per second; grid cells and legend swatches are each submitted as one batched SDF draw, so
 * the view stays at two render states regardless of how many days are visible.</p>
 */
final class ActivityCalendarPanel {
    private static final int WEEKS = 52;
    private static final int DAYS = WEEKS * 7;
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

    void position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void render(GuiGraphics graphics, int mouseX, int mouseY, ThemePalette palette, int accent) {
        refresh();
        int gridX = x + 15;
        int gridY = y + 15;
        drawLabels(graphics, gridX, gridY, palette);
        drawCells(graphics, gridX, gridY, mouseX, mouseY, palette, accent);
        drawLegend(graphics, gridX + 103.5f, gridY + 7.0f * STEP + 5.0f, palette, accent);
        GuiPaint.text(graphics, totalText, x + 4, y + 55, palette.descriptionColor(), 12);
    }

    void renderTooltip(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int screenWidth
    ) {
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
        if (tooltipX + tooltipWidth > screenWidth) {
            tooltipX = mouseX - tooltipWidth - 10;
        }
        if (tooltipY < 0) {
            tooltipY = mouseY + 20;
        }
        GuiPaint.outlinedRoundedRect(
            graphics,
            tooltipX,
            tooltipY,
            tooltipWidth,
            tooltipHeight,
            4,
            0.0f,
            GuiPaint.withAlpha(palette.guiRectColor(), 0.9f),
            palette.outlineColor()
        );
        GuiPaint.centeredText(graphics, dateText, tooltipX + tooltipWidth / 2, tooltipY + 6,
            palette.descriptionColor(), 12);
        GuiPaint.centeredText(graphics, timeText, tooltipX + tooltipWidth / 2, tooltipY + 18,
            palette.textColor(), 11);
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
                    gridY + Math.round(day * STEP) + 2,
                    palette.descriptionColor(),
                    8
                );
            }
        }
        LocalDate month = null;
        for (int week = 0; week < WEEKS; week++) {
            LocalDate weekStart = start.plusWeeks(week);
            if (month == null
                || weekStart.getMonth() != month.getMonth()
                || weekStart.getYear() != month.getYear()) {
                month = weekStart;
                GuiPaint.text(
                    graphics,
                    localization.get(monthKey(weekStart)),
                    gridX + Math.round(week * STEP),
                    gridY - 5,
                    palette.descriptionColor(),
                    8
                );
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
        SdfPanelBatchRenderState.Builder batch = KurumaRender.panelBatch(graphics, DAYS);
        if (batch == null) {
            return;
        }
        hovered = null;
        int base = palette.rectDarkerColor();
        for (int index = 0; index < days.length; index++) {
            ActivityDay day = days[index];
            if (day == null) {
                continue;
            }
            float cellX = gridX + (index / 7) * STEP;
            float cellY = gridY + (index % 7) * STEP;
            boolean isHovered = mouseX >= cellX && mouseX < cellX + CELL
                && mouseY >= cellY && mouseY < cellY + CELL;
            if (isHovered) {
                hovered = day.date();
            }
            int color = colorFor(day, base, accent);
            if (isHovered) {
                color = lighter(color);
            }
            batch.addFill(cellX, cellY, cellX + CELL, cellY + CELL, color, 1, SdfCorners.ALL, 0.0f);
        }
        KurumaRender.submitPanelBatch(graphics, batch);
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
        float squareX = startX + lessWidth + 5;
        int base = palette.rectDarkerColor();
        SdfPanelBatchRenderState.Builder batch = KurumaRender.panelBatch(graphics, 5);
        if (batch != null) {
            for (int level = 0; level <= 4; level++) {
                int color = level == 0 ? base : GuiPaint.mix(base, accent, LEVELS[level]);
                float cellX = squareX + level * (CELL + 1.0f);
                batch.addFill(
                    cellX,
                    legendY - 2,
                    cellX + CELL,
                    legendY - 2 + CELL,
                    color,
                    1,
                    SdfCorners.ALL,
                    0.0f
                );
            }
            KurumaRender.submitPanelBatch(graphics, batch);
        }
        GuiPaint.text(graphics, less, Math.round(startX), Math.round(legendY),
            palette.descriptionColor(), 8);
        GuiPaint.text(graphics, more, Math.round(squareX + squaresWidth + 5), Math.round(legendY),
            palette.descriptionColor(), 8);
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

    /**
     * Soup's two-step hover lightening: each channel moves one tenth of the distance to white.
     */
    private static int lighter(int color) {
        int alpha = (color >>> 24) & 0xFF;
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        for (int step = 0; step < 2; step++) {
            red += (255 - red) / 10;
            green += (255 - green) / 10;
            blue += (255 - blue) / 10;
        }
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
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

    private static String formatDuration(long millis) {
        long hours = millis / 3_600_000L;
        long minutes = (millis % 3_600_000L) / 60_000L;
        return hours + "h " + minutes + "m";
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
