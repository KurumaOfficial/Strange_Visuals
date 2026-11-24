package dev.kuruma.gui.style1;

import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;

/**
 * A card of the reference's home page: a title bar, a text field with a hint under it, and a
 * scrolling list of named entries (each fading and growing in when it first shows) or two lines
 * saying the list is empty. Subclasses say what the entries are and what the field and clicks do.
 */
abstract class HomeCard {

    static final float HEADER = 18;
    static final float ENTRY = 14;
    static final float SPACING = 2;
    static final float PADDING = 9;
    static final float MIN_HEIGHT = 130;
    static final float ICON = 8.4f;
    static final GuiTexture TRASH = GuiTexture.classpath("/assets/kuruma/textures/gui/trash.png");
    static final GuiTexture EDIT = GuiTexture.classpath("/assets/kuruma/textures/gui/edit.png");

    float x;
    float y;
    float width;
    float height;
    final TextField field;
    private final Motion hover = Motion.decelerate(200, 1);
    private final Map<String, Motion> appear = new HashMap<>();
    private double scroll;
    private double shownScroll;

    HomeCard(IntPredicate accepts) {
        this.field = new TextField(accepts);
        hover.direction(false);
    }

    /** The entries shown now, filtered by the field. */
    abstract List<String> entries();

    abstract String title(Ui ui);

    abstract String placeholder(Ui ui);

    abstract String hint(Ui ui);

    /** The two lines shown when there are no entries. */
    abstract String[] empty(Ui ui);

    /** Draws one entry's content over its box, with {@code alpha} its fade. */
    abstract void drawEntry(Ui ui, String entry, float entryY, boolean hovered, int alpha);

    /** A click on an entry; the list area takes the click either way. */
    abstract void clickEntry(String entry, float entryY, double mouseX, double mouseY);

    /** The grey completion after the typed text, or {@code null}. */
    String completionRest() {
        return null;
    }

    float listTop() {
        return y + HEADER + TextField.HEIGHT + PADDING * 2 + 14;
    }

    /** The list's height for clicks and scrolling; drawing may keep a margin. */
    float listHeight() {
        return height - (HEADER + TextField.HEIGHT + PADDING * 3 + 14);
    }

    float drawnListHeight() {
        return listHeight();
    }

