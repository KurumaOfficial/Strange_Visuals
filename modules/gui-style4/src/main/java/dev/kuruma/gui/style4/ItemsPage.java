package dev.kuruma.gui.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.gui.ItemCatalog;
import dev.kuruma.api.setting.ItemTheme;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.List;
import net.minecraft.world.item.ItemStack;

/**
 * The page of a theme-per-item setting in this style (style 4 has none; drawn in its language): the
 * field beside the search finds items, a cross there goes back. A picked item opens a wide card on
 * top with its icon and every theme to give it - a swatch of the theme's two colours and its name -
 * and "Global" to take its own theme away; under it a card of 286 by 40 per item, three to a row,
 * those with a theme of their own first, each with its icon, its name and its theme (or its id).
 * A click picks an item; a right click takes its own theme away.
 */
final class ItemsPage {

    private static final float CARD_WIDTH = 286;
    private static final float CARD_HEIGHT = 40;
    private static final float GAP = 11;
    private static final float WIDE = CARD_WIDTH * 3 + GAP * 2;
    private static final int CHIP_COLUMNS = 6;
    private static final float CHIP_HEIGHT = 26;
    private static final float CHIP_GAP = 8;
    private static final GuiTexture CLOSE = Ui.icon("remove");
    private static final GuiTexture SEARCH = Ui.icon("search");

    final ItemThemesSetting setting;
    private final Style4Screen screen;
    final Field field = new Field(codePoint -> true, 48);
    private final Motion.Smooth scroll = new Motion.Smooth();
    private final Motion.Press closePress = new Motion.Press(1.08f, 0.95f);
    private String selected;
    private String lastQuery;
    private int lastSize = -1;
    private List<ItemCatalog.Entry> shown = List.of();
    private float range;

    ItemsPage(Style4Screen screen, ItemThemesSetting setting) {
        this.screen = screen;
        this.setting = setting;
    }

    private List<ItemCatalog.Entry> entries() {
        if (!field.text.equals(lastQuery) || lastSize != setting.value().size()) {
            lastQuery = field.text;
            lastSize = setting.value().size();
            shown = ItemCatalog.search(field.text, id -> setting.value().get(id) != null);
        }
        return shown;
    }

    private static float chipWidth() {
        return (WIDE - 20 - CHIP_GAP * (CHIP_COLUMNS - 1)) / CHIP_COLUMNS;
    }

    private float selectedHeight() {
        if (selected == null) {
            return 0;
        }
        int cells = Style2ShaderTheme.values().length + 1;
        int rows = (cells + CHIP_COLUMNS - 1) / CHIP_COLUMNS;
        return 50 + rows * (CHIP_HEIGHT + CHIP_GAP) - CHIP_GAP + 10;
    }

    /** The field beside the search, as the other pages' field, with a cross that goes back. */
    void drawField(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
        float x = 600;
        float y = 15;
        ui.panel(x, y, 384, 30, 8, alpha);
        ui.icon(SEARCH, x + 7, y + 7, 16, Ui.WHITE, alpha);
        ui.clip(x + 30, y, 384 - 60, 30);
        field.draw(ui, 16, x + 30, Ui.centered(16, y + 15), 384 - 65, screen.lang("gui.style4.items.placeholder"), alpha);
        ui.unclip();
        float bx = x + 384 - 20 - 5;
        float by = y + 5;
        closePress.hover(Card.inside(mouseX, mouseY, bx, by, 20, 20));
        float scale = closePress.update(seconds);
        ui.push();
        ui.scaleAbout(bx + 10, by + 10, scale);
        ui.panel(bx, by, 20, 20, 4, alpha);
        ui.icon(CLOSE, bx + 3, by + 3, 14, Ui.WHITE, alpha);
        ui.pop();
    }

