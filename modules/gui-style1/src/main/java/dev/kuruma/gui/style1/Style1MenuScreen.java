package dev.kuruma.gui.style1;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.MenuStylePicker;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * The style1 menu: a 322 by 233 panel with the search field and category title in the header, the
 * category rail on the left and the feature cards in two columns.
 *
 * <p>The panel scales in when opened and out on Escape, can be dragged by its header and snaps to
 * the screen centre. The same screen is reused between openings, so its place, scroll and folded
 * cards are kept for the session.
 */
final class Style1MenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuHost {

    static final float WIDTH = 322;
    static final float HEIGHT = 233;
    private static final float HEADER = 25;
    private static final float CONTENT_X = 33;
    private static final float CONTENT_Y = 28;
    private static final float SNAP = 3;
    private static final float TITLE_SIZE = 14;
    private static final float STYLE_WIDTH = 86;
    private static final float STYLE_ROW = 17;
    private static final float TOOLTIP_SIZE = 16;
    private static final float TOOLTIP_WIDTH = 300;
    /**
     * The categories of the rail, in display order. MC Tiers has no functions, and the other layouts leave out a
     * category without any, so the rail does not list it (ADR-0305); it stays last in the enum, so the indices
     * of the others are the ordinals.
     */
    static final FeatureCategory[] CATEGORIES = java.util.Arrays.stream(FeatureCategory.values())
        .filter(category -> category != FeatureCategory.MCTIERS).toArray(FeatureCategory[]::new);
    private static final GuiTexture[] ICONS = new GuiTexture[CATEGORIES.length];

    static {
        for (int i = 0; i < CATEGORIES.length; i++) {
            ICONS[i] = GuiTexture.classpath("/assets/kuruma/textures/gui/icons/"
                + CATEGORIES[i].name().toLowerCase(java.util.Locale.ROOT) + ".png");
        }
    }

    private final GuiThemeContext context;
    private final List<GuiTheme> guiThemes;
    private final Ui ui = new Ui();
    private static final long TRANSFER_COOLDOWN_MILLIS = 150;
    private final List<FeatureCard> cards = new ArrayList<>();
    private final List<FeatureCard> shown = new ArrayList<>();
    private int[] fixedColumns = new int[0];
    private int[] columns = new int[0];
    private float[] heights = new float[0];
    private float[] ys = new float[0];
    private final SearchBox search = new SearchBox();
    private final Motion open = Motion.linear(200, 1);
    private final Motion[] railHover = new Motion[CATEGORIES.length];
    private final Motion[] railSelected = new Motion[CATEGORIES.length];
    private final Motion selectionColor = Motion.decelerate(300, 1);
    private final float[] scroll = new float[CATEGORIES.length + 1];
    private final float[] shownScroll = new float[CATEGORIES.length + 1];
    private FeatureCategory category = FeatureCategory.VISUALS;
    private FeatureCategory beforeSearch = FeatureCategory.VISUALS;
    private boolean searching;
    private FeatureCategory railCategory;
    private float selectionX = Float.NaN;
    private float selectionY;
    private FeatureCategory layoutCategory;
    private boolean layoutSearching;
    private String layoutQuery;
    private String layoutLanguage;
    private float menuX;
    private float menuY;
    private int customX = -1;
    private int customY = -1;
    private boolean dragging;
    private int grabX;
    private int grabY;
    private Dropdown dropdown;
    private boolean stylesOpen;
    /** Floating windows, the topmost last; closing ones stay until their animation ends. */
    private final List<MenuWindow> windows = new ArrayList<>();
    private final dev.kuruma.api.gui.MenuMemory memory;
    private static final dev.kuruma.render.GuiTexture STATS_ICON =
        dev.kuruma.render.GuiTexture.classpath("/assets/kuruma/textures/gui/calendar.png");
    private static final dev.kuruma.render.GuiTexture HOME_ICON =
        dev.kuruma.render.GuiTexture.classpath("/assets/kuruma/textures/gui/home.png");
    private final FriendsCard friendsCard;
    private final ProfilesCard profilesCard;
    private final StatsCard statsCard;
    private final Motion statsHover = Motion.decelerate(200, 0.15f);
    private final Motion statsSelect = Motion.decelerate(200, 1);
    /** Whether the activity calendar is shown instead of a category (never together with the home page). */
    private boolean stats;
    private final Motion homeHover = Motion.decelerate(200, 0.15f);
    private final Motion homeSelect = Motion.decelerate(200, 1);
    /** Whether the home page (friends and configs) is shown instead of a category. */
    private boolean home;
    private final dev.kuruma.api.client.FeatureTransfer transfer;
    private long lastCopy;
    private long lastPaste;
    private long lastFrame;
    private String tooltipFor;
    private List<String> tooltipLines = List.of();
    private float tooltipWidth;
    private SurfaceLook tooltipLook;

