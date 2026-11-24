package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import java.util.List;

/**
 * One setting of a feature card: its name on the left, its control on the right.
 *
 * <p>A row fades and folds when its setting becomes hidden. Its height follows the wrapped name,
 * so a long name takes more lines instead of running under the control. The wrapped lines are
 * kept until the name or the room for it changes, so a steady frame does not allocate.
 */
abstract class SettingRow {

    static final GuiTexture RESET = GuiTexture.classpath("/assets/kuruma/textures/gui/reset.png");
    /** Font size of setting names, in the reference's units. */
    static final float NAME_SIZE = 14;
    private static final float RESET_SIZE = 8;
    private static final float RESET_X = 8;
    private static final float RESET_Y = 6.5f;
    private static final float RESET_TEXT_OFFSET = RESET_SIZE + 2;

    final Setting<?> setting;
    final MenuHost host;
    final Motion visibility = Motion.decelerate(350, 1);
    float x;
    float y;
    float width;
    float height;
    /** Visibility this frame, 0..1; multiplies the row's text alpha. */
    float alpha = 1;

    private String wrappedName;
    private SurfaceLook wrappedLook;
    private float wrappedWidth = -1;
    private List<String> lines = List.of();

    SettingRow(Setting<?> setting, MenuHost host) {
        this.setting = setting;
        this.host = host;
        if (!setting.isVisible()) {
            visibility.direction(false);
        }
    }

    final void updateVisibility() {
        visibility.direction(setting.isVisible());
        alpha = visibility.value();
    }

    /** Whether the row is folded away entirely. */
    final boolean folded() {
        return visibility.value() <= 0.01f;
    }

    /** Height the row takes now, including its fold. */
    final float foldedHeight() {
        return height * visibility.value();
    }

    /** Lays the row out for this frame: wraps the name and sets {@link #height}. */
    abstract void measure(Ui ui);

    abstract void render(Ui ui);

    /** @return whether the click was used */
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        return false;
    }

    void release(double mouseX, double mouseY, int button) {
    }

    /** @return whether the key was used */
    boolean key(int key) {
        return false;
    }

    /** @return whether the typed character was used */
    boolean type(int codePoint) {
        return false;
    }

    /** Whether the pointer is over a part of the row that reacts to it. */
    abstract boolean hovered(double mouseX, double mouseY);

    /** A dropdown or other part that spills below the row's height, or {@code null}. */
    boolean overlayHovered(double mouseX, double mouseY) {
        return false;
    }

    /** Room the name leaves free on the right, in GUI units. */
    final float textOffset() {
        return setting.isDefault() ? 0 : RESET_TEXT_OFFSET;
    }

    /**
     * Wraps the name into {@code width - controlRoom} and returns the row height the reference
     * gives a name of that many lines: {@code base}, plus half of whatever the lines are taller
     * than one 14-unit line.
     */
    final float nameHeight(Ui ui, float controlRoom, float base) {
        String name = ui.lang.get(setting.nameKey());
        float room = width - controlRoom - textOffset();
        SurfaceLook look = Style1Colors.look();
        if (!name.equals(wrappedName) || room != wrappedWidth || look != wrappedLook) {
            wrappedName = name;
            wrappedWidth = room;
            wrappedLook = look;
            lines = TextWrap.wrap(name, room, text -> Ui.width(NAME_SIZE, text));
        }
        float textHeight = lines.size() * Ui.cell(NAME_SIZE);
        return (int) (base + Math.max(0, (textHeight - 14) / 2));
    }

    /** The reset icon when the setting differs from its default, then the wrapped name. */
    final void drawName(Ui ui) {
        if (!setting.isDefault()) {
            ui.sprite(RESET, x + RESET_X, y + RESET_Y, RESET_SIZE, RESET_SIZE, Style1Colors.text(alpha));
        }
        float lineY = y + 9;
        float step = (Ui.cell(NAME_SIZE) - 2) / 2;
        int color = Style1Colors.text(alpha);
        for (int i = 0; i < lines.size(); i++) {
            ui.text(NAME_SIZE, lines.get(i), x + 9 + textOffset(), lineY, color);
            lineY += step;
        }
    }

    /** Resets the setting when the click is on the reset icon. */
    final boolean clickReset(double mouseX, double mouseY, int button) {
        if (button == 0 && !setting.isDefault()
            && Ui.inside(mouseX, mouseY, x + RESET_X, y + RESET_Y, RESET_SIZE, RESET_SIZE)) {
            setting.reset();
            return true;
        }
        return false;
    }
}
