package dev.kuruma.gui.system;

import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/** A line of typed text: the search, a friend's name, a config's name or a text setting. */
final class Field {

    private final IntPredicate allowed;
    private final int maxLength;
    String text = "";
    boolean typing;

    Field(IntPredicate allowed, int maxLength) {
        this.allowed = allowed;
        this.maxLength = maxLength;
    }

    /**
     * The text, or the placeholder in grey while it is empty, with the reference's caret: a bar after
     * the text that shows for half of every second while typing.
     */
    void draw(Ui ui, float size, float x, float y, float room, String placeholder, float alpha) {
        if (text.isEmpty()) {
            if (!typing) {
                ui.text(size, placeholder, x, y, Ui.GREY, alpha);
            } else if (System.currentTimeMillis() / 500 % 2 == 0) {
                ui.text(size, "|", x, y, Ui.WHITE, alpha);
            }
            return;
        }
        float width = ui.width(size, text);
        float shift = Math.max(0, width - room);
        ui.text(size, text, x - shift, y, Ui.WHITE, alpha);
        if (typing && System.currentTimeMillis() / 500 % 2 == 0) {
            ui.text(size, "|", x - shift + width, y, Ui.WHITE, alpha);
        }
    }

    /**
     * A key while typing: Backspace erases (with Ctrl, a word), Enter runs {@code enter}, Escape
     * stops typing.
     */
    boolean key(int key, boolean control, Runnable enter) {
        if (!typing) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (!text.isEmpty()) {
                    if (control) {
                        String trimmed = text.stripTrailing();
                        int space = trimmed.lastIndexOf(' ');
                        text = space < 0 ? "" : trimmed.substring(0, space + 1);
                    } else {
                        text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
                    }
                }
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                if (enter != null) {
                    enter.run();
                }
            }
            case GLFW.GLFW_KEY_ESCAPE -> typing = false;
            default -> {
                return false;
            }
        }
        return true;
    }

    boolean type(int codePoint) {
        if (!typing) {
            return false;
        }
        if (codePoint >= 32 && codePoint != 127 && allowed.test(codePoint)
            && text.codePointCount(0, text.length()) < maxLength) {
            text += Character.toString(codePoint);
        }
        return true;
    }
}
