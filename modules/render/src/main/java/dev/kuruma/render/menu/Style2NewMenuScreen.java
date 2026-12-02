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
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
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
 * The "new" layout of style 2's click menu: a panel per category, 125 wide and 240 high, 14 apart,
 * centred on the screen with a header 28 high; a feature is a card 20 high and 22 apart, its name
 * centred, a dot at the right while it is on and a small arrow when it has settings; the search
 * (160 by 20) 12 below the panels, the hovered feature's description in a card under it and the
 * language switch above the last panel's right end.
 *
 * <p>Left press toggles a feature, right press opens its settings in the same panel under a back
 * arrow and the feature's name, middle press binds it. Opening raises the panels one after another
 * from the middle outwards (each slides up 60 and grows from 0.92) while everything fades in;
 * closing pulls them together and up (40, to 0.88) from the outer ones inwards, under a darkening
 * of the screen, as the reference.
 *
 * <p>Departures, each for quality: the reference's header press toggles the first feature of the
 * category (a placeholder in its code), here it does nothing; its theme drop-down, promo field and
 * hand-drawn settings rows are the client's own shared widgets here - the themes, friends and
 * configs open from buttons beside the search as a page two panels wide, the HUD editor from the
 * fourth button (every Kuruma layout has them, ADR-0026); Ctrl+Alt+Left/Right swaps this layout with
 * the classic one as the reference does.
 */
