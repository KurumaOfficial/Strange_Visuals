package dev.kuruma.gui.style1;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.setting.StringSetting;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * A text: name, and a 53x12 field on the right. Click the field to type; a double click selects
 * all; drag to select; Ctrl+A, Ctrl+C and Ctrl+V; Shift with the arrows extends the selection.
 * Enter keeps the text, and so does clicking elsewhere (the reference dropped the edit then but
 * kept showing it, which looked saved).
 */
final class TextRow extends SettingRow {

    private static final float TEXT = 12;
    private static final float FIELD_WIDTH = 53;
    private static final float FIELD_HEIGHT = 12;
    private static final int SELECTION = 0xFF5585E8;

    private final StringSetting text;
    private String value;
    private boolean typing;
    private boolean dragging;
    private int cursor;
    private int selectionStart = -1;
    private int selectionEnd = -1;
    private long lastClick;
    private float offset;
    private float fieldX;
    private float fieldY;

    TextRow(StringSetting text, MenuHost host) {
        super(text, host);
        this.text = text;
        this.value = text.value();
    }

    @Override
    void measure(Ui ui) {
        if (!typing) {
            value = text.value();
        }
        height = nameHeight(ui, 75, 18);
    }

    @Override
    void render(Ui ui) {
        // The row is placed after it is measured, so the field is placed here.
        fieldX = x + width - 61.5f;
        fieldY = y + height / 2 - 6;
        ui.box(fieldX, fieldY, FIELD_WIDTH, FIELD_HEIGHT, 2, 2, 0, Style1Colors.guiRect(alpha), Style1Colors.outline());
        drawName(ui);
        if (dragging) {
            cursor = indexAt(ui.mouseX);
            if (selectionStart == -1) {
                selectionStart = cursor;
            }
            selectionEnd = cursor;
        }
        followCursor();
        ui.clip(fieldX + 1, fieldY, FIELD_WIDTH - 2, FIELD_HEIGHT);
        float textX = fieldX + 3 - offset;
        if (typing && hasSelection()) {
            float from = textX + Ui.width(TEXT, value.substring(0, start()));
            float to = textX + Ui.width(TEXT, value.substring(0, end()));
            ui.fill(from, fieldY + FIELD_HEIGHT / 2 - 4, to - from, 8, 0, SELECTION);
        }
        int color = typing ? 0xFFFFFFFF : Style1Colors.description();
        ui.text(TEXT, value, textX, fieldY + FIELD_HEIGHT / 2 - 1, Style1Colors.opacity(color, Math.round(alpha * 255)));
        if (typing && !hasSelection() && System.currentTimeMillis() % 1000 < 500) {
            float caret = textX + Ui.width(TEXT, value.substring(0, cursor));
            ui.fill(caret, fieldY + FIELD_HEIGHT / 2 - 3.5f, 0.5f, 7, 0, 0xFFFFFFFF);
        }
        ui.unclip();
    }

    /** Scrolls the text so the caret stays inside the field. */
    private void followCursor() {
        float caret = Ui.width(TEXT, value.substring(0, Math.min(cursor, value.length())));
        if (caret < offset) {
            offset = caret;
        } else if (caret - offset > FIELD_WIDTH - 7) {
            offset = caret - (FIELD_WIDTH - 7);
        }
    }

