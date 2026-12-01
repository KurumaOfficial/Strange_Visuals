package dev.kuruma.gui.style4;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.FeatureSearch;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.Style4Look;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.MenuStylePicker;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.ServerData;
import org.lwjgl.glfw.GLFW;

/**
 * The style 4 menu: a window of 1100 by 600 units in the middle of the screen, laid out for a window
 * 1920 pixels wide and scaled to the real one. On the left, the player's card and the pages (all
 * features, friends, the categories, configs) with the language switch at the foot; on top, the
 * search and the buttons of the favourites, friends and configs; the rest shows the page: feature
 * cards three to a row, or the friends' or configs' cards. The menu fades in and out over 200 ms
 * over the blurred, darkened game.
 */
final class Style4Screen extends BrandedMenuScreen implements MenuStateCarrier {

    static final float WIDTH = 1100;
    static final float HEIGHT = 600;
    private static final float REFERENCE_WIDTH = 1920;
    private static final float GRID_X = 211;
    private static final float GRID_Y = 70;
    private static final float GRID_WIDTH = WIDTH - GRID_X;
    private static final float GRID_HEIGHT = HEIGHT - GRID_Y + 6;
    private static final float COLUMN = 296;
    private static final float ROW = 212;
    private static final long FADE_MILLIS = 200;
    private static final GuiTexture SEARCH = Ui.icon("search");
    private static final Map<FeatureCategory, GuiTexture> ICONS = new EnumMap<>(FeatureCategory.class);
    /** The order of the categories: particles sit under visuals, as the reference's sub-category. */
    private static final List<FeatureCategory> ORDER = List.of(FeatureCategory.VISUALS, FeatureCategory.PARTICLES,
        FeatureCategory.WORLD, FeatureCategory.HUD, FeatureCategory.CLIENT, FeatureCategory.OTHER,
        FeatureCategory.MCTIERS);

    static {
        ICONS.put(FeatureCategory.VISUALS, Ui.icon("visuals"));
        ICONS.put(FeatureCategory.WORLD, Ui.icon("world"));
        ICONS.put(FeatureCategory.PARTICLES, Ui.icon("particles"));
        ICONS.put(FeatureCategory.CLIENT, Ui.icon("client"));
        ICONS.put(FeatureCategory.OTHER, Ui.icon("other"));
        ICONS.put(FeatureCategory.HUD, Ui.icon("hud"));
        ICONS.put(FeatureCategory.MCTIERS, Ui.icon("mctiers"));
    }

    /** What the content area shows. */
    enum Kind { ALL, FRIENDS, FAVOURITES, CONFIGS, CATEGORY, ITEMS, ACTIVITY }

    /** Presses of Ctrl+C or Ctrl+V closer than this count once, as in the other styles. */
    private static final long TRANSFER_COOLDOWN_MILLIS = 150;

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final MenuMemory memory;
    private final dev.kuruma.api.client.FeatureTransfer transfer;
    private long lastCopy;
    private long lastPaste;
    private float pointerX;
    private float pointerY;
    private final Ui ui = new Ui();
    private final Map<String, Card> cards = new LinkedHashMap<>();
    private final List<SideButton> side = new ArrayList<>();
    private final List<TopButton> top = new ArrayList<>();
    private final Motion.Press languagePress = new Motion.Press(1.07f, 0.9f);
    private final Field search = new Field(codePoint -> true, 32);
    private final NamesPage friendsPage;
    private final NamesPage configsPage;
    private final dev.kuruma.render.menu.ActivityPage activityPage;
    private final ActivityCanvas activityCanvas = new ActivityCanvas();
    private final Map<String, Motion.Smooth> scrolls = new HashMap<>();
    private Kind kind = Kind.ALL;
    private FeatureCategory category;
    private ItemsPage itemsPage;
    private Kind itemsReturn = Kind.ALL;
    private FeatureCategory itemsReturnCategory;
    private long openedAt;
    private boolean closing;
    private long lastFrame;
    private float scale = 1;
    private float originX;
    private float originY;
    private float alpha;
    private float gridRange;
    private String tooltip = "";
    private String tooltipShown = "";
    private long tooltipSince;
    private float tooltipLevel;

