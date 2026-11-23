package dev.kuruma.gui.system;

import dev.kuruma.render.GuiTexture;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The friends or the configs page, as the reference's: names in cards of 286 by 40, three to a row
 * with 11 between, each with its buttons at the right; a name is added from the field beside the
 * search (Enter or the plus), the search filters the cards. A page may complete the typed name
 * (Tab; the rest shows in grey), let a name be renamed in place (right click; Enter keeps,
 * Escape drops) and keep some names from removal.
 */
abstract class NamesPage {

    static final float CARD_WIDTH = 286;
    static final float CARD_HEIGHT = 40;
    static final float GAP = 11;
    private static final GuiTexture ADD = Ui.icon("add");

    final SystemScreen screen;
    final Field field;
    private final Map<String, Motion.Press> presses = new HashMap<>();
    private final Motion.Press addPress = new Motion.Press(1.08f, 0.95f);
    private final Motion.Smooth scroll = new Motion.Smooth();
    private float range;
    private final Field rename;
    private String renaming;

    NamesPage(SystemScreen screen, Field field) {
        this.screen = screen;
        this.field = field;
        this.rename = new Field(codePoint -> true, 32);
    }

    /** The names shown: those holding the search's text. */
    private List<String> shown() {
        String query = screen.query().toLowerCase(java.util.Locale.ROOT);
        if (query.isEmpty()) {
            return names();
        }
        List<String> shown = new java.util.ArrayList<>();
        for (String name : names()) {
            if (name.toLowerCase(java.util.Locale.ROOT).contains(query)) {
                shown.add(name);
            }
        }
        return shown;
    }

    /** The whole name the typed text completes to, or {@code null}. */
    String completion() {
        return null;
    }

    /** Whether a right click renames; the new name is given to {@link #rename}. */
    boolean renamable() {
        return false;
    }

    void rename(String from, String to) {
    }

    /** Del while typing in the field. */
    void deleteTyped() {
    }

    abstract List<String> names();

    abstract String placeholder();

    abstract String empty();

    /** Adds what was typed; returns whether it was taken. */
    abstract boolean add(String name);

    /** The icons of a card's buttons, right to left. */
    abstract List<GuiTexture> buttons(String name);

    abstract void pressButton(String name, int index);

    /** A grey note after the name, or {@code null}. */
    String note(String name) {
        return null;
    }

    // --- drawing ---------------------------------------------------------------------------------

    /** The field beside the search: 384 by 30 at (600, 15), with an add button at its right. */
    void drawField(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
        float x = 600;
        float y = 15;
        ui.panel(x, y, 384, 30, 8, alpha);
        ui.clip(x + 7, y, 384 - 40, 30);
        field.draw(ui, 16, x + 10, Ui.centered(16, y + 15), 384 - 50, placeholder(), alpha);
        String completion = field.typing ? completion() : null;
        if (completion != null && completion.length() > field.text.length()) {
            String rest = completion.substring(field.text.length());
            ui.text(16, rest, x + 10 + ui.width(16, field.text), Ui.centered(16, y + 15),
                Ui.GREY, alpha);
        }
        ui.unclip();
        float bx = x + 384 - 20 - 5;
        float by = y + 5;
        addPress.hover(Card.inside(mouseX, mouseY, bx, by, 20, 20));
        float scale = addPress.update(seconds);
        ui.push();
        ui.scaleAbout(bx + 10, by + 10, scale);
        ui.panel(bx, by, 20, 20, 4, alpha);
        ui.icon(ADD, bx + 3, by + 3, 14, Ui.WHITE, alpha);
        ui.pop();
    }

