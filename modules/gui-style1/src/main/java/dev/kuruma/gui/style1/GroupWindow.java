package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Setting;
import java.util.ArrayList;
import java.util.List;

/**
 * The window of a settings group: its title and its settings, up to 200 units tall and scrolling
 * beyond that. Drag it by the top strip; right-click the strip to close it.
 */
final class GroupWindow implements MenuWindow {

    static final float WIDTH = 137;
    private static final float MAX_HEIGHT = 200;
    private static final float TITLE_SIZE = 15;

    final GroupSetting group;
    private final List<SettingRow> rows = new ArrayList<>();
    private final MenuHost host;
    private final Motion scale = Motion.decelerate(200, 1);
    private float x;
    private float y;
    private float height = 25;
    private float scroll;
    private float shownScroll;
    private boolean moving;
    private float grabX;
    private float grabY;

    GroupWindow(GroupSetting group, MenuHost host, float x, float y) {
        this.group = group;
        this.host = host;
        this.x = x;
        this.y = y;
        for (Setting<?> child : group.children()) {
            SettingRow row = SettingRows.create(child, host);
            if (row != null) {
                rows.add(row);
            }
        }
    }

    @Override
    public void render(Ui ui) {
        if (moving) {
            x = Math.clamp(ui.mouseX + grabX, 0, ui.screenWidth - WIDTH);
            y = Math.clamp(ui.mouseY + grabY, 0, ui.screenHeight - height);
        }
        float total = 0;
        for (SettingRow row : rows) {
            row.width = WIDTH;
            row.updateVisibility();
            row.alpha = 1;
            if (row.setting.isVisible()) {
                row.measure(ui);
                total += row.height;
            }
        }
        height = Math.min(total + 25, MAX_HEIGHT);
        boolean limited = height >= MAX_HEIGHT;
        scroll = Math.clamp(scroll, -Math.max(0, total - (height - 23)), 0);
        shownScroll += (scroll - shownScroll) * 0.1f;

        ui.pushScale(x + WIDTH / 2, y + height / 2, scale.value());
        ui.box(x, y, WIDTH, height, 4, 2, 1, Style1Colors.guiRect(1), Style1Colors.outline());
        ui.text(TITLE_SIZE, ui.lang.get(group.nameKey()), x + 9, y + 10, Style1Colors.text());
        if (limited) {
            ui.clip(x, y + 23, WIDTH, height - 28);
        }
        float offset = y + 19 + shownScroll;
        for (int i = rows.size() - 1; i >= 0; i--) {
            SettingRow row = rows.get(i);
            if (!row.setting.isVisible()) {
                continue;
            }
            // Rows are laid out from the top; the last one is drawn first so lists open over it.
            row.x = x;
            row.y = offset + heightAbove(i);
            row.render(ui);
        }
        if (limited) {
            ui.unclip();
        }
        ui.pop();
    }

    private float heightAbove(int index) {
        float sum = 0;
        for (int i = 0; i < index; i++) {
            if (rows.get(i).setting.isVisible()) {
                sum += rows.get(i).height;
            }
        }
        return sum;
    }

    @Override
    public boolean hovered(double mouseX, double mouseY) {
        if (Ui.inside(mouseX, mouseY, x, y, WIDTH, height)) {
            return true;
        }
        for (SettingRow row : rows) {
            if (row.setting.isVisible() && row.overlayHovered(mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String descriptionAt(double mouseX, double mouseY) {
        for (SettingRow row : rows) {
            if (row.setting.isVisible() && row.hovered(mouseX, mouseY)) {
                return row.setting.descriptionKey();
            }
        }
        return null;
    }

    @Override
    public boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (!hovered(mouseX, mouseY)) {
            return false;
        }
        if (Ui.inside(mouseX, mouseY, x, y, WIDTH, 19)) {
            if (button == 1) {
                host.toggleGroupWindow(group, mouseX, mouseY);
            } else if (button == 0) {
                moving = true;
                grabX = (float) (x - mouseX);
                grabY = (float) (y - mouseY);
            }
            return true;
        }
        for (SettingRow row : rows) {
            if (row.setting.isVisible() && row.overlayHovered(mouseX, mouseY) && row.click(ui, mouseX, mouseY, button)) {
                return true;
            }
        }
        for (SettingRow row : rows) {
            if (row.setting.isVisible() && row.hovered(mouseX, mouseY) && row.click(ui, mouseX, mouseY, button)) {
                return true;
            }
        }
        return true;
    }

    @Override
    public void release(double mouseX, double mouseY, int button) {
        moving = false;
        for (SettingRow row : rows) {
            row.release(mouseX, mouseY, button);
        }
    }

    @Override
    public boolean scroll(double mouseX, double mouseY, double amount) {
        if (!Ui.inside(mouseX, mouseY, x, y, WIDTH, height)) {
            return false;
        }
        if (height >= MAX_HEIGHT) {
            scroll += (float) amount * 20;
        }
        return true;
    }

    @Override
    public boolean key(int key, boolean control) {
        for (SettingRow row : rows) {
            if (row.key(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean type(int codePoint) {
        for (SettingRow row : rows) {
            if (row.type(codePoint)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void close() {
        scale.direction(false);
    }

    /** Whether the window is closing or closed. */
    boolean closing() {
        return !scale.forwards();
    }

    @Override
    public boolean closed() {
        return scale.finished(false);
    }
}
