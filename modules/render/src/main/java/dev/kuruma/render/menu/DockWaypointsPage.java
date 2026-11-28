package dev.kuruma.render.menu;

import dev.kuruma.api.client.LocalWaypoints;
import dev.kuruma.api.client.LocalWaypoints.Entry;
import dev.kuruma.api.client.LocalWaypoints.Result;
import dev.kuruma.api.client.LocalWaypoints.Scope;
import dev.kuruma.api.client.WaypointIcon;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.WaypointMarks;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.IntPredicate;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;

/**
 * The dock's waypoint list and editor. GPS owns the points and their visibility in the world. The
 * editor picks a point's symbol from the shared set or none; a new point starts with the house, as
 * the source's editor does.
 */
final class DockWaypointsPage {

    private static final float LIST_WIDTH = 115.5f;
    private static final float GAP = 5;
    private static final float ENTRY_HEIGHT = 23;
    private static final float STEP = ENTRY_HEIGHT + 4;
    private static final float LIST_TOP = 24;
    private static final float LABEL = 7;
    private static final float BUTTON = 18;
    private static final float ICONS_TOP = 122;
    private static final float ICON_GAP = 3;
    private static final float ICON_GLYPH = 9;
    private static final float ICON_BUTTON = 16;
    private static final float ACTIONS_TOP = 144;
    private static final float EDITOR_HEIGHT = 184;
    private static final WaypointIcon[] ICONS = WaypointIcon.values();
    private static final IntPredicate NUMBER = character -> "0123456789.+-Ee".indexOf(character) >= 0;

    private final GuiThemeContext context;
    private final MenuWidgetHost host;
    private final LocalWaypoints waypoints;
    private final Input name = new Input(character -> !Character.isWhitespace(character), 48);
    private final Input x = new Input(NUMBER, 32);
    private final Input y = new Input(NUMBER, 32);
    private final Input z = new Input(NUMBER, 32);
    private final Input color = new Input(character -> "#0123456789abcdefABCDEF".indexOf(character) >= 0, 7);
    private final List<Input> inputs = List.of(name, x, y, z, color);
    private Scope scope;
    private List<Entry> entries = List.of();
    private List<String> labels = List.of();
    private Entry selected;
    private Input focused;
    private Vec3 originalPosition;
    private boolean creating;
    private boolean visible;
    private WaypointIcon icon;
    private float iconsLeft;
    private float iconSize;
    private float scroll;
    private String status;

    DockWaypointsPage(GuiThemeContext context, MenuWidgetHost host) {
        this.context = context;
        this.host = host;
        this.waypoints = context.services().get(LocalWaypoints.class).orElse(null);
    }

    void refresh() {
        Scope active = waypoints == null ? null : waypoints.scope();
        if (!Objects.equals(active, scope)) {
            scope = active;
            scroll = 0;
            clearForm();
        }
        List<Entry> current = scope == null ? List.of() : waypoints.entries(scope);
        if (current != entries) {
            entries = current;
            labels = entries.stream().map(point -> coordinate(point.position().x) + "  "
                + coordinate(point.position().y) + "  " + coordinate(point.position().z)).toList();
            if (selected != null && !entries.contains(selected)) {
                clearForm();
                status = "waypoints.changed";
            }
        }
    }

    private void clearForm() {
        stopTyping();
        selected = null;
        creating = false;
        status = null;
    }

    private void open(Entry entry) {
        stopTyping();
        selected = entry;
        creating = entry == null;
        status = null;
        var player = context.client().player;
        if (creating && player == null) {
            clearForm();
            return;
        }
        Vec3 position = creating ? player.position() : selected.position();
        originalPosition = position;
        name.edit.text(creating ? "" : selected.name());
        x.loadCoordinate(position.x);
        y.loadCoordinate(position.y);
        z.loadCoordinate(position.z);
        color.edit.text(creating || selected.color() == null ? ""
            : String.format(Locale.ROOT, "#%06X", selected.color() & 0xFFFFFF));
        visible = creating || selected.visible();
        icon = creating ? WaypointIcon.HOME : selected.icon();
        if (creating) {
            focused = name;
            name.edit.focus(true);
        }
    }