    void draw(Ui ui, float left, float top, float width, float height, float mouseX, float mouseY, float seconds,
        float alpha) {
        List<String> names = shown();
        if (names.isEmpty()) {
            String text = names().isEmpty() ? empty() : screen.lang("gui.system.search.empty");
            ui.text(15, text, left + (width - ui.width(15, text)) / 2, Ui.centered(15, top + height / 2),
                Ui.WHITE, alpha * 0.5f);
            return;
        }
        int rows = (names.size() + 2) / 3;
        range = Math.max(0, rows * CARD_HEIGHT + (rows - 1) * GAP - height);
        scroll.target(Math.max(0, Math.min(range, scroll.target())));
        float offset = scroll.update(seconds);
        ui.clip(left, top - 7.7f, width, height + 7.7f);
        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i);
            float cx = left + (i % 3) * (CARD_WIDTH + GAP);
            float cy = top + (i / 3) * (CARD_HEIGHT + GAP) - offset;
            if (cy > top + height || cy + CARD_HEIGHT < top - 8) {
                continue;
            }
            ui.panel(cx, cy, CARD_WIDTH, CARD_HEIGHT, 8, alpha);
            if (name.equals(renaming)) {
                ui.clip(cx + 8, cy, 200, CARD_HEIGHT);
                rename.draw(ui, 16, cx + 10, cy + 11, 190, "", alpha);
                ui.unclip();
            } else {
                ui.text(16, name, cx + 10, cy + 11, Ui.WHITE, alpha);
            }
            String note = name.equals(renaming) ? null : note(name);
            if (note != null) {
                ui.text(13, note, cx + 10 + ui.width(16, name) + 8, cy + 13.5f, Ui.GREY, alpha);
            }
            List<GuiTexture> icons = buttons(name);
            for (int b = 0; b < icons.size(); b++) {
                float bx = cx + 251 - b * 35;
                float by = cy + 5;
                Motion.Press press = presses.computeIfAbsent(name + '\u0000' + b, key -> new Motion.Press(1.08f, 0.95f));
                press.hover(Card.inside(mouseX, mouseY, bx, by, 30, 30));
                float scale = press.update(seconds);
                ui.push();
                ui.scaleAbout(bx + 15, by + 15, scale);
                ui.panel(bx, by, 30, 30, 8, alpha);
                ui.icon(icons.get(b), bx + 7, by + 7, 16, Ui.WHITE, alpha);
                ui.pop();
            }
        }
        ui.unclip();
    }

    // --- input -----------------------------------------------------------------------------------

    boolean press(float mouseX, float mouseY, int button, float left, float top) {
        if (Card.inside(mouseX, mouseY, 600 + 384 - 25, 20, 20, 20) && button == 0) {
            addPress.press(true);
            submit();
            return true;
        }
        if (Card.inside(mouseX, mouseY, 600, 15, 384, 30)) {
            field.typing = true;
            return true;
        }
        field.typing = false;
        commitRename();
        List<String> names = shown();
        float offset = scroll.value();
        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i);
            float cx = left + (i % 3) * (CARD_WIDTH + GAP);
            float cy = top + (i / 3) * (CARD_HEIGHT + GAP) - offset;
            int count = buttons(name).size();
            for (int b = 0; b < count; b++) {
                float bx = cx + 251 - b * 35;
                if (button == 0 && Card.inside(mouseX, mouseY, bx, cy + 5, 30, 30)) {
                    Motion.Press press = presses.get(name + '\u0000' + b);
                    if (press != null) {
                        press.press(true);
                    }
                    pressButton(name, b);
                    return true;
                }
            }
            if (Card.inside(mouseX, mouseY, cx, cy, CARD_WIDTH, CARD_HEIGHT)) {
                if (button == 1 && renamable()) {
                    renaming = name;
                    rename.text = name;
                    rename.typing = true;
                } else if (button == 0) {
                    pressCard(name);
                }
                return true;
            }
        }
        return false;
    }

    /** A click on a card itself. */
    void pressCard(String name) {
    }

    private void commitRename() {
        if (renaming != null) {
            String to = rename.text.strip();
            if (!to.isEmpty() && !to.equals(renaming)) {
                rename(renaming, to);
            }
            renaming = null;
            rename.typing = false;
        }
    }

    boolean key(int key, boolean control) {
        if (renaming != null) {
            if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) {
                renaming = null;
                rename.typing = false;
                return true;
            }
            return rename.key(key, control, this::commitRename);
        }
        if (!field.typing) {
            return false;
        }
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_TAB) {
            String completion = completion();
            if (completion != null) {
                field.text = completion;
            }
            return true;
        }
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_DELETE) {
            deleteTyped();
            return true;
        }
        return field.key(key, control, this::submit);
    }

    boolean type(int codePoint) {
        return renaming != null ? rename.type(codePoint) : field.type(codePoint);
    }

    void release() {
        addPress.press(false);
        presses.values().forEach(press -> press.press(false));
    }

    void submit() {
        String name = field.text.strip();
        if (!name.isEmpty() && add(name)) {
            field.text = "";
        }
    }

    boolean scroll(double amount) {
        scroll.target(Math.max(0, Math.min(range, scroll.target() - (float) amount * 150)));
        return true;
    }
}