    Style1MenuScreen(GuiThemeContext context) {
        super(context);
        this.context = context;
        this.guiThemes = context.themes().themes();
        this.memory = context.services().require(dev.kuruma.api.gui.MenuMemory.class);
        this.transfer = context.services().require(dev.kuruma.api.client.FeatureTransfer.class);
        this.friendsCard = new FriendsCard(context.services().require(dev.kuruma.api.client.Friends.class), this);
        this.profilesCard = new ProfilesCard(context.services().require(dev.kuruma.api.client.ConfigProfiles.class));
        this.statsCard = new StatsCard(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            () -> context.features().isEnabled("playtime"));
        homeHover.direction(false);
        homeSelect.direction(false);
        statsHover.direction(false);
        statsSelect.direction(false);
        List<Feature> features = new ArrayList<>(context.features().all());
        features.sort(Comparator.comparingInt((Feature f) -> f.settingList().size()).reversed());
        for (Feature feature : features) {
            if (feature.visibleInMenu()) {
                cards.add(new FeatureCard(feature, context.features(), this));
            }
        }
        for (int i = 0; i < CATEGORIES.length; i++) {
            railHover[i] = Motion.decelerate(200, 0.15f);
            railHover[i].direction(false);
            railSelected[i] = Motion.decelerate(300, 1);
            railSelected[i].direction(CATEGORIES[i] == category);
        }
        ui.lang = context.localization();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void added() {
        super.added();
        open.direction(true);
        open.restart();
        if (!interfaceSound(InterfaceEvent.MENU_OPEN)) {
            sound("gui_open");
        }
        dragging = false;
        search.typing = false;
        lastFrame = System.nanoTime();
    }

    /** Escape and the vanilla close path play the closing animation first. */
    @Override
    public void onClose() {
        if (open.forwards()) {
            open.direction(false);
            if (!interfaceProfileActive()) {
                sound("gui_close");
            }
        }
    }

    @Override
    public void removed() {
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    private void finishClose() {
        if (dropdown != null) {
            dropdown.fold();
            dropdown = null;
        }
        windows.clear();
        super.onClose();
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The reference draws the menu straight over the world, without blur or dimming.
    }

    // --- frame -------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (open.finished(false)) {
            finishClose();
            return;
        }
        long now = System.nanoTime();
        ui.frameTicks = Math.min(20, (now - lastFrame) / 50_000_000.0f);
        lastFrame = now;
        ui.graphics = graphics;
        ui.mouseX = mouseX;
        ui.mouseY = mouseY;
        ui.pixel = (float) (1.0 / minecraft.getWindow().getGuiScale());
        Style1Colors.use(context.theme());
        ui.accent = Style1Colors.look().accent(context.theme());
        ui.screenWidth = width;
        ui.screenHeight = height;
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 10 * open.value());
        }

        if (customX != -1 && customY != -1) {
            menuX = customX;
            menuY = customY;
        } else {
            // Integer halves, as the reference centres it.
            menuX = width / 2 - (int) WIDTH / 2;
            menuY = height / 2 - (int) HEIGHT / 2;
        }
        search.x = menuX + 35;
        search.y = menuY + 5;

        ui.pushScale(menuX + WIDTH / 2, menuY + HEIGHT / 2, open.value());
        drawBackground();
        drawRail();
        drawHomeButton();
        drawStatsButton();
        if (onStats()) {
            drawStats();
        } else if (onHome()) {
            drawHome();
        } else {
            drawCards();
        }
        search.render(ui, searching, searching || search.typing ? completion(search.text) : null);
        drawTooltip();
        windows.removeIf(MenuWindow::closed);
        for (MenuWindow window : windows) {
            window.render(ui);
        }
        drawStyles();
        ui.pop();

        if (dragging) {
            int guide = Style1Colors.text(0.5f);
            if (Math.abs(mouseX + grabX - (width - WIDTH) / 2) <= SNAP) {
                ui.fill(width / 2.0f - 0.5f, 0, 1, height, 0, guide);
            }
            if (Math.abs(mouseY + grabY - (height - HEIGHT) / 2) <= SNAP) {
                ui.fill(0, height / 2.0f - 0.5f, width, 1, 0, guide);
            }
        }
    }

    private void drawBackground() {
        ui.box(menuX, menuY, WIDTH, HEIGHT, 4, 2, 1, Style1Colors.mainGui(), Style1Colors.outline());
        ui.fill(menuX + 32, menuY + 28, 1, 207 - 2, 0, Style1Colors.outline(0.5f, 1));
        ui.fill(menuX + 1, menuY + 27, 321, 1, 0, Style1Colors.outline(0.5f, 1));
        String title = searching ? ui.lang.get("gui.style1.search")
            : onStats() ? ui.lang.get("activity.title")
            : home ? ui.lang.get("gui.style1.home") : ui.lang.get(category.nameKey());
        float titleX = menuX + 60 + search.progress() * 61;
        float titleWidth = Ui.width(TITLE_SIZE, title);
        ui.box(titleX, menuY + 5, titleWidth + 8, 17, 3, 2, 1, Style1Colors.guiRect(0.5f), Style1Colors.outline());
        ui.text(TITLE_SIZE, title, titleX + 4, menuY + 12, Style1Colors.description());
        float right = guiThemes.size() > 1 ? styleButtonX() - 8 : menuX + WIDTH - 8;
        float room = right - (titleX + titleWidth + 26);
        if (room > 0) {
            String brand = clientName();
            float size = Fonts.fitSize(TITLE_SIZE, Ui.width(TITLE_SIZE, brand), room);
            float nameX = right - Ui.width(size, brand);
            ui.sprite(BrandMark.GUI, nameX - 12, menuY + 8, 10, 10, ui.accent);
            ui.text(size, brand, nameX, menuY + 12, Style1Colors.text());
        }
    }

    private float styleButtonX() {
        return menuX + WIDTH - STYLE_WIDTH - 8;
    }

    private void drawStyles() {
        if (guiThemes.size() < 2) {
            return;
        }
        float x = styleButtonX();
        float y = menuY + 5;
        ui.box(x, y, STYLE_WIDTH, STYLE_ROW, 3, 2, 1, Style1Colors.guiRect(0.5f),
            stylesOpen || ui.hovered(x, y, STYLE_WIDTH, STYLE_ROW) ? ui.accent : Style1Colors.outline());
        ui.text(TITLE_SIZE, ui.lang.get("gui.style1.styles"), x + 5, y + 7, Style1Colors.description());
        if (!stylesOpen) {
            return;
        }
        y += STYLE_ROW + 2;
        ui.box(x, y, STYLE_WIDTH, guiThemes.size() * STYLE_ROW, 3, 2, 1, Style1Colors.mainGui(), Style1Colors.outline());
        String active = context.styles().activeGuiTheme();
        for (GuiTheme theme : guiThemes) {
            if (ui.hovered(x + 2, y, STYLE_WIDTH - 4, STYLE_ROW)) {
                ui.fill(x + 2, y, STYLE_WIDTH - 4, STYLE_ROW, 2, Style1Colors.guiRect(0.8f));
            }
            ui.text(TITLE_SIZE, ui.lang.get(theme.nameKey()), x + 5, y + 7,
                theme.id().equals(active) ? ui.accent : Style1Colors.description());
            y += STYLE_ROW;
        }
    }

    private boolean clickStyles(double mouseX, double mouseY, int button) {
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT || guiThemes.size() < 2) {
            return false;
        }
        float x = styleButtonX();
        float y = menuY + 5;
        if (Ui.inside(mouseX, mouseY, x, y, STYLE_WIDTH, STYLE_ROW)) {
            stylesOpen = !stylesOpen;
            stopHomeTyping();
            search.typing = false;
            return true;
        }
        if (!stylesOpen) {
            return false;
        }
        stylesOpen = false;
        y += STYLE_ROW + 2;
        if (Ui.inside(mouseX, mouseY, x, y, STYLE_WIDTH, STYLE_ROW * guiThemes.size())) {
            int index = (int) ((mouseY - y) / STYLE_ROW);
            MenuStylePicker.select(guiThemes.get(index).id(), context, this);
            return true;
        }
        return false;
    }

    /** The home page shows while no search is running. */
    private boolean onHome() {
        return home && !searching;
    }

    /** The activity page shows while no search is running. */
    private boolean onStats() {
        return stats && !searching;
    }

    private float statsButtonY() {
        return menuY + 214;
    }

    /** The calendar button under the category icons: grows on hover, takes the accent when open. */
    private void drawStatsButton() {
        float x = railX() - 3;
        float y = statsButtonY();
        statsHover.direction(ui.hovered(x, y, 17, 17));
        statsSelect.direction(onStats());
        float select = statsSelect.value();
        ui.pushScale(x + 17 / 2.0f, y + 17 / 2.0f, 1.0f + statsHover.value());
        ui.box(x, y, 17, 17, 3, 2, 1, Style1Colors.guiRect(0.5f), Style1Colors.mix(Style1Colors.outline(), ui.accent, select));
        ui.sprite(STATS_ICON, x + 3, y + 3, 11, 11, Style1Colors.mix(Style1Colors.description(), ui.accent | 0xFF000000, select));
        ui.pop();
    }

    /** The activity page, in the content area where the home page's cards would be. */
    private void drawStats() {
        ui.clip(menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y - 1);
        statsCard.x = menuX + 41;
        statsCard.y = menuY + 32;
        statsCard.width = 270;
        statsCard.render(ui);
        ui.unclip();
    }

    /** The house button left of the search field, as the reference: grows on hover, takes the accent when open. */
    private void drawHomeButton() {
        float x = menuX + 8;
        float y = menuY + 5;
        homeHover.direction(ui.hovered(x, y, 17, 17));
        homeSelect.direction(onHome());
        float select = homeSelect.value();
        ui.pushScale(x + 17 / 2.0f, y + 17 / 2.0f, 1.0f + homeHover.value());
        ui.box(x, y, 17, 17, 3, 2, 1, Style1Colors.guiRect(0.5f), Style1Colors.mix(Style1Colors.outline(), ui.accent, select));
        ui.sprite(HOME_ICON, x + 5, y + 5, 7, 7, Style1Colors.mix(Style1Colors.description(), ui.accent | 0xFF000000, select));
        ui.pop();
    }

    /** The home page: the friends list and the config manager side by side, as the reference. */
    private void drawHome() {
        ui.clip(menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y - 1);
        friendsCard.x = menuX + 41;
        friendsCard.y = menuY + 32;
        friendsCard.width = 120;
        friendsCard.render(ui);
        profilesCard.x = menuX + 41 + 130;
        profilesCard.y = menuY + 32;
        profilesCard.width = 140;
        profilesCard.render(ui);
        ui.unclip();
    }

    /** Only one field takes typing at a time: the search, the friends field or the configs field. */
    private void stopHomeTyping() {
        friendsCard.field.typing = false;
        profilesCard.stopTyping();
    }

    private HomeCard typingHomeCard() {
        if (!onHome()) {
            return null;
        }
        if (friendsCard.field.typing) {
            return friendsCard;
        }
        return profilesCard.typing() ? profilesCard : null;
    }

    private float railX() {
        return menuX + 11;
    }

    private float railY(int index) {
        return menuY + 49 + index * 25;
    }

    private void drawRail() {
        FeatureCategory current = searching || home || stats ? null : category;
        if (current != railCategory) {
            if (current != null) {
                int index = current.ordinal();
                if (railCategory == null || Float.isNaN(selectionX)) {
                    selectionX = railX();
                    selectionY = railY(index);
                    selectionColor.direction(true);
                } else {
                    selectionColor.direction(false);
                    selectionColor.restart();
                    selectionColor.direction(true);
                }
            }
            railCategory = current;
        }
        if (current != null) {
            float targetY = railY(current.ordinal());
            if (dragging) {
                selectionX = railX();
                selectionY = targetY;
            } else {
                selectionX = Smooth.approach(selectionX, railX(), ui.frameTicks, 4);
                selectionY = Smooth.approach(selectionY, targetY, ui.frameTicks, 4);
            }
            int outline = Style1Colors.mix(Style1Colors.outline(), ui.accent, selectionColor.value());
            ui.box(selectionX - 3, selectionY - 3, 17, 17, 3, 2, 1, Style1Colors.guiRect(0.5f), outline);
        }
        for (int i = 0; i < CATEGORIES.length; i++) {
            float x = railX();
            float y = railY(i);
            railSelected[i].direction(CATEGORIES[i] == current);
            railHover[i].direction(ui.hovered(x - 6, y - 6, 23, 23));
            ui.pushScale(x + 5.5f, y + 5.5f, 1 + railHover[i].value());
            ui.sprite(ICONS[i], x, y, 11, 11, Style1Colors.mix(Style1Colors.description(), ui.accent, railSelected[i].value()));
            ui.pop();
        }
    }

    // --- cards -------------------------------------------------------------------------------

    private int scrollSlot() {
        return searching ? CATEGORIES.length : category.ordinal();
    }

    /** Rebuilds the list of shown cards when the category, the query or the language changed. */
    private void updateShown() {
        String query = MenuSearch.normalise(search.text);
        if (category == layoutCategory && searching == layoutSearching && query.equals(layoutQuery)
            && ui.lang.language().equals(layoutLanguage)) {
            return;
        }
        layoutCategory = category;
        layoutSearching = searching;
        layoutQuery = query;
        layoutLanguage = ui.lang.language();
        shown.clear();
        for (FeatureCard card : cards) {
            if (searching ? !query.isEmpty() && card.matches(ui, query) : card.feature.category() == category) {
                shown.add(card);
            }
        }
        int count = shown.size();
        fixedColumns = new int[count];
        columns = new int[count];
        heights = new float[count];
        ys = new float[count];
        for (int i = 0; i < count; i++) {
            // The reference keeps Theme on the left and KeyBind on the right of the client page.
            String id = shown.get(i).feature.id();
            fixedColumns[i] = searching || category != FeatureCategory.CLIENT ? CardLayout.AUTO
                : "theme".equals(id) ? 0 : "keybind".equals(id) ? 1 : CardLayout.AUTO;
        }
        CardLayout.assignColumns(count, fixedColumns, columns);
    }

    private void drawCards() {
        updateShown();
        int count = shown.size();
        for (int i = 0; i < count; i++) {
            heights[i] = shown.get(i).measure(ui);
        }
        int slot = scrollSlot();
        float tallest = CardLayout.place(count, heights, columns, menuY + 32 + CardLayout.GAP, ys);
        float maxScroll = Math.max(0, tallest - (HEIGHT - 38));
        scroll[slot] = Math.clamp(scroll[slot], -maxScroll, 0);
        shownScroll[slot] = Smooth.approach(shownScroll[slot], scroll[slot], ui.frameTicks, 2);

        float bottom = menuY + HEIGHT;
        ui.clip(menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y - 1);
        for (int i = count - 1; i >= 0; i--) {
            FeatureCard card = shown.get(i);
            card.x = menuX + 42 + columns[i] * (FeatureCard.WIDTH + CardLayout.GAP);
            card.y = ys[i] + shownScroll[slot];
            card.render(ui, menuY, bottom, dragging, card.hovered(ui.mouseX, ui.mouseY, menuX, menuY, WIDTH, HEIGHT));
        }
        ui.unclip();
    }

    /** The name the search text completes to: a feature first, then a setting. */
    private String completion(String text) {
        if (text.isEmpty()) {
            return null;
        }
        String query = MenuSearch.normalise(text);
        for (FeatureCard card : cards) {
            String name = ui.lang.get(card.feature.nameKey());
            if (MenuSearch.normalise(name).startsWith(query)) {
                return name;
            }
        }
        for (FeatureCard card : cards) {
            for (Setting<?> setting : card.feature.settingList()) {
                String name = ui.lang.get(setting.nameKey());
                if (MenuSearch.normalise(name).startsWith(query)) {
                    return name;
                }
            }
        }
        return null;
    }

    // --- description -------------------------------------------------------------------------

    private void drawTooltip() {
        String key = hoveredDescription();
        if (key == null || !ui.lang.has(key)) {
            return;
        }
        String text = ui.lang.get(key);
        SurfaceLook look = Style1Colors.look();
        if (!text.equals(tooltipFor) || look != tooltipLook) {
            tooltipFor = text;
            tooltipLook = look;
            tooltipLines = TextWrap.wrap(text, TOOLTIP_WIDTH, line -> Ui.width(TOOLTIP_SIZE, line));
            tooltipWidth = 0;
            for (String line : tooltipLines) {
                tooltipWidth = Math.max(tooltipWidth, Ui.width(TOOLTIP_SIZE, line));
            }
        }
        // One line is 4 units in the reference; further lines get a real line height so they
        // do not overlap.
        float step = Ui.cell(TOOLTIP_SIZE) / 2;
        float boxWidth = tooltipWidth + 8;
        float boxHeight = 4 + (tooltipLines.size() - 1) * step + 8;
        float boxX = menuX + WIDTH / 2 - boxWidth / 2;
        float above = menuY - boxHeight - 10;
        float boxY = above >= 10 ? above : menuY + 238;
        boxX = Math.max(10, Math.min(boxX, width - boxWidth - 10));
        boxY = Math.max(10, Math.min(boxY, height - boxHeight - 10));
        ui.box(boxX, boxY, boxWidth, boxHeight, 4, 2, 1, Style1Colors.guiRect(0.5f), Style1Colors.outline());
        float lineY = boxY + 4 - 0.5f;
        for (String line : tooltipLines) {
            ui.text(TOOLTIP_SIZE, line, boxX + 4, lineY, Style1Colors.text());
            lineY += step;
        }
    }

    /** Description key of what the pointer is over: a card's header, or one of its settings. */
    private String hoveredDescription() {
        for (int i = windows.size() - 1; i >= 0; i--) {
            MenuWindow window = windows.get(i);
            if (window.hovered(ui.mouseX, ui.mouseY)) {
                return window.descriptionAt(ui.mouseX, ui.mouseY);
            }
        }
        for (FeatureCard card : shown) {
            if (card.hovered(ui.mouseX, ui.mouseY, menuX, menuY, WIDTH, HEIGHT)) {
                if (card.overHeader(ui.mouseY)) {
                    return card.feature.descriptionKey();
                }
                SettingRow row = card.rowAt(ui.mouseX, ui.mouseY);
                return row == null ? null : row.setting.descriptionKey();
            }
        }
        return null;
    }

    // --- input -------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();
        if (!open.forwards()) {
            return true;
        }
        if (clickStyles(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, menuX + 8, menuY + 5, 17, 17)) {
            home = true;
            stats = false;
            searching = false;
            search.typing = false;
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, railX() - 3, statsButtonY(), 17, 17)) {
            if (!stats && !interfaceSound(InterfaceEvent.CATEGORY_SWITCH)) {
                sound("change_category", 2.0f, 1.3f);
            }
            statsCard.open();
            stats = true;
            home = false;
            searching = false;
            search.typing = false;
            stopHomeTyping();
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, menuX, menuY, WIDTH, HEADER)) {
            if (search.click(mouseX, mouseY)) {
                stopHomeTyping();
                afterSearchClick();
                return true;
            }
            leaveEmptySearch();
            dragging = true;
            grabX = (int) (menuX - mouseX);
            grabY = (int) (menuY - mouseY);
            return true;
        }
        for (int i = windows.size() - 1; i >= 0; i--) {
            if (windows.get(i).click(ui, mouseX, mouseY, button)) {
                return true;
            }
        }
        if (search.click(mouseX, mouseY)) {
            stopHomeTyping();
            afterSearchClick();
            return true;
        }
        leaveEmptySearch();
        if (onHome() && Ui.inside(mouseX, mouseY, menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y)) {
            ui.mouseX = (int) mouseX;
            ui.mouseY = (int) mouseY;
            boolean friendsTook = friendsCard.click(mouseX, mouseY, button);
            boolean profilesTook = profilesCard.click(mouseX, mouseY, button);
            if (friendsCard.field.typing || profilesCard.typing()) {
                search.typing = false;
            }
            if (friendsTook || profilesTook) {
                if (friendsCard.field.typing && profilesTook) {
                    friendsCard.field.typing = false;
                }
                if (profilesCard.typing() && friendsTook) {
                    profilesCard.stopTyping();
                }
                return true;
            }
        }
        if (button == 0) {
            for (int i = 0; i < CATEGORIES.length; i++) {
                if (Ui.inside(mouseX, mouseY, railX() - 6, railY(i) - 6, 23, 23)) {
                    if ((category != CATEGORIES[i] || searching) && !interfaceSound(InterfaceEvent.CATEGORY_SWITCH)) {
                        sound("change_category", 2.0f, 1.3f);
                    }
                    category = CATEGORIES[i];
                    searching = false;
                    home = false;
                    stats = false;
                    return true;
                }
            }
        }
        if (Ui.inside(mouseX, mouseY, menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y)) {
            ui.mouseX = (int) mouseX;
            ui.mouseY = (int) mouseY;
            for (FeatureCard card : shown) {
                if (card.hovered(mouseX, mouseY, menuX, menuY, WIDTH, HEIGHT) && card.click(ui, mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        if (dropdown != null && !dropdown.listHovered(mouseX, mouseY)) {
            closeDropdown(dropdown);
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void afterSearchClick() {
        if (!searching) {
            beforeSearch = category;
        }
        if (!search.text.isEmpty()) {
            searching = true;
            home = false;
            stats = false;
        }
    }

    /** Leaving an empty search field returns to the category it was opened from. */
    private void leaveEmptySearch() {
        if (search.text.isEmpty() && searching) {
            searching = false;
            category = beforeSearch;
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (dragging && event.button() == 0) {
            dragging = false;
            return true;
        }
        for (FeatureCard card : shown) {
            card.release(event.x(), event.y(), event.button());
        }
        for (MenuWindow window : windows) {
            window.release(event.x(), event.y(), event.button());
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (dragging) {
            float x = (float) event.x() + grabX;
            float y = (float) event.y() + grabY;
            customX = (int) Math.max(0, Math.min(x, width - WIDTH));
            customY = (int) Math.max(0, Math.min(y, height - HEIGHT));
            if (Math.abs(x - (width - WIDTH) / 2) <= SNAP) {
                customX = (int) ((width - WIDTH) / 2);
            }
            if (Math.abs(y - (height - HEIGHT) / 2) <= SNAP) {
                customY = (int) ((height - HEIGHT) / 2);
            }
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (dropdown != null && dropdown.scroll(mouseX, mouseY, scrollY)) {
            return true;
        }
        for (int i = windows.size() - 1; i >= 0; i--) {
            if (windows.get(i).scroll(mouseX, mouseY, scrollY)) {
                return true;
            }
        }
        if (onHome()) {
            return friendsCard.scroll(mouseX, mouseY, scrollY) || profilesCard.scroll(mouseX, mouseY, scrollY);
        }
        if (Ui.inside(mouseX, mouseY, menuX + CONTENT_X, menuY + CONTENT_Y, WIDTH - CONTENT_X, HEIGHT - CONTENT_Y)) {
            scroll[scrollSlot()] += (float) scrollY * 20;
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        HomeCard typingCard = typingHomeCard();
        if (typingCard != null && typingCard.key(key)) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (stylesOpen) {
                stylesOpen = false;
                return true;
            }
            onClose();
            return true;
        }
        if (key == GLFW.GLFW_KEY_F && event.hasControlDown() && !search.typing) {
            beforeSearch = searching ? FeatureCategory.VISUALS : category;
            stopHomeTyping();
            search.focus();
            return true;
        }
        for (int i = windows.size() - 1; i >= 0; i--) {
            if (windows.get(i).key(key, event.hasControlDown())) {
                return true;
            }
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_C && copyHoveredCard()) {
            return true;
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
            pasteCard();
            return true;
        }
        for (FeatureCard card : shown) {
            if (card.key(key)) {
                return true;
            }
        }
        boolean wasEmpty = search.text.isEmpty();
        if (search.key(key, this::completion)) {
            if (search.text.isEmpty() && searching && (!wasEmpty || key == GLFW.GLFW_KEY_ENTER)) {
                searching = false;
                category = beforeSearch;
            } else if (!search.text.isEmpty()) {
                searching = true;
            }
            return true;
        }
        return MenuStylePicker.key(event, context, this) || super.keyPressed(event);
    }

    /**
     * Copies the hovered card's feature to the clipboard, as the reference's Ctrl+C. Presses closer
     * than 150 ms apart count once, as there.
     */
    private boolean copyHoveredCard() {
        FeatureCard hovered = null;
        for (FeatureCard card : shown) {
            if (card.hovered(ui.mouseX, ui.mouseY, menuX, menuY, WIDTH, HEIGHT)) {
                hovered = card;
            }
        }
        if (hovered == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - lastCopy >= TRANSFER_COOLDOWN_MILLIS) {
            lastCopy = now;
            context.client().keyboardHandler.setClipboard(transfer.copy(hovered.feature.id()));
            sound("click", 1.0f, 1.5f);
        }
        return true;
    }

    /**
     * Pastes a copied feature from the clipboard onto that feature, whichever card it is and
     * whether or not it is shown, as the reference's Ctrl+V.
     */
    private void pasteCard() {
        long now = System.currentTimeMillis();
        if (now - lastPaste < TRANSFER_COOLDOWN_MILLIS) {
            return;
        }
        lastPaste = now;
        if (transfer.paste(context.client().keyboardHandler.getClipboard()).isPresent()) {
            sound("click", 1.0f, 2.0f);
        }
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        HomeCard typingCard = typingHomeCard();
        if (typingCard != null) {
            typingCard.type(event.codepoint());
            return true;
        }
        for (int i = windows.size() - 1; i >= 0; i--) {
            if (windows.get(i).type(event.codepoint())) {
                return true;
            }
        }
        for (FeatureCard card : shown) {
            if (card.type(event.codepoint())) {
                return true;
            }
        }
        boolean wasEmpty = search.text.isEmpty();
        if (search.type(event.codepoint())) {
            if (wasEmpty && !search.text.isEmpty() && !searching) {
                beforeSearch = category;
                searching = true;
                home = false;
                stats = false;
            }
            return true;
        }
        return false;
    }

    // --- host --------------------------------------------------------------------------------

    @Override
    public void openDropdown(Dropdown next) {
        if (dropdown != null && dropdown != next) {
            dropdown.fold();
        }
        dropdown = next;
    }

    @Override
    public void closeDropdown(Dropdown closing) {
        closing.fold();
        if (dropdown == closing) {
            dropdown = null;
        }
    }

    /** One colour picker at a time: the swatch of any colour closes an open picker. */
    @Override
    public void toggleColorPicker(ColorTarget setting, double mouseX, double mouseY) {
        for (MenuWindow window : windows) {
            if (window instanceof ColorPicker open && !open.closing()) {
                sound("gui_close", 1.0f, 1.5f);
                open.close();
                return;
            }
        }
        sound("gui_open", 1.0f, 1.5f);
        float x = (float) Math.max(0, Math.min(mouseX + 10, width - ColorPicker.WIDTH));
        float y = (float) Math.max(0, Math.min(mouseY + 10, height - ColorPicker.PLACEMENT_HEIGHT));
        windows.add(new ColorPicker(setting, (int) x, (int) y));
    }

    @Override
    public void toggleGroupWindow(GroupSetting group, double mouseX, double mouseY) {
        GroupWindow open = groupWindow(group);
        if (open != null) {
            closeGroup(group);
            return;
        }
        float x = (float) Math.max(0, Math.min(mouseX + 5, width - GroupWindow.WIDTH));
        float y = (float) Math.max(0, Math.min(mouseY + 5, height - 200));
        windows.add(new GroupWindow(group, this, (int) x, (int) y));
        interfaceSound(InterfaceEvent.GROUP_OPEN);
    }

    @Override
    public void toggleItemThemes(dev.kuruma.api.setting.ItemThemesSetting setting, double mouseX, double mouseY) {
        for (MenuWindow window : windows) {
            if (window instanceof ItemThemesWindow open && open.setting == setting && !open.closing()) {
                sound("gui_close", 1.0f, 1.5f);
                open.close();
                return;
            }
        }
        sound("gui_open", 1.0f, 1.5f);
        float x = (float) Math.max(0, Math.min(mouseX + 5, width - ItemThemesWindow.WIDTH));
        float y = (float) Math.max(0, Math.min(mouseY + 5, height - ItemThemesWindow.HEIGHT));
        windows.add(new ItemThemesWindow(setting, this, (int) x, (int) y));
    }

    @Override
    public boolean itemThemesOpen(dev.kuruma.api.setting.ItemThemesSetting setting) {
        for (MenuWindow window : windows) {
            if (window instanceof ItemThemesWindow open && open.setting == setting && !open.closing()) {
                return true;
            }
        }
        return false;
    }

    /** Closes the window of {@code group} and the windows of every group inside it. */
    private void closeGroup(GroupSetting group) {
        for (Setting<?> child : group.children()) {
            if (child instanceof GroupSetting nested) {
                closeGroup(nested);
            }
        }
        GroupWindow open = groupWindow(group);
        if (open != null) {
            open.close();
        }
    }

    private GroupWindow groupWindow(GroupSetting group) {
        for (MenuWindow window : windows) {
            if (window instanceof GroupWindow open && open.group == group && !open.closing()) {
                return open;
            }
        }
        return null;
    }

    @Override
    public boolean groupOpen(GroupSetting group) {
        return groupWindow(group) != null;
    }

    @Override
    public dev.kuruma.api.gui.MenuMemory memory() {
        return memory;
    }

    @Override
    public boolean interfaceProfileActive() {
        return context.sounds().interfaceProfileActive();
    }

    @Override
    public boolean interfaceSound(InterfaceEvent event) {
        return context.sounds().playInterface(event);
    }

    @Override
    public void sound(String name, float volume, float pitch) {
        context.sounds().play(name, volume, pitch);
    }

    @Override
    public boolean dragging() {
        return dragging;
    }

    // --- state -------------------------------------------------------------------------------

    @Override
    public MenuState captureState() {
        return new MenuState(category, stats ? "stats" : home ? "home" : "", search.text, scroll[scrollSlot()]);
    }

    @Override
    public void restoreState(MenuState state) {
        category = state.category();
        search.text = state.searchQuery() == null ? "" : state.searchQuery();
        searching = !search.text.isEmpty();
        home = "home".equals(state.tab());
        stats = "stats".equals(state.tab());
        if (stats) {
            statsCard.open();
        }
        scroll[scrollSlot()] = (float) state.scroll();
    }
}
