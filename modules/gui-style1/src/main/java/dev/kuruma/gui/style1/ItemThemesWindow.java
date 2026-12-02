package dev.kuruma.gui.style1;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.gui.ItemCatalog;
import dev.kuruma.api.setting.ItemTheme;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.render.Draw;
import java.util.List;
import net.minecraft.world.item.ItemStack;

/**
 * The window of a theme-per-item setting (style 2's item shader editor, in this style's
 * windows): the setting's name and a search on top; on the left every item, those with a theme of
 * their own first, each with its icon, its name and a dot of its theme's colours; on the right the
 * chosen item and every theme to give it - a swatch of its two colours and its name - with
 * "Global" to take its own theme away. Drag it by the top strip; right-click the strip to close it.
 */
final class ItemThemesWindow implements MenuWindow {

    static final float WIDTH = 232;
    static final float HEIGHT = 200;
    private static final float TITLE_SIZE = 15;
    private static final float LIST_X = 9;
    private static final float LIST_TOP = 42;
    private static final float LIST_WIDTH = 112;
    private static final float ROW = 16;
    private static final float NAME_SIZE = 11;
    private static final float SMALL_SIZE = 9;
    private static final float CHIPS_X = 126;
    private static final float CHIP_WIDTH = 47;
    private static final float CHIP_HEIGHT = 12;
    private static final float CHIP_STEP_Y = 14;

    final ItemThemesSetting setting;
    private final MenuHost host;
    private final TextField field = new TextField(codePoint -> true);
    private final Motion scale = Motion.decelerate(200, 1);
    private float x;
    private float y;
    private float scroll;
    private float shownScroll;
    private boolean moving;
    private float grabX;
    private float grabY;
    private String selected;
    private String lastQuery;
    private int lastSize = -1;
    private List<ItemCatalog.Entry> shown = List.of();

    ItemThemesWindow(ItemThemesSetting setting, MenuHost host, float x, float y) {
        this.setting = setting;
        this.host = host;
        this.x = x;
        this.y = y;
    }

    private List<ItemCatalog.Entry> entries() {
        if (!field.text.equals(lastQuery) || lastSize != setting.value().size()) {
            lastQuery = field.text;
            lastSize = setting.value().size();
            shown = ItemCatalog.search(field.text, id -> setting.value().get(id) != null);
        }
        return shown;
    }

    private float listHeight() {
        return HEIGHT - LIST_TOP - 8;
    }