    void draw(Ui ui, float left, float top, float width, float height, float mouseX, float mouseY, float seconds,
        float alpha) {
        List<ItemCatalog.Entry> entries = entries();
        float head = selected == null ? 0 : selectedHeight() + GAP;
        int rows = (entries.size() + 2) / 3;
        range = Math.max(0, head + rows * (CARD_HEIGHT + GAP) - GAP - height);
        scroll.target(Math.max(0, Math.min(range, scroll.target())));
        float offset = scroll.update(seconds);
        ui.clip(left, top - 7.7f, width, height + 7.7f);
        if (selected != null) {
            drawSelected(ui, left, top - offset, mouseX, mouseY, alpha);
        }
        if (entries.isEmpty()) {
            String text = screen.lang("gui.style4.search.empty");
            ui.text(15, text, left + (width - ui.width(15, text)) / 2, Ui.centered(15, top + head + height / 2 - head / 2),
                Ui.WHITE, alpha * 0.5f);
        }
        float listTop = top + head - offset;
        int first = Math.max(0, (int) Math.floor((top - 8 - listTop) / (CARD_HEIGHT + GAP)) * 3);
        for (int i = first; i < entries.size(); i++) {
            float cardY = listTop + (i / 3) * (CARD_HEIGHT + GAP);
            if (cardY > top + height) {
                break;
            }
            float cardX = left + (i % 3) * (CARD_WIDTH + GAP);
            ItemCatalog.Entry entry = entries.get(i);
            boolean picked = entry.id().equals(selected);
            ItemTheme theme = setting.value().get(entry.id());
            boolean hovered = Card.inside(mouseX, mouseY, cardX, cardY, CARD_WIDTH, CARD_HEIGHT);
            float cardAlpha = alpha * (picked || theme != null ? 1 : hovered ? 0.7f : 0.5f);
            ui.panel(cardX, cardY, CARD_WIDTH, CARD_HEIGHT, 8, cardAlpha);
            item(ui, entry.stack(), cardX + 10, cardY + 10, 20);
            ui.text(14, fit(ui, entry.name(), 14, CARD_WIDTH - 50), cardX + 40, cardY + 6, Ui.WHITE, cardAlpha);
            String note = theme == null ? entry.id() : screen.lang(setting.themeKey(theme.theme()));
            ui.text(11, fit(ui, note, 11, CARD_WIDTH - 50), cardX + 40, cardY + 23, theme == null ? Ui.GREY : Ui.WHITE,
                cardAlpha * (theme == null ? 1 : 0.8f));
            if (theme != null) {
                swatch(ui, theme.theme(), cardX + CARD_WIDTH - 10 - 14, cardY + 13, 14, cardAlpha);
            }
        }
        ui.unclip();
    }

    private void drawSelected(Ui ui, float x, float y, float mouseX, float mouseY, float alpha) {
        ui.panel(x, y, WIDE, selectedHeight(), 8, alpha);
        ItemCatalog.Entry entry = find(selected);
        if (entry != null) {
            item(ui, entry.stack(), x + 10, y + 10, 20);
            ui.text(15, entry.name(), x + 40, y + 6, Ui.WHITE, alpha);
            ui.text(11, entry.id(), x + 40, y + 24, Ui.GREY, alpha);
        }
        ui.line(x, y + 40, WIDE, 1, alpha * 0.2f);
        ItemTheme own = setting.value().get(selected);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        float chipWidth = chipWidth();
        for (int i = 0; i <= themes.length; i++) {
            float chipX = x + 10 + (i % CHIP_COLUMNS) * (chipWidth + CHIP_GAP);
            float chipY = y + 50 + (i / CHIP_COLUMNS) * (CHIP_HEIGHT + CHIP_GAP);
            boolean chosen = i < themes.length ? own != null && own.theme() == themes[i] : own == null;
            boolean hovered = Card.inside(mouseX, mouseY, chipX, chipY, chipWidth, CHIP_HEIGHT);
            float chipAlpha = alpha * (chosen ? 1 : hovered ? 0.7f : 0.45f);
            ui.panel(chipX, chipY, chipWidth, CHIP_HEIGHT, 6, chipAlpha);
            String name;
            if (i < themes.length) {
                swatch(ui, themes[i], chipX + 6, chipY + 6, 14, chipAlpha);
                name = screen.lang(setting.themeKey(themes[i]));
            } else {
                ui.control(chipX + 6, chipY + 6, 14, 14, 4, chipAlpha);
                name = screen.lang("gui.style4.items.global");
            }
            ui.text(13, fit(ui, name, 13, chipWidth - 32), chipX + 26, Ui.centered(13, chipY + CHIP_HEIGHT / 2),
                Ui.WHITE, chipAlpha);
        }
    }

