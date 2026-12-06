package dev.kuruma.hooks.gui;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import org.lwjgl.glfw.GLFW;

/**
 * The wardrobe (ADR-0476): a screen of its own, opened from the pause menu's cosmetics card. Category tabs on the
 * left, the player as a doll in the middle (dragged to turn, scrolled to zoom) and the items as a grid of cards on the
 * right, with a search field above them. Hovering a card tries the item on the doll without wearing it; a left click
 * puts it on or takes it off, a right click (or the card's settings mark) opens its settings in place of the grid.
 * Escape goes back to the pause menu. Drawn by the active GUI style through {@link GuiOverlays#drawCosmetics}.
 */
public final class WardrobeScreen extends Screen {

    private static final int TAB_HEIGHT = 19;
    private static final int TAB_STEP = 21;
    private static final int HEADING_HEIGHT = 14;
    private static final int HEADING_STEP = 17;
    private static final int ROW_HEIGHT = 21;
    private static final int ROW_STEP = 24;
    private static final int NOTE_STEP = 11;
    private static final int MARK = 14;
    private static final float TURN_PER_PIXEL = 1.4f;
    private static final float MIN_ZOOM = 0.6f;
    private static final float MAX_ZOOM = 1.9f;

    private final Screen parent;
    private final Cosmetics cosmetics;
    private final GuiOverlays overlays;
    private final LocalizationService lang;
    private final List<Control> tabs = new ArrayList<>();
    private final List<Control> controls = new ArrayList<>();
    private final List<CosmeticsView.Row> rows = new ArrayList<>();
    private WardrobeLayout layout;
    private EditBox search;
    private String query = "";
    private String category;
    private Cosmetics.Item detail;
    private int scroll;
    private int tabScroll;
    private int contentHeight;
    private int focused = -1;
    private float turn;
    private float zoom = 1.0f;
    private boolean turning;
    private double turnFrom;
    private EditBox editor;
    private Consumer<String> apply;
    private boolean invalid;

    public WardrobeScreen(Screen parent, ServiceRegistry services) {
        super(Component.literal(services.require(LocalizationService.class).get("cosmetics.title")));
        this.parent = parent;
        cosmetics = services.require(Cosmetics.class);
        overlays = services.require(GuiOverlays.class);
        lang = services.require(LocalizationService.class);
    }

    @Override
    protected void init() {
        layout = WardrobeLayout.fit(width, height);
        var box = layout.search();
        // The style paints the field's surface (the view's field); the box draws only its text on it.
        search = new EditBox(font, box.x() + 8, box.y() + (box.height() - 8) / 2, box.width() - 24, 9,
            Component.literal(text("cosmetics.search")));
        search.setBordered(false);
        search.setHint(Component.literal(text("cosmetics.search")).withStyle(ChatFormatting.DARK_GRAY));
        search.setMaxLength(48);
        search.setValue(query);
        search.setResponder(value -> {
            query = value;
            scroll = 0;
            focused = -1;
            if (detail != null && !value.isEmpty()) {
                select(null);
            }
        });
        addRenderableWidget(search);
        dismissEditor();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        rebuild();
        Cosmetics.Item hovered = hoveredItem(mouseX, mouseY);
        Cosmetics.Item tried = hovered != null ? hovered : detail;
        cosmetics.preview(tried == null ? null : tried.id());
        String caption = tried != null ? String.format(text("cosmetics.trying"), text(tried.nameKey())) : text("cosmetics.cardhint");
        overlays.drawCosmetics(graphics, new CosmeticsView.Snapshot(layout.panel(), layout.doll(), layout.list(), layout.tabs(),
            layout.search(), title(), caption, text("cosmetics.hint"), rows, thumb(), mouseX, mouseY));
        if (minecraft.player != null) {
            var doll = layout.doll();
            CosmeticDoll.draw(graphics, new Bounds(doll.x() + 1, doll.y() + 28, doll.width() - 2, doll.height() - 44),
                minecraft.player, turn, zoom);
        }
        super.render(graphics, mouseX, mouseY, delta);
        if (editor != null) {
            var box = layout.list();
            graphics.fill(box.x(), box.bottom() - 44, box.right(), box.bottom(), 0xF2191922);
            editor.render(graphics, mouseX, mouseY, delta);
            graphics.drawString(font, text(invalid ? "cosmetics.invalid" : "cosmetics.apply"),
                box.x() + 5, box.bottom() - 15, invalid ? 0xFFFF8A8A : 0xFFFFFFFF, false);
        }
    }

