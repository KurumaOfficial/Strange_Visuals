package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.client.Friends;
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
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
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
import org.lwjgl.glfw.GLFW;

/**
 * The panel layout of style 5's click menu (its {@code UI} module, GUI style {@code Panel}): a
 * column per category, 120 wide and 4 apart, centred on the screen with its top 125 above the
 * centre; a category's features as rows 20 high under a header 20 high in a column 250 high; the
 * feature's settings slide in over the list in the same column, under a "&lt; name" back label;
 * the hovered feature's description above the columns and the search 140 below the centre.
 *
 * <p>Left press toggles a feature, right press or the settings mark opens its settings, middle
 * press binds it; Alt shows the binds. Opening scales up from 0.9 over 450 ms (ease-out expo),
 * closing down to 0.92 over 220 ms (sine), as the reference.
 *
 * <p>Departures, each for quality: the reference's screen fit lerps the wrong way (a fit of 0.99
 * shrinks the menu to its 0.72 floor), so here the columns shrink exactly as far as the screen
 * needs; its HUD category has no column because its HUD is edited from the chat, here the HUD
 * features keep their column and the HUD editor has its own button; and its panel menu has no
 * themes, friends or configs, which every Kuruma layout has (ADR-0026), so they open from buttons
 * beside the search as a page two columns wide over the columns.
 */