    private int indexAt(double mouseX) {
        float relative = (float) mouseX - fieldX - 3 + offset;
        int position = 0;
        while (position < value.length() && Ui.width(TEXT, value.substring(0, position + 1)) <= relative) {
            position++;
        }
        return position;
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            value = text.value();
            cursor = value.length();
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, fieldX, fieldY, FIELD_WIDTH, FIELD_HEIGHT)) {
            host.sound("click");
            long now = System.currentTimeMillis();
            if (typing && now - lastClick < 250) {
                selectionStart = 0;
                selectionEnd = value.length();
                dragging = false;
            } else {
                typing = true;
                dragging = true;
                cursor = indexAt(mouseX);
                selectionStart = cursor;
                selectionEnd = cursor;
            }
            lastClick = now;
            return true;
        }
        if (typing) {
            commit();
        }
        return false;
    }

    @Override
    void release(double mouseX, double mouseY, int button) {
        dragging = false;
    }

    /** Keeps the text when its length is allowed and stops typing. */
    private void commit() {
        if (value.length() <= text.maxLength()) {
            text.set(value);
        }
        value = text.value();
        typing = false;
        dragging = false;
        clearSelection();
    }

    private static boolean down(int key) {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), key);
    }

    @Override
    boolean key(int key) {
        if (!typing) {
            return false;
        }
        boolean control = down(GLFW.GLFW_KEY_LEFT_CONTROL) || down(GLFW.GLFW_KEY_RIGHT_CONTROL);
        boolean shift = down(GLFW.GLFW_KEY_LEFT_SHIFT) || down(GLFW.GLFW_KEY_RIGHT_SHIFT);
        if (control) {
            switch (key) {
                case GLFW.GLFW_KEY_A -> {
                    selectionStart = 0;
                    selectionEnd = value.length();
                }
                case GLFW.GLFW_KEY_C -> {
                    if (hasSelection()) {
                        Minecraft.getInstance().keyboardHandler.setClipboard(value.substring(start(), end()));
                    }
                }
                case GLFW.GLFW_KEY_V -> insert(Minecraft.getInstance().keyboardHandler.getClipboard());
                default -> {
                    return true;
                }
            }
            return true;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (hasSelection()) {
                    replace(start(), end(), "");
                } else if (cursor > 0) {
                    replace(cursor - 1, cursor, "");
                }
            }
            case GLFW.GLFW_KEY_DELETE -> {
                if (hasSelection()) {
                    replace(start(), end(), "");
                } else if (cursor < value.length()) {
                    replace(cursor, cursor + 1, "");
                }
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> commit();
            case GLFW.GLFW_KEY_LEFT, GLFW.GLFW_KEY_RIGHT -> {
                int before = cursor;
                cursor = Math.clamp(cursor + (key == GLFW.GLFW_KEY_LEFT ? -1 : 1), 0, value.length());
                if (shift) {
                    if (selectionStart == -1 || !hasSelection()) {
                        selectionStart = before;
                    }
                    selectionEnd = cursor;
                } else {
                    clearSelection();
                }
            }
            case GLFW.GLFW_KEY_HOME -> {
                cursor = 0;
                clearSelection();
            }
            case GLFW.GLFW_KEY_END -> {
                cursor = value.length();
                clearSelection();
            }
            default -> {
            }
        }
        return true;
    }

    @Override
    boolean type(int codePoint) {
        if (!typing) {
            return false;
        }
        insert(new String(Character.toChars(codePoint)));
        return true;
    }

    /** Puts {@code inserted} in place of the selection or at the caret, cut to the length limit. */
    private void insert(String inserted) {
        if (inserted == null || inserted.isEmpty()) {
            return;
        }
        int from = hasSelection() ? start() : cursor;
        int to = hasSelection() ? end() : cursor;
        int room = text.maxLength() - (value.length() - (to - from));
        if (room <= 0) {
            return;
        }
        String cleaned = inserted.replaceAll("[\\r\\n\\t]", "");
        replace(from, to, cleaned.length() > room ? cleaned.substring(0, room) : cleaned);
    }

    private void replace(int from, int to, String replacement) {
        from = Math.clamp(from, 0, value.length());
        to = Math.clamp(to, from, value.length());
        value = value.substring(0, from) + replacement + value.substring(to);
        cursor = from + replacement.length();
        clearSelection();
    }

    private boolean hasSelection() {
        return selectionStart != -1 && selectionEnd != -1 && selectionStart != selectionEnd;
    }

    private int start() {
        return Math.clamp(Math.min(selectionStart, selectionEnd), 0, value.length());
    }

    private int end() {
        return Math.clamp(Math.max(selectionStart, selectionEnd), 0, value.length());
    }

    private void clearSelection() {
        selectionStart = -1;
        selectionEnd = -1;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return setting.isVisible() && (Ui.inside(mouseX, mouseY, fieldX, fieldY, FIELD_WIDTH, FIELD_HEIGHT)
            || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - FIELD_WIDTH - 18, height - 12));
    }
}
