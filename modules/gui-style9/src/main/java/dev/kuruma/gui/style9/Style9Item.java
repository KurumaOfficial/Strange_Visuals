package dev.kuruma.gui.style9;

import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.menu.MenuWidgetHost;

/**
 * One line of a style 9 panel under a feature: a setting, an option of a list or the feature's
 * key. Lines are 13 units high, the reference's row: the four of its "Plain" layout plus a line of
 * text; an unfolded control makes its line taller.
 *
 * <p>Every line knows the line it unfolds from ({@link #parent}); it shows when its setting applies,
 * every line above it shows and is unfolded, and every switch group above it is on.
 */
abstract class Style9Item {

    /** The reference's row: 4 plus the line of text. */
    static final float ROW = 13;
    /** Text sits this far below the top of its row: (row - line + 1) / 2. */
    static final float TEXT_TOP = 2.4f;
    /** A line unfolded from another is set in this much further. */
    static final float INDENT = 3;

    final Setting<?> setting;
    final MenuWidgetHost host;
    Style9Item parent;
    int depth;
    /** Hover lift, 0 to 1: the reference raises a hovered line's text by a unit over 65 ms. */
    float hover;

    Style9Item(Setting<?> setting, MenuWidgetHost host) {
        this.setting = setting;
        this.host = host;
    }

    /** Whether the line can unfold lines under it, and is unfolded. */
    boolean unfolded() {
        return false;
    }

    /** Whether the line shows. */
    boolean shown() {
        if (setting != null && !setting.isVisible()) {
            return false;
        }
        if (parent == null) {
            return true;
        }
        if (!parent.shown() || !parent.unfolded()) {
            return false;
        }
        return !(parent.setting instanceof GroupSetting group && group.hasToggle() && !group.value());
    }

    /** The height the line takes when shown. */
    float height() {
        return ROW;
    }

    /** Left edge of the line's text. */
    final float textX(float x) {
        return x + 4 + depth * INDENT;
    }

    /** Draws the line at ({@code x}, {@code y}) in a panel {@code width} wide. */
    abstract void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY);

    /** A press on the line; returns whether it took it. */
    boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
        return false;
    }

    /** The pointer moving with a button held, for sliders and pickers. */
    void drag(double mouseX, double mouseY, float x, float y, float width) {
    }

    void release() {
    }

    /** A key while the line listens; returns whether it took it. */
    boolean key(int key) {
        return false;
    }

    boolean type(int codePoint) {
        return false;
    }

    /** Whether the line waits for a key or text, so the menu's keys go to it. */
    boolean listening() {
        return false;
    }

    /** Stops listening without taking a key. */
    void stopListening() {
    }

    String name() {
        return setting == null ? "" : host.lang(setting.nameKey());
    }

    /** The text's top for a line at {@code y}, raised by the hover lift. */
    final float textY(float y) {
        return y + TEXT_TOP - hover;
    }

    /** Eases the hover lift toward whether the pointer is over the line. */
    final void hover(boolean over) {
        hover = host.ease(hover, over ? 1 : 0, 0.45f);
    }

    static boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }

    /** {@code text} cut with "..." to fit {@code room} units. */
    static String fit(Style9Paint paint, String text, float room) {
        if (paint.width(text) <= room) {
            return text;
        }
        int end = text.length();
        while (end > 0 && paint.width(text.substring(0, end) + "...") > room) {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, end) + "...";
    }
}
