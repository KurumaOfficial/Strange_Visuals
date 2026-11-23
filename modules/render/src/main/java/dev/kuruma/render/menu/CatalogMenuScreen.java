package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.ClientTheme.MenuClose;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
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
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/** Shared catalog, inspector and utility pages for the Beta and Linken layouts. */
public final class CatalogMenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    private static final int STEP = 26;
    private static final int CARD_HEIGHT = 22;
    private static final int RAIL_STEP = 28;
    private static final int RAIL_TOP = 49;
    private static final int RAIL_X = 461;
    private static final int RAIL_WIDTH = 27;
    private static final List<String> RAIL_MARKS = List.of("V", "W", "P", "C", "O", "H", "T");
    private static final List<Page> NAVIGATION = List.of(Page.FEATURES, Page.THEMES, Page.FRIENDS, Page.CONFIGS);

    public enum Layout {
        BETA(496, 271, 122, 1, 181, 22, 4, new Panel(8, 44, 181, 193), new Panel(8, 243, 181, 20),
            new Panel(207, 49, 226, 209), new Panel(201, 40, 247, 223)),
        LINKEN(552, 298, 210, 2, 138, 36, 7, new Panel(12, 70, 283, 176), new Panel(12, 39, 283, 20),
            new Panel(312, 49, 225, 197), new Panel(305, 39, 235, 207));

        final int width;
        final int height;
        final int firstTab;
        final int cardsPerRow;
        final int cardWidth;
        final int cardHeight;
        final int gap;
        final Panel list;
        final Panel search;
        final Panel content;
        final Panel inspector;

        Layout(int width, int height, int firstTab, int cardsPerRow, int cardWidth, int cardHeight, int gap,
               Panel list, Panel search, Panel content, Panel inspector) {
            this.width = width;
            this.height = height;
            this.firstTab = firstTab;
            this.cardsPerRow = cardsPerRow;
            this.cardWidth = cardWidth;
            this.cardHeight = cardHeight;
            this.gap = gap;
            this.list = list;
            this.search = search;
            this.content = content;
            this.inspector = inspector;
        }

        int rowStep() {
            return cardHeight + gap;
        }
    }

    private enum Page {
        FEATURES("features"), THEMES("themes"), FRIENDS("friends"), CONFIGS("configs"), ITEMS("items");

        private final String key;

        Page(String key) {
            this.key = key;
        }
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final Layout layout;
    private final MenuPaint paint;
    private final String widgetPrefix;
    private final Field search = new Field(ignored -> true, 48);
    private final Panel settingsBounds;
    private final MenuOptionPane settings;
    private final NamesPage friends;
    private final NamesPage profiles;
    private final List<SelectOption> guiStyles;
    private final List<SelectOption> hudStyles;
    private final List<Feature> features = new ArrayList<>();
    private final List<FeatureCategory> categories = new ArrayList<>();
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final Map<Feature, String> cardNames = new HashMap<>();
    private FeatureCategory category;
    private Feature selected;
    private Feature binding;
    private Page page = Page.FEATURES;
    private ItemThemesPage items;
    private float listScroll;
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
    private boolean shatterClose;
    private boolean captureAttempted;
    private String language;
    private DesignPreset design;
    private int displayedBind = Integer.MIN_VALUE;
    private String bindText;

    public CatalogMenuScreen(GuiThemeContext context, MenuPaint paint, Layout layout, String widgetPrefix) {
        super(context);
        this.context = context;
        this.paint = paint;
        this.layout = layout;
        this.widgetPrefix = widgetPrefix;
        Panel content = layout.content;
        settingsBounds = new Panel(content.x(), content.y() + 28, content.width(), content.height() - 28);
        settings = new MenuOptionPane(this, settingsBounds);
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.guiStyles = context.styles().guiThemeOptions();
        this.hudStyles = context.styles().hudThemeOptions();
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                categories.add(kind);
            }
        }
        category = categories.isEmpty() ? null : categories.getFirst();
        refreshFeatures();
    }

    @Override
    protected void init() {
        place(1);
    }

    private void place(float animationScale) {
        float fit = Math.min((width - 12f) / layout.width, (height - 12f) / layout.height);
        scale = Math.max(0.01f, Math.min(1, fit)) * animationScale;
        originX = (width - layout.width * scale) / 2;
        originY = (height - layout.height * scale) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        String currentLanguage = context.localization().language();
        DesignPreset currentDesign = context.theme().guiDesign();
        if (design != currentDesign) {
            design = currentDesign;
            cardNames.clear();
        }
        if (!currentLanguage.equals(language)) {
            language = currentLanguage;
            cardNames.clear();
            displayedBind = Integer.MIN_VALUE;
            refreshFeatures();
        }
        boolean captureClosingFrame = shatterClose && !captureAttempted;
        if (!captureClosingFrame && closingAt != 0 && now - closingAt >= 160_000_000L) {
            super.onClose();
            return;
        }
        float progress = closingAt == 0 || captureClosingFrame ? Math.min(1, (now - openedAt) / 180_000_000f)
            : 1 - Math.min(1, (now - closingAt) / 160_000_000f);
        place(0.94f + 0.06f * (1 - (1 - progress) * (1 - progress)));
        pointerX = localX(mouseX);
        pointerY = localY(mouseY);
        paint.graphics(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8);
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY).scale(scale, scale);
        drawWindow(graphics);
        drawHeader();
        drawCategories();
        drawFeatures();
        drawPage();
        graphics.pose().popMatrix();
        if (captureClosingFrame) {
            captureAttempted = true;
            MenuShatter.request(this, context.services().require(WorldRender.class),
                context.services().require(WorldProjection.class), originX, originY, layout.width * scale,
                layout.height * scale, super::onClose);
        }
    }

    private void drawWindow(GuiGraphics graphics) {
        Draw.outerShadow(graphics, 0, 0, layout.width, layout.height, 10, 13, 0x5A000000);
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(graphics, 0, 0, layout.width, layout.height, 8);
        }
        paint.panel(0, 0, layout.width, layout.height, 10, paint.bg());
        if (layout == Layout.LINKEN) {
            paint.rect(12, 9, 25, 21, 6, paint.accent());
            Draw.sprite(graphics, BrandMark.GUI, 17, 12, 15, 15, paint.bg() | 0xFF000000);
            paint.fittedText(12, clientName(), 45, 23, navX(0) - 59, paint.text());
            return;
        }
        paint.line(8, 35, 452, 35, paint.cardBorder());
        paint.line(454, 9, 454, layout.height - 9, paint.cardBorder());
        paint.line(195, 39, 195, layout.height - 10, paint.cardBorder());
        paint.rect(9, 13, 3, 12, 1.5f, paint.accent());
        paint.fittedText(11, clientName(), 17, 23, navX(0) - 25, paint.text());
    }

    private void drawHeader() {
        for (int i = 0; i < NAVIGATION.size(); i++) {
            Page target = NAVIGATION.get(i);
            int x = navX(i);
            boolean active = page == target || page == Page.ITEMS && target == Page.FEATURES;
            int fill = active ? paint.main() : MenuPaint.alpha(paint.main(), hover(x, 9, 62, 21) ? 190 : 85);
            paint.panel(x, 9, 62, 21, 5, fill);
            centered(7, widgetText(target.key), x + 31, 22, active ? paint.accent() : paint.text());
        }
        int hudTab = navX(NAVIGATION.size());
        paint.panel(hudTab, 9, 62, 21, 5, MenuPaint.alpha(paint.main(), hover(hudTab, 9, 62, 21) ? 190 : 85));
        centered(7, widgetText("hud"), hudTab + 31, 22, paint.text());
    }

    private int navX(int index) {
        return layout.firstTab + index * 66;
    }

    private void drawCategories() {
        if (layout == Layout.BETA) {
            paint.rect(467, 12, 14, 14, 4, paint.accent());
            Draw.sprite(paint.graphics(), BrandMark.GUI, 468, 13, 12, 12, paint.bg() | 0xFF000000);
        } else {
            paint.panel(12, 254, layout.width - 24, 32, 9, paint.control());
        }
        for (int i = 0; i < categories.size(); i++) {
            FeatureCategory kind = categories.get(i);
            int x = categoryX(i);
            int y = categoryY(i);
            int chipWidth = categoryWidth();
            boolean active = kind == category && search.text().isBlank();
            boolean over = hover(x, y, chipWidth, 22);
            paint.panel(x, y, chipWidth, 22, 5, MenuPaint.alpha(paint.main(), active || over ? 228 : 114));
            String label = layout == Layout.BETA ? RAIL_MARKS.get(kind.ordinal()) : lang(kind.nameKey());
            float size = dev.kuruma.render.Fonts.fitSize(8, paint.measure(8, label), chipWidth - 8);
            centered(size, label, x + chipWidth / 2f, y + 14, active ? paint.accent() : paint.text());
        }
    }

    private int categoryX(int index) {
        return layout == Layout.BETA ? RAIL_X : 17 + index * (categoryWidth() + 4);
    }

    private int categoryY(int index) {
        return layout == Layout.BETA ? RAIL_TOP + index * RAIL_STEP : 259;
    }

    private int categoryWidth() {
        return layout == Layout.BETA ? RAIL_WIDTH : (layout.width - 30) / Math.max(1, categories.size()) - 4;
    }

    private void drawFeatures() {
        String label = search.text().isBlank() && category != null ? lang(category.nameKey()) : widgetText("search");
        paint.text(7, label, layout.list.x() + 4, layout.list.y() - 2, paint.text());
        layout.list.clip(paint.graphics());
        int first = Math.min(features.size(), (int) (listScroll / layout.rowStep()) * layout.cardsPerRow);
        for (int i = first; i < features.size(); i++) {
            float y = layout.list.y() + i / layout.cardsPerRow * layout.rowStep() - listScroll;
            if (y >= layout.list.bottom()) {
                break;
            }
            drawCard(features.get(i), cardX(i), y);
        }
        if (features.isEmpty()) {
            centered(8, widgetText("no_match"), layout.list.x() + layout.list.width() / 2f, layout.list.y() + 33,
                MenuPaint.alpha(paint.text(), 155));
        }
        paint.graphics().disableScissor();
        search.draw(paint, layout.search.x(), layout.search.y(), layout.search.width(), layout.search.height(), widgetText("search"), null);
    }

    private int cardX(int index) {
        return layout.list.x() + index % layout.cardsPerRow * (layout.cardWidth + layout.gap);
    }

    private void drawCard(Feature feature, int x, float y) {
        boolean current = selected == feature;
        boolean enabled = catalog.isEnabled(feature.id());
        boolean over = layout.list.contains(pointerX, pointerY)
            && hover(x, y, layout.cardWidth, layout.cardHeight);
        int fill = MenuPaint.alpha(paint.main(), current ? 235 : over ? 180 : 117);
        paint.panel(x, y, layout.cardWidth, layout.cardHeight, 5, fill);
        if (current) {
            paint.rect(x + 2, y + 5, 2, layout.cardHeight - 10, 1, paint.accent());
        }
        String name = feature == binding ? widgetText("press") : cardNames.get(feature);
        if (name == null) {
            name = cardName(feature);
            cardNames.put(feature, name);
        }
        paint.text(8, name, x + 8, y + 14, paint.text());
        if (layout == Layout.LINKEN && feature.bindable()) {
            int bind = catalog.bind(feature.id());
            if (bind != KeyBindSetting.UNBOUND) {
                paint.fittedText(6, SettingRows.keyName(bind), x + 8, y + 27, layout.cardWidth - 16,
                    MenuPaint.alpha(paint.text(), 175));
            }
        }
        int switchX = x + layout.cardWidth - 26;
        paint.rect(switchX, y + 6, 18, 10, 5, enabled ? paint.accent() : paint.control());
        paint.rect(switchX + (enabled ? 10 : 2), y + 8, 6, 6, 3, enabled ? paint.bg() : paint.text());
    }

    private void drawPage() {
        Panel inspector = layout.inspector;
        paint.panel(inspector.x(), inspector.y(), inspector.width(), inspector.height(), 7,
            MenuPaint.alpha(paint.main(), 72));
        if (page == Page.FEATURES) {
            drawSelection();
            return;
        }
        paint.text(9, page == Page.ITEMS ? lang(items.setting().nameKey()) : widgetText(page.key),
            layout.content.x() + 2, layout.content.y() + 11, paint.text());
        paint.graphics().enableScissor(layout.content.x(), layout.content.y() + 22, layout.content.right(), layout.content.bottom());
        float top = pageTop();
        int left = layout.content.x() + 5;
        NamesPage names = namesPage();
        if (names != null) {
            contentHeight = names.draw(paint, left, top, pointerX, pointerY);
        } else if (page == Page.ITEMS) {
            contentHeight = items.draw(paint, left, top, layout.content.y() + 22, layout.content.height() - 22, pointerX, pointerY);
        } else {
            contentHeight = drawThemes(left, top);
        }
        paint.graphics().disableScissor();
        clampContent();
    }

    private void drawSelection() {
        if (selected == null) {
            paint.text(8, widgetText("no_match"), layout.content.x() + 3, layout.content.y() + 12, paint.text());
            return;
        }
        paint.text(10, lang(selected.nameKey()), layout.content.x() + 4, layout.content.y() + 11, paint.text());
        if (selected.bindable()) {
            int bind = catalog.bind(selected.id());
            if (bind != displayedBind) {
                displayedBind = bind;
                bindText = widgetText("bind") + " " + (bind == KeyBindSetting.UNBOUND
                    ? widgetText("unbound") : SettingRows.keyName(bind));
            }
            paint.text(6, bindText, layout.content.x() + 4, layout.content.y() + 22,
                MenuPaint.alpha(paint.text(), 165));
        }
        paint.line(layout.content.x() + 4, settingsBounds.y() - 3, layout.content.right() - 2, settingsBounds.y() - 3, paint.cardBorder());
        settings.draw(paint, pointerX, pointerY);
    }

    private float drawThemes(int x, float top) {
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = theme.choices();
        drawStyles(x, top + 12, "menu_style", guiStyles, context.styles().activeGuiTheme());
        if (!hudStyles.isEmpty()) {
            drawStyles(x, top + hudStyleOffset(), "hud_style", hudStyles, context.styles().activeHudTheme());
        }
        top += themePaletteOffset();
        paint.text(7, widgetText("palette"), x + 2, top - 4, paint.text());
        for (int i = 0; i < choices.size(); i++) {
            ClientTheme.Choice choice = choices.get(i);
            float y = top + i * STEP;
            if (y + CARD_HEIGHT <= layout.content.y() + 22 || y >= layout.content.bottom()) {
                continue;
            }
            drawThemeChoice(x, y, lang(choice.nameKey()), choice.id().equals(theme.chosen()));
            paint.rect(x + 6, y + 6, 10, 10, 2.5f, choice.palette().mainGui());
        }
        return themePaletteOffset() + choices.size() * STEP;
    }

    private void drawThemeChoice(int x, float y, String label, boolean active) {
        boolean over = hover(x, y, 211, CARD_HEIGHT);
        paint.panel(x, y, 211, CARD_HEIGHT, 5, MenuPaint.alpha(paint.main(), active || over ? 215 : 120));
        paint.text(8, label, x + 22, y + 14, active ? paint.accent() : paint.text());
    }

    private void drawStyles(int x, float top, String label, List<SelectOption> options, String active) {
        paint.text(7, widgetText(label), x + 2, top - 4, paint.text());
        for (int i = 0; i < options.size(); i++) {
            float y = top + i * STEP;
            if (y + CARD_HEIGHT > layout.content.y() + 22 && y < layout.content.bottom()) {
                SelectOption option = options.get(i);
                drawThemeChoice(x, y, lang(option.labelKey()), option.id().equals(active));
            }
        }
    }

    private int hudStyleOffset() {
        return 26 + guiStyles.size() * STEP;
    }

    private int themePaletteOffset() {
        return hudStyleOffset() + (hudStyles.isEmpty() ? 0 : 14 + hudStyles.size() * STEP);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closingAt != 0) {
            return true;
        }
        double x = localX(event.x());
        double y = localY(event.y());
        int button = event.button();
        if (binding != null) {
            catalog.setBind(binding.id(), button);
            binding = null;
            return true;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressNavigation(x, y)) {
            return true;
        }
        if (search.click(x, y, layout.search.x(), layout.search.y(), layout.search.width(), layout.search.height())) {
            blurPage();
            return true;
        }
        Feature hovered = featureAt(x, y);
        if (hovered != null) {
            pressFeature(hovered, x, button);
            return true;
        }
        if (page == Page.FEATURES) {
            settings.click(x, y, button);
        } else {
            pressPage(x, y, button);
        }
        return true;
    }

    private boolean pressNavigation(double x, double y) {
        for (int i = 0; i < NAVIGATION.size(); i++) {
            if (inside(x, y, navX(i), 9, 62, 21)) {
                show(NAVIGATION.get(i));
                return true;
            }
        }
        if (inside(x, y, navX(NAVIGATION.size()), 9, 62, 21)) {
            context.client().setScreen(new ChatScreen("", false));
            return true;
        }
        for (int i = 0; i < categories.size(); i++) {
            if (inside(x, y, categoryX(i), categoryY(i), categoryWidth(), 22)) {
                category = categories.get(i);
                search.clear();
                show(Page.FEATURES);
                listScroll = 0;
                refreshFeatures();
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
                return true;
            }
        }
        return false;
    }

    private void pressFeature(Feature feature, double x, int button) {
        show(Page.FEATURES);
        if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
            binding = feature;
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT
            || button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= cardX(columnAt(x)) + layout.cardWidth - 28) {
            if (!feature.alwaysEnabled()) {
                catalog.toggle(feature.id());
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            select(feature);
        }
    }

    private void pressPage(double x, double y, int button) {
        if (!layout.content.contains(x, y) || y < layout.content.y() + 22) {
            blurPage();
            return;
        }
        NamesPage names = namesPage();
        int left = layout.content.x() + 5;
        if (names != null) {
            names.click(x, y, left, pageTop(), button);
        } else if (page == Page.ITEMS) {
            if (items.click(x, y, left, pageTop(), button)) {
                show(Page.FEATURES);
            }
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= left && x < left + 211) {
            chooseTheme(y - pageTop());
        }
    }

    private void chooseTheme(double y) {
        if (y < hudStyleOffset()) {
            int index = choiceIndex(y - 12, guiStyles.size());
            if (index >= 0) {
                MenuStylePicker.select(guiStyles.get(index).id(), context, this);
            }
            return;
        }
        if (y < themePaletteOffset()) {
            int index = choiceIndex(y - hudStyleOffset(), hudStyles.size());
            if (index >= 0) {
                context.styles().setActiveHudTheme(hudStyles.get(index).id());
            }
            return;
        }
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = theme.choices();
        int index = choiceIndex(y - themePaletteOffset(), choices.size());
        if (index >= 0) {
            theme.choose(choices.get(index).id());
        }
    }

    private static int choiceIndex(double y, int size) {
        int index = (int) (y / STEP);
        return y >= 0 && index < size && y - index * STEP < CARD_HEIGHT ? index : -1;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        settings.release();
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = localX(mouseX);
        double y = localY(mouseY);
        if (layout.list.contains(x, y)) {
            listScroll -= (float) scrollY * layout.rowStep();
            clampList();
            return true;
        }
        if (page == Page.FEATURES && settingsBounds.contains(x, y)) {
            return settings.scroll(scrollY);
        }
        if (page != Page.FEATURES && layout.content.contains(x, y)) {
            contentScroll -= (float) scrollY * STEP;
            clampContent();
            return true;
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
            listScroll = 0;
            refreshFeatures();
            return true;
        }
        if (search.key(key, null, null)) {
            refreshFeatures();
            return true;
        }
        NamesPage names = namesPage();
        if (names != null && names.typing() && names.key(key)
            || page == Page.ITEMS && items.typing() && items.key(key)
            || page == Page.FEATURES && settings.key(key)) {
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
                blurPage();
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
            Feature hovered = featureAt(pointerX, pointerY);
            if (hovered == null && selected == null) {
                return;
            }
            context.client().keyboardHandler.setClipboard(transfer.copy((hovered == null ? selected : hovered).id()));
        } else {
            transfer.paste(context.client().keyboardHandler.getClipboard());
        }
        lastTransfer = now;
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (closingAt != 0) {
            return true;
        }
        int code = event.codepoint();
        if (search.type(code)) {
            listScroll = 0;
            refreshFeatures();
            return true;
        }
        NamesPage names = namesPage();
        return (names != null && names.type(code)) || (page == Page.ITEMS && items.type(code))
            || (page == Page.FEATURES && settings.type(code)) || super.charTyped(event);
    }

    private void refreshFeatures() {
        features.clear();
        String query = FeatureSearch.normalise(search.text().strip());
        for (Feature feature : catalog.all()) {
            if (feature.visibleInMenu() && (query.isEmpty() ? feature.category() == category
                : FeatureSearch.matches(feature, context.localization(), query))) {
                features.add(feature);
            }
        }
        clampList();
        if (!features.contains(selected)) {
            Feature remembered = null;
            for (Feature feature : features) {
                if (memory.expanded(feature.id())) {
                    remembered = feature;
                    break;
                }
            }
            select(remembered != null ? remembered : features.isEmpty() ? null : features.getFirst());
        }
    }

    private String cardName(Feature feature) {
        String name = lang(feature.nameKey());
        int end = name.length();
        int room = layout.cardWidth - 42;
        if (paint.measure(8, name) <= room) {
            return name;
        }
        while (end > 0 && paint.measure(8, name.substring(0, end) + "...") > room) {
            end = name.offsetByCodePoints(end, -1);
        }
        return name.substring(0, end) + "...";
    }

    private void select(Feature feature) {
        selected = feature;
        settings.select(feature);
    }

    private Feature featureAt(double x, double y) {
        if (!layout.list.contains(x, y)) {
            return null;
        }
        double row = y - layout.list.y() + listScroll;
        int rowIndex = (int) (row / layout.rowStep());
        int column = columnAt(x);
        int index = rowIndex * layout.cardsPerRow + column;
        return index < features.size() && x < cardX(column) + layout.cardWidth
            && row - rowIndex * layout.rowStep() < layout.cardHeight ? features.get(index) : null;
    }

    private int columnAt(double x) {
        return (int) ((x - layout.list.x()) / (layout.cardWidth + layout.gap));
    }

    private void clampList() {
        int rows = Math.ceilDiv(features.size(), layout.cardsPerRow);
        listScroll = Math.clamp(listScroll, 0, Math.max(0, rows * layout.rowStep() - layout.list.height()));
    }

    private void clampContent() {
        contentScroll = Math.clamp(contentScroll, 0, Math.max(0, contentHeight - layout.content.height() + 22));
    }

    private float pageTop() {
        return layout.content.y() + 22 - contentScroll;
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
            settings.release();
            contentScroll = 0;
            page = target;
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

    private double localX(double screenX) {
        return (screenX - originX) / scale;
    }

    private double localY(double screenY) {
        return (screenY - originY) / scale;
    }

    private boolean hover(float x, float y, float width, float height) {
        return inside(pointerX, pointerY, x, y, width, height);
    }

    private static boolean inside(double px, double py, float x, float y, float width, float height) {
        return px >= x && py >= y && px < x + width && py < y + height;
    }

    private void centered(float size, String text, float x, float baseline, int color) {
        paint.text(size, text, x - paint.measure(size, text) / 2, baseline, color);
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The panel paints its own backdrop.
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
            shatterClose = layout == Layout.BETA && context.theme().menuClose() == MenuClose.SHATTER;
            settings.release();
        }
    }

    @Override
    public void removed() {
        MenuShatter.cancel(this);
        settings.release();
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        return new MenuState(category, page == Page.ITEMS ? "features" : page.key, search.text(), listScroll);
    }

    @Override
    public void restoreState(MenuState state) {
        if (categories.contains(state.category())) {
            category = state.category();
        }
        page = switch (state.tab() == null ? "" : state.tab()) {
            case "themes" -> Page.THEMES;
            case "friends" -> Page.FRIENDS;
            case "configs" -> Page.CONFIGS;
            default -> Page.FEATURES;
        };
        search.text(state.searchQuery() == null ? "" : state.searchQuery());
        listScroll = (float) state.scroll();
        refreshFeatures();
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
