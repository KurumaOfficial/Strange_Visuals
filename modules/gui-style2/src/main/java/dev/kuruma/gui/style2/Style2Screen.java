package dev.kuruma.gui.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.Field;
import dev.kuruma.render.menu.FriendsPage;
import dev.kuruma.render.menu.ActivityPage;
import dev.kuruma.render.menu.ItemThemesPage;
import dev.kuruma.render.menu.MenuStylePicker;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.NamesPage;
import dev.kuruma.render.menu.ProfilesPage;
import dev.kuruma.render.menu.Row;
import dev.kuruma.render.menu.SettingRows;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * The style 2 menu: a 225 by 217 window in the middle of the screen with the client's mark,
 * a bar of tabs (the feature categories and the themes) and one column of feature cards. A left
 * click turns a feature on or off, a right click opens its settings in two columns, a middle click
 * waits for its key. The themes tab picks the palette. Everything is laid out in the reference's
 * GUI units; moving parts ease per frame as there, scaled to 60 frames a second.
 *
 * <p>What the reference's menu did not have is drawn in its language (ADR-0026): a search field in
 * the header finds features by their names, settings and options across the categories; two round
 * buttons beside it open the friends and the configs pages; open cards are remembered between
 * launches; Ctrl+C over a card copies its feature and Ctrl+V pastes one.
 */
