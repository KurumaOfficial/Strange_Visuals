package dev.kuruma.gui.strange.beta;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.Row;
import dev.kuruma.render.menu.SettingRows;
import java.util.ArrayList;
import java.util.List;

/** The selected feature's settings and the scroll position of their pane. */
final class BetaSettings {

    private static final int SECOND_COLUMN = 112;
    private static final int TOP_INSET = 2;
    private final MenuWidgetHost host;
    private final Panel bounds;
    private final List<Row> left = new ArrayList<>();
    private final List<Row> right = new ArrayList<>();
    private Feature feature;
    private float scroll;

    BetaSettings(MenuWidgetHost host, Panel bounds) {
        this.host = host;
        this.bounds = bounds;
    }

    void select(Feature selected) {
        if (selected == feature) {
            return;
        }
        release();
        left.clear();
        right.clear();
        feature = selected;
        scroll = 0;
        if (selected != null) {
            boolean first = true;
            for (Row row : SettingRows.of(selected.settingList(), host)) {
                (first ? left : right).add(row);
                first = !first;
            }
        }
    }

    void draw(BetaPaint paint, double mouseX, double mouseY) {
        clampScroll();
        bounds.clip(paint.graphics());
        drawColumn(paint, left, bounds.x(), mouseX, mouseY);
        drawColumn(paint, right, bounds.x() + SECOND_COLUMN, mouseX, mouseY);
        paint.graphics().disableScissor();
    }

    private void drawColumn(BetaPaint paint, List<Row> rows, float x, double mouseX, double mouseY) {
        float y = bounds.y() + TOP_INSET - scroll;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (row.shown()) {
                float step = row.step();
                if (y + step > bounds.y() && y < bounds.bottom()) {
                    row.draw(paint, x, y, mouseX, mouseY);
                }
                y += step;
            }
        }
    }

    void click(double mouseX, double mouseY, int button) {
        if (bounds.contains(mouseX, mouseY)) {
            clickColumn(left, bounds.x(), mouseX, mouseY, button);
            clickColumn(right, bounds.x() + SECOND_COLUMN, mouseX, mouseY, button);
        }
    }

    private void clickColumn(List<Row> rows, float x, double mouseX, double mouseY, int button) {
        float y = bounds.y() + TOP_INSET - scroll;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (row.shown()) {
                float step = row.step();
                row.click(mouseX, mouseY, x, y, button);
                y += step;
            }
        }
    }

    boolean scroll(double amount) {
        scroll -= (float) amount * 22;
        clampScroll();
        return true;
    }

    private void clampScroll() {
        float height = Math.max(height(left), height(right));
        scroll = Math.clamp(scroll, 0, Math.max(0, height + TOP_INSET - bounds.height()));
    }

    private static float height(List<Row> rows) {
        float height = 0;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (row.shown()) {
                height += row.step();
            }
        }
        return height;
    }

    boolean key(int key) {
        return key(left, key) || key(right, key);
    }

    private static boolean key(List<Row> rows, int key) {
        for (Row row : rows) {
            if (row.shown() && row.listening() && row.key(key)) {
                return true;
            }
        }
        return false;
    }

    boolean type(int codePoint) {
        return type(left, codePoint) || type(right, codePoint);
    }

    private static boolean type(List<Row> rows, int codePoint) {
        for (Row row : rows) {
            if (row.shown() && row.listening() && row.type(codePoint)) {
                return true;
            }
        }
        return false;
    }

    void release() {
        left.forEach(Row::release);
        right.forEach(Row::release);
    }
}