    Style4Screen(GuiThemeContext context) {
        super(context);
        this.context = context;
        this.catalog = context.features();
        this.memory = context.services().require(MenuMemory.class);
        this.transfer = context.services().require(dev.kuruma.api.client.FeatureTransfer.class);
        Friends friends = context.services().require(Friends.class);
        ConfigProfiles profiles = context.services().require(ConfigProfiles.class);
        this.friendsPage = new FriendsPage(this, friends);
        this.configsPage = new ConfigsPage(this, profiles);
        this.activityPage = new dev.kuruma.render.menu.ActivityPage(
            context.services().require(dev.kuruma.api.client.ActivityLog.class), context.localization(),
            () -> context.features().isEnabled("playtime"));
        buildSide();
        top.add(new TopButton(990, 15, Kind.CONFIGS, Ui.icon("configs")));
        top.add(new TopButton(1025, 15, Kind.FRIENDS, Ui.icon("friends")));
        top.add(new TopButton(1060, 15, Kind.FAVOURITES, Ui.icon("favourite")));
        // The activity page sits beside the language switch: the top row is taken by the name field.
        top.add(new TopButton(67, HEIGHT - 45, Kind.ACTIVITY, Ui.icon("activity")));
    }

    /** The reference's page list: all, friends, the categories (a sub-category closer under its parent), configs. */
    private void buildSide() {
        float y = 71;
        side.add(new SideButton(y, Kind.ALL, null, "gui.style4.page.all", Ui.icon("all"), false));
        y += 38;
        side.add(new SideButton(y, Kind.FRIENDS, null, "gui.style4.page.friends", Ui.icon("friends"), false));
        y += 38;
        float previous = y;
        for (FeatureCategory each : ORDER) {
            if (catalog.all().stream().noneMatch(feature -> feature.visibleInMenu() && feature.category() == each)) {
                continue;
            }
            boolean sub = each == FeatureCategory.PARTICLES;
            if (sub) {
                y = previous + 30 + 5;
            }
            side.add(new SideButton(y, Kind.CATEGORY, each, each.nameKey(), ICONS.get(each), sub));
            previous = y;
            y += 38;
        }
        side.add(new SideButton(previous + 30 + 20, Kind.CONFIGS, null, "gui.style4.page.configs",
            Ui.icon("configs"), false));
    }

    // --- services --------------------------------------------------------------------------------

    String lang(String key) {
        return context.localization().get(key);
    }

    boolean has(String key) {
        return context.localization().has(key);
    }

    FeatureCatalog features() {
        return catalog;
    }

    MenuMemory memory() {
        return memory;
    }

    /** Opens the page of a theme-per-item setting; its cross comes back to the page shown now. */
    void openItemThemes(dev.kuruma.api.setting.ItemThemesSetting setting) {
        itemsReturn = kind;
        itemsReturnCategory = category;
        show(Kind.ITEMS, null);
        itemsPage = new ItemsPage(this, setting);
    }

    private void closeItemThemes() {
        itemsPage.field.typing = false;
        show(itemsReturn, itemsReturnCategory);
    }

    private Card card(Feature feature) {
        return cards.computeIfAbsent(feature.id(), id -> new Card(feature, this));
    }

    private String pageKey() {
        return kind == Kind.CATEGORY ? "category:" + category : kind.name();
    }

    private Motion.Smooth gridScroll() {
        return scrolls.computeIfAbsent(pageKey(), key -> new Motion.Smooth());
    }

    /** The features of the page, filtered by the search. */
    private List<Feature> shownFeatures() {
        List<Feature> features = new ArrayList<>();
        String query = FeatureSearch.normalise(search.text.strip());
        for (Feature feature : catalog.all()) {
            if (!feature.visibleInMenu()) {
                continue;
            }
            boolean onPage = switch (kind) {
                case ALL -> true;
                case FAVOURITES -> memory.favourite(feature.id());
                case CATEGORY -> feature.category() == category;
                default -> false;
            };
            if (onPage && (query.isEmpty() || FeatureSearch.matches(feature, context.localization(), query))) {
                features.add(feature);
            }
        }
        // Whole pages run category by category, in the order of the left column.
        features.sort(java.util.Comparator.comparingInt(feature -> ORDER.indexOf(feature.category())));
        return features;
    }

    private void show(Kind next, FeatureCategory nextCategory) {
        if (kind != next || category != nextCategory) {
            for (Card card : cards.values()) {
                card.closeOverlays();
            }
            kind = next;
            category = nextCategory;
            if (next == Kind.ACTIVITY) {
                activityPage.open();
            }
            friendsPage.field.typing = false;
            configsPage.field.typing = false;
        }
    }

