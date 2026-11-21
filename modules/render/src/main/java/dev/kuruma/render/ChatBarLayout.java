package dev.kuruma.render;

import dev.kuruma.api.gui.ChatBarView;
import java.util.function.ToDoubleFunction;

/**
 * Where the chat translator's bar and its language list go, for every GUI style alike: the chips
 * left to right from the chat line's left edge, a style-chosen height above the chat line, and the
 * open list above its chip. A style measures its own text and picks its own sizes, then draws in
 * these boxes and asks {@link #press} what a press hit; so the bar behaves the same in every style
 * and only looks different. All in GUI units. Reused from frame to frame; render thread only.
 */
public final class ChatBarLayout {

    private static final ChatBarView.Chip[] CHIPS = ChatBarView.Chip.values();

    private final float[] chipX = new float[CHIPS.length];
    private final float[] chipWidth = new float[CHIPS.length];
    private float top;
    private float chipHeight;
    private float statusX;
    private float listX;
    private float listTop;
    private float listWidth;
    private float rowHeight;
    private int rows;
    private String[] names = new String[16];

    /**
     * Lays the bar out for this frame.
     *
     * @param width the text width of a string in the style's font
     * @param covers whether the style's font draws all of a string; a language whose own name it
     *     cannot draw is listed by its name in the client's language
     * @param padding space either side of a chip's text
     * @param gap space between chips, and between the bar and its list
     * @param chipHeight a chip's height, and a list row's
     * @param bottom the bar's bottom, usually the chat line's top less a gap
     */
    public void layout(ChatBarView view, ToDoubleFunction<String> width, java.util.function.Predicate<String> covers,
        float padding, float gap, float chipHeight, float left, float bottom) {
        this.chipHeight = chipHeight;
        this.rowHeight = chipHeight;
        top = bottom - chipHeight;
        float x = left;
        for (int i = 0; i < CHIPS.length; i++) {
            chipX[i] = x;
            chipWidth[i] = (float) width.applyAsDouble(view.text(CHIPS[i])) + padding * 2;
            x += chipWidth[i] + gap;
        }
        statusX = x;
        ChatBarView.OpenList open = view.openList();
        if (open == ChatBarView.OpenList.NONE) {
            rows = 0;
            return;
        }
        var languages = view.languages();
        var plain = view.languagesInClientLanguage();
        rows = languages.size();
        if (names.length < rows) {
            names = new String[rows * 2];
        }
        float widest = 0;
        for (int row = 0; row < rows; row++) {
            String own = languages.get(row);
            names[row] = covers.test(own) || row >= plain.size() ? own : plain.get(row);
            widest = Math.max(widest, (float) width.applyAsDouble(names[row]));
        }
        listWidth = widest + padding * 2;
        listX = chipX[(open == ChatBarView.OpenList.SOURCE ? ChatBarView.Chip.SOURCE : ChatBarView.Chip.TARGET).ordinal()];
        listTop = top - gap - rows * rowHeight;
    }

    public float top() {
        return top;
    }

    public float chipHeight() {
        return chipHeight;
    }

    public float chipX(ChatBarView.Chip chip) {
        return chipX[chip.ordinal()];
    }

    public float chipWidth(ChatBarView.Chip chip) {
        return chipWidth[chip.ordinal()];
    }

    /** Where the status note starts, after the last chip. */
    public float statusX() {
        return statusX;
    }

    /** Whether a list is laid out (open). */
    public boolean listShown() {
        return rows > 0;
    }

    public float listX() {
        return listX;
    }

    public float listTop() {
        return listTop;
    }

    public float listWidth() {
        return listWidth;
    }

    public float listHeight() {
        return rows * rowHeight;
    }

    /** The name to show on a list row: the language's own, or its name in the client's language. */
    public String name(int row) {
        return names[row];
    }

    /** The number of list rows. */
    public int rows() {
        return rows;
    }

    public float rowTop(int row) {
        return listTop + row * rowHeight;
    }

    public float rowHeight() {
        return rowHeight;
    }

    /** The chip under the point, or {@code null}. */
    public ChatBarView.Chip chipAt(double mouseX, double mouseY) {
        for (int i = 0; i < CHIPS.length; i++) {
            if (inside(mouseX, mouseY, chipX[i], top, chipWidth[i], chipHeight)) {
                return CHIPS[i];
            }
        }
        return null;
    }

    /** The list row under the point, or -1. */
    public int rowAt(double mouseX, double mouseY) {
        if (rows == 0 || !inside(mouseX, mouseY, listX, listTop, listWidth, rows * rowHeight)) {
            return -1;
        }
        return Math.min(rows - 1, (int) ((mouseY - listTop) / rowHeight));
    }

    /**
     * A left press, as every style handles it: on the open list it picks a language; elsewhere it
     * closes the list (a press on that list's own chip does only that); on a chip it presses the
     * chip. Returns whether the bar took the press.
     */
    public boolean press(ChatBarView view, double mouseX, double mouseY) {
        ChatBarView.Chip chip = chipAt(mouseX, mouseY);
        if (rows > 0) {
            int row = rowAt(mouseX, mouseY);
            if (row >= 0) {
                view.pick(row);
                return true;
            }
            ChatBarView.OpenList open = view.openList();
            view.closeList();
            // A press on the open list's own chip only closes it.
            if (chip == ChatBarView.Chip.SOURCE && open == ChatBarView.OpenList.SOURCE
                || chip == ChatBarView.Chip.TARGET && open == ChatBarView.OpenList.TARGET) {
                return true;
            }
        }
        if (chip == null) {
            return false;
        }
        view.press(chip);
        return true;
    }

    private static boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }
}