    void draw(MenuPaint paint, float left, float top, float width, float height, double mx, double my) {
        if (scope == null) {
            centered(paint, host.widgetText(waypoints == null ? "waypoints.unavailable" : "waypoints.no_world"),
                left, top + height / 2, width);
            return;
        }
        float formX = left + LIST_WIDTH + GAP;
        float formWidth = width - LIST_WIDTH - GAP;
        drawList(paint, left, top, height, mx, my);
        if (selected == null && !creating) {
            centered(paint, host.widgetText(status != null ? status : entries.isEmpty() ? "waypoints.empty" : "waypoints.choose"),
                formX, top + height / 2, formWidth);
            return;
        }
        drawEditor(paint, formX, top, formWidth, mx, my);
    }

    private void drawList(MenuPaint paint, float left, float top, float height, double mx, double my) {
        DockRows.middleMedium(paint, LABEL, host.widgetText("waypoints.saved"), left + 5, top + BUTTON / 2, paint.text());
        float addX = left + LIST_WIDTH - BUTTON;
        button(paint, host.widgetText("waypoints.add"), addX, top, BUTTON, mx, my);
        float listTop = top + LIST_TOP;
        float listHeight = height - LIST_TOP;
        scroll = Math.clamp(scroll, 0, maxScroll(height));
        int first = Math.max(0, (int) Math.ceil(scroll / STEP));
        for (int index = first; index < entries.size(); index++) {
            float rowY = listTop + index * STEP - scroll;
            if (rowY + ENTRY_HEIGHT > listTop + listHeight) {
                break;
            }
            Entry point = entries.get(index);
            boolean over = Row.inside(mx, my, left, rowY, LIST_WIDTH - 4, ENTRY_HEIGHT);
            int shade = point.equals(selected) ? MenuPaint.alpha(paint.accent(), 70)
                : over ? paint.control() : paint.bg();
            paint.rect(left, rowY, LIST_WIDTH - 4, ENTRY_HEIGHT, 4, shade);
            int pointColor = point.color() == null ? paint.accent() : point.color();
            int mark = point.visible() ? pointColor : MenuPaint.alpha(pointColor, 96);
            if (point.icon() == null) {
                paint.rect(left + 6, rowY + 8, 6, 6, 3, mark);
            } else {
                glyph(paint, point.icon(), left + 9, rowY + 11, mark);
            }
            int titleColor = point.visible() ? paint.text() : MenuPaint.alpha(paint.text(), 140);
            DockRows.middleMedium(paint, LABEL, DockRows.fit(paint, LABEL, point.name(), LIST_WIDTH - 24, true),
                left + 17, rowY + 7, titleColor);
            DockRows.middle(paint, 5.5f, DockRows.fit(paint, 5.5f, labels.get(index), LIST_WIDTH - 24),
                left + 17, rowY + 17, MenuPaint.alpha(paint.text(), 155));
        }
        float maximum = maxScroll(height);
        if (maximum > 0) {
            float thumb = Math.max(12, listHeight * listHeight / (maximum + listHeight));
            float thumbY = listTop + (listHeight - thumb) * (scroll / maximum);
            paint.rect(left + LIST_WIDTH - 2, thumbY, 2, thumb, 1, MenuPaint.alpha(paint.text(), 110));
        }
    }

