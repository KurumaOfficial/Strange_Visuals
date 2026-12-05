package dev.kuruma.gui.style9;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.Style9Sound;
import dev.kuruma.api.client.Style9Sounds;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.FeatureSearch;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.Field;
import dev.kuruma.render.menu.ActivityPage;
import dev.kuruma.render.menu.FriendsPage;
import dev.kuruma.render.menu.ItemThemesPage;
import dev.kuruma.render.menu.MenuPaint;
import dev.kuruma.render.menu.MenuStylePicker;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.NamesPage;
import dev.kuruma.render.menu.ProfilesPage;
import dev.kuruma.render.menu.ThemesPage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.sounds.SoundSource;
import org.lwjgl.glfw.GLFW;

/**
 * Style 9's click menu, as its reference's: a row of panels, one per category, each a header with
 * the category's name over a list of its features; a feature is a gradient line that fills with
 * the enabled colour while it is on and unfolds its settings in place when pressed with the right
 * button. The game behind is tinted, with a gradient of the theme colour rising from the bottom.
 *
 * <p>Left press toggles a feature, right press unfolds it, middle press waits for its key; the wheel
 * scrolls the panel under the pointer. The search, the themes, friends and configs pages and the HUD
 * editor sit in a row under the panels, which every layout has (ADR-0026); a page opens as a panel
 * two columns wide over the row.
 *
 * <p>Panels are free-floating windows, as in the reference (ADR-0397): the left button on a header picks a panel up
 * and drops it where the pointer is let go (the place is kept in the config), the right button on a header rolls the
 * panel up or down, the middle button sends every panel back to the row it starts in. A panel that was picked up
 * is drawn over the others. Hovering a row and pressing in the menu may play the sounds chosen in the theme
 * (ADR-0396).
 *
 * <p>Departure from the reference, for the one shared pool of features: its menu has no themes, friends or
 * configs pages.
 */