    @Override
    public void render(Ui ui) {
        if (moving) {
            x = Math.clamp(ui.mouseX + grabX, 0, ui.screenWidth - WIDTH);
            y = Math.clamp(ui.mouseY + grabY, 0, ui.screenHeight - HEIGHT);
        }
        List<ItemCatalog.Entry> entries = entries();
        scroll = Math.clamp(scroll, -Math.max(0, entries.size() * ROW - listHeight()), 0);
        shownScroll += (scroll - shownScroll) * 0.1f;

        ui.pushScale(x + WIDTH / 2, y + HEIGHT / 2, scale.value());
        ui.box(x, y, WIDTH, HEIGHT, 4, 2, 1, Style1Colors.guiRect(1), Style1Colors.outline());
        ui.text(TITLE_SIZE, ui.lang.get(setting.nameKey()), x + 9, y + 10, Style1Colors.text());
        field.x = x + 9;
        field.y = y + 21;
        field.width = WIDTH - 18;
        field.render(ui, ui.lang.get("gui.style1.items.placeholder"), null);

        float listX = x + LIST_X;
        float listY = y + LIST_TOP;
        ui.box(listX, listY - 2, LIST_WIDTH, listHeight() + 4, 2, 2, 0, Style1Colors.guiRect(0.5f), Style1Colors.outline());
        ui.clip(listX, listY, LIST_WIDTH, listHeight());
        if (entries.isEmpty()) {
            String text = ui.lang.get("gui.style1.items.empty");
            ui.text(NAME_SIZE, text, listX + LIST_WIDTH / 2 - Ui.width(NAME_SIZE, text) / 2, listY + 10, Style1Colors.description());
        }
        int first = Math.max(0, (int) Math.floor(-shownScroll / ROW));
        int last = Math.min(entries.size() - 1, (int) Math.ceil((listHeight() - shownScroll) / ROW));
        for (int i = first; i <= last; i++) {
            ItemCatalog.Entry entry = entries.get(i);
            float rowY = listY + shownScroll + i * ROW;
            boolean chosen = entry.id().equals(selected);
            boolean hovered = Ui.inside(ui.mouseX, ui.mouseY, listX, rowY, LIST_WIDTH, ROW) && inList(ui.mouseX, ui.mouseY);
            if (chosen || hovered) {
                ui.fill(listX + 1, rowY, LIST_WIDTH - 2, ROW, 2, Style1Colors.alpha(chosen ? ui.accent : Style1Colors.text(), 0.16f));
            }
            icon(ui, entry.stack(), listX + 3, rowY + 2, 12);
            ItemTheme theme = setting.value().get(entry.id());
            float room = LIST_WIDTH - 22 - (theme != null ? 9 : 0);
            ui.text(NAME_SIZE, fit(entry.name(), NAME_SIZE, room), listX + 18, rowY + 8.5f,
                chosen ? ui.accent : Style1Colors.text());
            if (theme != null) {
                swatch(ui, theme.theme(), listX + LIST_WIDTH - 9, rowY + 5, 6);
            }
        }
        ui.unclip();

        drawChosen(ui);
        ui.pop();
    }

    private void drawChosen(Ui ui) {
        float left = x + CHIPS_X;
        float top = y + LIST_TOP;
        if (selected == null) {
            String[] lines = ui.lang.get("gui.style1.items.choose").split("\n");
            for (int i = 0; i < lines.length; i++) {
                ui.text(NAME_SIZE, lines[i], left, top + 8 + i * 7, Style1Colors.description());
            }
            return;
        }
        ItemCatalog.Entry entry = find(selected);
        if (entry != null) {
            icon(ui, entry.stack(), left, top - 2, 14);
            ui.text(NAME_SIZE, fit(entry.name(), NAME_SIZE, WIDTH - CHIPS_X - 26), left + 17, top + 3, Style1Colors.text());
        }
        ItemTheme own = setting.value().get(selected);
        String state = ui.lang.get(own == null ? "gui.style1.items.global_state" : "gui.style1.items.own");
        ui.text(SMALL_SIZE, state, left + 17, top + 9, own == null ? Style1Colors.description() : ui.accent);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        for (int i = 0; i <= themes.length; i++) {
            float chipX = chipX(i);
            float chipY = chipY(i);
            boolean chosen = i < themes.length ? own != null && own.theme() == themes[i] : own == null;
            boolean hovered = Ui.inside(ui.mouseX, ui.mouseY, chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT);
            ui.box(chipX, chipY, CHIP_WIDTH, CHIP_HEIGHT, 2, chosen ? 2 : 1, 0,
                Style1Colors.guiRect(hovered ? 0.9f : 0.5f), chosen ? ui.accent : Style1Colors.outline());
            String name;
            if (i < themes.length) {
                swatch(ui, themes[i], chipX + 2.5f, chipY + 2.5f, 7);
                name = ui.lang.get(setting.themeKey(themes[i]));
            } else {
                ui.box(chipX + 2.5f, chipY + 2.5f, 7, 7, 2, 1, 0, 0, Style1Colors.description());
                name = ui.lang.get("gui.style1.items.global");
            }
            ui.text(SMALL_SIZE, fit(name, SMALL_SIZE, CHIP_WIDTH - 14), chipX + 12, chipY + 7.5f,
                chosen ? Style1Colors.text() : Style1Colors.description());
        }
    }

    private float chipX(int index) {
        return x + CHIPS_X + (index % 2) * (CHIP_WIDTH + 3);
    }

