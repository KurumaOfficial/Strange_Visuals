package dev.kuruma.gui.style1;

/**
 * The open list of a dropdown: one 12-unit line per option, the chosen ones tinted with the
 * accent, sliding open from the top.
 */
final class OptionList {

    static final float LINE = 12;
    private static final float TEXT_SIZE = 12;

    private final Motion[] tints;
    final Motion opacity = Motion.decelerate(300, 1);
    final Motion slide = Motion.decelerate(250, 1);

    OptionList(int options) {
        tints = new Motion[options];
        for (int i = 0; i < options; i++) {
            tints[i] = Motion.decelerate(300, 0.5f);
            tints[i].direction(false);
        }
        opacity.direction(false);
        slide.direction(false);
    }

    void open(boolean open) {
        opacity.direction(open);
        slide.direction(open);
    }

    boolean visible() {
        return !opacity.finished(false);
    }

    float height(int options) {
        return options * LINE * slide.value();
    }

    /**
     * @param labels the options' labels, in order
     * @param chosen whether option {@code i} is chosen
     * @param radius corner radius of the list box
     * @param clipToBox whether lines are clipped to the sliding box, or merely skipped past it
     */
    void render(Ui ui, float x, float y, float width, String[] labels, java.util.function.IntPredicate chosen,
                float radius, boolean clipToBox) {
        render(ui, x, y, width, labels, 0, labels.length, chosen, radius, clipToBox);
    }

    void render(Ui ui, float x, float y, float width, String[] labels, int first, int count,
                java.util.function.IntPredicate chosen, float radius, boolean clipToBox) {
        float alpha = opacity.value();
        float boxHeight = height(count);
        ui.box(x, y, width, boxHeight, radius, 2, 0, Style1Colors.guiRect(alpha), Style1Colors.outline(alpha, 1));
        if (clipToBox) {
            ui.clip(x, y, width, boxHeight);
        }
        int lines = Math.min(count, Math.max(1, (int) (count * slide.value())));
        float lineY = y;
        for (int i = 0; i < lines; i++) {
            if (!clipToBox && lineY + LINE > y + boxHeight) {
                break;
            }
            int option = first + i;
            Motion tintMotion = tints[option];
            tintMotion.direction(chosen.test(option));
            if (!tintMotion.finished(false)) {
                int tint = Style1Colors.alpha(Style1Colors.alpha(ui.accent, tintMotion.value()), alpha);
                drawTint(ui, x, lineY, width, i, count, tint);
            }
            String label = labels[option];
            float size = dev.kuruma.render.Fonts.fitSize(TEXT_SIZE, Ui.width(TEXT_SIZE, label), width - 8);
            ui.text(size, label, x + 4, lineY + 5, Style1Colors.text(alpha));
            lineY += LINE;
        }
        if (clipToBox) {
            ui.unclip();
        }
    }

    /** The first line rounds its top corners, the last its bottom ones, a single line all four. */
    private static void drawTint(Ui ui, float x, float y, float width, int index, int count, int color) {
        float h = LINE + 0.15f;
        if (count == 1) {
            ui.fill(x, y, width, h, 4, color);
        } else if (index == 0) {
            dev.kuruma.render.Draw.roundRect(ui.graphics, x, y, width, h, 4, 4, 0, 0, color);
        } else if (index == count - 1) {
            dev.kuruma.render.Draw.roundRect(ui.graphics, x, y, width, h, 0, 0, 4, 4, color);
        } else {
            ui.fill(x, y, width, h, 0, color);
        }
    }

    /** Index of the line under the pointer, or -1. */
    int lineAt(double mouseX, double mouseY, float x, float y, float width, int count) {
        if (mouseX < x || mouseX > x + width || mouseY < y) {
            return -1;
        }
        int index = (int) ((mouseY - y) / LINE);
        return index < count && mouseY <= y + height(count) ? index : -1;
    }
}
