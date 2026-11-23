package dev.kuruma.render.menu;

import dev.kuruma.api.setting.Setting;
import java.util.Optional;

/**
 * One setting in a feature's settings, as the reference lays them out: rows 16 units high with
 * 4 between, in two columns 102 wide; the name on the left, the control on the right. Opened
 * controls (lists, the colour picker) make their row taller.
 */
public abstract class Row {

    static final float HEIGHT = 16;
    static final float GAP = 4;
    static final float TEXT = 5;
    /** The longest a value shows before it is cut, as the reference: 8 characters and "...". */
    static final int VALUE_CHARS = 8;

    final Setting<?> setting;
    final MenuWidgetHost screen;

    Row(Setting<?> setting, MenuWidgetHost screen) {
        this.setting = setting;
        this.screen = screen;
    }

    /** Whether the row shows: its setting and every group above it are visible (and on, for toggle groups). */
    public boolean shown() {
        if (!setting.isVisible()) {
            return false;
        }
        Optional<dev.kuruma.api.setting.GroupSetting> group = setting.group();
        while (group.isPresent()) {
            dev.kuruma.api.setting.GroupSetting parent = group.get();
            if (!parent.isVisible() || parent.hasToggle() && !parent.value()) {
                return false;
            }
            group = parent.group();
        }
        return true;
    }

    /** Extra height of an opened control. */
    float extra() {
        return 0;
    }

    /** The vertical step this row takes. */
    public final float step() {
        return HEIGHT + GAP + extra();
    }

    public abstract void draw(MenuPaint paint, float x, float y, double mouseX, double mouseY);

    /** A press anywhere in the menu while the row is at ({@code x}, {@code y}). */
    public void click(double mouseX, double mouseY, float x, float y, int button) {
    }

    public void release() {
    }

    /** A key while the row is listening; returns whether it took it. */
    public boolean key(int key) {
        return false;
    }

    public boolean type(int codePoint) {
        return false;
    }

    /** Whether the row waits for a key or text (a bind or a text field), so menu keys go to it. */
    public boolean listening() {
        return false;
    }

    String name() {
        return screen.lang(setting.nameKey());
    }

    /** The name, cut so it does not run under the control at {@code room} units. */
    String fittedName(MenuPaint paint, float room) {
        String name = name();
        if (paint.measure(TEXT, name) <= room) {
            return name;
        }
        while (name.length() > 1 && paint.measure(TEXT, name + "...") > room) {
            name = name.substring(0, name.length() - 1);
        }
        return name + "...";
    }

    static String cut(String value, int chars) {
        return value.length() > chars ? value.substring(0, chars) + "..." : value;
    }

    public static boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }
}