    private void drawEditor(MenuPaint paint, float left, float top, float width, double mx, double my) {
        paint.panel(left, top, width, EDITOR_HEIGHT, 6, paint.bg());
        float inset = left + 10;
        float editWidth = width - 20;
        DockRows.middleMedium(paint, 8, host.widgetText(creating ? "waypoints.new" : "waypoints.edit"),
            inset, top + 12, paint.text());
        name.draw(paint, host.widgetText("waypoints.name"), inset, top + 23, editWidth);
        float coordinateWidth = (editWidth - 10) / 3;
        x.draw(paint, "X", inset, top + 56, coordinateWidth);
        y.draw(paint, "Y", inset + coordinateWidth + 5, top + 56, coordinateWidth);
        z.draw(paint, "Z", inset + 2 * (coordinateWidth + 5), top + 56, coordinateWidth);
        color.draw(paint, host.widgetText("waypoints.color"), inset, top + 89, coordinateWidth + 15);
        button(paint, host.widgetText(visible ? "waypoints.shown" : "waypoints.hidden"), inset + coordinateWidth + 24, top + 100,
            editWidth - coordinateWidth - 24, mx, my);
        drawIcons(paint, inset, top, editWidth, mx, my);
        button(paint, host.widgetText("waypoints.save"), inset, top + ACTIONS_TOP, 54, mx, my);
        button(paint, host.widgetText(creating ? "waypoints.cancel" : "waypoints.remove"), inset + 60, top + ACTIONS_TOP,
            56, mx, my);
        if (status != null) {
            DockRows.middle(paint, LABEL, DockRows.fit(paint, LABEL, host.widgetText(status), editWidth),
                inset, top + ACTIONS_TOP + 29, MenuPaint.alpha(paint.text(), 185));
        }
    }

    /** The symbol row after its label: none first, then the shared set; the chosen one on the accent. */
    private void drawIcons(MenuPaint paint, float inset, float top, float editWidth, double mx, double my) {
        String label = host.widgetText("waypoints.icon");
        float middle = top + ICONS_TOP + ICON_BUTTON / 2;
        DockRows.middle(paint, LABEL, label, inset, middle, MenuPaint.alpha(paint.text(), 185));
        iconsLeft = inset + paint.regularMeasure(LABEL, label) + 6;
        iconSize = Math.min(ICON_BUTTON, (inset + editWidth - iconsLeft - ICONS.length * ICON_GAP) / (ICONS.length + 1));
        float rowY = middle - iconSize / 2;
        for (int index = 0; index <= ICONS.length; index++) {
            float x = iconsLeft + index * (iconSize + ICON_GAP);
            WaypointIcon choice = index == 0 ? null : ICONS[index - 1];
            boolean over = Row.inside(mx, my, x, rowY, iconSize, iconSize);
            int shade = choice == icon ? MenuPaint.alpha(paint.accent(), 110) : over ? MenuPaint.alpha(paint.accent(), 60)
                : paint.control();
            paint.rect(x, rowY, iconSize, iconSize, 3, shade);
            if (choice == null) {
                paint.rect(x + iconSize / 2 - 1.5f, rowY + iconSize / 2 - 1.5f, 3, 3, 1.5f, paint.text());
            } else {
                glyph(paint, choice, x + iconSize / 2, rowY + iconSize / 2, paint.text());
            }
        }
    }

    /** A symbol of the shared set centred on ({@code centreX}, {@code middle}). */
    private static void glyph(MenuPaint paint, WaypointIcon choice, float centreX, float middle, int color) {
        String glyph = WaypointMarks.glyph(choice);
        Draw.text(paint.graphics(), FontFamily.STYLE6_ICONS, ICON_GLYPH, glyph,
            centreX - Fonts.width(FontFamily.STYLE6_ICONS, ICON_GLYPH, glyph) / 2,
            middle - Fonts.lineHeight(FontFamily.STYLE6_ICONS, ICON_GLYPH) / 2, color);
    }

    private static void centered(MenuPaint paint, String text, float left, float middle, float width) {
        String fitted = DockRows.fit(paint, LABEL, text, width - 12);
        DockRows.middle(paint, LABEL, fitted, left + (width - paint.regularMeasure(LABEL, fitted)) / 2,
            middle, MenuPaint.alpha(paint.text(), 175));
    }

