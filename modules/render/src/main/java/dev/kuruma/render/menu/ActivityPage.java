package dev.kuruma.render.menu;

import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.Fonts;
import java.time.LocalDate;
import java.util.function.BooleanSupplier;

/**
 * The activity page of the menu layouts that draw through a {@link MenuPaint} (ADR-0237): the play-time
 * calendar, the day under the pointer, four tiles and the line with the days played and the best day,
 * in the layout's colours and face. Style 1 has its own card in its own geometry.
 *
 * <p>All sizes follow {@code unit}, the layout's usual text size, and shrink to fit the box. The
 * calendar takes as many weeks as the width holds (8 to 53). Strings are built when the data change
 * (once a second at most), not per frame.
 */
public final class ActivityPage {

    private static final int MIN_WEEKS = 8;
    private static final int MAX_WEEKS = 53;
    private static final float HEIGHT_UNITS = 21;
    private static final int TILES = 4;

    private final ActivityLog log;
    private final LocalizationService lang;
    private final BooleanSupplier counting;
    private final int[] colors = new int[ActivityHeatmap.LEVELS];
    private ActivityHeatmap map;
    private final String[] tileLabels = new String[TILES];
    private final String[] tileValues = new String[TILES];
    private String detailDays = "";
    private String detailBest = "";
    /** When the texts were last built; negative until the first build. */
    private long builtAt = -1;
    private int hoverCell = -1;
    private String hoverText = "";

    public ActivityPage(ActivityLog log, LocalizationService lang, BooleanSupplier counting) {
        this.log = log;
        this.lang = lang;
        this.counting = counting;
    }

    /** Re-reads the days when the page opens. */
    public void open() {
        builtAt = -1;
        if (map != null) {
            map.refresh(true);
        }
    }

    /**
     * Draws the page in the box {@code x, y, width, height}; the pointer is at ({@code mouseX},
     * {@code mouseY}) in the same coordinates.
     */
    public void draw(MenuPaint paint, float x, float y, float width, float height, double mouseX, double mouseY,
                     float unit) {
        float u = Math.min(unit, height / HEIGHT_UNITS);
        float cell = 0.85f * u;
        float gap = 0.18f * u;
        float labels = 2.8f * u;
        float pad = 1.2f * u;
        int weeks = Math.clamp((int) ((width - 2 * pad - labels + gap) / (cell + gap)), MIN_WEEKS, MAX_WEEKS);
        if (map == null || map.weeks() != weeks) {
            map = new ActivityHeatmap(log, weeks);
            builtAt = -1;
        }
        long now = System.currentTimeMillis();
        map.refresh(now, false);
        if (ActivityHeatmap.due(builtAt, now, 1000)) {
            builtAt = now;
            rebuildTexts();
        }
        int text = paint.text();
        int muted = MenuPaint.alpha(text, 150);
        ActivityHeatmap.ramp(paint.control(), paint.accent(), colors);

        float gridX = x + pad + labels;
        float gridY = y + 2.4f * u;
        float step = cell + gap;
        for (int week = 0; week < weeks; week++) {
            int month = map.monthStartingAt(week);
            if (month != 0) {
                paint.text(0.9f * u, ActivityFormat.month(lang, month), gridX + week * step, gridY - 0.5f * u, muted);
            }
        }
        for (int row = 0; row < 7; row += 2) {
            paint.text(0.9f * u, ActivityFormat.weekday(lang, row + 1), x + pad, gridY + row * step + 0.8f * u, muted);
        }
        int selected = map.cellAt(mouseX, mouseY, gridX, gridY, cell, gap);
        map.draw(paint.graphics(), gridX, gridY, cell, gap, 0.2f * u, colors, selected, text);
        if (selected != hoverCell) {
            hoverCell = selected;
            hoverText = selected < 0 ? ""
                : ActivityFormat.date(lang, map.dayAt(selected)) + " - "
                + ActivityFormat.duration(lang, map.secondsAt(selected));
        }

        float lineY = gridY + map.height(cell, gap) + 1.6f * u;
        paint.text(u, hoverText, gridX, lineY, text);
        legend(paint, x + width - pad, lineY, u, cell, muted);
        tiles(paint, x + pad, lineY + 1.2f * u, width - 2 * pad, u, text, muted);
        float detailY = lineY + 1.2f * u + 4.4f * u + 1.4f * u;
        paint.text(0.9f * u, detailDays, x + pad, detailY, muted);
        if (!detailBest.isEmpty()) {
            paint.text(0.9f * u, detailBest, x + width - pad - paint.measure(0.9f * u, detailBest), detailY, muted);
        }
        String note = lang.get(counting.getAsBoolean() ? "activity.local" : "activity.off");
        paint.text(0.85f * u, note, x + width / 2 - paint.measure(0.85f * u, note) / 2, y + height - 0.6f * u,
            MenuPaint.alpha(text, 110));
    }

    private void rebuildTexts() {
        tileLabels[0] = lang.get("activity.today");
        tileLabels[1] = lang.get("activity.week");
        tileLabels[2] = lang.get("activity.streak");
        tileLabels[3] = lang.get("activity.total");
        tileValues[0] = ActivityFormat.duration(lang, map.todaySeconds());
        tileValues[1] = ActivityFormat.duration(lang, map.weekSeconds());
        tileValues[2] = ActivityFormat.days(lang, map.streak());
        tileValues[3] = ActivityFormat.duration(lang, map.totalSeconds());
        detailDays = lang.get("activity.active_days") + ": " + map.activeDays();
        int best = map.bestCell();
        LocalDate day = best < 0 ? null : map.dayAt(best);
        detailBest = day == null ? "" : lang.get("activity.best") + ": " + ActivityFormat.date(lang, day) + " - "
            + ActivityFormat.duration(lang, map.bestSeconds());
        hoverCell = -2;
    }

    private void legend(MenuPaint paint, float right, float lineY, float u, float cell, int muted) {
        float step = cell + 0.3f * u;
        String more = lang.get("activity.more");
        float moreX = right - paint.measure(0.9f * u, more);
        paint.text(0.9f * u, more, moreX, lineY, muted);
        float cellsX = moreX - 0.4f * u - ActivityHeatmap.LEVELS * step;
        for (int level = 0; level < ActivityHeatmap.LEVELS; level++) {
            paint.rect(cellsX + level * step, lineY - cell + 0.1f * u, cell, cell, 0.2f * u, colors[level]);
        }
        String less = lang.get("activity.less");
        paint.text(0.9f * u, less, cellsX - 0.4f * u - paint.measure(0.9f * u, less), lineY, muted);
    }

    private void tiles(MenuPaint paint, float x, float y, float width, float u, int text, int muted) {
        float gap = 0.7f * u;
        float tileWidth = (width - (TILES - 1) * gap) / TILES;
        float tileHeight = 4.4f * u;
        for (int tile = 0; tile < TILES; tile++) {
            float tileX = x + tile * (tileWidth + gap);
            paint.panel(tileX, y, tileWidth, tileHeight, 0.5f * u, paint.main());
            String value = tileValues[tile];
            float size = Fonts.fitSize(1.35f * u, paint.measure(1.35f * u, value), tileWidth - 1.2f * u);
            paint.text(size, value, tileX + tileWidth / 2 - paint.measure(size, value) / 2, y + 2.1f * u, text);
            paint.text(0.9f * u, tileLabels[tile], tileX + tileWidth / 2 - paint.measure(0.9f * u, tileLabels[tile]) / 2,
                y + 3.7f * u, muted);
        }
    }
}