public final class PanelMenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    private static final int COLUMN_WIDTH = 120;
    private static final int COLUMN_STEP = COLUMN_WIDTH + 4;
    private static final int HEADER = 20;
    private static final int OPEN_HEIGHT = 250;
    private static final int ROW = 20;
    private static final int RADIUS = 10;
    /** The design's centre lies this far below its top: room for the description above the columns. */
    private static final int CENTER_Y = 170;
    private static final int PANEL_TOP = CENTER_Y - 125;
    private static final int CONTENT_VIEW = OPEN_HEIGHT - HEADER;
    private static final int HEADER_SPACING = 12;
    private static final int SETTINGS_GAP = 10;
    private static final int SETTINGS_TOP = PANEL_TOP + HEADER + HEADER_SPACING;
    private static final int SETTINGS_HEIGHT = CONTENT_VIEW - HEADER_SPACING - SETTINGS_GAP;
    /** Rows are 102 wide; their values may run a few units past that, so the pane clips 4 from the edge. */
    private static final int PANE_INSET = (COLUMN_WIDTH - 102) / 2;
    private static final int SEARCH_WIDTH = 150;
    private static final int SEARCH_HEIGHT = 18;
    private static final int SEARCH_Y = CENTER_Y + 140;
    private static final int CHIP_WIDTH = 60;
    private static final int CHIP_GAP = 4;
    private static final int DESCRIPTION_TOP = CENTER_Y - 165;
    private static final float DESCRIPTION_SIZE = 9;
    private static final int PAGE_WIDTH = 2 * COLUMN_WIDTH + 4;
    private static final int PAGE_STEP = 26;
    private static final float EDGE = 4;
    private static final long OPEN_NS = 450_000_000L;
    private static final long CLOSE_NS = 220_000_000L;
    private static final long DESCRIPTION_NS = 220_000_000L;
    /** The client's mark and name at the left end of the bottom row, under the first column. */
    private static final int BRAND_WIDTH = COLUMN_WIDTH;
    /** Room the bottom part needs: the search and the five page buttons beside it, the brand at each side. */
    private static final int BOTTOM_WIDTH = SEARCH_WIDTH + 5 * (CHIP_WIDTH + CHIP_GAP) + 2 * (BRAND_WIDTH + 8);

    private enum Page {
        FEATURES("features"), THEMES("themes"), FRIENDS("friends"), CONFIGS("configs"), ACTIVITY("activity"), ITEMS("items");

        private final String key;

        Page(String key) {
            this.key = key;
        }
    }

    /** The page buttons beside the search, left to right; {@code null} is the HUD editor. */
    private static final Page[] CHIPS = {Page.THEMES, Page.FRIENDS, Page.CONFIGS, Page.ACTIVITY, null};

    private static final class Entry {
        final Feature feature;
        final boolean hasSettings;
        String name;
        String sortName;
        float hover;
        float toggle;
        float keys;

        Entry(Feature feature) {
            this.feature = feature;
            this.hasSettings = !feature.settingList().isEmpty();
        }
    }

    private final class Column {
        final FeatureCategory category;
        final int x;
        final List<Entry> entries = new ArrayList<>();
        final List<Entry> shown = new ArrayList<>();
        final MenuOptionPane pane;
        Entry active;
        Entry last;
        float scroll;
        float shownScroll;
        float slide;
        float header;

        Column(FeatureCategory category, int x) {
            this.category = category;
            this.x = x;
            this.pane = new MenuOptionPane(PanelMenuScreen.this,
                new Panel(x + PANE_INSET, SETTINGS_TOP, COLUMN_WIDTH - PANE_INSET - 4, SETTINGS_HEIGHT), false);
        }

        float contentTop() {
            return PANEL_TOP + HEADER + HEADER_SPACING * header;
        }

        boolean settingsView() {
            return active != null || last != null && slide > 0.01f;
        }

        float viewport() {
            return CONTENT_VIEW - HEADER_SPACING * header - (settingsView() ? SETTINGS_GAP : 0);
        }

        float maxScroll() {
            return Math.max(0, shown.size() * ROW - viewport());
        }
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final MenuPaint paint;
    private final String widgetPrefix;
    private final Field search = new Field(ignored -> true, 48);
    private final NamesPage friends;
    private final ActivityPage activity;
    private final NamesPage profiles;
    private final ThemesPage themes;
    private final List<Column> columns = new ArrayList<>();
    private final int designWidth;
    private final float centerX;
    private final Map<String, String> widgetKeys = new HashMap<>();
    private ItemThemesPage items;
    private Page page = Page.FEATURES;
    private Feature binding;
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
    private String descriptionTarget;
    private String description = "";
    private String previousDescription = "";
    private long descriptionChangedAt;
    private float descriptionShown;

    public PanelMenuScreen(GuiThemeContext context, MenuPaint paint, String widgetPrefix) {
        super(context);
        this.context = context;
        this.paint = paint;
        this.widgetPrefix = widgetPrefix;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.themes = new ThemesPage(this, context, this);
        List<FeatureCategory> kinds = new ArrayList<>();
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                kinds.add(kind);
            }
        }
        int columnsWidth = Math.max(COLUMN_WIDTH, kinds.size() * COLUMN_STEP - 4);
        designWidth = Math.max(columnsWidth, BOTTOM_WIDTH);
        centerX = designWidth / 2f;
        int left = (designWidth - columnsWidth) / 2;
        for (int i = 0; i < kinds.size(); i++) {
            Column column = new Column(kinds.get(i), left + i * COLUMN_STEP);
            for (Feature feature : catalog.all()) {
                if (feature.visibleInMenu() && feature.category() == column.category) {
                    column.entries.add(new Entry(feature));
                }
            }
            columns.add(column);
        }
        names();
        refresh();
        for (Column column : columns) {
            for (Entry entry : column.entries) {
                if (entry.hasSettings && memory.expanded(entry.feature.id())) {
                    column.active = entry;
                    column.last = entry;
                    column.pane.select(entry.feature);
                    column.slide = 1;
                    column.header = 1;
                    break;
                }
            }
        }
    }

    @Override
    protected void init() {
        place(1);
    }

    private void place(float animationScale) {
        float fit = Math.min(1, Math.min((width / 2f - EDGE) / centerX, (height / 2f - EDGE) / CENTER_Y));
        // Style 5's interface scale, at most what reaches the screen's edges (ADR-0445).
        float screenFit = Math.min(width / 2f / centerX, height / 2f / CENTER_Y);
        fit = CatalogMenuScreen.menuScale(Math.max(0.01f, fit), context.theme().style5MenuScale(), screenFit);
        scale = fit * animationScale;
        originX = width / 2f - centerX * scale;
        originY = height / 2f - CENTER_Y * scale;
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
            names();
            refresh();
        }
        if (closingAt != 0 && now - closingAt >= CLOSE_NS) {
            super.onClose();
            return;
        }
        float motion;
        if (closingAt == 0) {
            float t = Math.min(1, (now - openedAt) / (float) OPEN_NS);
            motion = 0.9f + 0.1f * (t >= 1 ? 1 : 1 - (float) Math.pow(2, -10 * t));
        } else {
            float t = Math.min(1, (now - closingAt) / (float) CLOSE_NS);
            motion = 0.92f + 0.08f * (1 + (float) Math.cos(Math.PI * t)) / 2;
        }
        place(motion);
        pointerX = (mouseX - originX) / scale;
        pointerY = (mouseY - originY) / scale;
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8);
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY).scale(scale, scale);
        Entry hovered = null;
        for (Column column : columns) {
            Entry over = drawColumn(graphics, column);
            if (over != null) {
                hovered = over;
            }
        }
        drawDescription(hovered, now);
        drawBottom();
        if (page != Page.FEATURES) {
            drawPage(graphics);
        }
        graphics.pose().popMatrix();
    }

    /** Draws a column; returns the row under the pointer while the column shows its list. */
    private Entry drawColumn(GuiGraphics graphics, Column column) {
        float target = column.active != null ? 1 : 0;
        column.slide = settle(ease(column.slide, target, 0.27f), target);
        column.header = settle(ease(column.header, target, 0.45f), target);
        if (column.active == null && column.slide < 0.01f) {
            column.last = null;
        }
        float max = column.maxScroll();
        column.scroll = Math.clamp(column.scroll, 0, max);
        column.shownScroll = Math.clamp(settle(ease(column.shownScroll, column.scroll, 0.25f), column.scroll), 0, max);
        int x = column.x;
        Draw.outerShadow(graphics, x, PANEL_TOP, COLUMN_WIDTH, OPEN_HEIGHT, RADIUS, 13, 0x5A000000);
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, PANEL_TOP, COLUMN_WIDTH, OPEN_HEIGHT, 8);
        }
        paint.panel(x, PANEL_TOP, COLUMN_WIDTH, OPEN_HEIGHT, RADIUS, paint.bg());
        String title = lang(column.category.nameKey());
        float titleSize = Fonts.fitSize(9, paint.measure(9, title), COLUMN_WIDTH - 12);
        paint.text(titleSize, title, x + (COLUMN_WIDTH - paint.measure(titleSize, title)) / 2, PANEL_TOP + 13.5f,
            paint.text());
        Entry settingsEntry = column.active != null ? column.active : column.last;
        if (settingsEntry != null && column.header > 0.01f) {
            boolean over = column.active != null && overBack(column);
            int alpha = Math.round((over ? 255 : 220) * column.header);
            float backX = x + 6 + (1 - column.header) * 6;
            paint.text(7.5f, "<", backX, PANEL_TOP + HEADER + 8, MenuPaint.alpha(paint.text(), alpha));
            paint.fittedText(8, settingsEntry.name, backX + paint.measure(7.5f, "<") + 4, PANEL_TOP + HEADER + 8,
                COLUMN_WIDTH - 24, MenuPaint.alpha(paint.text(), alpha));
        }
        float top = column.contentTop();
        float viewport = column.viewport();
        graphics.enableScissor(x, (int) top, x + COLUMN_WIDTH, (int) (top + viewport));
        Entry hovered = null;
        if (column.slide < 0.999f) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(-COLUMN_WIDTH * column.slide, 0);
            hovered = drawList(column, top, viewport);
            graphics.pose().popMatrix();
        }
        if (settingsEntry != null && column.slide > 0.001f) {
            float shift = COLUMN_WIDTH * (1 - column.slide);
            graphics.pose().pushMatrix();
            graphics.pose().translate(shift, 0);
            column.pane.draw(paint, pointerX - shift, pointerY);
            graphics.pose().popMatrix();
        }
        graphics.disableScissor();
        return hovered;
    }

    private Entry drawList(Column column, float top, float viewport) {
        int x = column.x;
        boolean pointing = page == Page.FEATURES && binding == null && column.slide < 0.01f
            && inside(pointerX, pointerY, x, top, COLUMN_WIDTH, viewport);
        boolean altDown = context.client().hasAltDown() && binding == null;
        Entry hovered = null;
        int separator = MenuPaint.alpha(paint.cardBorder(), 70);
        for (int i = 0; i < column.shown.size(); i++) {
            Entry entry = column.shown.get(i);
            float y = top - column.shownScroll + i * ROW;
            boolean visible = y + ROW >= top && y <= top + viewport;
            Feature feature = entry.feature;
            boolean enabled = catalog.isEnabled(feature.id());
            boolean over = pointing && pointerY >= y && pointerY < y + ROW;
            if (over) {
                hovered = entry;
            }
            int bind = feature.bindable() ? catalog.bind(feature.id()) : KeyBindSetting.UNBOUND;
            boolean showKeys = altDown && bind != KeyBindSetting.UNBOUND;
            entry.hover = settle(ease(entry.hover, over || enabled ? 1 : 0, 0.3f), over || enabled ? 1 : 0);
            entry.toggle = settle(ease(entry.toggle, enabled ? 1 : 0, 0.5f), enabled ? 1 : 0);
            entry.keys = settle(ease(entry.keys, showKeys ? 1 : 0, 0.3f), showKeys ? 1 : 0);
            if (!visible) {
                continue;
            }
            int nameAlpha = Math.round(200 + 55 * entry.hover);
            if (entry.keys > 0.2f) {
                nameAlpha = Math.max(170, Math.round(nameAlpha * (1 - entry.keys)));
            }
            int nameColor = MenuPaint.alpha(paint.text(), nameAlpha);
            float baseline = y + 13;
            if (feature == binding) {
                paint.text(8, widgetText("press"), x + 7, baseline, nameColor);
            } else {
                if (entry.toggle > 0.004f) {
                    paint.rect(x + COLUMN_WIDTH - 22, y + 7.5f, 5, 5, 2.5f,
                        MenuPaint.alpha(paint.accent(), Math.round(255 * entry.toggle)));
                }
                // Shown binds push the name right instead of covering it as the reference does.
                float push = entry.keys > 0.004f && bind != KeyBindSetting.UNBOUND
                    ? (paint.measure(8, SettingRows.keyName(bind)) + 5) * entry.keys : 0;
                if (push > 0) {
                    paint.graphics().enableScissor(x, (int) y, x + COLUMN_WIDTH - 26, (int) y + ROW);
                }
                paint.text(8, entry.name, x + 7 + push, baseline, nameColor);
                if (push > 0) {
                    paint.graphics().disableScissor();
                }
                if (entry.hasSettings) {
                    paint.icon("menu", x + COLUMN_WIDTH - 14, y + 5, 10, 10, nameColor);
                }
            }
            if (entry.keys > 0.004f && bind != KeyBindSetting.UNBOUND) {
                String key = SettingRows.keyName(bind);
                paint.text(8, key, x + 7 - (paint.measure(8, key) + 10) * (1 - entry.keys), baseline,
                    MenuPaint.alpha(paint.accent(), Math.round(255 * entry.keys)));
            }
            if (i < column.shown.size() - 1) {
                paint.rect(x + 4, y + ROW - 0.5f, COLUMN_WIDTH - 8, 0.5f, 0.25f, separator);
            }
        }
        if (column.shown.isEmpty() && !search.text().isBlank()) {
            String text = widgetText("no_match");
            paint.text(7, text, x + (COLUMN_WIDTH - paint.measure(7, text)) / 2, top + 16,
                MenuPaint.alpha(paint.text(), 155));
        }
        return hovered;
    }

    private void drawDescription(Entry hovered, long now) {
        String wanted = null;
        if (hovered != null && context.localization().has(hovered.feature.descriptionKey())) {
            wanted = lang(hovered.feature.descriptionKey());
        }
        if (wanted != null && !wanted.equals(descriptionTarget)) {
            previousDescription = descriptionTarget == null ? "" : description;
            description = wanted;
            descriptionChangedAt = now;
        }
        descriptionTarget = wanted;
        descriptionShown = settle(ease(descriptionShown, wanted != null ? 1 : 0, 0.55f), wanted != null ? 1 : 0);
        if (descriptionShown <= 0.004f || description.isEmpty()) {
            return;
        }
        float t = Math.min(1, (now - descriptionChangedAt) / (float) DESCRIPTION_NS);
        float progress = 1 - (1 - t) * (1 - t) * (1 - t);
        boolean animating = t < 1 && !previousDescription.isEmpty();
        float size = Fonts.fitSize(DESCRIPTION_SIZE,
            Math.max(paint.measure(DESCRIPTION_SIZE, description),
                animating ? paint.measure(DESCRIPTION_SIZE, previousDescription) : 0), designWidth);
        int alpha = Math.round(255 * descriptionShown);
        int color = MenuPaint.alpha(paint.text(), alpha);
        float baseline = DESCRIPTION_TOP + size * 0.75f;
        float currentWidth = paint.measure(size, description);
        if (!animating) {
            paint.text(size, description, centerX - currentWidth / 2, baseline, color);
            return;
        }
        // As the reference: the common start and end stay, the changed middle slides up and out
        // while the new one comes up from below.
        float previousWidth = paint.measure(size, previousDescription);
        float left = centerX - (previousWidth + (currentWidth - previousWidth) * progress) / 2;
        int prefix = commonPrefix(previousDescription, description);
        int suffix = commonSuffix(previousDescription, description, prefix);
        String head = description.substring(0, prefix);
        String oldMiddle = previousDescription.substring(prefix, previousDescription.length() - suffix);
        String newMiddle = description.substring(prefix, description.length() - suffix);
        String tail = description.substring(description.length() - suffix);
        float headWidth = paint.measure(size, head);
        float newWidth = paint.measure(size, newMiddle);
        float oldWidth = paint.measure(size, oldMiddle);
        float shift = size * 0.6f;
        paint.text(size, head, left, baseline, color);
        paint.text(size, tail, left + headWidth + newWidth, baseline, color);
        paint.text(size, oldMiddle, left + headWidth + (newWidth - oldWidth) / 2, baseline - shift * progress,
            MenuPaint.alpha(paint.text(), Math.round(alpha * (1 - progress))));
        paint.text(size, newMiddle, left + headWidth, baseline + shift * (1 - progress),
            MenuPaint.alpha(paint.text(), Math.round(alpha * progress)));
    }

    private static int commonPrefix(String a, String b) {
        int length = Math.min(a.length(), b.length());
        int i = 0;
        while (i < length && a.charAt(i) == b.charAt(i)) {
            i++;
        }
        if (i > 0 && i < length && Character.isLowSurrogate(b.charAt(i))) {
            i--;
        }
        return i;
    }

    private static int commonSuffix(String a, String b, int prefix) {
        int length = Math.min(a.length(), b.length()) - prefix;
        int i = 0;
        while (i < length && a.charAt(a.length() - 1 - i) == b.charAt(b.length() - 1 - i)) {
            i++;
        }
        if (i > 0 && i < length && Character.isLowSurrogate(b.charAt(b.length() - i))) {
            i--;
        }
        return i;
    }

    private void drawBottom() {
        int brandX = columns.isEmpty() ? 0 : Math.min(columns.getFirst().x, Math.round(chipX(0)) - 8 - BRAND_WIDTH);
        paint.rect(brandX, SEARCH_Y, 21, SEARCH_HEIGHT, 5, paint.accent());
        Draw.sprite(paint.graphics(), BrandMark.GUI, brandX + 4, SEARCH_Y + 2.5f, 13, 13, paint.bg() | 0xFF000000);
        paint.fittedText(9, clientName(), brandX + 27, SEARCH_Y + 12.5f, BRAND_WIDTH - 27, paint.text());
        float searchX = centerX - SEARCH_WIDTH / 2f;
        search.draw(paint, searchX, SEARCH_Y, SEARCH_WIDTH, SEARCH_HEIGHT, widgetText("search"), null);
        for (int i = 0; i < CHIPS.length; i++) {
            Page target = CHIPS[i];
            float x = chipX(i);
            boolean active = target != null && (page == target || page == Page.ITEMS && target == Page.THEMES);
            boolean over = inside(pointerX, pointerY, x, SEARCH_Y, CHIP_WIDTH, SEARCH_HEIGHT);
            paint.panel(x, SEARCH_Y, CHIP_WIDTH, SEARCH_HEIGHT, 5,
                active ? paint.main() : MenuPaint.alpha(paint.main(), over ? 190 : 85));
            String label = widgetText(target == null ? "hud" : target.key);
            float size = Fonts.fitSize(7, paint.measure(7, label), CHIP_WIDTH - 8);
            paint.text(size, label, x + (CHIP_WIDTH - paint.measure(size, label)) / 2, SEARCH_Y + 12,
                active ? paint.accent() : paint.text());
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
        return PANEL_TOP + HEADER + 2;
    }

    private int pageClipBottom() {
        return PANEL_TOP + OPEN_HEIGHT - 6;
    }

    private float pageTop() {
        return PANEL_TOP + HEADER + 4 - contentScroll;
    }

    private void drawPage(GuiGraphics graphics) {
        float x = pageX();
        Draw.outerShadow(graphics, x, PANEL_TOP, PAGE_WIDTH, OPEN_HEIGHT, RADIUS, 13, 0x5A000000);
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, PANEL_TOP, PAGE_WIDTH, OPEN_HEIGHT, 8);
        }
        paint.panel(x, PANEL_TOP, PAGE_WIDTH, OPEN_HEIGHT, RADIUS, paint.bg());
        String title = page == Page.ITEMS ? lang(items.setting().nameKey()) : widgetText(page.key);
        float size = Fonts.fitSize(9, paint.measure(9, title), PAGE_WIDTH - 12);
        paint.text(size, title, centerX - paint.measure(size, title) / 2, PANEL_TOP + 13.5f, paint.text());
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
        clampContent();
    }

    private void clampContent() {
        contentScroll = Math.clamp(contentScroll, 0,
            Math.max(0, contentHeight - (pageClipBottom() - pageClipTop()) + 4));
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closingAt != 0) {
            return true;
        }
        double x = (event.x() - originX) / scale;
        double y = (event.y() - originY) / scale;
        int button = event.button();
        if (binding != null) {
            catalog.setBind(binding.id(), button);
            binding = null;
            return true;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressChip(x, y)) {
            return true;
        }
        if (search.click(x, y, centerX - SEARCH_WIDTH / 2f, SEARCH_Y, SEARCH_WIDTH, SEARCH_HEIGHT)) {
            show(Page.FEATURES);
            search.focus(true);
            return true;
        }
        if (page != Page.FEATURES) {
            if (inside(x, y, pageX(), PANEL_TOP, PAGE_WIDTH, OPEN_HEIGHT)) {
                pressPage(x, y, button);
            } else {
                show(Page.FEATURES);
            }
            return true;
        }
        for (Column column : columns) {
            if (inside(x, y, column.x, PANEL_TOP, COLUMN_WIDTH, OPEN_HEIGHT)) {
                pressColumn(column, x, y, button);
                return true;
            }
        }
        return true;
    }

    private boolean pressChip(double x, double y) {
        for (int i = 0; i < CHIPS.length; i++) {
            if (inside(x, y, chipX(i), SEARCH_Y, CHIP_WIDTH, SEARCH_HEIGHT)) {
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

    private void pressColumn(Column column, double x, double y, int button) {
        if (column.active != null) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && overBack(column, x, y)) {
                closeSettings(column);
                return;
            }
            column.pane.click(x, y, button);
            return;
        }
        float top = column.contentTop();
        if (column.slide > 0.01f || !inside(x, y, column.x, top, COLUMN_WIDTH, column.viewport())) {
            return;
        }
        int index = (int) ((y - top + column.shownScroll) / ROW);
        if (index < 0 || index >= column.shown.size()) {
            return;
        }
        Entry entry = column.shown.get(index);
        Feature feature = entry.feature;
        boolean overSettings = x >= column.x + COLUMN_WIDTH - 12;
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && overSettings && entry.hasSettings
            || button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && entry.hasSettings) {
            openSettings(column, entry);
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            if (!feature.alwaysEnabled()) {
                catalog.toggle(feature.id());
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
            binding = feature;
        }
    }

    private boolean overBack(Column column) {
        return overBack(column, pointerX, pointerY);
    }

    private boolean overBack(Column column, double x, double y) {
        Entry entry = column.active;
        if (entry == null || column.header <= 0.01f) {
            return false;
        }
        float backX = column.x + 6 + (1 - column.header) * 6;
        float width = paint.measure(7.5f, "<") + 4 + Math.min(paint.measure(8, entry.name), COLUMN_WIDTH - 24);
        return inside(x, y, backX, PANEL_TOP + HEADER - 2, width, 11);
    }

    private void openSettings(Column column, Entry entry) {
        column.pane.select(entry.feature);
        column.active = entry;
        column.last = entry;
        memory.setExpanded(entry.feature.id(), true);
        interfaceSound(InterfaceEvent.GROUP_OPEN);
    }

    private void closeSettings(Column column) {
        column.pane.release();
        memory.setExpanded(column.active.feature.id(), false);
        column.active = null;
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
        } else if (page == Page.ACTIVITY) {
            return;
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= left && x < left + ThemesPage.CARD_WIDTH) {
            themes.choose(y - pageTop());
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        for (Column column : columns) {
            column.pane.release();
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = (mouseX - originX) / scale;
        double y = (mouseY - originY) / scale;
        if (page != Page.FEATURES) {
            if (inside(x, y, pageX(), PANEL_TOP, PAGE_WIDTH, OPEN_HEIGHT)) {
                contentScroll -= (float) scrollY * PAGE_STEP;
                clampContent();
            }
            return true;
        }
        for (Column column : columns) {
            if (inside(x, y, column.x, column.contentTop(), COLUMN_WIDTH, column.viewport())) {
                if (column.active != null) {
                    return column.pane.scroll(scrollY);
                }
                column.scroll = Math.clamp(column.scroll - (float) scrollY * ROW, 0, column.maxScroll());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (closingAt != 0) {
            return true;
        }
        int key = event.key();
        if (binding != null) {
            if (key != GLFW.GLFW_KEY_ESCAPE) {
                catalog.setBind(binding.id(), key == GLFW.GLFW_KEY_DELETE ? KeyBindSetting.UNBOUND : key);
            }
            binding = null;
            return true;
        }
        if (search.typing() && event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
            search.insert(context.client().keyboardHandler.getClipboard());
            refresh();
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
        if (page == Page.FEATURES) {
            for (Column column : columns) {
                if (column.active != null && column.pane.key(key)) {
                    return true;
                }
            }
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

    /** The feature under the pointer: a row of a list, or the feature whose settings a column shows. */
    private Feature pointedFeature() {
        for (Column column : columns) {
            if (!inside(pointerX, pointerY, column.x, PANEL_TOP, COLUMN_WIDTH, OPEN_HEIGHT)) {
                continue;
            }
            if (column.active != null) {
                return column.active.feature;
            }
            float top = column.contentTop();
            int index = (int) ((pointerY - top + column.shownScroll) / ROW);
            return pointerY >= top && index >= 0 && index < column.shown.size() ? column.shown.get(index).feature : null;
        }
        return null;
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (closingAt != 0) {
            return true;
        }
        int code = event.codepoint();
        if (search.type(code)) {
            refresh();
            return true;
        }
        NamesPage names = namesPage();
        if (names != null && names.type(code) || page == Page.ITEMS && items.type(code)) {
            return true;
        }
        if (page == Page.FEATURES) {
            for (Column column : columns) {
                if (column.active != null && column.pane.type(code)) {
                    return true;
                }
            }
        }
        return super.charTyped(event);
    }

    /** Localised row names, cut to the room beside the marks, and the lists sorted by them, as the reference. */
    private void names() {
        float room = COLUMN_WIDTH - 7 - 26;
        for (Column column : columns) {
            for (Entry entry : column.entries) {
                String name = lang(entry.feature.nameKey());
                entry.sortName = name;
                if (paint.measure(8, name) > room) {
                    int end = name.length();
                    while (end > 0 && paint.measure(8, name.substring(0, end) + "...") > room) {
                        end = name.offsetByCodePoints(end, -1);
                    }
                    name = name.substring(0, end) + "...";
                }
                entry.name = name;
            }
            column.entries.sort(Comparator.comparing((Entry entry) -> entry.sortName, String.CASE_INSENSITIVE_ORDER));
        }
    }

    private void refresh() {
        String query = FeatureSearch.normalise(search.text().strip());
        for (Column column : columns) {
            column.shown.clear();
            for (Entry entry : column.entries) {
                if (query.isEmpty() || FeatureSearch.matches(entry.feature, context.localization(), query)) {
                    column.shown.add(entry);
                }
            }
            column.scroll = Math.clamp(column.scroll, 0, column.maxScroll());
        }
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
            for (Column column : columns) {
                column.pane.release();
            }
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
        // The columns paint their own backdrop.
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
            for (Column column : columns) {
                column.pane.release();
            }
        }
    }

    @Override
    public void removed() {
        for (Column column : columns) {
            column.pane.release();
        }
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        FeatureCategory category = columns.isEmpty() ? null : columns.getFirst().category;
        for (Column column : columns) {
            if (column.active != null) {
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
        return lang(widgetKeys.computeIfAbsent(key, name -> widgetPrefix + name));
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
