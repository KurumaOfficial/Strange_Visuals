package dev.kuruma.render.menu;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.gui.ItemCatalog;
import dev.kuruma.api.setting.ItemTheme;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.render.Draw;
import java.util.List;
import net.minecraft.world.item.ItemStack;

/**
 * The page of a theme-per-item setting (style 2's item shader editor, in this style's
 * cards): a card with the search and a cross back to the features; under it the chosen item's card
 * with every theme to give it - a swatch of the theme's two colours and its name - and "Global"
 * to take its own theme away; then a card per item, those with a theme of their own first, each
 * with its icon, name, id and, if it has one, its theme on a green badge. A click on an item
 * chooses it.
 */
public final class ItemThemesPage {

    static final float CARD_WIDTH = NamesPage.CARD_WIDTH;
    private static final float CARD_HEIGHT = 26;
    private static final float STEP = 30;
    private static final float CHIP_WIDTH = 63.6f;
    private static final float CHIP_HEIGHT = 14;
    private static final float CHIP_STEP_X = CHIP_WIDTH + 3;
    private static final float CHIP_STEP_Y = 17;
    private static final int COLUMNS = 3;
    private static final String SEARCH_ICON = "settings";

    final ItemThemesSetting setting;
    private final MenuWidgetHost screen;
    final Field field = new Field(codePoint -> true, 48);
    private String selected;
    private String lastQuery;
    private int lastSize = -1;
    private List<ItemCatalog.Entry> shown = List.of();

    public ItemThemesPage(MenuWidgetHost screen, ItemThemesSetting setting) {
        this.screen = screen;
        this.setting = setting;
    }

    private List<ItemCatalog.Entry> entries() {
        // Searched again only when the text or the set of themed items changed.
        if (!field.text.equals(lastQuery) || lastSize != setting.value().size()) {
            lastQuery = field.text;
            lastSize = setting.value().size();
            shown = ItemCatalog.search(field.text, id -> setting.value().get(id) != null);
        }
        return shown;
    }

    private float selectedHeight() {
        if (selected == null) {
            return 0;
        }
        int cells = Style2ShaderTheme.values().length + 1;
        int rows = (cells + COLUMNS - 1) / COLUMNS;
        return 26 + rows * CHIP_STEP_Y + 4;
    }

    /** Draws the page from {@code top}, the list showing from {@code visibleTop} for {@code visibleHeight}; returns the content height. */
    public float draw(MenuPaint paint, float x, float top, float visibleTop, float visibleHeight, double mouseX, double mouseY) {
        card(paint, x, top, CARD_HEIGHT);
        paint.icon(SEARCH_ICON, x + 7, top + 7, 12, 12, paint.text());
        field.draw(paint, x + 25, top + 7, 158, 12, screen.widgetText("items.placeholder"), null);
        float crossX = x + CARD_WIDTH - 8 - 10;
        boolean overCross = Row.inside(mouseX, mouseY, crossX - 2, top + 6, 14, 14);
        paint.icon(NamesPage.CLOSE, crossX + 1, top + 9, 8, 8, overCross ? 0xFFFF4D5A : MenuPaint.alpha(paint.text(), 150));
        float down = STEP;
        if (selected != null) {
            drawSelected(paint, x, top + down, mouseX, mouseY);
            down += selectedHeight() + 4;
        }
        List<ItemCatalog.Entry> entries = entries();
        if (entries.isEmpty()) {
            String text = screen.widgetText("no_match");
            paint.text(Row.TEXT, text, x + CARD_WIDTH / 2 - paint.measure(Row.TEXT, text) / 2, top + down + 12,
                MenuPaint.alpha(paint.text(), 127));
            return down + 20;
        }
        int first = Math.max(0, (int) Math.floor((visibleTop - (top + down)) / STEP));
        int last = Math.min(entries.size() - 1, (int) Math.ceil((visibleTop + visibleHeight - (top + down)) / STEP));
        for (int i = first; i <= last; i++) {
            ItemCatalog.Entry entry = entries.get(i);
            float cardY = top + down + i * STEP;
            card(paint, x, cardY, CARD_HEIGHT);
            if (entry.id().equals(selected)) {
                paint.border(x, cardY, CARD_WIDTH, CARD_HEIGHT, 5, 0.1f, MenuPaint.alpha(paint.text(), 150));
            }
            icon(paint, entry.stack(), x + 7, cardY + 7, 12);
            paint.text(6, fit(paint, entry.name(), 6, 150), x + 25, cardY + 12, paint.text());
            ItemTheme theme = setting.value().get(entry.id());
            String badge = theme == null ? entry.id() : screen.lang(setting.themeKey(theme.theme()));
            float badgeWidth = paint.measure(4, badge);
            if (theme != null) {
                paint.rect(x + 23, cardY + 14.5f, badgeWidth + 5.5f, 7, 3, 0x3300FF3A);
                paint.text(4, badge, x + 26, cardY + 19.5f, 0xFF66E2CE);
            } else {
                paint.text(4, fit(paint, badge, 4, 170), x + 25, cardY + 20, MenuPaint.alpha(paint.text(), 127));
            }
        }
        return down + entries.size() * STEP;
    }