    private static void button(MenuPaint paint, String text, float x, float y, float width, double mx, double my) {
        boolean over = Row.inside(mx, my, x, y, width, BUTTON);
        paint.rect(x, y, width, BUTTON, 4, over ? MenuPaint.alpha(paint.accent(), 87) : paint.control());
        centered(paint, text, x, y + BUTTON / 2, width);
    }

    void click(float left, float top, float width, float height, double mx, double my, int button) {
        if (scope == null || button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return;
        }
        stopTyping();
        if (Row.inside(mx, my, left + LIST_WIDTH - BUTTON, top, BUTTON, BUTTON)) {
            open(null);
            return;
        }
        float listTop = top + LIST_TOP;
        if (Row.inside(mx, my, left, listTop, LIST_WIDTH - 4, height - LIST_TOP)) {
            int index = (int) ((my - listTop + scroll) / STEP);
            float rowY = listTop + index * STEP - scroll;
            if (index < entries.size() && rowY >= listTop && rowY + ENTRY_HEIGHT <= top + height
                && my < rowY + ENTRY_HEIGHT) {
                open(entries.get(index));
            }
            return;
        }
        if (selected == null && !creating) {
            return;
        }
        for (Input input : inputs) {
            if (input.press(mx, my)) {
                focused = input;
                return;
            }
        }
        float inset = left + LIST_WIDTH + GAP + 10;
        float editWidth = width - LIST_WIDTH - GAP - 20;
        float coordinateWidth = (editWidth - 10) / 3;
        float iconsY = top + ICONS_TOP + ICON_BUTTON / 2 - iconSize / 2;
        for (int index = 0; index <= ICONS.length; index++) {
            if (Row.inside(mx, my, iconsLeft + index * (iconSize + ICON_GAP), iconsY, iconSize, iconSize)) {
                icon = index == 0 ? null : ICONS[index - 1];
                return;
            }
        }
        if (Row.inside(mx, my, inset, top + ACTIONS_TOP, 54, BUTTON)) {
            save();
        } else if (Row.inside(mx, my, inset + 60, top + ACTIONS_TOP, 56, BUTTON)) {
            if (!creating && !waypoints.remove(scope, selected)) {
                refresh();
                status = "waypoints.changed";
                return;
            }
            clearForm();
            refresh();
        } else if (Row.inside(mx, my, inset + coordinateWidth + 24, top + 100,
            editWidth - coordinateWidth - 24, BUTTON)) {
            visible = !visible;
        }
    }

    private void save() {
        if (scope == null || selected == null && !creating) {
            return;
        }
        try {
            var position = new Vec3(x.coordinateValue(originalPosition.x), y.coordinateValue(originalPosition.y),
                z.coordinateValue(originalPosition.z));
            String hex = color.edit.text();
            if (!hex.isEmpty() && !hex.matches("#[0-9a-fA-F]{6}")) {
                status = "waypoints.invalid_color";
                return;
            }
            Integer tint = hex.isEmpty() ? null : 0xFF000000 | Integer.parseInt(hex.substring(1), 16);
            var updated = new Entry(name.edit.text(), position, tint, visible, icon);
            Result result = waypoints.save(scope, selected, updated);
            if (result == Result.SAVED) {
                open(updated);
                refresh();
                status = "waypoints.done";
            } else {
                status = switch (result) {
                    case DUPLICATE -> "waypoints.duplicate";
                    case INVALID -> "waypoints.invalid";
                    case MISSING, UNAVAILABLE -> "waypoints.changed";
                    case SAVED -> throw new IllegalStateException("Point already saved");
                };
            }
        } catch (NumberFormatException invalid) {
            status = "waypoints.invalid_coordinates";
        }
    }