    boolean hovered(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x, y, width, height);
    }

    void render(Ui ui) {
        List<String> entries = entries();
        float base = HEADER + TextField.HEIGHT + PADDING * 3 - 40;
        height = entries.isEmpty() ? Math.max(base + 50, MIN_HEIGHT)
            : Math.max(base + Math.min(entries.size() * (ENTRY + SPACING), 120) + 10, MIN_HEIGHT);
        hover.direction(hovered(ui.mouseX, ui.mouseY));
        float scale = 1.0f + (hover.value() - 1.0f) * 0.05f;
        ui.pushScale(x + width / 2, y + height / 2, scale);
        Draw.roundRect(ui.graphics, x, y, width, HEADER, 5, 5, 0, 0, Style1Colors.guiRect2(1));
        ui.box(x, y, width, height, 5, 2.2f, 1, 0, Style1Colors.outline(0.56f));
        String title = title(ui);
        ui.text(14, title, x + width / 2 - Ui.width(14, title) / 2, y + 7, Style1Colors.text());

        field.x = x + PADDING;
        field.y = y + HEADER + PADDING;
        field.width = width - 2 * PADDING;
        field.render(ui, placeholder(ui), completionRest());
        String hint = hint(ui);
        ui.text(10, hint, x + width / 2 - Ui.width(10, hint) / 2, field.y + TextField.HEIGHT + 4, Style1Colors.description());
        drawList(ui, entries);
        ui.pop();
    }

    private void drawList(Ui ui, List<String> entries) {
        if (entries.isEmpty()) {
            float emptyY = listTop() + 15;
            String[] lines = empty(ui);
            ui.text(12, lines[0], x + width / 2 - Ui.width(12, lines[0]) / 2, emptyY, Style1Colors.description());
            ui.text(10, lines[1], x + width / 2 - Ui.width(10, lines[1]) / 2, emptyY + 12,
                Style1Colors.alpha(Style1Colors.description(), 0.4f));
            return;
        }
        float top = listTop();
        float visible = drawnListHeight();
        double maxScroll = Math.max(0, entries.size() * (ENTRY + SPACING) - (int) visible);
        scroll = Math.clamp(scroll, 0, maxScroll);
        shownScroll = Smooth.approach((float) shownScroll, (float) scroll, ui.frameTicks, 4);
        ui.clip(x + PADDING, top, width - 2 * PADDING, visible);
        boolean inList = Ui.inside(ui.mouseX, ui.mouseY, x + PADDING, top, width - 2 * PADDING, visible);
        for (int i = 0; i < entries.size(); i++) {
            float entryY = top - (float) shownScroll + i * (ENTRY + SPACING);
            if (entryY + ENTRY < top || entryY > top + visible) {
                continue;
            }
            String entry = entries.get(i);
            Motion fade = appear.computeIfAbsent(entry + "_" + i, key -> Motion.decelerate(300, 1));
            float value = fade.value();
            int alpha = (int) (255 * value);
            boolean entryHovered = inList && ui.mouseY >= entryY && ui.mouseY <= entryY + ENTRY;
            ui.pushScale(x + PADDING + (width - 2 * PADDING) / 2, entryY + ENTRY / 2, 0.8f + value * 0.2f);
            int fill = alpha << 24 | Style1Colors.guiRect(0.4f) & 0xFFFFFF;
            int outline = alpha << 24 | (entryHovered ? Style1Colors.alpha(ui.accent | 0xFF000000, 0.8f) : Style1Colors.outline()) & 0xFFFFFF;
            ui.box(x + PADDING, entryY, width - 2 * PADDING, ENTRY, 2, 2, 0, fill, outline);
            drawEntry(ui, entry, entryY, entryHovered, alpha);
            ui.pop();
        }
        ui.unclip();
    }

    /** {@code color} with its alpha replaced by {@code alpha}, as the reference fades entries. */
    static int faded(int color, int alpha) {
        return alpha << 24 | color & 0xFFFFFF;
    }

    boolean click(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (field.click(mouseX, mouseY)) {
            return true;
        }
        List<String> entries = entries();
        float top = listTop();
        if (!entries.isEmpty() && Ui.inside(mouseX, mouseY, x + PADDING, top, width - 2 * PADDING, listHeight())) {
            for (int i = 0; i < entries.size(); i++) {
                float entryY = top - (float) shownScroll + i * (ENTRY + SPACING);
                if (entryY + ENTRY < top || entryY > top + listHeight()) {
                    continue;
                }
                clickEntry(entries.get(i), entryY, mouseX, mouseY);
            }
            return true;
        }
        field.typing = false;
        return false;
    }

    boolean scroll(double mouseX, double mouseY, double amount) {
        List<String> entries = entries();
        if (entries.isEmpty() || !Ui.inside(mouseX, mouseY, x + PADDING, listTop(), width - 2 * PADDING, listHeight())) {
            return false;
        }
        double maxScroll = Math.max(0, entries.size() * (ENTRY + SPACING) - (int) listHeight());
        if (maxScroll <= 0) {
            return false;
        }
        scroll = Math.clamp(scroll - amount * 15, 0, maxScroll);
        return true;
    }

    /** Whether the trash or edit icon at {@code iconX} on an entry at {@code entryY} is under the pointer. */
    static boolean onIcon(double mouseX, double mouseY, float iconX, float entryY, float size) {
        float iconY = entryY + (ENTRY - size) / 2;
        return mouseX >= iconX - 2 && mouseX <= iconX + size + 2 && mouseY >= iconY - 2 && mouseY <= iconY + size + 2;
    }

    boolean key(int key) {
        return false;
    }

    boolean type(int codePoint) {
        return field.type(codePoint);
    }
}