final class Style9MenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    private static final int PANEL_WIDTH = 112;
    private static final int PANEL_GAP = 5;
    private static final int HEADER = 15;
    private static final int VIEW = 230;
    private static final int TOP = 30;
    private static final int BOTTOM = TOP + HEADER + VIEW + 8;
    private static final int SEARCH_WIDTH = 140;
    private static final int SEARCH_HEIGHT = 14;
    private static final int CHIP_WIDTH = 54;
    private static final int CHIP_GAP = 4;
    private static final int PAGE_WIDTH = 2 * PANEL_WIDTH + PANEL_GAP;
    private static final int PAGE_STEP = 26;
    private static final int DESIGN_HEIGHT = BOTTOM + SEARCH_HEIGHT + 6;
    private static final float EDGE = 4;
    private static final float SCROLL_STEP = 2 * Style9Item.ROW;
    private static final long OPEN_NS = 300_000_000L;
    private static final long CLOSE_NS = 160_000_000L;

    private enum Page {
        FEATURES("features"), THEMES("themes"), FRIENDS("friends"), CONFIGS("configs"), ACTIVITY("activity"), ITEMS("items");

        private final String key;

        Page(String key) {
            this.key = key;
        }
    }

    /** The page buttons beside the search, left to right; {@code null} is the HUD editor. */
    private static final Page[] CHIPS = {Page.THEMES, Page.FRIENDS, Page.CONFIGS, Page.ACTIVITY, null};

    private final class Column {
        final FeatureCategory category;
        final int homeX;
        float x;
        float y = TOP;
        boolean collapsed;
        final List<Style9FeatureLine> lines = new ArrayList<>();
        final List<Style9FeatureLine> shown = new ArrayList<>();
        float scroll;
        float shownScroll;
        float height;

        Column(FeatureCategory category, int x) {
            this.category = category;
            this.homeX = x;
            this.x = x;
        }

        /** The height of the features, as they are now, unfolded or not. */
        float content() {
            float total = 0;
            for (Style9FeatureLine line : shown) {
                total += line.height();
            }
            return total;
        }

        float viewport() {
            return collapsed ? 0 : Math.min(VIEW, content());
        }

        float maxScroll() {
            return Math.max(0, content() - VIEW);
        }
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final Style9Paint paint = new Style9Paint();
    private final Field search = new Field(ignored -> true, 48);
    private final NamesPage friends;
    private final NamesPage profiles;
    private final ActivityPage activity;
    private final ThemesPage themes;
    private final List<Column> columns = new ArrayList<>();
    /** The panels from the lowest to the topmost: the order they are drawn in, and, from the end, the order they are hit in. */
    private final List<Column> stack = new ArrayList<>();
    private Column dragging;
    private float grabX;
    private float grabY;
    private float pickedX;
    private float pickedY;
    private Style9FeatureLine soundedRow;
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final int designWidth;
    private final float centerX;
    private ItemThemesPage items;
    private Page page = Page.FEATURES;
    private float contentScroll;
    private float contentHeight;
    private float scale = 1;
    private float originX;
    private float originY;
    private double pointerX;
    private double pointerY;
    private long lastFrame;
    private float frames = 1;
    private long lastTransfer;
    private long openedAt;
    private long closingAt;
    private String language;
    private DesignPreset design;
    private float descriptionShown;
    private String description = "";

    Style9MenuScreen(GuiThemeContext context) {
        super(context);
        this.context = context;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        this.themes = new ThemesPage(this, context, this);
        List<FeatureCategory> kinds = new ArrayList<>();
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                kinds.add(kind);
            }
        }
        int columnsWidth = Math.max(PANEL_WIDTH, kinds.size() * (PANEL_WIDTH + PANEL_GAP) - PANEL_GAP);
        int bottomWidth = SEARCH_WIDTH + 2 * (CHIPS.length - CHIPS.length / 2) * (CHIP_WIDTH + CHIP_GAP) + 16;
        designWidth = Math.max(columnsWidth, bottomWidth);
        centerX = designWidth / 2f;
        int left = (designWidth - columnsWidth) / 2;
        for (int i = 0; i < kinds.size(); i++) {
            Column column = new Column(kinds.get(i), left + i * (PANEL_WIDTH + PANEL_GAP));
            float[] kept = memory.panelAt(column.category.name());
            if (kept != null) {
                column.x = Math.clamp(kept[0], 0, Math.max(0, designWidth - PANEL_WIDTH));
                column.y = Math.clamp(kept[1], 0, DESIGN_HEIGHT - HEADER);
            }
            columns.add(column);
            stack.add(column);
        }
        build();
    }

    /** Builds the feature lines, in the language and the order of the day. */
    private void build() {
        for (Column column : columns) {
            column.lines.clear();
            for (Feature feature : catalog.all()) {
                if (feature.visibleInMenu() && feature.category() == column.category) {
                    column.lines.add(new Style9FeatureLine(feature, catalog, memory, this));
                }
            }
            column.lines.sort(Comparator.comparing(Style9FeatureLine::label, String.CASE_INSENSITIVE_ORDER));
        }
        refresh();
    }

    private void refresh() {
        String query = FeatureSearch.normalise(search.text().strip());
        for (Column column : columns) {
            column.shown.clear();
            for (Style9FeatureLine line : column.lines) {
                if (query.isEmpty() || FeatureSearch.matches(line.feature(), context.localization(), query)) {
                    column.shown.add(line);
                }
            }
            column.scroll = Math.clamp(column.scroll, 0, column.maxScroll());
        }
    }

    @Override
    protected void init() {
        place(1);
    }

    private void place(float animationScale) {
        float fit = Math.min(1, Math.min((width / 2f - EDGE) / centerX, (height / 2f - EDGE) / (DESIGN_HEIGHT / 2f)));
        scale = Math.max(0.01f, fit) * animationScale;
        originX = width / 2f - centerX * scale;
        originY = height / 2f - DESIGN_HEIGHT / 2f * scale;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        paint.graphics(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        String currentLanguage = context.localization().language();
        DesignPreset currentDesign = context.theme().guiDesign();
        if (!currentLanguage.equals(language) || design != currentDesign) {
            language = currentLanguage;
            design = currentDesign;
            build();
        }
        if (closingAt != 0 && now - closingAt >= CLOSE_NS) {
            super.onClose();
            return;
        }
        float motion;
        float fade;
        if (closingAt == 0) {
            float t = Math.min(1, (now - openedAt) / (float) OPEN_NS);
            fade = t;
            motion = 0.92f + 0.08f * (t >= 1 ? 1 : 1 - (float) Math.pow(2, -10 * t));
        } else {
            float t = Math.min(1, (now - closingAt) / (float) CLOSE_NS);
            fade = 1 - t;
            motion = 0.94f + 0.06f * (1 + (float) Math.cos(Math.PI * t)) / 2;
        }
        place(motion);
        pointerX = (mouseX - originX) / scale;
        pointerY = (mouseY - originY) / scale;
        drawBackdrop(graphics, fade);
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY).scale(scale, scale);
        Style9FeatureLine hovered = null;
        for (int i = 0; i < stack.size(); i++) {
            Style9FeatureLine over = drawColumn(graphics, stack.get(i));
            if (over != null) {
                hovered = over;
            }
        }
        hoverSound(hovered);
        drawDescription(hovered);
        drawBottom();
        if (page != Page.FEATURES) {
            drawPage(graphics);
        }
        graphics.pose().popMatrix();
    }

    /** The tint over the game and the gradient of the theme colour rising from the bottom. */
    private void drawBackdrop(GuiGraphics graphics, float fade) {
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8);
        }
        int tint = Style9Paint.alpha(paint.tint(), Math.round((paint.tint() >>> 24) * fade));
        Draw.rect(graphics, 0, 0, width, height, tint);
        int bottom = Style9Paint.alpha(paint.gradientBottom(), Math.round((paint.gradientBottom() >>> 24) * fade));
        Draw.gradientRect(graphics, 0, 0, width, height, 0, bottom & 0xFFFFFF, bottom & 0xFFFFFF, bottom, bottom);
    }

    /** Draws a panel; returns its feature line under the pointer. */
    private Style9FeatureLine drawColumn(GuiGraphics graphics, Column column) {
        for (Style9FeatureLine line : column.shown) {
            line.animate();
        }
        float max = column.maxScroll();
        column.scroll = Math.clamp(column.scroll, 0, max);
        column.shownScroll = Math.clamp(settle(ease(column.shownScroll, column.scroll, 0.3f), column.scroll), 0, max);
        float view = column.viewport();
        column.height = column.collapsed ? HEADER : HEADER + Math.max(view, Style9Item.ROW);
        float x = column.x;
        float y0 = column.y;
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, y0, PANEL_WIDTH, column.height, 0);
        }
        paint.rect(x, y0, PANEL_WIDTH, HEADER, 0, paint.header());
        String title = lang(column.category.nameKey());
        paint.line(title, x + (PANEL_WIDTH - paint.width(title)) / 2, y0 + 3.2f, paint.text());
        if (column.collapsed) {
            return null;
        }
        paint.rect(x, y0 + HEADER, PANEL_WIDTH, column.height - HEADER, 0, paint.body());
        float top = y0 + HEADER;
        if (column.shown.isEmpty()) {
            if (!search.text().isBlank()) {
                String text = widgetText("no_match");
                paint.line(text, x + (PANEL_WIDTH - paint.width(text)) / 2, top + 3, paint.dim());
            }
            return null;
        }
        graphics.enableScissor((int) x, (int) top, (int) x + PANEL_WIDTH, (int) Math.ceil(top + view));
        Style9FeatureLine hovered = null;
        boolean pointing = page == Page.FEATURES && dragging == null && inside(pointerX, pointerY, x, top, PANEL_WIDTH, view)
            && columnAt(pointerX, pointerY) == column;
        float y = top - column.shownScroll;
        for (Style9FeatureLine line : column.shown) {
            float height = line.height();
            if (y + height >= top && y <= top + view) {
                line.draw(paint, x, y, PANEL_WIDTH, pointing ? pointerX : -1e6, pointing ? pointerY : -1e6);
                if (pointing && line.overRow(pointerX, pointerY, x, y, PANEL_WIDTH)) {
                    hovered = line;
                }
            }
            y += height;
        }
        graphics.disableScissor();
        return hovered;
    }

    /** Plays the chosen hover sound when the pointer comes onto another feature row. */
    private void hoverSound(Style9FeatureLine hovered) {
        if (hovered == soundedRow) {
            return;
        }
        soundedRow = hovered;
        if (hovered != null) {
            Style9Sounds chosen = context.theme().style9Sounds();
            menuSound(chosen.hover(), chosen.hoverVolume());
        }
    }

    /** Plays one of the menu's chosen sounds; nothing when it is off. Client thread, no allocation. */
    private void menuSound(Style9Sound sound, float volume) {
        String event = sound.event();
        if (event != null && volume > 0) {
            context.sounds().playFlat(event, SoundSource.MASTER, volume, 1.0f);
        }
    }

    private void clickSound(int button) {
        Style9Sounds chosen = context.theme().style9Sounds();
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            menuSound(chosen.leftClick(), chosen.leftClickVolume());
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            menuSound(chosen.rightClick(), chosen.rightClickVolume());
        }
    }

    /** The topmost panel under the point, or {@code null}. */
    private Column columnAt(double px, double py) {
        for (int i = stack.size() - 1; i >= 0; i--) {
            Column column = stack.get(i);
            if (inside(px, py, column.x, column.y, PANEL_WIDTH, column.height)) {
                return column;
            }
        }
        return null;
    }

    /** The hovered feature's description, above the panels. */
    private void drawDescription(Style9FeatureLine hovered) {
        String wanted = null;
        if (hovered != null && context.localization().has(hovered.feature().descriptionKey())) {
            wanted = lang(hovered.feature().descriptionKey());
        }
        if (wanted != null) {
            description = wanted;
        }
        descriptionShown = settle(ease(descriptionShown, wanted != null ? 1 : 0, 0.5f), wanted != null ? 1 : 0);
        String shown = descriptionShown > 0.004f && !description.isEmpty() ? description : clientName();
        int alpha = shown == description ? Math.round(255 * descriptionShown) : 255;
        float size = Math.min(Style9Paint.SIZE + 1, Style9Paint.SIZE * (designWidth - 8) / Math.max(1, paint.measure(Style9Paint.SIZE, shown)));
        paint.line(size, shown, centerX - paint.measure(size, shown) / 2, TOP - 15, Style9Paint.alpha(paint.text(), alpha));
    }

    private void drawBottom() {
        float searchX = centerX - SEARCH_WIDTH / 2f;
        paint.rect(searchX, BOTTOM, SEARCH_WIDTH, SEARCH_HEIGHT, 0, paint.body());
        paint.border(searchX, BOTTOM, SEARCH_WIDTH, SEARCH_HEIGHT, 0, 0.5f, paint.accent(120));
        search.draw(paint, searchX, BOTTOM, SEARCH_WIDTH, SEARCH_HEIGHT, widgetText("search"), null);
        for (int i = 0; i < CHIPS.length; i++) {
            Page target = CHIPS[i];
            float x = chipX(i);
            boolean active = target != null && (page == target || page == Page.ITEMS && target == Page.THEMES);
            boolean over = inside(pointerX, pointerY, x, BOTTOM, CHIP_WIDTH, SEARCH_HEIGHT);
            paint.rect(x, BOTTOM, CHIP_WIDTH, SEARCH_HEIGHT, 0, active ? paint.enabled() : over ? paint.button() : paint.header());
            String label = widgetText(target == null ? "hud" : target.key);
            paint.line(label, x + (CHIP_WIDTH - paint.width(label)) / 2, BOTTOM + 2.5f,
                active ? paint.enabledText() : paint.text());
        }
    }

    private float chipX(int index) {
        float searchX = centerX - SEARCH_WIDTH / 2f;
        return index < 2
            ? searchX - (2 - index) * (CHIP_WIDTH + CHIP_GAP)
            : searchX + SEARCH_WIDTH + CHIP_GAP + (index - 2) * (CHIP_WIDTH + CHIP_GAP);
    }

    private float pageX() {
        return centerX - PAGE_WIDTH / 2f;
    }

    private int pageLeft() {
        return Math.round(pageX() + (PAGE_WIDTH - ThemesPage.CARD_WIDTH) / 2f);
    }

    private int pageClipTop() {
        return TOP + HEADER + 2;
    }

    private int pageClipBottom() {
        return TOP + HEADER + VIEW - 2;
    }

    private float pageTop() {
        return TOP + HEADER + 4 - contentScroll;
    }

    private void drawPage(GuiGraphics graphics) {
        float x = pageX();
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, TOP, PAGE_WIDTH, HEADER + VIEW, 0);
        }
        paint.rect(x, TOP, PAGE_WIDTH, HEADER + VIEW, 0, paint.bg());
        paint.rect(x, TOP, PAGE_WIDTH, HEADER, 0, paint.header());
        String title = page == Page.ITEMS ? lang(items.setting().nameKey()) : widgetText(page.key);
        paint.line(title, centerX - paint.width(title) / 2, TOP + 3.2f, paint.text());
        int clipTop = pageClipTop();
        int clipBottom = pageClipBottom();
        graphics.enableScissor(Math.round(x), clipTop, Math.round(x + PAGE_WIDTH), clipBottom);
        int left = pageLeft();
        float top = pageTop();
        NamesPage names = namesPage();
        if (names != null) {
            contentHeight = names.draw(paint, left, top, pointerX, pointerY);
        } else if (page == Page.ITEMS) {
            contentHeight = items.draw(paint, left, top, clipTop, clipBottom - clipTop, pointerX, pointerY);
        } else if (page == Page.ACTIVITY) {
            activity.draw(paint, x + 8, clipTop, PAGE_WIDTH - 16, clipBottom - clipTop, pointerX, pointerY, 7);
            contentHeight = 0;
        } else {
            contentHeight = themes.draw(paint, left, top, clipTop, clipBottom, pointerX, pointerY);
        }
        graphics.disableScissor();
        contentScroll = Math.clamp(contentScroll, 0, Math.max(0, contentHeight - (clipBottom - clipTop) + 4));
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closingAt != 0) {
            return true;
        }
        double x = (event.x() - originX) / scale;
        double y = (event.y() - originY) / scale;
        int button = event.button();
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressChip(x, y)) {
            return true;
        }
        if (search.click(x, y, centerX - SEARCH_WIDTH / 2f, BOTTOM, SEARCH_WIDTH, SEARCH_HEIGHT)) {
            show(Page.FEATURES);
            search.focus(true);
            return true;
        }
        if (page != Page.FEATURES) {
            if (inside(x, y, pageX(), TOP, PAGE_WIDTH, HEADER + VIEW)) {
                pressPage(x, y, button);
            } else {
                show(Page.FEATURES);
            }
            return true;
        }
        search.focus(false);
        Style9FeatureLine target = null;
        float targetY = 0;
        Column hit = columnAt(x, y);
        boolean header = hit != null && y < hit.y + HEADER;
        if (hit != null && !header) {
            float top = hit.y + HEADER;
            if (inside(x, y, hit.x, top, PANEL_WIDTH, hit.viewport())) {
                float lineY = top - hit.shownScroll;
                for (Style9FeatureLine line : hit.shown) {
                    if (y >= lineY && y < lineY + line.height()) {
                        target = line;
                        targetY = lineY;
                        break;
                    }
                    lineY += line.height();
                }
            }
        }
        for (Column column : columns) {
            for (Style9FeatureLine line : column.shown) {
                if (line != target) {
                    if (line.pressElsewhere(button)) {
                        return true;
                    }
                    line.stopListening();
                }
            }
        }
        if (header) {
            pressHeader(hit, x, y, button);
            clickSound(button);
        } else if (target != null) {
            clickSound(button);
            target.press(x, y, hit.x, targetY, PANEL_WIDTH, button);
        }
        return true;
    }

    /** A press on a panel's header: pick it up, roll it, or send all panels home (ADR-0397). */
    private void pressHeader(Column column, double x, double y, int button) {
        switch (button) {
            case GLFW.GLFW_MOUSE_BUTTON_LEFT -> {
                stack.remove(column);
                stack.add(column);
                dragging = column;
                grabX = (float) x - column.x;
                grabY = (float) y - column.y;
                pickedX = column.x;
                pickedY = column.y;
            }
            case GLFW.GLFW_MOUSE_BUTTON_RIGHT -> {
                column.collapsed = !column.collapsed;
                stack.remove(column);
                stack.add(column);
            }
            case GLFW.GLFW_MOUSE_BUTTON_MIDDLE -> {
                memory.forgetPanels();
                for (Column each : columns) {
                    each.x = each.homeX;
                    each.y = TOP;
                }
                columns.forEach(stack::remove);
                stack.addAll(columns);
            }
            default -> {
            }
        }
    }

    private boolean pressChip(double x, double y) {
        for (int i = 0; i < CHIPS.length; i++) {
            if (inside(x, y, chipX(i), BOTTOM, CHIP_WIDTH, SEARCH_HEIGHT)) {
                Page target = CHIPS[i];
                if (target == null) {
                    context.client().setScreen(new ChatScreen("", false));
                } else {
                    show(page == target || page == Page.ITEMS && target == Page.THEMES ? Page.FEATURES : target);
                }
                return true;
            }
        }
        return false;
    }

    private void pressPage(double x, double y, int button) {
        if (y < pageClipTop() || y >= pageClipBottom()) {
            blurPage();
            return;
        }
        NamesPage names = namesPage();
        int left = pageLeft();
        if (names != null) {
            names.click(x, y, left, pageTop(), button);
        } else if (page == Page.ITEMS) {
            if (items.click(x, y, left, pageTop(), button)) {
                show(Page.FEATURES);
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= left && x < left + ThemesPage.CARD_WIDTH) {
            themes.choose(y - pageTop());
        }
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        double x = (event.x() - originX) / scale;
        double y = (event.y() - originY) / scale;
        pointerX = x;
        pointerY = y;
        if (page != Page.FEATURES) {
            return true;
        }
        if (dragging != null) {
            dragging.x = Math.clamp((float) x - grabX, 0, Math.max(0, designWidth - PANEL_WIDTH));
            dragging.y = Math.clamp((float) y - grabY, 0, DESIGN_HEIGHT - HEADER);
            return true;
        }
        for (Column column : columns) {
            float lineY = column.y + HEADER - column.shownScroll;
            for (Style9FeatureLine line : column.shown) {
                line.drag(x, y, column.x, lineY, PANEL_WIDTH);
                lineY += line.height();
            }
        }
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        releaseAll();
        return true;
    }

    private void releaseAll() {
        if (dragging != null) {
            if (dragging.x != pickedX || dragging.y != pickedY) {
                memory.setPanelAt(dragging.category.name(), dragging.x, dragging.y);
            }
            dragging = null;
        }
        for (Column column : columns) {
            column.lines.forEach(Style9FeatureLine::release);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = (mouseX - originX) / scale;
        double y = (mouseY - originY) / scale;
        if (page != Page.FEATURES) {
            if (inside(x, y, pageX(), TOP, PAGE_WIDTH, HEADER + VIEW)) {
                contentScroll -= (float) scrollY * PAGE_STEP;
            }
            return true;
        }
        Column column = columnAt(x, y);
        if (column == null) {
            return false;
        }
        column.scroll = Math.clamp(column.scroll - (float) scrollY * SCROLL_STEP, 0, column.maxScroll());
        return true;
    }

    private Style9FeatureLine listening() {
        for (Column column : columns) {
            for (Style9FeatureLine line : column.shown) {
                if (line.listening()) {
                    return line;
                }
            }
        }
        return null;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (closingAt != 0) {
            return true;
        }
        int key = event.key();
        Style9FeatureLine waiting = page == Page.FEATURES ? listening() : null;
        if (waiting != null && waiting.key(key)) {
            return true;
        }
        if (search.typing() && event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
            search.insert(context.client().keyboardHandler.getClipboard());
            refresh();
            return true;
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_A && search.selectAll()) {
            return true;
        }
        if (search.key(key, null, null)) {
            refresh();
            return true;
        }
        NamesPage names = namesPage();
        if (names != null && names.typing() && names.key(key) || page == Page.ITEMS && items.typing() && items.key(key)) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && page != Page.FEATURES) {
            show(Page.FEATURES);
            return true;
        }
        if (event.hasControlDown() && controlKey(key)) {
            return true;
        }
        return MenuStylePicker.key(event, context, this) || super.keyPressed(event);
    }

    private boolean controlKey(int key) {
        switch (key) {
            case GLFW.GLFW_KEY_F -> {
                show(Page.FEATURES);
                search.focus(true);
            }
            case GLFW.GLFW_KEY_C, GLFW.GLFW_KEY_V -> transfer(key == GLFW.GLFW_KEY_C);
            default -> {
                return false;
            }
        }
        return true;
    }

    private void transfer(boolean copy) {
        long now = System.nanoTime();
        if (now - lastTransfer < 150_000_000L) {
            return;
        }
        if (copy) {
            Feature feature = pointedFeature();
            if (feature == null) {
                return;
            }
            context.client().keyboardHandler.setClipboard(transfer.copy(feature.id()));
        } else {
            transfer.paste(context.client().keyboardHandler.getClipboard());
        }
        lastTransfer = now;
    }

    /** The feature whose line, or whose unfolded settings, are under the pointer. */
    private Feature pointedFeature() {
        Column column = columnAt(pointerX, pointerY);
        if (column == null || !inside(pointerX, pointerY, column.x, column.y + HEADER, PANEL_WIDTH, column.viewport())) {
            return null;
        }
        float lineY = column.y + HEADER - column.shownScroll;
        for (Style9FeatureLine line : column.shown) {
            if (pointerY >= lineY && pointerY < lineY + line.height()) {
                return line.feature();
            }
            lineY += line.height();
        }
        return null;
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (closingAt != 0) {
            return true;
        }
        int code = event.codepoint();
        Style9FeatureLine waiting = page == Page.FEATURES ? listening() : null;
        if (waiting != null && waiting.type(code)) {
            return true;
        }
        if (search.type(code)) {
            refresh();
            return true;
        }
        NamesPage names = namesPage();
        if (names != null && names.type(code) || page == Page.ITEMS && items.type(code)) {
            return true;
        }
        return super.charTyped(event);
    }

    private NamesPage namesPage() {
        return switch (page) {
            case FRIENDS -> friends;
            case CONFIGS -> profiles;
            default -> null;
        };
    }

    private void show(Page target) {
        blurPage();
        search.focus(false);
        if (target != page) {
            releaseAll();
            contentScroll = 0;
            page = target;
            if (target == Page.ACTIVITY) {
                activity.open();
            }
        }
    }

    private void blurPage() {
        NamesPage names = namesPage();
        if (names != null) {
            names.stopTyping();
        }
        if (page == Page.ITEMS) {
            items.stopTyping();
        }
    }

    /** Ends an easing within a thousandth of its target, so a settled value stops changing. */
    private static float settle(float value, float target) {
        return Math.abs(value - target) < 0.001f ? target : value;
    }

    private static boolean inside(double px, double py, float x, float y, float width, float height) {
        return px >= x && py >= y && px < x + width && py < y + height;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The menu paints its own backdrop.
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void added() {
        super.added();
        openedAt = System.nanoTime();
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (closingAt == 0) {
            closingAt = System.nanoTime();
            releaseAll();
        }
    }

    @Override
    public void removed() {
        releaseAll();
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        FeatureCategory category = columns.isEmpty() ? null : columns.getFirst().category;
        for (Column column : columns) {
            if (column.shown.stream().anyMatch(Style9FeatureLine::unfolded)) {
                category = column.category;
                break;
            }
        }
        return new MenuState(category, page == Page.ITEMS ? "features" : page.key, search.text(), 0);
    }

    @Override
    public void restoreState(MenuState state) {
        page = switch (state.tab() == null ? "" : state.tab()) {
            case "themes" -> Page.THEMES;
            case "friends" -> Page.FRIENDS;
            case "configs" -> Page.CONFIGS;
            case "activity" -> Page.ACTIVITY;
            default -> Page.FEATURES;
        };
        search.text(state.searchQuery() == null ? "" : state.searchQuery());
        refresh();
    }

    @Override
    public String lang(String key) {
        return context.localization().get(key);
    }

    @Override
    public String widgetText(String key) {
        return lang(widgetKeys.computeIfAbsent(key, name -> Style9GuiProvider.PREFIX + name));
    }

    @Override
    public float ease(float from, float to, float factor) {
        return to + (from - to) * (float) Math.pow(1 - factor, frames);
    }

    @Override
    public void interfaceSound(InterfaceEvent event) {
        context.sounds().playInterface(event);
    }

    @Override
    public void openItemThemes(ItemThemesSetting setting) {
        items = new ItemThemesPage(this, setting);
        show(Page.ITEMS);
    }
}
