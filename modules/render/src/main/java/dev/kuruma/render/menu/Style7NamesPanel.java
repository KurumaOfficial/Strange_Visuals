package dev.kuruma.render.menu;

import java.util.List;
import org.lwjgl.glfw.GLFW;

/** Lays out the shared local profile or friend model in the style 7 content pane. */
final class Style7NamesPanel {

    private static final float PAD = 5;
    private static final float FOOTER = 30;
    private static final float CARD_HEIGHT = 30;
    private static final float ROW_STEP = CARD_HEIGHT + PAD;
    private static final float ACTION = 18;
    private static final float SUBMIT = 70;

    final NamesPage page;
    final Field filter = new Field(ignored -> true, 16);
    private final boolean profiles;
    private float scroll;
    private String lastFilter = "";

    Style7NamesPanel(NamesPage page, boolean profiles) {
        this.page = page;
        this.profiles = profiles;
    }

    void draw(MenuPaint paint, float x, float top, float width, float height, double mx, double my) {
        List<String> entries = entries(height);
        float bottom = top + listHeight(height);
        paint.graphics().enableScissor((int) Math.floor(x), (int) Math.floor(top),
            (int) Math.ceil(x + width), (int) Math.ceil(bottom));
        float cardWidth = cardWidth(width);
        int first = (int) (scroll / ROW_STEP) * 2;
        for (int i = first; i < entries.size(); i++) {
            float y = rowY(top, i);
            if (y >= bottom) {
                break;
            }
            drawCard(paint, entries.get(i), cardX(x, cardWidth, i), y, cardWidth, mx,
                my >= top && my < bottom ? my : -1);
        }
        if (entries.isEmpty()) {
            String text = filter.text().isBlank() ? page.emptyText() : page.screen.widgetText("no_match");
            paint.text(7, text, x + (width - paint.measure(7, text)) / 2, top + listHeight(height) / 2,
                MenuPaint.alpha(paint.text(), 177));
        }
        paint.graphics().disableScissor();
        drawScrollbar(paint, x + width - 2, top, listHeight(height), contentHeight(entries.size()));
        drawFooter(paint, x, bottom, width, mx, my);
    }

    private void drawCard(MenuPaint paint, String entry, float x, float y, float w, double mx, double my) {
        boolean hovered = Row.inside(mx, my, x, y, w, CARD_HEIGHT);
        String status = page.badge(entry);
        boolean active = profiles && status != null;
        paint.panel(x, y, w, CARD_HEIGHT, 6, hovered ? paint.control() : paint.bg());
        if (active) {
            paint.rect(x + 1, y + 8, 1.5f, CARD_HEIGHT - 16, 1, paint.accent());
        }
        paint.rect(x + 5, y + 6, 18, 18, 5, paint.control());
        paint.icon(page.icon(), x + 9, y + 10, 10, 10, active ? paint.accent() : paint.text());
        float nameWidth = w - 33 - ACTION * (profiles ? 2 : 1);
        Field rename = page.editing(entry);
        if (rename != null) {
            rename.draw(paint, x + 28, y + 8, nameWidth, 14, "", null);
        } else {
            paint.fittedText(8, entry, x + 28, y + (status == null ? 18 : 13), nameWidth, paint.text());
            if (status != null) {
                int ink = page.good(entry) ? paint.accent() : MenuPaint.alpha(paint.text(), 170);
                paint.rect(x + 28, y + 19.5f, 2.5f, 2.5f, 1.25f, ink);
                paint.fittedText(5.5f, status, x + 33, y + 23, nameWidth - 5, ink);
            }
        }
        float removeX = x + w - PAD - ACTION;
        if (profiles) {
            float renameX = removeX - ACTION;
            boolean over = actionHit(mx, my, renameX, y);
            if (over) {
                paint.rect(renameX, y + 6, ACTION, ACTION, 4, paint.control());
            }
            int ink = MenuPaint.alpha(paint.text(), over ? 255 : 175);
            paint.line(renameX + 6, y + 18, renameX + 12, y + 12, 1.2f, ink);
            paint.line(renameX + 5, y + 20, renameX + 11, y + 20, 1, ink);
        }
        if (page.removable(entry)) {
            boolean over = actionHit(mx, my, removeX, y);
            int ink = over ? 0xFFFF6777 : MenuPaint.alpha(paint.text(), 175);
            paint.icon(NamesPage.CLOSE, removeX + 5, y + 11, 8, 8, ink);
        }
    }

