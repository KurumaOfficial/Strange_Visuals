package dev.kuruma.render.menu;

import java.util.List;
import org.lwjgl.glfw.GLFW;

/**
 * A page of names in the style's language, for the friends and the configs, which the reference's
 * menu did not have (ADR-0026): a card with a field and a plus button on top - Enter or the plus
 * takes the typed name - and a card per name below it, as the feature cards: the page's icon, the
 * name, a badge under it and a cross on the right. The field also filters the list.
 */
public abstract class NamesPage {

    static final float CARD_WIDTH = 211;
    static final float CARD_HEIGHT = 26;
    static final float STEP = 30;
    static final String PLUS = "plus";
    static final String CLOSE = "close";

    final MenuWidgetHost screen;
    final Field field;

    NamesPage(MenuWidgetHost screen, Field field) {
        this.screen = screen;
        this.field = field;
    }

    abstract String icon();

    abstract String placeholder();

    /** A short hint for the title row: what the keys do here. */
    public abstract String hint();

    /** The names shown, filtered by the field. */
    final List<String> entries() {
        return entries(field.text);
    }

    abstract List<String> entries(String query);

    Field focusedField() {
        return field;
    }

    abstract boolean canSubmit();

    /** The badge under a name, or {@code null}; {@code good} picks the green or the red one. */
    abstract String badge(String entry);

    abstract boolean good(String entry);

    /** Whether the cross shows and works for this name. */
    abstract boolean removable(String entry);

    abstract void remove(String entry);

    /** Enter or the plus: take the typed name. */
    abstract void enter();

    /** Tab: complete the typed name; nothing by default. */
    void complete() {
    }

    /** What a completion would add after the typed text, or {@code null}. */
    String completionRest() {
        return null;
    }

    /** A left click on the card of {@code entry}, off its cross. */
    void select(String entry) {
    }

    /** A right click on the card of {@code entry}. */
    void secondary(String entry) {
    }

    /** The text in place of the name, while it is being edited; {@code null} otherwise. */
    Field editing(String entry) {
        return null;
    }

    abstract String emptyText();

    /** Draws the page from {@code top}; returns the height of its content. */
    public float draw(MenuPaint paint, float x, float top, double mouseX, double mouseY) {
        card(paint, x, top);
        paint.icon(icon(), x + 7, top + 7, 12, 12, paint.text());
        field.draw(paint, x + 25, top + 7, 150, 12, placeholder(), field.typing ? completionRest() : null);
        float plusX = x + CARD_WIDTH - 8 - 14;
        boolean overPlus = Row.inside(mouseX, mouseY, plusX, top + 6, 14, 14);
        paint.rect(plusX, top + 6, 14, 14, 4, overPlus ? MenuPaint.alpha(paint.text(), 40) : paint.control());
        paint.icon(PLUS, plusX + 3, top + 9, 8, 8, paint.text());
        float down = STEP;
        List<String> entries = entries();
        if (entries.isEmpty()) {
            String text = emptyText();
            paint.text(Row.TEXT, text, x + CARD_WIDTH / 2 - paint.measure(Row.TEXT, text) / 2, top + down + 12,
                MenuPaint.alpha(paint.text(), 127));
            return down + 20;
        }
        for (String entry : entries) {
            float cardY = top + down;
            card(paint, x, cardY);
            paint.icon(icon(), x + 7, cardY + 7, 12, 12, paint.text());
            Field edit = editing(entry);
            if (edit != null) {
                edit.draw(paint, x + 25, cardY + 3, 150, 11, "", null);
            } else {
                paint.text(6, entry, x + 25, cardY + 12, paint.text());
            }
            String badge = badge(entry);
            if (badge != null) {
                float badgeWidth = paint.measure(4, badge);
                boolean good = good(entry);
                paint.rect(x + 23, cardY + 14.5f, badgeWidth + 5.5f, 7, 3, good ? 0x3300FF3A : 0x33FF0010);
                paint.text(4, badge, x + 26, cardY + 19.5f, good ? 0xFF66E2CE : 0xFF920009);
            }
            if (removable(entry)) {
                float crossX = x + CARD_WIDTH - 8 - 10;
                boolean over = Row.inside(mouseX, mouseY, crossX - 2, cardY + 6, 14, 14);
                paint.icon(CLOSE, crossX + 1, cardY + 9, 8, 8, over ? 0xFFFF4D5A : MenuPaint.alpha(paint.text(), 150));
            }
            down += STEP;
        }
        return down;
    }

    private static void card(MenuPaint paint, float x, float y) {
        paint.border(x, y, CARD_WIDTH, CARD_HEIGHT, 5, 0.1f, paint.cardBorder());
        paint.rect(x, y, CARD_WIDTH, CARD_HEIGHT, 5, paint.seeThrough() ? MenuPaint.alpha(paint.bg(), 64) : paint.bg());
    }

    /** A press on the page drawn from {@code top}; returns whether it took it. */
    public boolean click(double mouseX, double mouseY, float x, float top, int button) {
        boolean wasTyping = field.typing;
        if (field.click(mouseX, mouseY, x + 25, top + 7, 150, 12)) {
            return true;
        }
        if (button == 0 && Row.inside(mouseX, mouseY, x + CARD_WIDTH - 8 - 14, top + 6, 14, 14)) {
            enter();
            field.typing = wasTyping;
            return true;
        }
        float down = STEP;
        for (String entry : List.copyOf(entries())) {
            float cardY = top + down;
            if (Row.inside(mouseX, mouseY, x, cardY, CARD_WIDTH, CARD_HEIGHT)) {
                float crossX = x + CARD_WIDTH - 8 - 10;
                if (button == 0 && removable(entry) && Row.inside(mouseX, mouseY, crossX - 2, cardY + 6, 14, 14)) {
                    remove(entry);
                } else if (button == 0) {
                    select(entry);
                } else if (button == 1) {
                    secondary(entry);
                }
                return true;
            }
            down += STEP;
        }
        return false;
    }

    public boolean key(int key) {
        return field.key(key, this::enter, this::complete);
    }

    public boolean type(int codePoint) {
        return field.type(codePoint);
    }

    public boolean typing() {
        return field.typing;
    }

    public void stopTyping() {
        field.typing = false;
    }

    static boolean enterKey(int key) {
        return key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER;
    }
}