    /** A theme's two colours, from the first at the top-left to the second at the bottom-right. */
    private static void swatch(Ui ui, Style2ShaderTheme theme, float x, float y, float size, float alpha) {
        Draw.gradientRect(ui.graphics, x, y, size, size, 4, Argb.fade(theme.primary() | 0xFF000000, alpha),
            Argb.fade(theme.accent() | 0xFF000000, alpha), Argb.fade(theme.accent() | 0xFF000000, alpha),
            Argb.fade(theme.primary() | 0xFF000000, alpha));
    }

    /** Whether a press went to the cross back. */
    boolean pressField(float mouseX, float mouseY, int button) {
        if (button == 0 && Card.inside(mouseX, mouseY, 600 + 384 - 25, 20, 20, 20)) {
            closePress.press(true);
            return true;
        }
        field.typing = Card.inside(mouseX, mouseY, 600, 15, 384, 30);
        return false;
    }

    void press(float mouseX, float mouseY, int button, float left, float top) {
        float offset = scroll.value();
        float y = top - offset;
        if (selected != null) {
            Style2ShaderTheme[] themes = Style2ShaderTheme.values();
            float chipWidth = chipWidth();
            for (int i = 0; i <= themes.length; i++) {
                float chipX = left + 10 + (i % CHIP_COLUMNS) * (chipWidth + CHIP_GAP);
                float chipY = y + 50 + (i / CHIP_COLUMNS) * (CHIP_HEIGHT + CHIP_GAP);
                if (button == 0 && Card.inside(mouseX, mouseY, chipX, chipY, chipWidth, CHIP_HEIGHT)) {
                    setting.set(i < themes.length ? setting.value().withTheme(selected, themes[i])
                        : setting.value().without(selected));
                    return;
                }
            }
            y += selectedHeight() + GAP;
        }
        List<ItemCatalog.Entry> entries = entries();
        int row = (int) Math.floor((mouseY - y) / (CARD_HEIGHT + GAP));
        int column = (int) Math.floor((mouseX - left) / (CARD_WIDTH + GAP));
        if (row < 0 || column < 0 || column > 2) {
            return;
        }
        int index = row * 3 + column;
        float cardX = left + column * (CARD_WIDTH + GAP);
        float cardY = y + row * (CARD_HEIGHT + GAP);
        if (index < entries.size() && Card.inside(mouseX, mouseY, cardX, cardY, CARD_WIDTH, CARD_HEIGHT)) {
            String id = entries.get(index).id();
            if (button == 0) {
                selected = id.equals(selected) ? null : id;
            } else if (button == 1) {
                setting.set(setting.value().without(id));
            }
        }
    }

    void release() {
        closePress.press(false);
    }

    boolean scroll(double amount) {
        scroll.target(Math.max(0, Math.min(range, scroll.target() - (float) amount * 150)));
        return true;
    }

    private static ItemCatalog.Entry find(String id) {
        for (ItemCatalog.Entry entry : ItemCatalog.all()) {
            if (entry.id().equals(id)) {
                return entry;
            }
        }
        return null;
    }

    private static void item(Ui ui, ItemStack stack, float x, float y, float size) {
        var pose = ui.graphics.pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.scale(size / 16f, size / 16f);
        ui.graphics.renderItem(stack, 0, 0);
        pose.popMatrix();
    }

    private static String fit(Ui ui, String text, float size, float room) {
        if (ui.width(size, text) <= room) {
            return text;
        }
        for (int end = text.length(); end > 0; end = text.offsetByCodePoints(end, -1)) {
            String cut = text.substring(0, end) + "...";
            if (ui.width(size, cut) <= room) {
                return cut;
            }
        }
        return "";
    }
}