    private void drawSelected(MenuPaint paint, float x, float y, double mouseX, double mouseY) {
        float height = selectedHeight();
        card(paint, x, y, height);
        ItemCatalog.Entry entry = find(selected);
        if (entry != null) {
            icon(paint, entry.stack(), x + 7, y + 6, 14);
            paint.text(6, fit(paint, entry.name(), 6, 120), x + 26, y + 12, paint.text());
            paint.text(4, fit(paint, entry.id(), 4, 120), x + 26, y + 19.5f, MenuPaint.alpha(paint.text(), 127));
        }
        ItemTheme own = setting.value().get(selected);
        String state = screen.lang(own == null ? "items.global" : "items.own");
        float stateWidth = paint.measure(4, state);
        paint.rect(x + CARD_WIDTH - 8 - stateWidth - 5.5f, y + 8, stateWidth + 5.5f, 7, 3, own == null ? 0x33FFFFFF : 0x3300FF3A);
        paint.text(4, state, x + CARD_WIDTH - 8 - stateWidth - 2.75f, y + 13, own == null ? MenuPaint.alpha(paint.text(), 180) : 0xFF66E2CE);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        for (int i = 0; i <= themes.length; i++) {
            float chipX = x + 7 + (i % COLUMNS) * CHIP_STEP_X;
            float chipY = y + 26 + (i / COLUMNS) * CHIP_STEP_Y;
            boolean over = Row.inside(mouseX, mouseY, chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT);
            boolean chosen = i < themes.length ? own != null && own.theme() == themes[i] : own == null;
            paint.rect(chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT, 3, over ? MenuPaint.alpha(paint.text(), 40) : paint.control());
            if (chosen) {
                paint.border(chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT, 3, 0.1f, paint.text());
            }
            String name;
            if (i < themes.length) {
                Style2ShaderTheme theme = themes[i];
                Draw.gradientRect(paint.graphics(), chipX + 3, chipY + 3, 8, 8, 2, theme.primary(), theme.accent(), theme.accent(),
                    theme.primary());
                name = screen.lang(setting.themeKey(theme));
            } else {
                paint.border(chipX + 3, chipY + 3, 8, 8, 2, 0.1f, MenuPaint.alpha(paint.text(), 150));
                name = screen.widgetText("items.global");
            }
            paint.text(4, fit(paint, name, 4, CHIP_WIDTH - 17), chipX + 14, chipY + 9, paint.text());
        }
    }

    /** A press on the page drawn from {@code top}; returns whether it went back to the features. */
    public boolean click(double mouseX, double mouseY, float x, float top, int button) {
        if (field.click(mouseX, mouseY, x + 25, top + 7, 158, 12)) {
            return false;
        }
        if (button == 0 && Row.inside(mouseX, mouseY, x + CARD_WIDTH - 8 - 12, top + 6, 14, 14)) {
            return true;
        }
        float down = STEP;
        if (selected != null) {
            Style2ShaderTheme[] themes = Style2ShaderTheme.values();
            for (int i = 0; i <= themes.length; i++) {
                float chipX = x + 7 + (i % COLUMNS) * CHIP_STEP_X;
                float chipY = top + down + 26 + (i / COLUMNS) * CHIP_STEP_Y;
                if (button == 0 && Row.inside(mouseX, mouseY, chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT)) {
                    setting.set(i < themes.length ? setting.value().withTheme(selected, themes[i]) : setting.value().without(selected));
                    return false;
                }
            }
            down += selectedHeight() + 4;
        }
        List<ItemCatalog.Entry> entries = entries();
        int index = (int) Math.floor((mouseY - (top + down)) / STEP);
        if (index >= 0 && index < entries.size()) {
            float cardY = top + down + index * STEP;
            if (Row.inside(mouseX, mouseY, x, cardY, CARD_WIDTH, CARD_HEIGHT)) {
                String id = entries.get(index).id();
                if (button == 0) {
                    selected = id.equals(selected) ? null : id;
                } else if (button == 1) {
                    // As the cross of a name: a right click takes the item's own theme away.
                    setting.set(setting.value().without(id));
                }
            }
        }
        return false;
    }

    public boolean key(int key) {
        return field.key(key, null, null);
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

    private ItemCatalog.Entry find(String id) {
        for (ItemCatalog.Entry entry : ItemCatalog.all()) {
            if (entry.id().equals(id)) {
                return entry;
            }
        }
        return null;
    }

    private static void icon(MenuPaint paint, ItemStack stack, float x, float y, float size) {
        var pose = paint.graphics().pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.scale(size / 16f, size / 16f);
        paint.graphics().renderItem(stack, 0, 0);
        pose.popMatrix();
    }

    private static String fit(MenuPaint paint, String text, float size, float room) {
        if (paint.measure(size, text) <= room) {
            return text;
        }
        String cut = text;
        while (cut.length() > 1 && paint.measure(size, cut + "...") > room) {
            cut = cut.substring(0, cut.offsetByCodePoints(cut.length(), -1));
        }
        return cut + "...";
    }

    private static void card(MenuPaint paint, float x, float y, float height) {
        paint.border(x, y, CARD_WIDTH, height, 5, 0.1f, paint.cardBorder());
        paint.rect(x, y, CARD_WIDTH, height, 5, paint.seeThrough() ? MenuPaint.alpha(paint.bg(), 64) : paint.bg());
    }
    public ItemThemesSetting setting() {
        return setting;
    }
}
