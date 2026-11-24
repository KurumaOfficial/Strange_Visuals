package dev.kuruma.gui.style1;

import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/**
 * A one-line text field of the reference's home page: a box 15 units high, bold text of size 13
 * that scrolls to keep the caret in view, a blinking caret, a placeholder while empty, and an
 * optional grey completion after the text. A click places the caret; a second click within
 * 250 ms puts it at the end.
 */
final class TextField {

    static final float HEIGHT = 15;
    static final float SIZE = 13;
    private static final long DOUBLE_CLICK_MS = 250;

    String text = "";
    int cursor;
    boolean typing;
    float x;
    float y;
    float width;
    private float offset;
    private long lastClick;
    private final Motion focus = Motion.decelerate(200, 0.3f);
    private final IntPredicate accepts;

    /** @param accepts which characters may be typed */
    TextField(IntPredicate accepts) {
        this.accepts = accepts;
        focus.direction(false);
    }

    boolean hit(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x, y, width, HEIGHT);
    }

    void render(Ui ui, String placeholder, String completionRest) {
        focus.direction(typing || hit(ui.mouseX, ui.mouseY));
        ui.box(x, y, width, HEIGHT, 2, 2, 0, Style1Colors.guiRect(0.5f + focus.value() * 0.3f), Style1Colors.outline());
        followCursor();
        boolean empty = text.isEmpty() && !typing;
        ui.clip(x + 3, y, width - 6, HEIGHT);
        if (typing && !text.isEmpty() && completionRest != null && !completionRest.isEmpty()) {
            ui.regularText(SIZE, completionRest, x + 3 - offset + Ui.width(SIZE, text), y + 6,
                Style1Colors.alpha(Style1Colors.description(), 0.47f));
        }
        ui.text(SIZE, empty ? placeholder : text, x + 3 - offset, y + 6, empty ? Style1Colors.description() : Style1Colors.text());
        if (typing && System.currentTimeMillis() % 1000 < 500) {
            float caret = Ui.width(SIZE, text.substring(0, cursor));
            ui.fill(x + 3 - offset + caret, y + 2, 0.5f, 9, 0, 0xFFFFFFFF);
        }
        ui.unclip();
    }

    /** Starts typing at the pointer if the click is in the box; returns whether it was. */
    boolean click(double mouseX, double mouseY) {
        if (!hit(mouseX, mouseY)) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - lastClick < DOUBLE_CLICK_MS) {
            cursor = text.length();
        } else {
            typing = true;
            lastClick = now;
            cursor = indexAt(mouseX);
        }
        return true;
    }

    /**
     * Edits on Backspace, Left and Right; Enter and Tab call their actions. Returns whether the
     * field took the key.
     */
    boolean key(int key, Runnable enter, Runnable tab) {
        if (!typing) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (cursor > 0) {
                    text = text.substring(0, cursor - 1) + text.substring(cursor);
                    cursor--;
                }
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> enter.run();
            case GLFW.GLFW_KEY_LEFT -> cursor = Math.max(0, cursor - 1);
            case GLFW.GLFW_KEY_RIGHT -> cursor = Math.min(text.length(), cursor + 1);
            case GLFW.GLFW_KEY_TAB -> {
                if (tab != null) {
                    tab.run();
                }
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    /** Types a character while it still fits the box, as the reference. */
    boolean type(int codePoint) {
        if (!typing || codePoint < 32 || !accepts.test(codePoint) || Ui.width(SIZE, text) >= width - 7) {
            return false;
        }
        String typed = Character.toString(codePoint);
        text = text.substring(0, cursor) + typed + text.substring(cursor);
        cursor += typed.length();
        return true;
    }

    void clear() {
        text = "";
        cursor = 0;
        typing = false;
    }

    void set(String value) {
        text = value;
        cursor = value.length();
    }

    private int indexAt(double mouseX) {
        float relative = (float) mouseX - x - 3 + offset;
        int index = 0;
        while (index < text.length() && Ui.width(SIZE, text.substring(0, index + 1)) <= relative) {
            index++;
        }
        return index;
    }

    private void followCursor() {
        float caret = Ui.width(SIZE, text.substring(0, Math.min(cursor, text.length())));
        if (caret < offset) {
            offset = caret;
        } else if (caret - offset > width - 7) {
            offset = caret - (width - 7);
        }
    }
}