    // --- opening and closing ---------------------------------------------------------------------

    @Override
    public void added() {
        super.added();
        interfaceSound(InterfaceEvent.MENU_OPEN);
        openedAt = System.currentTimeMillis();
        closing = false;
        lastFrame = 0;
    }

    @Override
    public void onClose() {
        if (!closing) {
            closing = true;
            long shown = Math.min(FADE_MILLIS, System.currentTimeMillis() - openedAt);
            // Fading out starts from how far it faded in.
            openedAt = System.currentTimeMillis() - (FADE_MILLIS - shown);
            search.typing = false;
            for (Card card : cards.values()) {
                card.closeOverlays();
            }
        }
    }

    private void updateAlpha() {
        float t = Math.min(1, (System.currentTimeMillis() - openedAt) / (float) FADE_MILLIS);
        float eased = Style4Curves.easeInOutCubic(t);
        alpha = closing ? 1 - eased : eased;
        if (closing && t >= 1) {
            closing = false;
            super.onClose();
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The backdrop is drawn with the menu, as it fades with it.
    }

    // --- drawing ---------------------------------------------------------------------------------

    Ui ui() {
        return ui;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        float seconds = lastFrame == 0 ? 0 : Math.min(0.25f, (now - lastFrame) / 1e9f);
        lastFrame = now;
        updateAlpha();
        if (alpha < 0.01f) {
            return;
        }
        ui.prepare(graphics, context.theme());
        double guiScale = context.client().getWindow().getGuiScale();
        int windowWidth = context.client().getWindow().getWidth();
        int windowHeight = context.client().getWindow().getHeight();
        scale = (float) (windowWidth / REFERENCE_WIDTH / guiScale);
        originX = (float) ((windowWidth - WIDTH * windowWidth / REFERENCE_WIDTH) / 2.0 / guiScale);
        originY = (float) ((windowHeight - HEIGHT * windowWidth / REFERENCE_WIDTH) / 2.0 / guiScale);
        // The backdrop: the game blurred by up to 10 pixels, darkened by a panel at 30 %.
        if (context.theme().menuBlur() != MenuBlur.DISABLED) {
            Style4Look.blur(graphics, 0, 0, width, height, 10 * alpha);
        }
        ui.panel(-10, -10, width + 50, height + 50, 8, 0.3f * alpha);
        float mx = (mouseX - originX) / scale;
        float my = (mouseY - originY) / scale;
        pointerX = mx;
        pointerY = my;
        ui.push();
        graphics.pose().translate(originX, originY).scale(scale);
        ui.panel(0, 0, WIDTH, HEIGHT, 8, alpha);
        ui.line(0, 60, WIDTH, 1, 0.2f * alpha);
        ui.line(200, 0, 1, HEIGHT, 0.2f * alpha);
        ui.clip(0, 0, WIDTH, HEIGHT);
        drawProfile();
        for (SideButton button : side) {
            button.draw(mx, my, seconds);
        }
        drawLanguage(mx, my, seconds);
        drawSearch(mx, my, seconds);
        for (TopButton button : top) {
            button.draw(mx, my, seconds);
        }
        String hovered = drawContent(mx, my, seconds);
        ui.unclip();
        ui.pop();
        drawTooltip(hovered, seconds);
    }

    /** The client name above the player and server in the identity panel. */
    private void drawProfile() {
        ui.panel(10, 10, 180, 40, 8, alpha);
        ui.icon(BrandMark.GUI, 15, 15, 27, ui.accent(Ui.WHITE), alpha);
        String name = clientName();
        ui.text(Fonts.fitSize(12, ui.width(12, name), 135), name, 50, 14, Ui.WHITE, alpha);
        ui.text(10, fit(context.client().getUser().getName(), 10, 135), 50, 27, Ui.WHITE, alpha);
        String server;
        if (context.client().hasSingleplayerServer()) {
            server = "local";
        } else {
            ServerData data = context.client().getCurrentServer();
            server = data != null ? data.ip : lang("gui.style4.profile.offline");
        }
        ui.text(10, fit(server, 10, 135), 50, 37, Ui.GREY, alpha);
    }

    private String fit(String text, float size, float room) {
        if (text == null) {
            return "";
        }
        if (ui.width(size, text) <= room) {
            return text;
        }
        for (int end = text.length(); end > 0; end--) {
            String cut = text.substring(0, end) + "...";
            if (ui.width(size, cut) <= room) {
                return cut;
            }
        }
        return "";
    }

    /** The language switch at the foot of the left column: 47 by 30, "RU" or "EN". */
    private void drawLanguage(float mx, float my, float seconds) {
        float x = 15;
        float y = HEIGHT - 30 - 15;
        languagePress.hover(Card.inside(mx, my, x, y, 47, 30));
        float s = languagePress.update(seconds);
        ui.push();
        ui.scaleAbout(x + 23.5f, y + 15, s);
        ui.panel(x, y, 47, 30, 5, alpha);
        String code = context.localization().language().toLowerCase(Locale.ROOT).startsWith("ru") ? "RU" : "EN";
        ui.text(14, code, x + (47 - ui.width(14, code)) / 2, Ui.centered(14, y + 15), Ui.WHITE, alpha);
        ui.pop();
    }

    private boolean namesShown() {
        return kind == Kind.FRIENDS || kind == Kind.CONFIGS;
    }

    /** Whether the search is short, with a field of the page beside it. */
    private boolean fieldShown() {
        return namesShown() || kind == Kind.ITEMS;
    }

    private NamesPage namesPage() {
        return kind == Kind.FRIENDS ? friendsPage : kind == Kind.CONFIGS ? configsPage : null;
    }

    /** The text of the search, for the pages that filter by it. */
    String query() {
        return search.text.strip();
    }

    /** The search at (210, 15): 775 wide, or 385 beside the name field of the friends and configs pages. */
    private void drawSearch(float mx, float my, float seconds) {
        float width = fieldShown() ? 385 : 775;
        ui.panel(210, 15, width, 30, 8, alpha);
        ui.icon(SEARCH, 210 + 7, 15 + 7, 16, Ui.WHITE, alpha);
        ui.clip(210 + 30, 15, width - 40, 30);
        search.draw(ui, 16, 210 + 30, Ui.centered(16, 30), width - 45, lang("gui.style4.search"), alpha);
        ui.unclip();
        if (namesShown()) {
            namesPage().drawField(ui, mx, my, seconds, alpha);
        } else if (kind == Kind.ITEMS) {
            itemsPage.drawField(ui, mx, my, seconds, alpha);
        }
    }

    /** Draws the page; returns the description under the pointer, if any. */
    private String drawContent(float mx, float my, float seconds) {
        if (kind == Kind.ACTIVITY) {
            activityCanvas.begin(ui, alpha);
            activityPage.draw(activityCanvas, GRID_X + 10, GRID_Y, GRID_WIDTH - 20, GRID_HEIGHT - 6, mx, my, 16);
            return null;
        }
        if (kind == Kind.ITEMS) {
            itemsPage.draw(ui, GRID_X, GRID_Y, GRID_WIDTH, GRID_HEIGHT - 6, mx, my, seconds, alpha);
            return null;
        }
        if (namesShown()) {
            NamesPage page = kind == Kind.FRIENDS ? friendsPage : configsPage;
            page.draw(ui, GRID_X, GRID_Y, GRID_WIDTH, GRID_HEIGHT - 6, mx, my, seconds, alpha);
            return null;
        }
        List<Feature> features = shownFeatures();
        if (features.isEmpty()) {
            String text = lang(kind == Kind.FAVOURITES ? "gui.style4.favourites.empty" : "gui.style4.search.empty");
            ui.text(15, text, GRID_X + (GRID_WIDTH - ui.width(15, text)) / 2, Ui.centered(15, GRID_Y + GRID_HEIGHT / 2),
                Ui.WHITE, alpha * 0.5f);
            return null;
        }
        int rows = (features.size() + 2) / 3;
        gridRange = Math.max(0, rows * ROW - 11 + 15 - (HEIGHT - GRID_Y));
        Motion.Smooth scroll = gridScroll();
        scroll.target(Math.max(0, Math.min(gridRange, scroll.target())));
        float offset = scroll.update(seconds);
        boolean inGrid = Card.inside(mx, my, GRID_X, GRID_Y - 7.7f, GRID_WIDTH, GRID_HEIGHT + 7.7f);
        String hovered = null;
        ui.clip(GRID_X, GRID_Y - 7.7f, GRID_WIDTH, GRID_HEIGHT + 7.7f);
        for (int i = 0; i < features.size(); i++) {
            Card card = card(features.get(i));
            card.x = GRID_X + (i % 3) * COLUMN;
            card.y = GRID_Y + (i / 3) * ROW - offset;
            if (card.y > GRID_Y + GRID_HEIGHT + 201 || card.y + Card.HEIGHT < GRID_Y - 201) {
                continue;
            }
            float cmx = inGrid ? mx : -10000;
            card.draw(ui, cmx, my, seconds, alpha);
            if (inGrid && hovered == null) {
                hovered = card.hoverDescription(mx, my);
            }
        }
        ui.unclip();
        return hovered;
    }

    /**
     * The description of what is under the pointer, above the window's top edge in the middle: text
     * of 16 units that fades in after 200 ms of hovering, growing from 0.9 with a slight overshoot.
     */
    private void drawTooltip(String hovered, float seconds) {
        String text = hovered == null ? "" : hovered;
        long now = System.currentTimeMillis();
        if (!text.equals(tooltip)) {
            tooltip = text;
            tooltipSince = now;
        }
        if (!tooltip.isEmpty() && now - tooltipSince >= 200) {
            tooltipShown = tooltip;
        }
        boolean show = !tooltip.isEmpty() && tooltip.equals(tooltipShown);
        tooltipLevel = Math.max(0, Math.min(1, tooltipLevel + (show ? seconds : -seconds) / 0.2f));
        if (tooltipShown.isEmpty() || tooltipLevel <= 0.001f) {
            return;
        }
        float fade = Style4Curves.easeInOutCubic(tooltipLevel) * alpha;
        float grow = 0.9f + 0.1f * Style4Curves.easeOutBack(tooltipLevel);
        float size = 16 * scale;
        float textWidth = ui.width(size, tooltipShown);
        float boxWidth = textWidth + 10 * scale;
        float boxHeight = 16 * 1.2f * scale + 10 * scale;
        float centerX = originX + WIDTH / 2 * scale;
        float boxY = originY - boxHeight - 5 * scale;
        ui.push();
        ui.scaleAbout(centerX, boxY + boxHeight / 2, grow);
        ui.text(size, tooltipShown, centerX - boxWidth / 2 + 5 * scale, boxY + 5 * scale, Ui.WHITE, fade);
        ui.pop();
    }

    // --- input -----------------------------------------------------------------------------------

    private float unitX(double mouseX) {
        return (float) ((mouseX - originX) / scale);
    }

    private float unitY(double mouseY) {
        return (float) ((mouseY - originY) / scale);
    }

    private List<Card> visibleCards() {
        if (fieldShown()) {
            return List.of();
        }
        List<Card> visible = new ArrayList<>();
        for (Feature feature : shownFeatures()) {
            Card card = cards.get(feature.id());
            if (card != null) {
                visible.add(card);
            }
        }
        return visible;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing) {
            return true;
        }
        float mx = unitX(event.x());
        float my = unitY(event.y());
        int button = event.button();
        List<Card> visible = visibleCards();
        for (Card card : visible) {
            if (card.listening()) {
                return card.press(mx, my, button);
            }
        }
        for (Card card : visible) {
            if (card.pressOver(mx, my, button)) {
                return true;
            }
        }
        search.typing = Card.inside(mx, my, 210, 15, fieldShown() ? 385 : 775, 30);
        if (search.typing) {
            if (kind == Kind.ITEMS) {
                itemsPage.field.typing = false;
            } else if (namesShown()) {
                namesPage().field.typing = false;
            }
            return true;
        }
        if (kind == Kind.ITEMS && itemsPage.pressField(mx, my, button)) {
            closeItemThemes();
            return true;
        }
        for (SideButton each : side) {
            if (each.press(mx, my, button)) {
                return true;
            }
        }
        for (TopButton each : top) {
            if (each.press(mx, my, button)) {
                return true;
            }
        }
        if (button == 0 && Card.inside(mx, my, 15, HEIGHT - 45, 47, 30)) {
            languagePress.press(true);
            boolean russian = context.localization().language().toLowerCase(Locale.ROOT).startsWith("ru");
            context.localization().setLanguage(russian ? "en_us" : "ru_ru");
            return true;
        }
        if (kind == Kind.ITEMS) {
            itemsPage.press(mx, my, button, GRID_X, GRID_Y);
            return true;
        }
        if (namesShown()) {
            return namesPage().press(mx, my, button, GRID_X, GRID_Y);
        }
        boolean inGrid = Card.inside(mx, my, GRID_X, GRID_Y - 7.7f, GRID_WIDTH, GRID_HEIGHT + 7.7f);
        boolean taken = false;
        for (Card card : visible) {
            if (inGrid && card.contains(mx, my)) {
                taken |= card.press(mx, my, button);
            } else {
                card.press(-10000, -10000, button);
            }
        }
        return taken || Card.inside(mx, my, 0, 0, WIDTH, HEIGHT);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        for (Card card : cards.values()) {
            card.release();
        }
        for (SideButton each : side) {
            each.press.press(false);
        }
        for (TopButton each : top) {
            each.press.press(false);
        }
        languagePress.press(false);
        friendsPage.release();
        configsPage.release();
        if (itemsPage != null) {
            itemsPage.release();
        }
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        float mx = unitX(event.x());
        float my = unitY(event.y());
        for (Card card : visibleCards()) {
            card.drag(mx, my);
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        float mx = unitX(mouseX);
        float my = unitY(mouseY);
        if (kind == Kind.ITEMS) {
            return itemsPage.scroll(scrollY);
        }
        if (namesShown()) {
            return namesPage().scroll(scrollY);
        }
        for (Card card : visibleCards()) {
            if (card.scroll(mx, my, scrollY)) {
                return true;
            }
        }
        // As the reference: 150 units a notch, eased.
        Motion.Smooth scroll = gridScroll();
        scroll.target(Math.max(0, Math.min(gridRange, scroll.target() - (float) scrollY * 150)));
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        boolean control = event.hasControlDown();
        for (Card card : visibleCards()) {
            if (card.listening() && card.key(key, control)) {
                return true;
            }
        }
        if (search.key(key, control, null)) {
            return true;
        }
        NamesPage page = namesPage();
        if (page != null && page.key(key, control)) {
            return true;
        }
        if (kind == Kind.ITEMS && itemsPage.field.key(key, control, null)) {
            return true;
        }
        if (kind == Kind.ITEMS && key == GLFW.GLFW_KEY_ESCAPE) {
            closeItemThemes();
            return true;
        }
        if (control && key == GLFW.GLFW_KEY_C && copyHoveredCard()) {
            return true;
        }
        if (control && key == GLFW.GLFW_KEY_V) {
            pasteCard();
            return true;
        }
        if (control && key == GLFW.GLFW_KEY_F) {
            search.typing = true;
            return true;
        }
        return MenuStylePicker.key(event, context, this) || super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        int codePoint = event.codepoint();
        for (Card card : visibleCards()) {
            if (card.listening() && card.type(codePoint)) {
                return true;
            }
        }
        if (search.type(codePoint)) {
            return true;
        }
        NamesPage page = namesPage();
        if (page != null && page.type(codePoint)) {
            return true;
        }
        if (kind == Kind.ITEMS && itemsPage.field.type(codePoint)) {
            return true;
        }
        return super.charTyped(event);
    }

    /** Ctrl+C over a card copies its feature, as in the other styles. */
    private boolean copyHoveredCard() {
        for (Card card : visibleCards()) {
            if (card.contains(pointerX, pointerY)) {
                long now = System.currentTimeMillis();
                if (now - lastCopy >= TRANSFER_COOLDOWN_MILLIS) {
                    lastCopy = now;
                    context.client().keyboardHandler.setClipboard(transfer.copy(card.feature.id()));
                }
                return true;
            }
        }
        return false;
    }

    /** Ctrl+V pastes a copied feature onto that feature, whether or not its card is shown. */
    private void pasteCard() {
        long now = System.currentTimeMillis();
        if (now - lastPaste >= TRANSFER_COOLDOWN_MILLIS) {
            lastPaste = now;
            transfer.paste(context.client().keyboardHandler.getClipboard());
        }
    }

    @Override
    public void removed() {
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        for (Card card : cards.values()) {
            card.release();
            card.closeOverlays();
        }
        super.removed();
    }

    void interfaceSound(InterfaceEvent event) {
        context.sounds().playInterface(event);
    }

    void toggleSound(boolean enabled) {
        interfaceSound(InterfaceEvent.toggle(enabled));
    }

    // --- state -----------------------------------------------------------------------------------

    @Override
    public MenuState captureState() {
        String tab = switch (kind) {
            case FRIENDS -> "friends";
            case CONFIGS -> "configs";
            case FAVOURITES -> "favourites";
            case ALL -> "all";
            case CATEGORY -> "";
            case ITEMS -> "all";
            case ACTIVITY -> "activity";
        };
        return new MenuState(category == null ? FeatureCategory.VISUALS : category, tab, search.text,
            gridScroll().target());
    }

    @Override
    public void restoreState(MenuState state) {
        switch (state.tab()) {
            case "friends" -> show(Kind.FRIENDS, null);
            case "configs" -> show(Kind.CONFIGS, null);
            case "favourites" -> show(Kind.FAVOURITES, null);
            case "all" -> show(Kind.ALL, null);
            case "activity" -> show(Kind.ACTIVITY, null);
            default -> show(Kind.CATEGORY, state.category());
        }
        search.text = state.searchQuery() == null ? "" : state.searchQuery();
    }

    // --- the left column and the top buttons -----------------------------------------------------

    /**
     * A page button of the left column, as the reference's: a 175 by 30 panel (142 for a
     * sub-category, set in and joined to its parent by a bracket) whose brightness eases at 8 a
     * second between 0.3, 0.7 hovered and 1 picked, and whose size grows to 1.07 hovered and 0.9
     * pressed.
     */
    private final class SideButton {
        private final float y;
        private final Kind page;
        private final FeatureCategory pageCategory;
        private final String nameKey;
        private final GuiTexture icon;
        private final boolean sub;
        private final Motion.Level level = new Motion.Level(8, 0, 0.3f);
        final Motion.Press press = new Motion.Press(1.07f, 0.9f);

        SideButton(float y, Kind page, FeatureCategory pageCategory, String nameKey, GuiTexture icon, boolean sub) {
            this.y = y;
            this.page = page;
            this.pageCategory = pageCategory;
            this.nameKey = nameKey;
            this.icon = icon;
            this.sub = sub;
        }

        private float x() {
            return sub ? 48 : 15;
        }

        private float width() {
            return sub ? 142 : 175;
        }

        private boolean picked() {
            return kind == page && category == pageCategory;
        }

        void draw(float mx, float my, float seconds) {
            boolean hovered = Card.inside(mx, my, x(), y, width(), 30);
            press.hover(hovered);
            level.target(picked() ? 1 : hovered ? 0.7f : 0.3f);
            float brightness = level.update(seconds);
            float s = press.update(seconds);
            float a = alpha * brightness;
            if (sub) {
                ui.bracket(x() - 22, y + 15 - 16.5f, 18, 17, 5, a);
            }
            ui.push();
            ui.scaleAbout(x() + width() / 2, y + 15, s);
            ui.panel(x(), y, width(), 30, 8, a);
            String name = lang(nameKey);
            float textY = y + 15 - 15 * 0.995f / 2 - 2;
            if (sub) {
                ui.text(15, name, x() + 10, textY, Ui.WHITE, a);
            } else {
                ui.icon(icon, x() + 9, y + 5, 20, Ui.WHITE, a);
                ui.text(15, name, x() + 10 + 20 + 10, textY, Ui.WHITE, a);
            }
            ui.pop();
        }

        boolean press(float mx, float my, int button) {
            if (button == 0 && Card.inside(mx, my, x(), y, width(), 30)) {
                press.press(true);
                if (!picked()) {
                    interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
                }
                show(page, pageCategory);
                return true;
            }
            return false;
        }
    }

    /** An icon button, 30 by 30, picking its page: the top right row, and one at the foot of the left column. */
    private final class TopButton {
        private final float x;
        private final float y;
        private final Kind page;
        private final GuiTexture icon;
        final Motion.Press press = new Motion.Press(1.08f, 0.95f);

        TopButton(float x, float y, Kind page, GuiTexture icon) {
            this.x = x;
            this.y = y;
            this.page = page;
            this.icon = icon;
        }

        void draw(float mx, float my, float seconds) {
            press.hover(Card.inside(mx, my, x, y, 30, 30));
            float s = press.update(seconds);
            ui.push();
            ui.scaleAbout(x + 15, y + 15, s);
            ui.panel(x, y, 30, 30, 8, alpha);
            ui.icon(icon, x + 7, y + 7, 16, Ui.WHITE, alpha * (kind == page ? 1 : 0.6f));
            ui.pop();
        }

        boolean press(float mx, float my, int button) {
            if (button == 0 && Card.inside(mx, my, x, y, 30, 30)) {
                press.press(true);
                show(kind == page ? Kind.ALL : page, null);
                return true;
            }
            return false;
        }
    }
}