    private float chipY(int index) {
        return y + LIST_TOP + 16 + (index / 2) * CHIP_STEP_Y;
    }

    private boolean inList(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x + LIST_X, y + LIST_TOP, LIST_WIDTH, listHeight());
    }

    @Override
    public boolean hovered(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x, y, WIDTH, HEIGHT);
    }

    @Override
    public String descriptionAt(double mouseX, double mouseY) {
        return null;
    }

    @Override
    public boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (!hovered(mouseX, mouseY)) {
            field.typing = false;
            return false;
        }
        if (field.click(mouseX, mouseY)) {
            return true;
        }
        field.typing = false;
        if (Ui.inside(mouseX, mouseY, x, y, WIDTH, 19)) {
            if (button == 1) {
                host.toggleItemThemes(setting, mouseX, mouseY);
            } else if (button == 0) {
                moving = true;
                grabX = (float) (x - mouseX);
                grabY = (float) (y - mouseY);
            }
            return true;
        }
        if (inList(mouseX, mouseY)) {
            List<ItemCatalog.Entry> entries = entries();
            int index = (int) Math.floor((mouseY - (y + LIST_TOP + shownScroll)) / ROW);
            if (index >= 0 && index < entries.size()) {
                String id = entries.get(index).id();
                if (button == 0) {
                    host.sound("select_click");
                    selected = id.equals(selected) ? null : id;
                } else if (button == 1) {
                    setting.set(setting.value().without(id));
                }
            }
            return true;
        }
        if (selected != null && button == 0) {
            Style2ShaderTheme[] themes = Style2ShaderTheme.values();
            for (int i = 0; i <= themes.length; i++) {
                if (Ui.inside(mouseX, mouseY, chipX(i), chipY(i), CHIP_WIDTH, CHIP_HEIGHT)) {
                    host.sound("select_click");
                    setting.set(i < themes.length ? setting.value().withTheme(selected, themes[i])
                        : setting.value().without(selected));
                    return true;
                }
            }
        }
        return true;
    }

    @Override
    public void release(double mouseX, double mouseY, int button) {
        moving = false;
    }

    @Override
    public boolean scroll(double mouseX, double mouseY, double amount) {
        if (!hovered(mouseX, mouseY)) {
            return false;
        }
        if (inList(mouseX, mouseY)) {
            scroll += (float) amount * 20;
        }
        return true;
    }

    @Override
    public boolean key(int key, boolean control) {
        return field.typing && field.key(key, null, null);
    }

    @Override
    public boolean type(int codePoint) {
        return field.typing && field.type(codePoint);
    }

    @Override
    public void close() {
        field.typing = false;
        scale.direction(false);
    }

    boolean closing() {
        return !scale.forwards();
    }

    @Override
    public boolean closed() {
        return scale.finished(false);
    }

    private static ItemCatalog.Entry find(String id) {
        for (ItemCatalog.Entry entry : ItemCatalog.all()) {
            if (entry.id().equals(id)) {
                return entry;
            }
        }
        return null;
    }

    private static void swatch(Ui ui, Style2ShaderTheme theme, float x, float y, float size) {
        Draw.gradientRect(ui.graphics, x, y, size, size, Math.min(2, size / 2), theme.primary(), theme.accent(), theme.accent(),
            theme.primary());
    }

    private static void icon(Ui ui, ItemStack stack, float x, float y, float size) {
        var pose = ui.graphics.pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.scale(size / 16f, size / 16f);
        ui.graphics.renderItem(stack, 0, 0);
        pose.popMatrix();
    }

    private static String fit(String text, float size, float room) {
        if (Ui.width(size, text) <= room) {
            return text;
        }
        String cut = text;
        while (cut.length() > 1 && Ui.width(size, cut + "...") > room) {
            cut = cut.substring(0, cut.offsetByCodePoints(cut.length(), -1));
        }
        return cut + "...";
    }
}
