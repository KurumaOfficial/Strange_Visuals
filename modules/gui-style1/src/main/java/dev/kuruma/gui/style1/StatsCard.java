package dev.kuruma.gui.style1;

import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.menu.ActivityFormat;
import dev.kuruma.render.menu.ActivityHeatmap;
import java.time.LocalDate;
import java.util.function.BooleanSupplier;

/**
 * The activity page: a calendar of the play time of the last {@value #WEEKS} weeks (one column per
 * week, one cell per day, five levels of the accent), the day under the pointer, four tiles (today,
 * seven days, streak, total) and a line with the days played and the best day. Everything is counted
 * on this computer and the page says so.
 */
final class StatsCard {

    static final float HEADER = 18;
    private static final int WEEKS = 34;
    private static final float CELL = 6;
    private static final float GAP = 1;
    private static final float PADDING = 9;
    private static final float LABELS = 15;
    private static final float TILE_HEIGHT = 34;

    float x;
    float y;
    float width;
    float height = 186;
    private final ActivityHeatmap map;
    private final BooleanSupplier counting;
    private final int[] colors = new int[ActivityHeatmap.LEVELS];
    private int selected = -1;

    StatsCard(ActivityLog log, BooleanSupplier counting) {
        this.map = new ActivityHeatmap(log, WEEKS);
        this.counting = counting;
    }

    /** Re-reads the days: when the page opens. */
    void open() {
        map.refresh(true);
    }

    void render(Ui ui) {
        map.refresh(false);
        Draw.roundRect(ui.graphics, x, y, width, HEADER, 5, 5, 0, 0, Style1Colors.guiRect2(1));
        ui.box(x, y, width, height, 5, 2.2f, 1, 0, Style1Colors.outline(0.56f));
        String title = ui.lang.get("activity.title");
        ui.text(14, title, x + width / 2 - Ui.width(14, title) / 2, y + 7, Style1Colors.text());

        ActivityHeatmap.ramp(Style1Colors.guiRect(0.55f), ui.accent | 0xFF000000, colors);
        float gridX = x + PADDING + LABELS;
        float gridY = y + HEADER + 17;
        selected = map.cellAt(ui.mouseX, ui.mouseY, gridX, gridY, CELL, GAP);
        drawLabels(ui, gridX, gridY);
        map.draw(ui.graphics, gridX, gridY, CELL, GAP, 1.4f, colors, selected,
            Style1Colors.text());

        float lineY = gridY + map.height(CELL, GAP) + 8;
        drawHoverLine(ui, gridX, lineY);
        drawLegend(ui, lineY);
        drawTiles(ui, lineY + 14);
        float detailY = lineY + 14 + TILE_HEIGHT + 9;
        String days = ui.lang.get("activity.active_days") + ": " + map.activeDays();
        ui.text(10, days, x + PADDING, detailY, Style1Colors.description());
        if (map.bestCell() >= 0) {
            String best = ui.lang.get("activity.best") + ": " + ActivityFormat.date(ui.lang, map.dayAt(map.bestCell()))
                + " - " + ActivityFormat.duration(ui.lang, map.bestSeconds());
            ui.text(10, best, x + width - PADDING - Ui.width(10, best), detailY, Style1Colors.description());
        }
        String note = ui.lang.get(counting.getAsBoolean() ? "activity.local" : "activity.off");
        ui.text(10, note, x + width / 2 - Ui.width(10, note) / 2, y + height - 14,
            Style1Colors.alpha(Style1Colors.description(), 0.55f));
    }

    private void drawLabels(Ui ui, float gridX, float gridY) {
        float step = CELL + GAP;
        for (int week = 0; week < WEEKS; week++) {
            int month = map.monthStartingAt(week);
            if (month != 0) {
                ui.text(10, ActivityFormat.month(ui.lang, month), gridX + week * step, gridY - 6,
                    Style1Colors.description());
            }
        }
        for (int row = 0; row < 7; row += 2) {
            ui.text(10, ActivityFormat.weekday(ui.lang, row + 1), x + PADDING, gridY + row * step + 4,
                Style1Colors.alpha(Style1Colors.description(), 0.8f));
        }
    }

    private void drawHoverLine(Ui ui, float gridX, float lineY) {
        if (selected < 0) {
            return;
        }
        LocalDate day = map.dayAt(selected);
        String text = ActivityFormat.date(ui.lang, day) + " - " + ActivityFormat.duration(ui.lang, map.secondsAt(selected));
        ui.text(10, text, gridX, lineY, Style1Colors.text());
    }

    private void drawLegend(Ui ui, float lineY) {
        float step = CELL + 2;
        String more = ui.lang.get("activity.more");
        float right = x + width - PADDING;
        float moreX = right - Ui.width(10, more);
        ui.text(10, more, moreX, lineY, Style1Colors.description());
        float cellsX = moreX - 3 - ActivityHeatmap.LEVELS * step;
        for (int level = 0; level < ActivityHeatmap.LEVELS; level++) {
            Draw.roundRect(ui.graphics, cellsX + level * step, lineY - 1, CELL, CELL, 1.4f, colors[level]);
        }
        String less = ui.lang.get("activity.less");
        ui.text(10, less, cellsX - 3 - Ui.width(10, less), lineY, Style1Colors.description());
    }

    private void drawTiles(Ui ui, float tileY) {
        String[] labels = {"activity.today", "activity.week", "activity.streak", "activity.total"};
        String[] values = {
            ActivityFormat.duration(ui.lang, map.todaySeconds()),
            ActivityFormat.duration(ui.lang, map.weekSeconds()),
            ActivityFormat.days(ui.lang, map.streak()),
            ActivityFormat.duration(ui.lang, map.totalSeconds())};
        float gap = 5;
        float tileWidth = (width - 2 * PADDING - 3 * gap) / 4;
        for (int tile = 0; tile < 4; tile++) {
            float tileX = x + PADDING + tile * (tileWidth + gap);
            ui.box(tileX, tileY, tileWidth, TILE_HEIGHT, 3, 2, 1, Style1Colors.guiRect(0.4f), Style1Colors.outline());
            float size = Math.min(12, Fonts.fitSize(12, Ui.width(12, values[tile]), tileWidth - 8));
            ui.text(size, values[tile], tileX + tileWidth / 2 - Ui.width(size, values[tile]) / 2, tileY + 9,
                Style1Colors.text());
            String label = ui.lang.get(labels[tile]);
            ui.text(10, label, tileX + tileWidth / 2 - Ui.width(10, label) / 2, tileY + 22, Style1Colors.description());
        }
    }
}