    boolean key(KeyEvent event) {
        if (focused == null) {
            return false;
        }
        int key = event.key();
        if (key == GLFW.GLFW_KEY_TAB) {
            int offset = event.hasShiftDown() ? -1 : 1;
            int index = Math.floorMod(inputs.indexOf(focused) + offset, inputs.size());
            stopTyping();
            focused = inputs.get(index);
            focused.edit.focus(true);
            return true;
        }
        if (NamesPage.enterKey(key)) {
            stopTyping();
            save();
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            stopTyping();
            return true;
        }
        return focused.edit.key(key, event.hasShiftDown(), event.hasControlDown(), DockRows.CLIPBOARD);
    }

    boolean type(int codePoint) {
        return focused != null && focused.edit.type(codePoint);
    }

    void stopTyping() {
        if (focused != null) {
            focused.edit.focus(false);
            focused = null;
        }
    }

    void scroll(float left, float top, float height, double mx, double my, double amount) {
        if (Row.inside(mx, my, left, top + LIST_TOP, LIST_WIDTH, height - LIST_TOP)) {
            scroll = Math.clamp(scroll - (float) amount * STEP, 0, maxScroll(height));
        }
    }

    private float maxScroll(float height) {
        return Math.max(0, (entries.size() - 1) * STEP + ENTRY_HEIGHT - (height - LIST_TOP));
    }

    private static String coordinate(double value) {
        if (Math.abs(value) >= 100_000_000) {
            return String.format(Locale.ROOT, "%.2e", value);
        }
        String formatted = String.format(Locale.ROOT, "%.2f", value);
        return formatted.endsWith(".00") ? formatted.substring(0, formatted.length() - 3) : formatted;
    }

    private static final class Input {
        private static final float HEIGHT = 16;
        private final TextEdit edit;
        private final DockRows.EditMarks marks = new DockRows.EditMarks();
        private final DockRows.Caret caret = new DockRows.Caret();
        private float left;
        private float top;
        private float width;
        private float shift;
        private String loadedCoordinate;

        Input(IntPredicate allowed, int maxLength) {
            edit = new TextEdit(allowed, maxLength);
        }

        void loadCoordinate(double value) {
            loadedCoordinate = coordinate(value);
            edit.text(loadedCoordinate);
        }

        double coordinateValue(double original) {
            String edited = edit.text();
            return edited.equals(loadedCoordinate) ? original : Double.parseDouble(edited);
        }

        void draw(MenuPaint paint, String label, float x, float y, float w) {
            left = x;
            top = y + 11;
            width = w;
            DockRows.middle(paint, LABEL, label, x, y + 4, MenuPaint.alpha(paint.text(), 185));
            paint.rect(left, top, width, HEIGHT, 4, paint.control());
            marks.update(paint, LABEL, edit, false);
            float start = left + 4;
            shift = edit.typing() ? marks.shift(width - 8) : 0;
            paint.graphics().enableScissor((int) start, (int) top, (int) (left + width - 3), (int) (top + HEIGHT));
            if (edit.hasSelection()) {
                paint.rect(start + marks.startX - shift, top + 3, marks.endX - marks.startX, HEIGHT - 6, 1,
                    MenuPaint.alpha(paint.accent(), 100));
            }
            DockRows.middle(paint, LABEL, edit.text(), start - shift, top + HEIGHT / 2, paint.text());
            float blink = caret.update(edit);
            if (edit.typing() && blink > 0) {
                paint.rect(start + marks.caretX - shift, top + 3, 0.7f, HEIGHT - 6, 0,
                    MenuPaint.alpha(paint.text(), Math.round(255 * blink)));
            }
            paint.graphics().disableScissor();
        }

        boolean press(double x, double y) {
            if (!Row.inside(x, y, left, top, width, HEIGHT)) {
                return false;
            }
            edit.pressAt(marks.indexAt((float) x - left - 4 + shift));
            return true;
        }
    }
}