    private String title() {
        int worn = 0;
        for (var each : cosmetics.categories()) {
            for (var item : cosmetics.items(each.id())) {
                if (item.equipped().getAsBoolean()) {
                    worn++;
                }
            }
        }
        return text("cosmetics.title") + "  ·  " + String.format(text("cosmetics.worn.count"), worn);
    }

    // --- contents ---------------------------------------------------------------------------------

    private void rebuild() {
        tabs.clear();
        controls.clear();
        if (layout.tabs() != null) {
            buildTabs();
        }
        contentHeight = detail == null ? buildGrid() : buildDetail();
        scroll = Math.clamp(scroll, 0, maxScroll());
        tabScroll = Math.clamp(tabScroll, 0, maxTabScroll());
        rows.clear();
        for (var tab : tabs) {
            rows.add(tab.row(tab.bounds().x(), tab.bounds().y() - tabScroll, false));
        }
        for (int i = 0; i < controls.size(); i++) {
            var control = controls.get(i);
            rows.add(control.row(control.bounds().x(), control.bounds().y() - scroll, i == focused));
        }
    }

    private void buildTabs() {
        var column = layout.tabs();
        int all = 0;
        int allWorn = 0;
        int y = column.y();
        int at = tabs.size();
        tabs.add(null);
        for (var each : cosmetics.categories()) {
            var items = cosmetics.items(each.id());
            int worn = worn(items);
            all += items.size();
            allWorn += worn;
            y += TAB_STEP;
            String id = each.id();
            tabs.add(new Control(new Bounds(column.x(), y, column.width() - 3, TAB_HEIGHT), Role.TAB, text(each.nameKey()),
                worn + "/" + items.size(), id.equals(category), false, 0, () -> pick(id), null, null));
        }
        tabs.set(at, new Control(new Bounds(column.x(), column.y(), column.width() - 3, TAB_HEIGHT), Role.TAB,
            text("cosmetics.all"), allWorn + "/" + all, category == null, false, 0, () -> pick(null), null, null));
    }

    private void pick(String id) {
        category = id;
        scroll = 0;
        focused = -1;
        select(null);
    }

    /** The cards of the chosen category, or of every category under its heading; returns the height they take. */
    private int buildGrid() {
        var list = layout.list();
        int cardWidth = layout.cardWidth();
        String needle = query.strip().toLowerCase(Locale.ROOT);
        boolean headings = category == null || !needle.isEmpty() || layout.tabs() == null;
        int y = list.y();
        for (var each : cosmetics.categories()) {
            if (!headings && !each.id().equals(category)) {
                continue;
            }
            List<Cosmetics.Item> shown = new ArrayList<>();
            for (var item : cosmetics.items(each.id())) {
                if (needle.isEmpty() || text(item.nameKey()).toLowerCase(Locale.ROOT).contains(needle)) {
                    shown.add(item);
                }
            }
            if (shown.isEmpty()) {
                continue;
            }
            if (headings) {
                controls.add(new Control(new Bounds(list.x(), y, list.width() - 4, HEADING_HEIGHT), Role.CATEGORY,
                    text(each.nameKey()), worn(shown) + "/" + shown.size(), false, false, 0, null, null, null));
                y += HEADING_STEP;
            }
            for (int i = 0; i < shown.size(); i++) {
                var item = shown.get(i);
                int column = i % layout.columns();
                if (column == 0 && i > 0) {
                    y += WardrobeLayout.CARD_HEIGHT + WardrobeLayout.CARD_GAP;
                }
                boolean worn = item.equipped().getAsBoolean();
                controls.add(new Control(new Bounds(list.x() + column * (cardWidth + WardrobeLayout.CARD_GAP), y, cardWidth,
                    WardrobeLayout.CARD_HEIGHT), Role.CARD, text(item.nameKey()), worn ? text("cosmetics.worn") : "",
                    worn, !item.settings().isEmpty(), 0, () -> item.equip().accept(!item.equipped().getAsBoolean()),
                    () -> select(item), item));
            }
            y += WardrobeLayout.CARD_HEIGHT + WardrobeLayout.CARD_GAP + 2;
        }
        if (controls.isEmpty()) {
            controls.add(new Control(new Bounds(list.x(), y, list.width() - 4, NOTE_STEP), Role.NOTE,
                text("cosmetics.empty"), "", false, false, 0, null, null, null));
            y += NOTE_STEP;
        }
        return y - list.y();
    }