    private void drawFooter(MenuPaint paint, float x, float y, float width, double mx, double my) {
        paint.panel(x, y + 3, width, FOOTER - 3, 6, paint.bg());
        float buttonX = x + width - SUBMIT - PAD;
        page.field.draw(paint, x + PAD, y + 8, buttonX - x - 2 * PAD, ACTION, page.placeholder(),
            page.field.typing() ? page.completionRest() : null);
        boolean enabled = page.canSubmit();
        boolean hovered = Row.inside(mx, my, buttonX, y + 8, SUBMIT, ACTION);
        paint.rect(buttonX, y + 8, SUBMIT, ACTION, 4,
            enabled && hovered ? MenuPaint.alpha(paint.accent(), 82) : paint.control());
        String label = page.screen.widgetText(page instanceof ProfilesPage profile
            ? profile.existingTypedName() ? "configs.load" : "configs.create" : "friends.add");
        float textWidth = paint.measure(7, label);
        paint.text(7, label, buttonX + (SUBMIT - textWidth) / 2, y + 20,
            enabled ? paint.text() : MenuPaint.alpha(paint.text(), 135));
    }

    private void drawScrollbar(MenuPaint paint, float x, float top, float height, float content) {
        if (content <= height) {
            return;
        }
        float thumb = Math.max(12, height * height / content);
        float offset = scroll / (content - height) * (height - thumb);
        paint.rect(x, top, 2, height, 1, paint.control());
        paint.rect(x, top + offset, 2, thumb, 1, MenuPaint.alpha(paint.accent(), 165));
    }

    boolean click(double mx, double my, int button, float x, float top, float width, float height) {
        List<String> entries = entries(height);
        float bottom = top + listHeight(height);
        float buttonX = x + width - SUBMIT - PAD;
        boolean left = button == GLFW.GLFW_MOUSE_BUTTON_LEFT;
        if (my >= bottom && left && Row.inside(mx, my, x, bottom, width, FOOTER)) {
            boolean stayFocused = page.field.typing();
            page.stopTyping();
            if (!page.field.click(mx, my, x + PAD, bottom + 8, buttonX - x - 2 * PAD, ACTION)
                && Row.inside(mx, my, buttonX, bottom + 8, SUBMIT, ACTION) && page.canSubmit()) {
                page.enter();
                page.field.focus(stayFocused);
            }
            return true;
        }
        if (my < top || my >= bottom) {
            return false;
        }
        float w = cardWidth(width);
        int first = (int) (scroll / ROW_STEP) * 2;
        for (int i = first; i < entries.size(); i++) {
            String entry = entries.get(i);
            float cx = cardX(x, w, i);
            float cy = rowY(top, i);
            if (cy >= bottom) {
                break;
            }
            if (Row.inside(mx, my, cx, cy, w, CARD_HEIGHT)) {
                float removeX = cx + w - PAD - ACTION;
                if (left && actionHit(mx, my, removeX, cy)) {
                    if (page.removable(entry)) {
                        page.stopTyping();
                        page.remove(entry);
                    }
                } else if (profiles && (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT
                    || left && actionHit(mx, my, removeX - ACTION, cy))) {
                    page.secondary(entry);
                } else if (left && page.editing(entry) == null) {
                    page.stopTyping();
                    page.select(entry);
                }
                return true;
            }
        }
        return false;
    }

    void scroll(double wheel, float height) {
        int count = entries(height).size();
        scroll = Math.clamp(scroll - (float) wheel * 25, 0, maxScroll(count, height));
    }

    void stopTyping() {
        filter.focus(false);
        page.stopTyping();
    }

    private List<String> entries(float height) {
        String query = filter.text();
        if (!query.equals(lastFilter)) {
            lastFilter = query;
            scroll = 0;
        }
        List<String> entries = page.entries(query);
        scroll = Math.clamp(scroll, 0, maxScroll(entries.size(), height));
        return entries;
    }

    private static float maxScroll(int count, float height) {
        return Math.max(0, contentHeight(count) - listHeight(height));
    }

    private static float contentHeight(int count) {
        return ((count + 1) / 2) * ROW_STEP;
    }

    static float listHeight(float height) {
        return Math.max(0, height - FOOTER);
    }

    private static float cardWidth(float width) {
        return (width - PAD - 6) / 2;
    }

    private static float cardX(float x, float width, int index) {
        return x + index % 2 * (width + PAD);
    }

    private float rowY(float top, int index) {
        return top + index / 2 * ROW_STEP - scroll;
    }

    private static boolean actionHit(double mx, double my, float x, float cardY) {
        return Row.inside(mx, my, x, cardY + 6, ACTION, ACTION);
    }
}