final class Style2Screen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    static final float WIDTH = 225;
    static final float HEIGHT = 217;
    private static final float LIST_TOP = 64;
    private static final float CARD_WIDTH = 211;
    private static final float SEARCH_X = 110;
    private static final float SEARCH_WIDTH = 54;
    private static final float BUTTON = 14;
    /** Presses of Ctrl+C or Ctrl+V closer than this count once, as the other style. */
    private static final long TRANSFER_COOLDOWN_MILLIS = 150;
    private static final GuiTexture PERSON = Paint.texture("person");
    private static final GuiTexture MENU = Paint.texture("menu");
    private static final GuiTexture CALENDAR = Paint.texture("calendar");

    /** What the list shows. */
    private enum Page { FEATURES, THEMES, FRIENDS, CONFIGS, ACTIVITY, ITEMS }
    private static final Map<FeatureCategory, GuiTexture> ICONS = new EnumMap<>(FeatureCategory.class);
    private static final String[] STYLE2_THEMES = {
        "white", "black", "transparent_white", "transparent_black", "pink", "purple"};

    static {
        // The reference has five categories with icons; ours map onto the nearest.
        ICONS.put(FeatureCategory.VISUALS, Paint.texture("player"));
        ICONS.put(FeatureCategory.WORLD, Paint.texture("world"));
        ICONS.put(FeatureCategory.PARTICLES, Paint.texture("world"));
        ICONS.put(FeatureCategory.CLIENT, Paint.texture("utilities"));
        ICONS.put(FeatureCategory.OTHER, Paint.texture("other"));
        ICONS.put(FeatureCategory.HUD, Paint.texture("interface"));
        ICONS.put(FeatureCategory.MCTIERS, Paint.texture("other"));
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final Paint paint = new Paint();
    private final List<FeatureCategory> categories = new ArrayList<>();
    private final Map<String, List<Row>> rows = new HashMap<>();
    private final dev.kuruma.api.gui.MenuMemory memory;
    private final dev.kuruma.api.client.FeatureTransfer transfer;
    private final Field search = new Field(codePoint -> true, 32);
    private final FriendsPage friendsPage;
    private final ActivityPage activity;
    private final ProfilesPage profilesPage;
    /** The page of the theme-per-item setting being edited, while it is open. */
    private ItemThemesPage itemsPage;
    private Page page = Page.FEATURES;
    private long lastCopy;
    private long lastPaste;
    private double mouseX;
    private double mouseY;
    private final Map<String, GuiTexture> themePreviews = new HashMap<>();
    /** The selected category, shown while the page is the features'. */
    private FeatureCategory tab;
    private String binding;
    private float x;
    private float y;
    private float scroll;
    private float scrollTarget;
    private float scrollMax;
    private long lastFrame;
    private float frameScale = 1;

    Style2Screen(GuiThemeContext context) {
        super(context);
        this.context = context;
        this.catalog = context.features();
        this.memory = context.services().require(dev.kuruma.api.gui.MenuMemory.class);
        this.transfer = context.services().require(dev.kuruma.api.client.FeatureTransfer.class);
        this.friendsPage = new FriendsPage(this, context.services().require(dev.kuruma.api.client.Friends.class));
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        this.profilesPage = new ProfilesPage(this, context.services().require(dev.kuruma.api.client.ConfigProfiles.class));
        for (FeatureCategory category : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == category)) {
                categories.add(category);
            }
        }
        this.tab = categories.isEmpty() ? null : categories.contains(FeatureCategory.WORLD)
            ? FeatureCategory.WORLD : categories.getFirst();
        if (tab == null) {
            page = Page.THEMES;
        }
        for (String theme : STYLE2_THEMES) {
            themePreviews.put(theme, Paint.texture("theme/" + theme));
        }
    }

    public String lang(String key) {
        return context.localization().get(key);
    }

    @Override
    public String widgetText(String key) {
        return lang("gui.style2." + key);
    }

    /** One step of the reference's per-frame easing {@code factor}, scaled to this frame's length. */
    public float ease(float from, float to, float factor) {
        float scaled = 1 - (float) Math.pow(1 - factor, frameScale);
        return from + (to - from) * scaled;
    }

    private boolean searching() {
        return !search.text().isBlank();
    }

    private List<Feature> shownFeatures() {
        List<Feature> shown = new ArrayList<>();
        String query = dev.kuruma.api.gui.FeatureSearch.normalise(search.text().strip());
        for (Feature feature : catalog.all()) {
            if (!feature.visibleInMenu()) {
                continue;
            }
            if (searching() ? dev.kuruma.api.gui.FeatureSearch.matches(feature, context.localization(), query)
                : feature.category() == tab) {
                shown.add(feature);
            }
        }
        return shown;
    }

    /** The page the list shows now: a search shows features whatever page was open. */
    private Page shownPage() {
        return searching() ? Page.FEATURES : page;
    }

    private NamesPage namesPage() {
        return switch (shownPage()) {
            case FRIENDS -> friendsPage;
            case CONFIGS -> profilesPage;
            default -> null;
        };
    }

    private List<Row> rowsOf(Feature feature) {
        return rows.computeIfAbsent(feature.id(), id -> SettingRows.of(feature.settingList(), this));
    }

    private boolean opened(Feature feature) {
        return memory.expanded(feature.id());
    }

    /** Settings alternate between the two columns, as the reference, counting the hidden ones too. */
    private static List<List<Row>> columns(List<Row> all) {
        List<Row> left = new ArrayList<>();
        List<Row> right = new ArrayList<>();
        for (int i = 0; i < all.size(); i++) {
            (i % 2 == 0 ? left : right).add(all.get(i));
        }
        return List.of(left, right);
    }

    private static float columnHeight(List<Row> column) {
        float height = 0;
        for (Row row : column) {
            if (row.shown()) {
                height += row.step();
            }
        }
        return height;
    }

    /** How far a feature's open settings push the card down. */
    private float settingsHeight(Feature feature) {
        List<Row> all = rowsOf(feature);
        if (all.isEmpty() || !opened(feature)) {
            return 0;
        }
        List<List<Row>> columns = columns(all);
        return Math.max(columnHeight(columns.get(0)), columnHeight(columns.get(1)));
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        long now = System.nanoTime();
        frameScale = lastFrame == 0 ? 1 : Math.min(10, (now - lastFrame) / 16_666_667f);
        lastFrame = now;
        ClientTheme theme = context.theme();
        paint.graphics(graphics);
        paint.update(theme, System.currentTimeMillis());
        x = width / 2f - WIDTH / 2f;
        y = height / 2f - HEIGHT / 2f;
        drawWindow();
        drawHeaderControls(mouseX, mouseY);
        drawTabs();
        switch (shownPage()) {
            case THEMES -> drawThemes(theme);
            case FEATURES -> drawFeatures(mouseX, mouseY);
            case FRIENDS, CONFIGS -> drawNames(namesPage(), mouseX, mouseY);
            case ITEMS -> drawItems(mouseX, mouseY);
            case ACTIVITY -> activity.draw(paint, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7, mouseX, mouseY, 5.5f);
        }
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The reference draws no darkening behind the menu.
    }

    private void drawWindow() {
        MenuBlur blur = context.theme().menuBlur();
        if (blur == MenuBlur.ENABLED) {
            Draw.blurred(paint.graphics(), 0, 0, width, height, 8);
        }
        Draw.outerShadow(paint.graphics(), x - 2, y - 2, WIDTH, HEIGHT, 8, 12, 0x40000000);
        if (blur == MenuBlur.STYLE && paint.seeThrough()) {
            Draw.blurred(paint.graphics(), x, y, WIDTH, HEIGHT, 8);
        }
        paint.rect(x, y, WIDTH, HEIGHT, 8, paint.seeThrough() ? Paint.alpha(paint.bg(), 127) : paint.bg());
        int mark = Paint.alpha(paint.text(), 204);
        paint.image(BrandMark.GUI, x + 8, y + 8, 16, 16, mark);
        paint.fittedText(8, clientName(), x + 28, y + 15, SEARCH_X - 33, mark);
        paint.text(5, lang("gui.style2.edition"), x + 28, y + 22, Paint.alpha(paint.text(), 127));
    }

    /** The search field and the friends and configs buttons, right of the client's mark. */
    private void drawHeaderControls(int mouseX, int mouseY) {
        search.draw(paint, x + SEARCH_X, y + 10, SEARCH_WIDTH, 12, lang("gui.style2.search"), null);
        button(CALENDAR, activityX(), Page.ACTIVITY, mouseX, mouseY);
        button(PERSON, friendsX(), Page.FRIENDS, mouseX, mouseY);
        button(MENU, configsX(), Page.CONFIGS, mouseX, mouseY);
    }

    private float activityX() {
        return friendsX() - BUTTON - 4;
    }

    private float friendsX() {
        return x + 7 + CARD_WIDTH - BUTTON * 2 - 4;
    }

    private float configsX() {
        return x + 7 + CARD_WIDTH - BUTTON;
    }

    /** A round button as the tab bar: the bar colour, with the selected tab's colour inside when its page is open. */
    private void button(GuiTexture icon, float buttonX, Page target, int mouseX, int mouseY) {
        float buttonY = y + 9;
        paint.rect(buttonX, buttonY, BUTTON, BUTTON, 4, barColor());
        boolean selected = shownPage() == target;
        if (selected) {
            paint.border(buttonX + 1, buttonY + 1, BUTTON - 2, BUTTON - 2, 3, 0.05f, selectedColor());
            paint.rect(buttonX + 1, buttonY + 1, BUTTON - 2, BUTTON - 2, 3, selectedColor());
        }
        boolean over = Row.inside(mouseX, mouseY, buttonX, buttonY, BUTTON, BUTTON);
        paint.image(icon, buttonX + 3, buttonY + 3, 8, 8, Paint.alpha(paint.text(), selected || over ? 255 : 170));
    }

    private int barColor() {
        return paint.glass() ? Paint.alpha(paint.main(), 127) : paint.tinted() ? Paint.alpha(paint.main(), 160) : paint.main();
    }

    private int selectedColor() {
        return paint.glass() ? Paint.alpha(paint.main(), 127) : paint.tinted() ? Paint.alpha(paint.bg(), 127) : paint.bg();
    }

    private String tabName(FeatureCategory category) {
        return category == null ? lang("gui.style2.themes") : lang(category.nameKey());
    }

    private List<FeatureCategory> tabs() {
        List<FeatureCategory> tabs = new ArrayList<>(categories);
        tabs.add(null);
        return tabs;
    }

    private boolean selectedTab(FeatureCategory category) {
        Page shown = shownPage();
        return !searching() && (category == null ? shown == Page.THEMES : shown == Page.FEATURES && category == tab);
    }

    private String title() {
        if (searching()) {
            return lang("gui.style2.search");
        }
        return switch (page) {
            case FRIENDS -> lang("gui.style2.friends");
            case CONFIGS -> lang("gui.style2.configs");
            case ACTIVITY -> lang("gui.style2.activity");
            case ITEMS -> lang(itemsPage.setting().nameKey());
            case THEMES -> tabName(null);
            case FEATURES -> tabName(tab);
        };
    }

    private void drawTabs() {
        int barColor = barColor();
        paint.rect(x + 7, y + 30, 211, 12, 4, barColor);
        int selectedColor = selectedColor();
        float offset = 0;
        for (FeatureCategory category : tabs()) {
            String name = tabName(category);
            float nameWidth = Paint.width(5, name);
            if (selectedTab(category)) {
                paint.border(x + 10 + offset, y + 31, nameWidth + 6, 10, 3, 0.05f, selectedColor);
                paint.rect(x + 10 + offset, y + 31, nameWidth + 6, 10, 3, selectedColor);
            }
            paint.text(5, name, x + 13.5f + offset, y + 38, paint.text());
            offset += 9 + nameWidth;
        }
        paint.text(7, title(), x + 10, y + 55, paint.text());
        NamesPage names = namesPage();
        String hint = names != null ? names.hint()
            : shownPage() == Page.FEATURES ? lang("gui.style2.features.hint") : null;
        if (hint != null) {
            paint.text(4, hint, x + 7 + CARD_WIDTH - 2 - Paint.width(4, hint), y + 55, Paint.alpha(paint.text(), 127));
        }
    }

    private void drawNames(NamesPage names, int mouseX, int mouseY) {
        float listX = x + 7;
        float listY = y + LIST_TOP;
        float listHeight = HEIGHT - LIST_TOP - 7;
        paint.graphics().enableScissor((int) listX, (int) listY, (int) (listX + CARD_WIDTH), (int) (listY + listHeight));
        scroll = ease(scroll, scrollTarget, 0.08f);
        float content = names.draw(paint, listX, listY + scroll, mouseX, mouseY);
        scrollMax = -content + listHeight;
        paint.graphics().disableScissor();
    }

    private void drawItems(int mouseX, int mouseY) {
        float listX = x + 7;
        float listY = y + LIST_TOP;
        float listHeight = HEIGHT - LIST_TOP - 7;
        paint.graphics().enableScissor((int) listX, (int) listY, (int) (listX + CARD_WIDTH), (int) (listY + listHeight));
        scroll = ease(scroll, scrollTarget, 0.08f);
        float content = itemsPage.draw(paint, listX, listY + scroll, listY, listHeight, mouseX, mouseY);
        scrollMax = -content + listHeight;
        paint.graphics().disableScissor();
    }

    /** Opens the page of a theme-per-item setting (its row's button). */
    public void openItemThemes(dev.kuruma.api.setting.ItemThemesSetting setting) {
        search.clear();
        search.focus(false);
        itemsPage = new ItemThemesPage(this, setting);
        show(Page.ITEMS);
    }

    private void drawFeatures(int mouseX, int mouseY) {
        float listX = x + 7;
        float listY = y + LIST_TOP;
        float listHeight = HEIGHT - LIST_TOP - 7;
        paint.graphics().enableScissor((int) listX, (int) listY, (int) (listX + CARD_WIDTH), (int) (listY + listHeight));
        scroll = ease(scroll, scrollTarget, 0.08f);
        float down = 0;
        float content = 0;
        for (Feature feature : shownFeatures()) {
            float up = settingsHeight(feature);
            float cardY = listY + down + scroll;
            drawCard(feature, listX, cardY, up, mouseX, mouseY);
            down += 30 + up;
            content += 30 + up;
        }
        scrollMax = -content + listHeight;
        paint.graphics().disableScissor();
    }

    private void drawCard(Feature feature, float cardX, float cardY, float up, int mouseX, int mouseY) {
        paint.border(cardX, cardY, CARD_WIDTH, 26 + up, 5, 0.1f, paint.cardBorder());
        paint.rect(cardX, cardY, CARD_WIDTH, 26 + up, 5, paint.seeThrough() ? Paint.alpha(paint.bg(), 64) : paint.bg());
        paint.image(ICONS.get(feature.category()), cardX + 7, cardY + 7, 12, 12, paint.text());

        String title = feature.id().equals(binding) ? lang("gui.style2.press_key") : lang(feature.nameKey());
        if (!feature.id().equals(binding) && feature.bindable()) {
            int code = catalog.bind(feature.id());
            if (code >= 0) {
                title += " [" + SettingRows.keyName(code) + "]";
            }
        }
        paint.text(6, title, cardX + 25, cardY + 12, paint.text());

        boolean on = feature.alwaysEnabled() || catalog.isEnabled(feature.id());
        String state = lang(on ? "gui.style2.enabled" : "gui.style2.disabled");
        float stateWidth = Paint.width(4, state);
        paint.rect(cardX + 23, cardY + 14.5f, stateWidth + 5.5f, 7, 3, on ? 0x3300FF3A : 0x33FF0010);
        paint.text(4, state, cardX + 26, cardY + 19.5f, on ? 0xFF66E2CE : 0xFF920009);

        List<Row> all = rowsOf(feature);
        if (!all.isEmpty()) {
            float dotsX = cardX + 201;
            paint.rect(dotsX, cardY + 8, 3, 3, 1.5f, paint.text());
            paint.rect(dotsX, cardY + 11.5f, 3, 3, 1.5f, paint.text());
            paint.rect(dotsX, cardY + 15, 3, 3, 1.5f, paint.text());
        }
        if (!all.isEmpty() && opened(feature)) {
            List<List<Row>> columns = columns(all);
            drawColumn(columns.get(0), x + 7, cardY + 26, mouseX, mouseY);
            drawColumn(columns.get(1), x + 109, cardY + 26, mouseX, mouseY);
        }
    }

    private void drawColumn(List<Row> column, float columnX, float columnY, int mouseX, int mouseY) {
        float down = 0;
        for (Row row : column) {
            if (!row.shown()) {
                continue;
            }
            row.draw(paint, columnX, columnY + down, mouseX, mouseY);
            down += row.step();
        }
    }

    /** The themes page: a card per palette in two columns, the reference's six first with their previews. */
    private void drawThemes(ClientTheme theme) {
        List<ClientTheme.Choice> choices = orderedChoices(theme);
        float down = 0;
        for (int i = 0; i < choices.size(); i++) {
            ClientTheme.Choice choice = choices.get(i);
            boolean left = i % 2 == 0;
            float cardX = left ? x + 7 : x + 7 + 110;
            float cardY = y + LIST_TOP + down;
            paint.border(cardX, cardY, 102, 26, 2.5f, 0.1f, paint.cardBorder());
            paint.rect(cardX, cardY, 102, 26, 2.5f, paint.seeThrough() ? Paint.alpha(paint.bg(), 57) : paint.bg());
            GuiTexture preview = themePreviews.get(choice.id());
            if (preview != null) {
                paint.image(preview, cardX - 0.5f, cardY, 102 + 1, 14, 0xFFFFFFFF);
            } else {
                // Our own palettes have no picture: their window and bar colours side by side.
                Draw.roundRect(paint.graphics(), cardX, cardY, 51, 14, 2.5f, 0, 0, 0, choice.palette().mainGui());
                Draw.roundRect(paint.graphics(), cardX + 51, cardY, 51, 14, 0, 2.5f, 0, 0, choice.palette().guiRect());
            }
            String name = lang(choice.nameKey());
            paint.text(6, name, cardX + 5, cardY + 20, paint.text());
            if (!left) {
                down += 26 + 4;
            }
        }
    }

    private List<ClientTheme.Choice> orderedChoices(ClientTheme theme) {
        List<ClientTheme.Choice> ordered = new ArrayList<>();
        for (String id : STYLE2_THEMES) {
            theme.choices().stream().filter(choice -> choice.id().equals(id)).findFirst().ifPresent(ordered::add);
        }
        for (ClientTheme.Choice choice : theme.choices()) {
            if (!ordered.contains(choice)) {
                ordered.add(choice);
            }
        }
        return ordered;
    }

    // --- input -----------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();
        if (binding != null) {
            catalog.setBind(binding, button);
            binding = null;
            return true;
        }
        // One field takes typing at a time: a press elsewhere leaves the search.
        if (search.click(mouseX, mouseY, x + SEARCH_X, y + 10, SEARCH_WIDTH, 12)) {
            friendsPage.stopTyping();
            profilesPage.stopTyping();
            return true;
        }
        if (clickButtons(mouseX, mouseY) || clickTab(mouseX, mouseY)) {
            friendsPage.stopTyping();
            profilesPage.stopTyping();
            return true;
        }
        NamesPage names = namesPage();
        if (names != null) {
            if (!Row.inside(mouseX, mouseY, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7)
                || !names.click(mouseX, mouseY, x + 7, y + LIST_TOP + scroll, button)) {
                names.stopTyping();
            }
            return true;
        }
        if (shownPage() == Page.THEMES) {
            clickTheme(mouseX, mouseY);
            return true;
        }
        if (shownPage() == Page.ACTIVITY) {
            return true;
        }
        if (shownPage() == Page.ITEMS) {
            if (!Row.inside(mouseX, mouseY, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7)) {
                itemsPage.stopTyping();
            } else if (itemsPage.click(mouseX, mouseY, x + 7, y + LIST_TOP + scroll, button)) {
                show(Page.FEATURES);
            }
            return true;
        }
        float listY = y + LIST_TOP;
        float down = 0;
        for (Feature feature : shownFeatures()) {
            float up = settingsHeight(feature);
            float cardY = listY + down + scroll;
            if (Row.inside(mouseX, mouseY, x + 7, cardY, CARD_WIDTH, 26)) {
                if (button == 0 && !feature.alwaysEnabled()) {
                    catalog.toggle(feature.id());
                } else if (button == 1) {
                    boolean expand = !opened(feature);
                    memory.setExpanded(feature.id(), expand);
                    if (expand) {
                        interfaceSound(InterfaceEvent.GROUP_OPEN);
                    }
                } else if (button == 2 && feature.bindable()) {
                    binding = feature.id();
                }
                return true;
            }
            if (opened(feature)) {
                List<List<Row>> columns = columns(rowsOf(feature));
                clickColumn(columns.get(0), x + 7, cardY + 26, mouseX, mouseY, button);
                clickColumn(columns.get(1), x + 109, cardY + 26, mouseX, mouseY, button);
            }
            down += 30 + up;
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void clickColumn(List<Row> column, float columnX, float columnY, double mouseX, double mouseY, int button) {
        float down = 0;
        for (Row row : column) {
            if (!row.shown()) {
                continue;
            }
            row.click(mouseX, mouseY, columnX, columnY + down, button);
            down += row.step();
        }
    }

    /** The friends and configs buttons open their page, or go back to the features when it is open. */
    private boolean clickButtons(double mouseX, double mouseY) {
        Page target = Row.inside(mouseX, mouseY, friendsX(), y + 9, BUTTON, BUTTON) ? Page.FRIENDS
            : Row.inside(mouseX, mouseY, configsX(), y + 9, BUTTON, BUTTON) ? Page.CONFIGS
            : Row.inside(mouseX, mouseY, activityX(), y + 9, BUTTON, BUTTON) ? Page.ACTIVITY : null;
        if (target == null) {
            return false;
        }
        search.clear();
        show(shownPage() == target ? (tab == null ? Page.THEMES : Page.FEATURES) : target);
        return true;
    }

    private void show(Page target) {
        if (target != page) {
            page = target;
            if (target == Page.ACTIVITY) {
                activity.open();
            }
            scroll = 0;
            scrollTarget = 0;
        }
    }

    private boolean clickTab(double mouseX, double mouseY) {
        float offset = 0;
        for (FeatureCategory category : tabs()) {
            float nameWidth = Paint.width(5, tabName(category));
            if (Row.inside(mouseX, mouseY, x + 10 + offset, y + 31, nameWidth + 6, 10)) {
                if (!selectedTab(category)) {
                    interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
                }
                search.clear();
                search.focus(false);
                if (category == null) {
                    show(Page.THEMES);
                } else {
                    if (category != tab || page != Page.FEATURES) {
                        scroll = 0;
                        scrollTarget = 0;
                    }
                    tab = category;
                    page = Page.FEATURES;
                }
                return true;
            }
            offset += 9 + nameWidth;
        }
        return false;
    }

    private void clickTheme(double mouseX, double mouseY) {
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = orderedChoices(theme);
        float down = 0;
        for (int i = 0; i < choices.size(); i++) {
            boolean left = i % 2 == 0;
            float cardX = left ? x + 7 : x + 7 + 110;
            if (Row.inside(mouseX, mouseY, cardX, y + LIST_TOP + down, 102, 26)) {
                theme.choose(choices.get(i).id());
                return;
            }
            if (!left) {
                down += 26 + 4;
            }
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                row.release();
            }
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (Row.inside(mouseX, mouseY, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7)) {
            // As the reference: 40 units a notch, kept between the top and the end of the list.
            scrollTarget = Math.min(Math.max(scrollTarget + (float) scrollY * 40, Math.min(scrollMax, 0)), 0);
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (binding != null) {
            catalog.setBind(binding, key == GLFW.GLFW_KEY_DELETE ? -1 : key);
            binding = null;
            return true;
        }
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                if (row.listening() && row.key(key)) {
                    return true;
                }
            }
        }
        if (search.typing()) {
            if (event.hasControlDown() && key == GLFW.GLFW_KEY_A && search.selectAll()) {
                return true;
            }
            boolean wasSearching = searching();
            if (search.key(key, null, null)) {
                if (wasSearching != searching()) {
                    scroll = 0;
                    scrollTarget = 0;
                }
                return true;
            }
        }
        NamesPage names = namesPage();
        if (names != null && names.typing() && names.key(key)) {
            return true;
        }
        if (shownPage() == Page.ITEMS && itemsPage.typing() && itemsPage.key(key)) {
            return true;
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_C && copyHoveredCard()) {
            return true;
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
            pasteCard();
            return true;
        }
        if (event.hasControlDown() && key == GLFW.GLFW_KEY_F) {
            search.focus(true);
            return true;
        }
        return MenuStylePicker.pair(event, context, this, Style2GuiTheme.ID, "style2_new")
            || MenuStylePicker.key(event, context, this) || super.keyPressed(event);
    }

    /** The feature card under the pointer in the features list, or {@code null}. */
    private Feature hoveredFeature() {
        if (shownPage() != Page.FEATURES
            || !Row.inside(mouseX, mouseY, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7)) {
            return null;
        }
        float down = 0;
        for (Feature feature : shownFeatures()) {
            float cardY = y + LIST_TOP + down + scroll;
            if (Row.inside(mouseX, mouseY, x + 7, cardY, CARD_WIDTH, 26)) {
                return feature;
            }
            down += 30 + settingsHeight(feature);
        }
        return null;
    }

    /** Ctrl+C over a card copies its feature, as the other style; presses within 150 ms count once. */
    private boolean copyHoveredCard() {
        Feature hovered = hoveredFeature();
        if (hovered == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - lastCopy >= TRANSFER_COOLDOWN_MILLIS) {
            lastCopy = now;
            context.client().keyboardHandler.setClipboard(transfer.copy(hovered.id()));
        }
        return true;
    }

    /** Ctrl+V pastes a copied feature onto that feature, whichever card it is and whether it is shown. */
    private void pasteCard() {
        long now = System.currentTimeMillis();
        if (now - lastPaste < TRANSFER_COOLDOWN_MILLIS) {
            return;
        }
        lastPaste = now;
        transfer.paste(context.client().keyboardHandler.getClipboard());
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (search.typing()) {
            boolean wasSearching = searching();
            search.type(event.codepoint());
            if (wasSearching != searching()) {
                scroll = 0;
                scrollTarget = 0;
            }
            return true;
        }
        NamesPage names = namesPage();
        if (names != null && names.typing()) {
            return names.type(event.codepoint());
        }
        if (shownPage() == Page.ITEMS && itemsPage.typing()) {
            return itemsPage.type(event.codepoint());
        }
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                if (row.listening() && row.type(event.codepoint())) {
                    return true;
                }
            }
        }
        return super.charTyped(event);
    }

    public void interfaceSound(InterfaceEvent event) {
        context.sounds().playInterface(event);
    }

    @Override
    public void added() {
        super.added();
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void removed() {
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                row.release();
            }
        }
        super.removed();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    // --- state -----------------------------------------------------------------------------------

    @Override
    public MenuState captureState() {
        String name = switch (page) {
            case THEMES -> "themes";
            case FRIENDS -> "friends";
            case CONFIGS -> "configs";
            case ACTIVITY -> "activity";
            case FEATURES, ITEMS -> "";
        };
        return new MenuState(tab == null ? FeatureCategory.VISUALS : tab, name, search.text(), -scroll);
    }

    @Override
    public void restoreState(MenuState state) {
        if (categories.contains(state.category())) {
            tab = state.category();
        }
        page = switch (state.tab()) {
            case "themes" -> Page.THEMES;
            case "friends" -> Page.FRIENDS;
            case "configs" -> Page.CONFIGS;
            case "activity" -> Page.ACTIVITY;
            default -> tab == null ? Page.THEMES : Page.FEATURES;
        };
        search.text(state.searchQuery() == null ? "" : state.searchQuery());
        scroll = 0;
        scrollTarget = 0;
    }

    static String lower(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
}