    /** The item's description, its on switch and its settings; returns the height they take. */
    private int buildDetail() {
        var list = layout.list();
        int[] y = {list.y()};
        line(y, Role.ACTION, text("cosmetics.back"), "Esc", false, () -> select(null));
        boolean worn = detail.equipped().getAsBoolean();
        line(y, Role.TOGGLE, text("cosmetics.equip"), status(worn), worn, () -> detail.equip().accept(!detail.equipped().getAsBoolean()));
        String description = text(detail.descriptionKey());
        if (!description.isEmpty() && !description.equals(detail.descriptionKey())) {
            for (var part : font.getSplitter().splitLines(FormattedText.of(description), list.width() - 10,
                Style.EMPTY)) {
                controls.add(new Control(new Bounds(list.x(), y[0], list.width() - 4, NOTE_STEP), Role.NOTE,
                    part.getString(), "", false, false, 0, null, null, null));
                y[0] += NOTE_STEP;
            }
            y[0] += 4;
        }
        for (var setting : detail.settings()) {
            if (setting.group().isEmpty()) {
                addSetting(y, setting);
            }
        }
        return y[0] - list.y();
    }

    private void line(int[] y, Role role, String label, String value, boolean selected, Runnable action) {
        line(y, role, label, value, selected, 0, action);
    }

    private void line(int[] y, Role role, String label, String value, boolean selected, int swatch, Runnable action) {
        var list = layout.list();
        controls.add(new Control(new Bounds(list.x(), y[0], list.width() - 4, ROW_HEIGHT), role, label, value, selected,
            false, swatch, action, null, null));
        y[0] += ROW_STEP;
    }

    private void addSetting(int[] y, Setting<?> setting) {
        if (!setting.isVisible()) {
            return;
        }
        String label = text(setting.nameKey());
        switch (setting) {
            case GroupSetting group -> {
                if (group.hasToggle()) {
                    line(y, Role.TOGGLE, label, status(group.get()), group.get(), () -> group.set(!group.get()));
                } else {
                    line(y, Role.CATEGORY, label, "", false, null);
                }
                for (var child : group.children()) {
                    addSetting(y, child);
                }
            }
            case BooleanSetting flag -> line(y, Role.TOGGLE, label, status(flag.get()), flag.get(), () -> flag.set(!flag.get()));
            case EnumSetting<?> choice -> line(y, Role.SETTING, label, choiceLabel(choice), false, () -> cycle(choice));
            case FloatSetting number -> {
                String current = String.valueOf(number.get());
                line(y, Role.SETTING, label, current, false, () -> edit(label, current, input -> {
                    float value = Float.parseFloat(input);
                    if (!Float.isFinite(value)) {
                        throw new NumberFormatException(input);
                    }
                    number.set(value);
                }));
            }
            case IntSetting number -> {
                String current = String.valueOf(number.get());
                line(y, Role.SETTING, label, current, false, () -> edit(label, current, input -> number.set(Integer.parseInt(input))));
            }
            case ColorSetting color -> addColor(y, label, color.get(), color::set);
            case MultiColorSetting colors -> {
                line(y, Role.CATEGORY, label, "", false, null);
                for (int i = 0; i < MultiColor.SLOTS; i++) {
                    int slot = i;
                    addColor(y, text("cosmetics.color") + " " + (slot + 1), colors.value().get(slot), color -> colors.set(slot, color));
                }
            }
            case StringSetting string -> line(y, Role.SETTING, label, string.value(), false,
                () -> edit(label, string.value(), string::set));
            case ActionSetting action -> line(y, Role.ACTION, label, "", false, action::invoke);
            default -> { }
        }
    }