public final class Style2NewMenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    private static final int COLUMN_WIDTH = 125;
    private static final int COLUMN_GAP = 14;
    private static final int COLUMN_STEP = COLUMN_WIDTH + COLUMN_GAP;
    private static final int PANEL_HEIGHT = 240;
    private static final int HEADER = 28;
    private static final int SEPARATOR = 4;
    private static final int ROW = 20;
    private static final int ROW_STEP = 22;
    private static final int RADIUS = 6;
    /** The design's centre lies this far below its top: room above for the switch, below for the texts. */
    private static final int CENTER_Y = 205;
    private static final int PANEL_TOP = CENTER_Y - PANEL_HEIGHT / 2;
    private static final int LIST_TOP = PANEL_TOP + HEADER + SEPARATOR;
    private static final int LIST_HEIGHT = PANEL_HEIGHT - HEADER - SEPARATOR;
    private static final int BACK_HEIGHT = HEADER;
    private static final int SETTINGS_TOP = LIST_TOP + BACK_HEIGHT;
    private static final int SETTINGS_HEIGHT = LIST_HEIGHT - BACK_HEIGHT;
    /** Rows are 102 wide; the pane sits so that they are centred in the panel. */
    private static final int PANE_INSET = (COLUMN_WIDTH - 102) / 2;
    private static final int SEARCH_WIDTH = 160;
    private static final int SEARCH_HEIGHT = 20;
    private static final int SEARCH_Y = PANEL_TOP + PANEL_HEIGHT + 12;
    private static final int CHIP_WIDTH = 56;
    private static final int CHIP_GAP = 4;
    private static final int DESCRIPTION_TOP = SEARCH_Y + SEARCH_HEIGHT + 12;
    private static final float DESCRIPTION_SIZE = 7f;
    private static final float DESCRIPTION_LINE = 10;
    private static final int SWITCH_WIDTH = 52;
    private static final int SWITCH_HEIGHT = 16;
    private static final int PAGE_WIDTH = 2 * COLUMN_WIDTH + COLUMN_GAP;
    private static final int PAGE_STEP = 26;
    private static final float EDGE = 4;
    /** The reference raises its opening value by 0.03 and lowers its closing one by 0.035 per 60th of a second. */
    private static final float OPEN_NS = 1_000_000_000f / 60f / 0.03f;
    private static final float CLOSE_NS = 1_000_000_000f / 60f / 0.035f;
    private static final float TITLE = 8f;
    private static final float NAME = 7f;
    private static final float SHAKE_NS = 450_000_000f;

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
        String label;
        int labelBind = Integer.MIN_VALUE;
        float hover;
        float toggle;
        long shakeAt;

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
        float scroll;
        float shownScroll;
        /** Where the panel is drawn now: its centre, and its scale about it. */
        float centerX;
        float centerY = PANEL_TOP + PANEL_HEIGHT / 2f;
        float scaleNow = 1;
        float sizing;

        Column(FeatureCategory category, int x) {
            this.category = category;
            this.x = x;
            this.centerX = x + COLUMN_WIDTH / 2f;
            this.pane = new MenuOptionPane(Style2NewMenuScreen.this,
                new Panel(x + PANE_INSET, SETTINGS_TOP, COLUMN_WIDTH - 2 * PANE_INSET + 4, SETTINGS_HEIGHT), false);
        }

        float listTop() {
            return LIST_TOP + (active != null ? BACK_HEIGHT : 0);
        }

        float viewport() {
            return LIST_HEIGHT - (active != null ? BACK_HEIGHT : 0);
        }

        float maxScroll() {
            return Math.max(0, shown.size() * ROW_STEP - (ROW_STEP - ROW) - viewport());
        }

        /** A screen point in the design's space as the panel's own: the inverse of how it is drawn. */
        double localX(double x) {
            return (x - centerX) / scaleNow + this.x + COLUMN_WIDTH / 2.0;
        }

        double localY(double y) {
            return (y - centerY) / scaleNow + PANEL_TOP + PANEL_HEIGHT / 2.0;
        }
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final MenuPaint basePaint;
    private final FadingPaint paint;
    private final String widgetPrefix;
    private final String pairId;
    private final String ownId;
    private final Field search = new Field(ignored -> true, 48);
    private final NamesPage friends;
    private final NamesPage profiles;
    private final ThemesPage themes;
    private final ActivityPage activity;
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
    private float closeFrom = 1;
    private float open;
    private String language;
    private DesignPreset design;
    private String descriptionTarget;
    private String description = "";
    private final List<String> descriptionLines = new ArrayList<>();
    private float descriptionShown;
    private float switchSlide = -1;
    private float switchHoverRu;
    private float switchHoverEn;

    /**
     * @param ownId the id of this layout, and {@code pairId} the id of the layout Ctrl+Alt+Left/Right
     *     swaps it with
     */
    public Style2NewMenuScreen(GuiThemeContext context, MenuPaint paint, String widgetPrefix, String ownId,
                               String pairId) {
        super(context);
        this.context = context;
        this.basePaint = paint;
        this.paint = new FadingPaint(paint);
        this.widgetPrefix = widgetPrefix;
        this.ownId = ownId;
        this.pairId = pairId;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.themes = new ThemesPage(this, context, this);
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        List<FeatureCategory> kinds = new ArrayList<>();
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                kinds.add(kind);
            }
        }
        int columnsWidth = Math.max(COLUMN_WIDTH, kinds.size() * COLUMN_STEP - COLUMN_GAP);
        int bottomWidth = SEARCH_WIDTH + 4 * (CHIP_WIDTH + CHIP_GAP) + 2 * CHIP_GAP + 40;
        designWidth = Math.max(columnsWidth, bottomWidth);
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
                    column.pane.select(entry.feature);
                    break;
                }
            }
        }
    }

    @Override
    protected void init() {
        place();
    }

    private void place() {
        float fit = Math.min(1, Math.min((width / 2f - EDGE) / centerX, (height / 2f - EDGE) / CENTER_Y));
        scale = Math.max(0.01f, fit);
        originX = width / 2f - centerX * scale;
        originY = height / 2f - CENTER_Y * scale;
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        basePaint.graphics(graphics);
        paint.begin(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        String currentLanguage = context.localization().language();
        DesignPreset currentDesign = context.theme().guiDesign();
        if (!currentLanguage.equals(language) || design != currentDesign) {
            language = currentLanguage;
            design = currentDesign;
            names();
            refresh();
            description = "";
            descriptionTarget = null;
        }
        if (closingAt == 0) {
            open = Math.min(1, (now - openedAt) / OPEN_NS);
        } else {
            open = Math.max(0, closeFrom - (now - closingAt) / CLOSE_NS);
            if (open <= 0.001f) {
                super.onClose();
                return;
            }
        }
        float anim = easeOutQuart(open);
        if (anim <= 0.001f) {
            return;
        }
        paint.fade = anim;
        place();
        pointerX = (mouseX - originX) / scale;
        pointerY = (mouseY - originY) / scale;
        if (closingAt != 0) {
            int dark = Math.round((1 - anim) * 140);
            if (dark > 0) {
                graphics.fill(0, 0, width, height, dark << 24);
            }
        }
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8);
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY).scale(scale, scale);
        animatePanels();
        Entry hovered = null;
        for (Column column : columns) {
            if (column.sizing < 0.001f) {
                continue;
            }
            Entry over = drawColumn(graphics, column);
            if (over != null) {
                hovered = over;
            }
        }
        drawDescription(hovered);
        drawBottom();
        drawLanguageSwitch();
        if (page != Page.FEATURES) {
            drawPage(graphics);
        }
        graphics.pose().popMatrix();
    }

    /** Sets each panel's place, scale and progress from the opening or closing value, panels in turn. */
    private void animatePanels() {
        int count = columns.size();
        float middle = (count - 1) / 2f;
        boolean closing = closingAt != 0;
        float centerPanel = centerX;
        for (int i = 0; i < count; i++) {
            Column column = columns.get(i);
            float distance = Math.abs(i - middle);
            float raw;
            if (!closing) {
                float delay = distance * 0.12f;
                raw = Math.clamp((open - delay) / (1 - delay), 0f, 1f);
                column.sizing = easeOutQuart(raw);
            } else {
                float delay = (middle - distance) * 0.10f;
                raw = Math.clamp((1 - open - delay) / (1 - delay), 0f, 1f);
                column.sizing = 1 - easeOutQuart(raw);
            }
            if (column.sizing < 0.003f) {
                column.sizing = 0;
            }
            float pulled = closing ? 1 - open : 0;
            float cx = column.x + COLUMN_WIDTH / 2f;
            column.centerX = cx + (centerPanel - cx) * pulled;
            float slide = column.sizing < 0.001f ? 0 : closing ? (1 - column.sizing) * -40 : (1 - column.sizing) * 60;
            column.centerY = PANEL_TOP + PANEL_HEIGHT / 2f + slide;
            column.scaleNow = column.sizing < 0.001f ? 1
                : closing ? 0.88f + column.sizing * 0.12f : 0.92f + column.sizing * 0.08f;
        }
    }

    /** A panel's colour: the palette's window colour at the reference's opacity for the kind of theme. */
    private int surface(float tone) {
        var palette = context.theme().palette();
        float base;
        if (palette.mainGui() >>> 24 < 255) {
            base = 0.7f;
        } else if (basePaint.seeThrough()) {
            base = 0.6f;
        } else {
            base = palette.dark() ? 0.9f : 0.7f;
        }
        return MenuPaint.alpha(basePaint.bg(), Math.round(255 * base * tone));
    }

    /** Draws a panel at its animated place; returns the row under the pointer while it shows its list. */
    private Entry drawColumn(GuiGraphics graphics, Column column) {
        int x = column.x;
        graphics.pose().pushMatrix();
        graphics.pose().translate(column.centerX, column.centerY).scale(column.scaleNow, column.scaleNow)
            .translate(-(x + COLUMN_WIDTH / 2f), -(PANEL_TOP + PANEL_HEIGHT / 2f));
        double px = column.localX(pointerX);
        double py = column.localY(pointerY);
        column.scroll = Math.clamp(column.scroll, 0, column.maxScroll());
        column.shownScroll = Math.clamp(settle(ease(column.shownScroll, column.scroll, 0.25f), column.scroll), 0,
            column.maxScroll());
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, PANEL_TOP, COLUMN_WIDTH, PANEL_HEIGHT, 8);
        }
        paint.rect(x, PANEL_TOP, COLUMN_WIDTH, PANEL_HEIGHT, RADIUS, surface(0.85f * 0.9f));
        paint.icon(icon(column.category), x + 8, PANEL_TOP + 6, 12, 12, MenuPaint.alpha(paint.text(), 180));
        String title = lang(column.category.nameKey());
        float titleSize = Fonts.fitSize(TITLE, paint.measure(TITLE, title), COLUMN_WIDTH - 48);
        paint.text(titleSize, title, x + (COLUMN_WIDTH - paint.measure(titleSize, title)) / 2, PANEL_TOP + 17,
            MenuPaint.alpha(paint.text(), 220));
        Entry hovered = null;
        if (column.active != null) {
            drawBack(column, px, py);
            column.pane.draw(paint, px, py);
        } else {
            hovered = drawList(graphics, column, px, py);
        }
        graphics.pose().popMatrix();
        return hovered;
    }

    private static String icon(FeatureCategory category) {
        return switch (category) {
            case VISUALS -> "player";
            case WORLD, PARTICLES -> "world";
            case CLIENT -> "utilities";
            case HUD -> "interface";
            case OTHER, MCTIERS -> "other";
        };
    }

    private void drawBack(Column column, double px, double py) {
        int x = column.x;
        boolean over = overBack(column, px, py);
        int color = MenuPaint.alpha(paint.text(), over ? 255 : 220);
        paint.icon("arrow2", x + 6, LIST_TOP + 12, 6, 6, color);
        paint.fittedText(NAME, column.active.name, x + 18, LIST_TOP + 19, COLUMN_WIDTH - 28, color);
    }

    private boolean overBack(Column column, double px, double py) {
        Entry entry = column.active;
        if (entry == null) {
            return false;
        }
        float width = 4 + 6 + 6 + Math.min(paint.measure(NAME, entry.name), COLUMN_WIDTH - 28);
        return inside(px, py, column.x + 4, LIST_TOP, width, BACK_HEIGHT);
    }

    private Entry drawList(GuiGraphics graphics, Column column, double px, double py) {
        int x = column.x;
        float top = LIST_TOP;
        float viewport = LIST_HEIGHT;
        boolean pointing = page == Page.FEATURES && binding == null && inside(px, py, x, top, COLUMN_WIDTH, viewport);
        boolean searching = !search.text().isBlank();
        long now = System.nanoTime();
        graphics.enableScissor(x, (int) top, x + COLUMN_WIDTH, (int) (top + viewport));
        Entry hovered = null;
        for (int i = 0; i < column.shown.size(); i++) {
            Entry entry = column.shown.get(i);
            float y = top - column.shownScroll + i * ROW_STEP;
            Feature feature = entry.feature;
            boolean enabled = catalog.isEnabled(feature.id());
            boolean over = pointing && py >= y && py < y + ROW;
            if (over) {
                hovered = entry;
            }
            entry.hover = settle(ease(entry.hover, over ? 1 : 0, 0.3f), over ? 1 : 0);
            entry.toggle = settle(ease(entry.toggle, enabled ? 1 : 0, 0.5f), enabled ? 1 : 0);
            if (y + ROW < top || y > top + viewport) {
                continue;
            }
            float shake = entry.shakeAt == 0 ? 0 : Math.max(0, 1 - (now - entry.shakeAt) / SHAKE_NS);
            float dx = shake <= 0 ? 0 : (float) Math.sin(now / 18_000_000.0) * 2.5f * shake;
            paint.rect(x + 4 + dx, y, COLUMN_WIDTH - 8, ROW, 4,
                MenuPaint.alpha(basePaint.bg(), Math.round((0.6f + 0.4f * entry.hover) * 180)));
            if (searching) {
                paint.rect(x + 4 + dx, y + 3, 2.5f, ROW - 6, 1.5f, MenuPaint.alpha(paint.text(), 200));
            }
            int nameColor = MenuPaint.alpha(paint.text(), Math.round(220 + 35 * entry.toggle));
            float baseline = y + 13.5f;
            if (feature == binding) {
                String press = widgetText("press");
                paint.text(NAME, press, x + dx + (COLUMN_WIDTH - paint.measure(NAME, press)) / 2, baseline, nameColor);
            } else {
                String label = label(entry);
                paint.text(NAME, label, x + dx + (COLUMN_WIDTH - paint.measure(NAME, label)) / 2, baseline, nameColor);
                if (entry.toggle > 0.004f) {
                    paint.rect(x + COLUMN_WIDTH - 14 + dx, y + 7, 6, 6, 3,
                        MenuPaint.alpha(paint.text(), Math.round(255 * entry.toggle)));
                }
                if (entry.hasSettings) {
                    int arrow = MenuPaint.alpha(paint.text(), 140);
                    paint.rect(x + COLUMN_WIDTH - 22 + dx, y + 8, 4, 1.2f, 0.6f, arrow);
                    paint.rect(x + COLUMN_WIDTH - 21 + dx, y + 9.5f, 3, 1.2f, 0.6f, arrow);
                }
            }
        }
        if (column.shown.isEmpty() && searching) {
            String text = widgetText("no_match");
            paint.text(7, text, x + (COLUMN_WIDTH - paint.measure(7, text)) / 2, top + 16,
                MenuPaint.alpha(paint.text(), 155));
        }
        graphics.disableScissor();
        return hovered;
    }

    /** The row's name with its key in brackets when it has one, cut to the room beside the marks. */
    private String label(Entry entry) {
        int bind = entry.feature.bindable() ? catalog.bind(entry.feature.id()) : KeyBindSetting.UNBOUND;
        if (entry.label == null || bind != entry.labelBind) {
            entry.labelBind = bind;
            String text = bind == KeyBindSetting.UNBOUND ? entry.name
                : entry.name + " [" + SettingRows.keyName(bind) + "]";
            entry.label = cut(text, entry.hasSettings ? COLUMN_WIDTH - 36 : COLUMN_WIDTH - 30);
        }
        return entry.label;
    }

    private String cut(String text, float room) {
        if (paint.measure(NAME, text) <= room) {
            return text;
        }
        int end = text.length();
        while (end > 0 && paint.measure(NAME, text.substring(0, end) + "...") > room) {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, end) + "...";
    }

    private void drawDescription(Entry hovered) {
        String wanted = null;
        if (hovered != null && context.localization().has(hovered.feature.descriptionKey())) {
            wanted = lang(hovered.feature.descriptionKey());
        }
        if (wanted != null && !wanted.equals(descriptionTarget)) {
            description = wanted;
            wrap(description, Math.min(300, designWidth - 40));
        }
        descriptionTarget = wanted;
        descriptionShown = settle(ease(descriptionShown, wanted != null ? 1 : 0, 0.18f), wanted != null ? 1 : 0);
        if (descriptionShown <= 0.004f || descriptionLines.isEmpty()) {
            return;
        }
        float textWidth = 0;
        for (String line : descriptionLines) {
            textWidth = Math.max(textWidth, paint.measure(DESCRIPTION_SIZE, line));
        }
        float cardWidth = textWidth + 24;
        float cardHeight = 16 + descriptionLines.size() * DESCRIPTION_LINE;
        float cardX = centerX - cardWidth / 2;
        float cardY = DESCRIPTION_TOP + (1 - descriptionShown) * -8;
        float fade = descriptionShown;
        paint.fade *= fade;
        paint.rect(cardX, cardY, cardWidth, cardHeight, 6, MenuPaint.alpha(basePaint.bg(), 235));
        paint.border(cardX, cardY, cardWidth, cardHeight, 6, 0.35f, MenuPaint.alpha(basePaint.main(), 90));
        float baseline = cardY + 8 + DESCRIPTION_SIZE * 0.85f;
        for (String line : descriptionLines) {
            paint.text(DESCRIPTION_SIZE, line, centerX - paint.measure(DESCRIPTION_SIZE, line) / 2, baseline,
                paint.text());
            baseline += DESCRIPTION_LINE;
        }
        paint.fade /= fade;
    }

    private void wrap(String text, float maxWidth) {
        descriptionLines.clear();
        StringBuilder current = new StringBuilder();
        for (String word : text.split("\\s+")) {
            String candidate = current.isEmpty() ? word : current + " " + word;
            if (paint.measure(DESCRIPTION_SIZE, candidate) <= maxWidth || current.isEmpty()) {
                current.setLength(0);
                current.append(candidate);
            } else {
                descriptionLines.add(current.toString());
                current.setLength(0);
                current.append(word);
            }
        }
        if (!current.isEmpty()) {
            descriptionLines.add(current.toString());
        }
    }

    private void drawBottom() {
        float searchX = centerX - SEARCH_WIDTH / 2f;
        search.draw(paint, searchX, SEARCH_Y, SEARCH_WIDTH, SEARCH_HEIGHT, widgetText("search"), null);
        for (int i = 0; i < CHIPS.length; i++) {
            Page target = CHIPS[i];
            float x = chipX(i);
            boolean active = target != null && (page == target || page == Page.ITEMS && target == Page.THEMES);
            boolean over = inside(pointerX, pointerY, x, SEARCH_Y, CHIP_WIDTH, SEARCH_HEIGHT);
            paint.rect(x, SEARCH_Y, CHIP_WIDTH, SEARCH_HEIGHT, 5,
                active ? paint.main() : MenuPaint.alpha(paint.main(), over ? 190 : 85));
            String label = widgetText(target == null ? "hud" : target.key);
            float size = Fonts.fitSize(7, paint.measure(7, label), CHIP_WIDTH - 8);
            paint.text(size, label, x + (CHIP_WIDTH - paint.measure(size, label)) / 2, SEARCH_Y + 12.5f,
                active ? paint.accent() : paint.text());
        }
        float hintY = SEARCH_Y + SEARCH_HEIGHT + 8 + 7;
        if (descriptionShown < 0.5f || descriptionLines.isEmpty()) {
            String name = clientName();
            paint.text(8, name, centerX - paint.measure(8, name) / 2, hintY + 2, MenuPaint.alpha(paint.text(), 180));
            String first = widgetText("hint_search");
            String second = widgetText("hint_switch");
            paint.text(7, first, centerX - paint.measure(7, first) / 2, hintY + 16, MenuPaint.alpha(paint.text(), 120));
            paint.text(7, second, centerX - paint.measure(7, second) / 2, hintY + 26,
                MenuPaint.alpha(paint.text(), 120));
        }
    }

    private float chipX(int index) {
        float searchX = centerX - SEARCH_WIDTH / 2f;
        return index < 2
            ? searchX - (2 - index) * (CHIP_WIDTH + CHIP_GAP)
            : searchX + SEARCH_WIDTH + CHIP_GAP + (index - 2) * (CHIP_WIDTH + CHIP_GAP);
    }

    // --- language switch -------------------------------------------------------------------------

    private float switchX() {
        Column last = columns.isEmpty() ? null : columns.getLast();
        float right = last == null ? centerX + COLUMN_WIDTH / 2f : last.x + COLUMN_WIDTH;
        return right - SWITCH_WIDTH;
    }

    private static final float SWITCH_Y = PANEL_TOP - 22;
    private static final float SWITCH_PAD = 2;
    private static final float SWITCH_SEGMENT = (SWITCH_WIDTH - 2 * SWITCH_PAD - 2) / 2f;

    private float segmentX(int index) {
        return switchX() + SWITCH_PAD + index * (SWITCH_SEGMENT + 2);
    }

    private boolean russian() {
        return language != null && language.startsWith("ru");
    }

    private void drawLanguageSwitch() {
        boolean ru = russian();
        float target = ru ? 0 : 1;
        switchSlide = switchSlide < 0 ? target : settle(ease(switchSlide, target, 0.14f), target);
        float pillY = SWITCH_Y + SWITCH_PAD + 1;
        float pillHeight = SWITCH_HEIGHT - 2 * SWITCH_PAD - 2;
        boolean overRu = inside(pointerX, pointerY, segmentX(0), pillY, SWITCH_SEGMENT, pillHeight);
        boolean overEn = inside(pointerX, pointerY, segmentX(1), pillY, SWITCH_SEGMENT, pillHeight);
        switchHoverRu = settle(ease(switchHoverRu, overRu ? 1 : 0, 0.18f), overRu ? 1 : 0);
        switchHoverEn = settle(ease(switchHoverEn, overEn ? 1 : 0, 0.18f), overEn ? 1 : 0);
        paint.rect(switchX(), SWITCH_Y, SWITCH_WIDTH, SWITCH_HEIGHT, 8, surface(0.78f * 0.95f));
        float pillX = segmentX(0) + (SWITCH_SEGMENT + 2) * easeOutCubic(switchSlide);
        paint.rect(pillX, pillY, SWITCH_SEGMENT, pillHeight, pillHeight / 2, MenuPaint.alpha(paint.accent(), 190));
        int onText = MenuPaint.alpha(basePaint.bg(), 255);
        int ruColor = ru ? onText : MenuPaint.alpha(paint.text(), Math.round(160 + 30 * switchHoverRu));
        int enColor = !ru ? onText : MenuPaint.alpha(paint.text(), Math.round(160 + 30 * switchHoverEn));
        float baseline = pillY + pillHeight / 2 + 2.3f;
        paint.text(6f, "RU", segmentX(0) + (SWITCH_SEGMENT - paint.measure(6f, "RU")) / 2, baseline, ruColor);
        paint.text(6f, "EN", segmentX(1) + (SWITCH_SEGMENT - paint.measure(6f, "EN")) / 2, baseline, enColor);
    }

    /** Sets the interface language through the language feature's own setting, which stores it. */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void chooseLanguage(boolean russian) {
        Feature feature = catalog.find("language").orElse(null);
        if (feature == null) {
            return;
        }
        String wanted = russian ? "RU_RU" : "EN_US";
        for (Setting<?> setting : feature.settingList()) {
            if (setting instanceof EnumSetting enumSetting) {
                for (Object option : enumSetting.options()) {
                    if (((Enum) option).name().equals(wanted)) {
                        enumSetting.set((Enum) option);
                        return;
                    }
                }
            }
        }
    }

    // --- pages -----------------------------------------------------------------------------------

    private float pageX() {
        return centerX - PAGE_WIDTH / 2f;
    }

    private int pageLeft() {
        return Math.round(pageX() + (PAGE_WIDTH - ThemesPage.CARD_WIDTH) / 2f);
    }

    private int pageClipTop() {
        return LIST_TOP + 2;
    }

    private int pageClipBottom() {
        return PANEL_TOP + PANEL_HEIGHT - 6;
    }

    private float pageTop() {
        return LIST_TOP + 4 - contentScroll;
    }

    private void drawPage(GuiGraphics graphics) {
        float x = pageX();
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, x, PANEL_TOP, PAGE_WIDTH, PANEL_HEIGHT, 8);
        }
        paint.rect(x, PANEL_TOP, PAGE_WIDTH, PANEL_HEIGHT, RADIUS, MenuPaint.alpha(basePaint.bg(), 235));
        String title = page == Page.ITEMS ? lang(items.setting().nameKey()) : widgetText(page.key);
        float size = Fonts.fitSize(TITLE, paint.measure(TITLE, title), PAGE_WIDTH - 12);
        paint.text(size, title, centerX - paint.measure(size, title) / 2, PANEL_TOP + 17,
            MenuPaint.alpha(paint.text(), 220));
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
            contentHeight = 0;
            activity.draw(paint, x + 6, clipTop + 2, PAGE_WIDTH - 12, clipBottom - clipTop - 4, pointerX, pointerY, 5.5f);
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

    // --- input -----------------------------------------------------------------------------------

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
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressSwitch(x, y)) {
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
            if (inside(x, y, pageX(), PANEL_TOP, PAGE_WIDTH, PANEL_HEIGHT)) {
                pressPage(x, y, button);
            } else {
                show(Page.FEATURES);
            }
            return true;
        }
        for (Column column : columns) {
            if (column.sizing < 0.001f) {
                continue;
            }
            double px = column.localX(x);
            double py = column.localY(y);
            if (inside(px, py, column.x, PANEL_TOP, COLUMN_WIDTH, PANEL_HEIGHT)) {
                pressColumn(column, px, py, button);
                return true;
            }
        }
        return true;
    }

    private boolean pressSwitch(double x, double y) {
        float pillY = SWITCH_Y + SWITCH_PAD + 1;
        float pillHeight = SWITCH_HEIGHT - 2 * SWITCH_PAD - 2;
        for (int i = 0; i < 2; i++) {
            if (inside(x, y, segmentX(i), pillY, SWITCH_SEGMENT, pillHeight)) {
                chooseLanguage(i == 0);
                return true;
            }
        }
        return false;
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
        float top = LIST_TOP;
        if (!inside(x, y, column.x, top, COLUMN_WIDTH, LIST_HEIGHT)) {
            return;
        }
        float offset = (float) (y - top + column.shownScroll);
        int index = (int) (offset / ROW_STEP);
        if (index < 0 || index >= column.shown.size() || offset - index * ROW_STEP >= ROW) {
            return;
        }
        Entry entry = column.shown.get(index);
        Feature feature = entry.feature;
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            if (!feature.alwaysEnabled()) {
                catalog.toggle(feature.id());
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            if (entry.hasSettings) {
                openSettings(column, entry);
            } else {
                entry.shakeAt = System.nanoTime();
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
            binding = feature;
        }
    }

    private void openSettings(Column column, Entry entry) {
        column.pane.select(entry.feature);
        column.active = entry;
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
        if (page == Page.ACTIVITY) {
            return;
        }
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
            if (inside(x, y, pageX(), PANEL_TOP, PAGE_WIDTH, PANEL_HEIGHT)) {
                contentScroll -= (float) scrollY * PAGE_STEP;
                clampContent();
            }
            return true;
        }
        for (int i = columns.size() - 1; i >= 0; i--) {
            Column column = columns.get(i);
            if (column.sizing < 0.001f) {
                continue;
            }
            double px = column.localX(x);
            double py = column.localY(y);
            if (inside(px, py, column.x, column.listTop(), COLUMN_WIDTH, column.viewport())) {
                if (column.active != null) {
                    return column.pane.scroll(scrollY);
                }
                column.scroll = Math.clamp(column.scroll - (float) scrollY * ROW_STEP, 0, column.maxScroll());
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
        if (search.typing() && key == GLFW.GLFW_KEY_ESCAPE && !search.text().isEmpty()) {
            search.clear();
            refresh();
            return true;
        }
        if (search.key(key, this::toggleFirstMatch, null)) {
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
        if (key == GLFW.GLFW_KEY_TAB) {
            show(Page.FEATURES);
            search.focus(true);
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && page != Page.FEATURES) {
            show(Page.FEATURES);
            return true;
        }
        if (event.hasControlDown() && controlKey(key)) {
            return true;
        }
        return MenuStylePicker.pair(event, context, this, ownId, pairId) || MenuStylePicker.key(event, context, this)
            || super.keyPressed(event);
    }

    /** Enter in the search: the first feature found is switched, as the reference. */
    private void toggleFirstMatch() {
        if (search.text().isBlank()) {
            search.focus(false);
            return;
        }
        for (Column column : columns) {
            if (!column.shown.isEmpty()) {
                Feature feature = column.shown.getFirst().feature;
                if (!feature.alwaysEnabled()) {
                    catalog.toggle(feature.id());
                }
                break;
            }
        }
        search.focus(false);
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

    /** The feature under the pointer: a row of a list, or the feature whose settings a panel shows. */
    private Feature pointedFeature() {
        for (Column column : columns) {
            if (column.sizing < 0.001f) {
                continue;
            }
            double px = column.localX(pointerX);
            double py = column.localY(pointerY);
            if (!inside(px, py, column.x, PANEL_TOP, COLUMN_WIDTH, PANEL_HEIGHT)) {
                continue;
            }
            if (column.active != null) {
                return column.active.feature;
            }
            float offset = (float) (py - LIST_TOP + column.shownScroll);
            int index = (int) (offset / ROW_STEP);
            return py >= LIST_TOP && index >= 0 && index < column.shown.size() ? column.shown.get(index).feature : null;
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

    // --- names and search ------------------------------------------------------------------------

    /** Localised row names, and the lists sorted by them, as the reference. */
    private void names() {
        for (Column column : columns) {
            for (Entry entry : column.entries) {
                String name = lang(entry.feature.nameKey());
                entry.sortName = name;
                entry.name = name;
                entry.label = null;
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

    // --- helpers ---------------------------------------------------------------------------------

    /** Ends an easing within a thousandth of its target, so a settled value stops changing. */
    private static float settle(float value, float target) {
        return Math.abs(value - target) < 0.001f ? target : value;
    }

    private static float easeOutQuart(float t) {
        float inverse = 1 - Math.clamp(t, 0f, 1f);
        return 1 - inverse * inverse * inverse * inverse;
    }

    private static float easeOutCubic(float t) {
        float inverse = 1 - Math.clamp(t, 0f, 1f);
        return 1 - inverse * inverse * inverse;
    }

    private static boolean inside(double px, double py, float x, float y, float width, float height) {
        return px >= x && py >= y && px < x + width && py < y + height;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The panels paint their own backdrop.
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
            closeFrom = Math.max(open, 0.001f);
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