    private static <E extends Enum<E>> void cycle(EnumSetting<E> setting) {
        int next = (setting.options().indexOf(setting.value()) + 1) % setting.options().size();
        setting.set(setting.options().get(next));
    }

    private <E extends Enum<E>> String choiceLabel(EnumSetting<E> setting) {
        return text(setting.optionKey(setting.value()));
    }

    private void addColor(int[] y, String label, int argb, Consumer<Integer> set) {
        String hex = HexFormat.of().withUpperCase().toHexDigits(argb);
        line(y, Role.SETTING, label, hex, false, argb, () -> edit(label, hex, value -> {
            String digits = value.startsWith("#") ? value.substring(1) : value;
            if (digits.length() == 6) {
                // Six-digit input keeps the setting's alpha.
                set.accept(argb & 0xFF000000 | HexFormat.fromHexDigits(digits));
            } else if (digits.length() == 8) {
                set.accept(HexFormat.fromHexDigits(digits));
            } else {
                throw new IllegalArgumentException("Expected RRGGBB or AARRGGBB");
            }
        }));
    }

    private static int worn(List<Cosmetics.Item> items) {
        int worn = 0;
        for (var item : items) {
            if (item.equipped().getAsBoolean()) {
                worn++;
            }
        }
        return worn;
    }

    /** Opens the settings of the item {@code itemId}, if there is one, so the doll wears it (for screenshot runs). */
    void openItem(String itemId) {
        for (var each : cosmetics.categories()) {
            for (var item : cosmetics.items(each.id())) {
                if (item.id().equals(itemId)) {
                    category = each.id();
                    select(item);
                    return;
                }
            }
        }
    }

    private void select(Cosmetics.Item item) {
        detail = item;
        scroll = 0;
        focused = -1;
        dismissEditor();
    }

    // --- settings editor --------------------------------------------------------------------------

    private void edit(String label, String current, Consumer<String> action) {
        var box = layout.list();
        editor = new EditBox(font, box.x() + 4, box.bottom() - 38, box.width() - 9, 17, Component.literal(label));
        editor.setMaxLength(128);
        editor.setValue(current);
        editor.setFocused(true);
        editor.moveCursorToEnd(false);
        editor.setHighlightPos(0);
        apply = action;
        invalid = false;
    }

    private void submitEditor() {
        try {
            apply.accept(editor.getValue().strip());
            dismissEditor();
        } catch (IllegalArgumentException wrong) {
            invalid = true;
        }
    }

    private void dismissEditor() {
        editor = null;
        apply = null;
        invalid = false;
    }

    // --- scrolling --------------------------------------------------------------------------------

    private int maxScroll() {
        return Math.max(0, contentHeight - layout.list().height());
    }

    private int maxTabScroll() {
        var column = layout.tabs();
        return column == null ? 0 : Math.max(0, tabs.size() * TAB_STEP - column.height());
    }

    private Bounds thumb() {
        var list = layout.list();
        int max = maxScroll();
        if (max == 0) {
            return null;
        }
        int size = Math.max(14, list.height() * list.height() / (list.height() + max));
        return new Bounds(list.right() - 2, list.y() + (list.height() - size) * scroll / max, 2, size);
    }

    private Cosmetics.Item hoveredItem(double x, double y) {
        if (editor != null || !layout.list().contains(x, y)) {
            return null;
        }
        for (var control : controls) {
            if (control.item() != null && control.bounds().x() <= x && x < control.bounds().right()
                && control.bounds().y() - scroll <= y && y < control.bounds().bottom() - scroll) {
                return control.item();
            }
        }
        return null;
    }

    // --- input ------------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        var list = layout.list();
        if (editor != null) {
            if (list.contains(event.x(), event.y()) && event.y() >= list.bottom() - 19) {
                submitEditor();
            } else if (!editor.mouseClicked(event, doubleClick)) {
                dismissEditor();
            }
            return true;
        }
        if (super.mouseClicked(event, doubleClick)) {
            return true;
        }
        search.setFocused(false);
        setFocused(null);
        if (layout.doll().contains(event.x(), event.y())) {
            if (doubleClick) {
                turn = 0.0f;
                zoom = 1.0f;
            }
            turning = true;
            turnFrom = event.x();
            return true;
        }
        var column = layout.tabs();
        if (column != null && column.contains(event.x(), event.y())) {
            for (var tab : tabs) {
                if (hit(tab, event.x(), event.y() + tabScroll)) {
                    tab.action().run();
                    return true;
                }
            }
            return true;
        }
        if (list.contains(event.x(), event.y())) {
            for (int i = 0; i < controls.size(); i++) {
                var control = controls.get(i);
                if (!hit(control, event.x(), event.y() + scroll)) {
                    continue;
                }
                focused = i;
                boolean onMark = control.more() && event.x() >= control.bounds().right() - MARK
                    && event.y() + scroll < control.bounds().y() + MARK;
                if (control.secondary() != null && (event.button() == GLFW.GLFW_MOUSE_BUTTON_RIGHT || onMark)) {
                    control.secondary().run();
                } else if (control.action() != null && event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    control.action().run();
                }
                return true;
            }
        }
        return false;
    }

    private static boolean hit(Control control, double x, double y) {
        return control.bounds().contains(x, y);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (turning) {
            turn = (float) ((turn + (event.x() - turnFrom) * TURN_PER_PIXEL) % 360.0);
            turnFrom = event.x();
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        turning = false;
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (editor != null) {
            return false;
        }
        if (layout.doll().contains(x, y)) {
            zoom = Math.clamp(zoom * (float) Math.pow(1.12, vertical), MIN_ZOOM, MAX_ZOOM);
            return true;
        }
        var column = layout.tabs();
        if (column != null && column.contains(x, y)) {
            tabScroll = Math.clamp(tabScroll - (int) Math.round(vertical * TAB_STEP), 0, maxTabScroll());
            return true;
        }
        if (layout.list().contains(x, y)) {
            scroll = Math.clamp(scroll - (int) Math.round(vertical * ROW_STEP), 0, maxScroll());
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (editor != null) {
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                submitEditor();
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                dismissEditor();
                return true;
            }
            return editor.keyPressed(event);
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && detail != null) {
            select(null);
            return true;
        }
        if (search.isFocused() && key != GLFW.GLFW_KEY_ESCAPE) {
            return super.keyPressed(event);
        }
        if ((key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_UP) && !controls.isEmpty()) {
            moveFocus(key == GLFW.GLFW_KEY_DOWN ? 1 : -1);
            return true;
        }
        if (focused >= 0 && focused < controls.size()
            && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE)) {
            Runnable action = controls.get(focused).action();
            if (action != null) {
                action.run();
            }
            return true;
        }
        return super.keyPressed(event);
    }

    private void moveFocus(int step) {
        for (int i = focused < 0 ? (step > 0 ? 0 : controls.size() - 1) : focused + step; i >= 0 && i < controls.size(); i += step) {
            if (controls.get(i).action() != null) {
                focused = i;
                var box = controls.get(i).bounds();
                int top = box.y() - layout.list().y();
                if (top < scroll || top + box.height() > scroll + layout.list().height()) {
                    scroll = Math.clamp(top, 0, maxScroll());
                }
                return;
            }
        }
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (editor != null) {
            return editor.charTyped(event);
        }
        return super.charTyped(event);
    }

    @Override
    public void removed() {
        cosmetics.preview(null);
    }

    @Override
    public void onClose() {
        cosmetics.preview(null);
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }

    private String status(boolean on) {
        return text(on ? "cosmetics.on" : "cosmetics.off");
    }

    /** The text for {@code key}; a key that begins with {@code =} is a name that is shown as it is. */
    private String text(String key) {
        return key.startsWith("=") ? key.substring(1) : lang.get(key);
    }

    /** One clickable or plain row; {@code secondary} opens an item's settings, {@code item} is a card's. */
    private record Control(Bounds bounds, Role role, String label, String value, boolean selected, boolean more, int swatch,
                           Runnable action, Runnable secondary, Cosmetics.Item item) {

        CosmeticsView.Row row(int x, int y, boolean focus) {
            return new CosmeticsView.Row(new Bounds(x, y, bounds.width(), bounds.height()), role, label, value,
                selected || focus, swatch, more);
        }
    }
}
