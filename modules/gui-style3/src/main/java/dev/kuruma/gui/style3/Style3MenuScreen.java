package dev.kuruma.gui.style3;

import static dev.kuruma.gui.style3.Style3Kit.BOLD;
import static dev.kuruma.gui.style3.Style3Kit.REGULAR;
import static dev.kuruma.gui.style3.Style3Kit.argb;
import static dev.kuruma.gui.style3.Style3Kit.mix;

import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.ClientTheme.MenuClose;
import dev.kuruma.api.client.ConfigProfiles;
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
import dev.kuruma.render.Draw;
import dev.kuruma.render.menu.ActivityPage;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.FriendsPage;
import dev.kuruma.render.menu.ItemThemesPage;
import dev.kuruma.render.menu.MenuShatter;
import dev.kuruma.render.menu.MenuStylePicker;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.NamesPage;
import dev.kuruma.render.menu.ProfilesPage;
import dev.kuruma.render.menu.SettingRows;
import dev.kuruma.render.menu.ThemesPage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Style 3's click menu, after the reference's Beta menu (ADR-0069, redrawn in ADR-0487): a glass window over the
 * blurred, darkened game. A header across the top with the player's name, the open page's name and the pages
 * (themes, friends, configs, activity, the HUD editor); a rail at the right with the client's mark, one icon per
 * category and the search; the features of the category as cards on the left, each with its switch and key; the
 * chosen feature's settings as cards in the middle.
 *
 * <p>A left press on a card shows its settings, on its switch (or a right press) turns it on or off, a middle press
 * waits for its key. The search opens from the rail or with Ctrl+F and lists matches from every category. The
 * window slides up and fades in, its parts following one after another; a new category deals its cards in.
 */
final class Style3MenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    static final float WINDOW_W = 496;
    static final float WINDOW_H = 271;
    static final float HEADER_H = 33;
    static final float EDGE = 6;
    static final float BOTTOM = 265;
    static final float HEADER_Y = 4;
    static final float HEADER_BOX_H = 25;
    static final float RAIL_W = 24;
    static final float RAIL_X = WINDOW_W - 8 - RAIL_W;
    static final float RAIL_CX = RAIL_X + RAIL_W / 2;
    static final float DIVIDER_X = 455;
    static final float RAIL_LOGO_Y = 17;
    static final float RAIL_FIRST_Y = 49;
    static final float RAIL_STEP = 25;
    static final float RAIL_ICON = 11;
    static final float SEARCH_Y = 243;
    static final float LIST_X = 6;
    static final float LIST_W = 182;
    static final float LIST_TOP = 39;
    static final float CARD_H = 22;
    static final float CARD_GAP = 4;
    static final float SEARCH_H = 22;
    static final float PANEL_X = 196;
    static final float PANEL_RIGHT = 447;
    static final float PANEL_TOP = 42;
    static final float ROW_FIRST = 72;
    static final float PAGE_ICON_STEP = 19;
    static final long OPEN_NS = 320_000_000L;
    static final long CLOSE_NS = 170_000_000L;

    enum Page {
        FEATURES("features", null), THEMES("themes", Style3Kit.Icon.THEMES), FRIENDS("friends", Style3Kit.Icon.FRIENDS),
        CONFIGS("configs", Style3Kit.Icon.CONFIGS), ACTIVITY("activity", Style3Kit.Icon.ACTIVITY), ITEMS("items", null);

        final String key;
        final Style3Kit.Icon icon;

        Page(String key, Style3Kit.Icon icon) {
            this.key = key;
            this.icon = icon;
        }
    }

    /** The header's page buttons, left to right; {@code null} is the HUD editor. */
    private static final Page[] PAGES = {Page.THEMES, Page.FRIENDS, Page.CONFIGS, Page.ACTIVITY, null};

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final Style3Paint paint = new Style3Paint();
    private final Style3Kit kit = new Style3Kit();
    private final NamesPage friends;
    private final NamesPage profiles;
    private final ActivityPage activity;
    private final ThemesPage themes;
    private final List<FeatureCategory> categories = new ArrayList<>();
    private final List<Feature> features = new ArrayList<>();
    private final Map<Feature, float[]> cardMotion = new HashMap<>();
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final StringBuilder search = new StringBuilder();
    private List<Style3Rows.Line> lines = List.of();
    private ItemThemesPage items;
    private Page page = Page.FEATURES;
    private FeatureCategory category;
    private Feature selected;
    private Feature binding;
    private Style3Rows.Line pressed;
    private boolean searchOpen;
    private float listScroll;
    private float listScrollShown;
    private float listHeight;
    private float listView = 1;
    private float panelScroll;
    private float panelScrollShown;
    private float panelHeight;
    private float pageScroll;
    private float pageHeight;
    private float rail = -1;
    private float headerOn = -1;
    private float scale = 1;
    private float originX;
    private float originY;
    private double pointerX;
    private double pointerY;
    private long lastFrame;
    private float frames = 1;
    private long openedAt;
    private long closingAt;
    private long categoryAt;
    private long featureAt;
    private long lastTransfer;
    private boolean shatterClose;
    private boolean captureAttempted;
    private String language;

    Style3MenuScreen(GuiThemeContext context) {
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
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                categories.add(kind);
            }
        }
        category = categories.isEmpty() ? null : categories.getFirst();
        refreshFeatures();
    }

    // --- geometry ----------------------------------------------------------------------------------

    @Override
    protected void init() {
        place();
    }

    private void place() {
        float fit = Math.min((width - 12f) / WINDOW_W, (height - 12f) / WINDOW_H);
        scale = Math.max(0.01f, Math.min(1, fit));
        originX = (width - WINDOW_W * scale) / 2;
        originY = (height - WINDOW_H * scale) / 2;
    }

    private double localX(double screenX) {
        return (screenX - originX) / scale;
    }

    private double localY(double screenY) {
        return (screenY - originY) / scale;
    }

    private static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && py >= y && px < x + w && py < y + h;
    }

    private float listTop() {
        return LIST_TOP + (searchOpen ? SEARCH_H + CARD_GAP : 0);
    }

    private float pageIconX(int index) {
        return DIVIDER_X - 3 - 78 - (PAGES.length - index) * PAGE_ICON_STEP;
    }

    // --- drawing -----------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        String currentLanguage = context.localization().language();
        if (!currentLanguage.equals(language)) {
            language = currentLanguage;
            refreshFeatures();
            lines = selected == null ? List.of() : Style3Rows.of(selected.settingList(), this);
        }
        boolean capture = shatterClose && !captureAttempted;
        if (!capture && closingAt != 0 && now - closingAt >= CLOSE_NS) {
            super.onClose();
            return;
        }
        float open = closingAt == 0 || capture ? Math.min(1, (now - openedAt) / (float) OPEN_NS)
            : 1 - Math.min(1, (now - closingAt) / (float) CLOSE_NS);
        float a = smooth(open);
        paint.graphics(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        kit.graphics = graphics;
        kit.accent = Style3Kit.accentOf(paint.accent());
        if (context.theme().menuBlur() != MenuBlur.DISABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 0, a);
        }
        kit.fill(0, 0, width, height, argb(0x000000, 80 * a));
        place();
        pointerX = localX(mouseX);
        pointerY = localY(mouseY) - (1 - a) * 14;
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY + Math.round((1 - a) * 14)).scale(scale, scale);
        drawWindow(a);
        float age = (now - openedAt) / 1e9f;
        drawHeader(phase(age, 0.0f) * a);
        if (page == Page.FEATURES) {
            drawList(phase(age, 0.07f) * a);
            drawPanel(phase(age, 0.15f) * a);
        } else {
            drawPage(phase(age, 0.07f) * a);
        }
        drawRail(phase(age, 0.23f) * a);
        graphics.pose().popMatrix();
        if (capture) {
            captureAttempted = true;
            MenuShatter.request(this, context.services().require(WorldRender.class),
                context.services().require(WorldProjection.class), originX, originY, WINDOW_W * scale,
                WINDOW_H * scale, super::onClose);
        }
    }

    private static float smooth(float t) {
        float c = Math.max(0, Math.min(1, t));
        return c * c * (3 - 2 * c);
    }

    /** How far one part of the window is in, {@code delay} seconds after the window began to open. */
    private float phase(float age, float delay) {
        return closingAt != 0 ? 1 : smooth((age - delay) / 0.3f);
    }

    private void drawWindow(float a) {
        Draw.outerShadow(kit.graphics, 0, 0, WINDOW_W, WINDOW_H, 6, 16, argb(0x000000, 110 * a));
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(kit.graphics, 0, 0, WINDOW_W, WINDOW_H, 6, a);
        }
        // Two layers, as the reference's tinted glass under its dark body: the game hardly shows through.
        kit.rect(0, 0, WINDOW_W, WINDOW_H, 6, argb(0x0B0C10, 225 * a));
        kit.rect(0, 0, WINDOW_W, WINDOW_H, 6, argb(0x101116, 232 * a));
        Draw.glow(kit.graphics, 0, 0, WINDOW_W, WINDOW_H, 6, 5, argb(kit.accent, 14 * a), argb(kit.accent, 6 * a),
            argb(kit.accent, 14 * a), argb(kit.accent, 6 * a));
        kit.outline(0, 0, WINDOW_W, WINDOW_H, 6, argb(0xFFFFFF, 30 * a));
        // The sheen that crosses the glass every eleven seconds.
        float cycle = (System.currentTimeMillis() % 11000L) / 11000f;
        if (cycle < 0.26f) {
            float travel = cycle / 0.26f;
            float strength = (float) Math.sin(travel * Math.PI);
            float x = -30 + travel * (WINDOW_W + 60);
            kit.graphics.enableScissor(0, 0, (int) WINDOW_W, (int) WINDOW_H);
            Draw.glow(kit.graphics, x - 2, 0, 4, WINDOW_H, 2, 22, argb(0xFFFFFF, 11 * strength * a),
                argb(0xFFFFFF, 11 * strength * a), argb(0xFFFFFF, 11 * strength * a), argb(0xFFFFFF, 11 * strength * a));
            kit.graphics.disableScissor();
        }
    }

    private void drawHeader(float a) {
        float boxRight = DIVIDER_X - 3;
        float mid = HEADER_Y + HEADER_BOX_H / 2;
        kit.containerLight(EDGE, HEADER_Y, boxRight - EDGE, HEADER_BOX_H, a);
        float markX = EDGE + 12;
        kit.glow(markX, mid, 13, argb(kit.accent, 70 * a));
        kit.circle(markX, mid, 6.5f, argb(0xFFFFFF, 26 * a));
        kit.circle(markX, mid, 4.9f, argb(kit.accent, 200 * a));
        String name = context.client().getUser() == null ? clientName() : context.client().getUser().getName();
        kit.text(BOLD, 7.2f, Style3Kit.fit(BOLD, 7.2f, name, pageIconX(0) - markX - 20), markX + 14.5f, mid,
            argb(0xFFFFFF, 205 * a));
        for (int i = 0; i < PAGES.length; i++) {
            Page target = PAGES[i];
            float cx = pageIconX(i) + PAGE_ICON_STEP / 2;
            boolean active = target != null && (page == target || page == Page.ITEMS && target == Page.THEMES);
            boolean over = inside(pointerX, pointerY, cx - 8, mid - 8, 16, 16);
            if (active || over) {
                kit.rect(cx - 8, mid - 8, 16, 16, 4, argb(0xFFFFFF, (active ? 20 : 12) * a));
            }
            if (active) {
                kit.glow(cx, mid, 12, argb(kit.accent, 60 * a));
            }
            Style3Kit.Icon icon = target == null ? Style3Kit.Icon.EDIT_HUD : target.icon;
            kit.icon(icon, cx, mid, 9.5f, argb(active ? kit.accent : 0xFFFFFF, (active ? 245 : over ? 200 : 120) * a));
        }
        String section = sectionName().toUpperCase(Locale.ROOT);
        String shown = Style3Kit.fit(BOLD, 6, section, 70);
        kit.text(BOLD, 6, shown, boxRight - 11 - Style3Kit.width(BOLD, 6, shown), mid, argb(0xFFFFFF, 95 * a));
        kit.fill(EDGE, HEADER_H, boxRight - EDGE, 0.6f, argb(0xFFFFFF, 26 * a));
        kit.fill(DIVIDER_X, EDGE, 0.6f, BOTTOM - EDGE, argb(0xFFFFFF, 22 * a));
        if (page == Page.FEATURES) {
            float column = (LIST_X + LIST_W + PANEL_X) / 2;
            kit.fill(column, LIST_TOP, 0.6f, BOTTOM - LIST_TOP, argb(0xFFFFFF, 13 * a));
        }
    }

    private String sectionName() {
        if (page == Page.FEATURES) {
            if (!search.isEmpty() || searchOpen) {
                return widgetText("search");
            }
            return category == null ? "" : lang(category.nameKey());
        }
        return page == Page.ITEMS ? lang(items.setting().nameKey()) : widgetText(page.key);
    }

    private void drawRail(float a) {
        int index = Math.max(0, categories.indexOf(category));
        boolean searching = page == Page.FEATURES && searchOpen;
        rail = rail < 0 ? index : ease(rail, index, 0.22f);
        kit.containerLight(RAIL_X, HEADER_Y, RAIL_W, BOTTOM - HEADER_Y, a);
        kit.glow(RAIL_CX, RAIL_LOGO_Y, 19, argb(0xFFFFFF, 85 * a));
        kit.icon(Style3Kit.Icon.LOGO, RAIL_CX, RAIL_LOGO_Y, 15, argb(0xFFFFFF, 255 * a));
        kit.tick(RAIL_CX, (RAIL_LOGO_Y + RAIL_FIRST_Y) / 2, a);
        if (page == Page.FEATURES && !searching) {
            float markerY = RAIL_FIRST_Y + rail * RAIL_STEP;
            kit.rect(RAIL_CX - 9, markerY - 9, 18, 18, 5, argb(0xFFFFFF, 20 * a));
            kit.glow(RAIL_CX, markerY, 14, argb(kit.accent, 70 * a));
        }
        for (int i = 0; i < categories.size(); i++) {
            float cy = RAIL_FIRST_Y + i * RAIL_STEP;
            boolean over = inside(pointerX, pointerY, RAIL_CX - 11, cy - 11, 22, 22);
            float near = page == Page.FEATURES && !searching ? 1 - Math.min(1, Math.abs(rail - i)) : 0;
            float tint = 105 + (over ? 70 : 0) + near * 150;
            kit.icon(iconOf(categories.get(i)), RAIL_CX, cy, RAIL_ICON, argb(mix(0xFFFFFF, kit.accent, near), tint * a));
            if (i < categories.size() - 1) {
                kit.tick(RAIL_CX, cy + RAIL_STEP / 2, a);
            }
        }
        kit.tick(RAIL_CX, SEARCH_Y - RAIL_STEP / 2, a);
        if (searching) {
            kit.rect(RAIL_CX - 9, SEARCH_Y - 9, 18, 18, 5, argb(0xFFFFFF, 20 * a));
            kit.glow(RAIL_CX, SEARCH_Y, 13, argb(0xFFFFFF, 45 * a));
        }
        boolean over = inside(pointerX, pointerY, RAIL_CX - 11, SEARCH_Y - 11, 22, 22);
        kit.icon(Style3Kit.Icon.SEARCH, RAIL_CX, SEARCH_Y, RAIL_ICON, argb(0xFFFFFF, (searching ? 245 : over ? 180 : 115) * a));
    }

    static Style3Kit.Icon iconOf(FeatureCategory kind) {
        return switch (kind) {
            case VISUALS -> Style3Kit.Icon.VISUALS;
            case WORLD -> Style3Kit.Icon.WORLD;
            case PARTICLES -> Style3Kit.Icon.PARTICLES;
            case CLIENT -> Style3Kit.Icon.CLIENT;
            case OTHER -> Style3Kit.Icon.OTHER;
            case HUD -> Style3Kit.Icon.HUD;
            case MCTIERS -> Style3Kit.Icon.TIERS;
        };
    }

    private void drawList(float a) {
        float top = listTop();
        if (searchOpen) {
            drawSearch(LIST_X, LIST_TOP, a);
        }
        listView = BOTTOM - top;
        listHeight = Math.max(0, features.size() * (CARD_H + CARD_GAP) - CARD_GAP);
        listScroll = Math.clamp(listScroll, 0, Math.max(0, listHeight - listView));
        listScrollShown = ease(listScrollShown, listScroll, 0.3f);
        kit.graphics.enableScissor(Math.round(LIST_X), Math.round(top), Math.round(LIST_X + LIST_W), Math.round(BOTTOM));
        float age = (System.nanoTime() - categoryAt) / 1e9f;
        for (int i = 0; i < features.size(); i++) {
            float y = top + i * (CARD_H + CARD_GAP) - listScrollShown;
            if (y + CARD_H < top || y > BOTTOM) {
                continue;
            }
            float deal = smooth((age - i * 0.038f) / 0.26f);
            drawCard(features.get(i), LIST_X - (1 - deal) * 18, y, a * deal);
        }
        kit.graphics.disableScissor();
        if (features.isEmpty()) {
            kit.centred(REGULAR, 7, widgetText("no_match"), LIST_X + LIST_W / 2, top + 40, argb(0xFFFFFF, 80 * a));
        }
        kit.scrollbar(LIST_X + LIST_W - 2.5f, top, listView, listHeight, listScrollShown, a);
    }

    private void drawSearch(float x, float y, float a) {
        kit.container(x, y, LIST_W, SEARCH_H, a);
        kit.outline(x, y, LIST_W, SEARCH_H, 5, argb(kit.accent, 70 * a));
        kit.icon(Style3Kit.Icon.SEARCH, x + 10, y + SEARCH_H / 2, 7, argb(0xFFFFFF, 110 * a));
        String query = search.toString();
        float textX = x + 19;
        float cy = y + SEARCH_H / 2;
        if (query.isEmpty()) {
            kit.text(REGULAR, 7, widgetText("search") + "...", textX, cy, argb(0xFFFFFF, 70 * a));
        } else {
            kit.text(BOLD, 7, Style3Kit.fit(BOLD, 7, query, LIST_W - 30), textX, cy, argb(0xFFFFFF, 240 * a));
        }
        float caretX = textX + Style3Kit.width(BOLD, 7, query) + 1;
        float blink = 0.45f + 0.55f * (float) Math.sin(System.currentTimeMillis() / 1000.0 * 3.4);
        kit.glow(caretX, cy, 7, argb(kit.accent, 70 * blink * a));
        kit.rect(caretX, y + 5.5f, 1.3f, SEARCH_H - 11, 0.6f, argb(mix(kit.accent, 0xFFFFFF, 0.2f), 240 * blink * a));
    }

    private void drawCard(Feature feature, float x, float y, float a) {
        float[] motion = cardMotion.computeIfAbsent(feature, key -> new float[] {0, catalog.isEnabled(key.id()) ? 1 : 0});
        boolean over = inside(pointerX, pointerY, LIST_X, Math.max(y, listTop()), LIST_W, Math.min(CARD_H, BOTTOM - y))
            && pointerY >= y && pointerY < y + CARD_H;
        motion[0] = ease(motion[0], over ? 1 : 0, 0.3f);
        motion[1] = ease(motion[1], catalog.isEnabled(feature.id()) ? 1 : 0, 0.25f);
        float hover = motion[0];
        float on = motion[1];
        boolean focused = feature == selected;
        float presence = Math.max(on, Math.max(hover * 0.55f, focused ? 0.45f : 0));
        kit.rect(x, y, LIST_W, CARD_H, 5, argb(0x16171C, (118 + hover * 46) * a));
        if (focused) {
            kit.rect(x, y, LIST_W, CARD_H, 5, argb(0xFFFFFF, 12 * a));
        }
        if (presence > 0.02f) {
            kit.outline(x, y, LIST_W, CARD_H, 5, argb(mix(0xFFFFFF, kit.accent, on), (18 + on * 64) * a * presence));
        }
        if (on > 0.02f) {
            kit.rect(x + 3, y + 5.5f, 1.6f, CARD_H - 11, 0.8f, argb(kit.accent, 235 * on * a));
        }
        float pillX = x + LIST_W - 8 - 14;
        String key = keyLabel(feature);
        float keyRoom = key == null ? 0 : Math.max(15, Style3Kit.width(BOLD, 5.8f, key) + 8) + 6;
        String name = feature == binding ? widgetText("press") : lang(feature.nameKey());
        kit.text(BOLD, 7.4f, Style3Kit.fit(BOLD, 7.4f, name, pillX - keyRoom - x - 16), x + 10 + hover * 2.5f, y + CARD_H / 2,
            argb(0xFFFFFF, (70 + presence * 175) * a));
        if (!feature.alwaysEnabled()) {
            kit.pill(pillX, y + (CARD_H - 8) / 2, on, a);
        }
        if (key != null) {
            boolean arming = feature == binding;
            float chipW = keyRoom - 6;
            float chipX = pillX - 6 - chipW;
            float chipY = y + (CARD_H - 10) / 2;
            kit.rect(chipX, chipY, chipW, 10, 3, argb(arming ? kit.accent : 0x000000, (arming ? 55 : 60) * a));
            if (arming) {
                kit.outline(chipX, chipY, chipW, 10, 3, argb(kit.accent, 150 * a));
            }
            kit.centred(BOLD, 5.8f, key, chipX + chipW / 2, chipY + 5, argb(arming ? kit.accent : 0xFFFFFF,
                (arming ? 235 : 70 + presence * 110) * a));
        }
    }

    private String keyLabel(Feature feature) {
        if (feature == binding) {
            return "...";
        }
        if (!feature.bindable()) {
            return null;
        }
        int bind = catalog.bind(feature.id());
        return bind == KeyBindSetting.UNBOUND ? null : SettingRows.keyName(bind);
    }

    private void drawPanel(float a) {
        float left = PANEL_X + 6;
        float right = PANEL_RIGHT;
        if (selected == null) {
            kit.centred(REGULAR, 7.5f, widgetText("no_match"), (PANEL_X + PANEL_RIGHT) / 2, 130, argb(0xFFFFFF, 70 * a));
            return;
        }
        float age = (System.nanoTime() - featureAt) / 1e9f;
        float headerY = PANEL_TOP;
        float iconSize = 12;
        kit.icon(iconOf(selected.category()), left + iconSize / 2, headerY + iconSize / 2, iconSize, argb(0xFFFFFF, 190 * a));
        float divider = left + iconSize + 7;
        kit.fill(divider, headerY + 1, 0.6f, iconSize - 2, argb(0xFFFFFF, 38 * a));
        String title = lang(selected.nameKey());
        kit.text(BOLD, 8, Style3Kit.fit(BOLD, 8, title, right - divider - 40), divider + 8, headerY + 3, argb(0xFFFFFF, 225 * a));
        String description = lang(selected.descriptionKey());
        if (!description.equals(selected.descriptionKey())) {
            kit.text(REGULAR, 6, Style3Kit.fit(REGULAR, 6, description, right - divider - 30), divider + 8, headerY + 12,
                argb(0xFFFFFF, 95 * a));
        }
        float target = catalog.isEnabled(selected.id()) ? 1 : 0;
        headerOn = headerOn < 0 ? target : ease(headerOn, target, 0.25f);
        if (!selected.alwaysEnabled()) {
            kit.pill(right - 14, headerY + (iconSize - 8) / 2, headerOn, a);
        }
        float underline = headerY + iconSize + 8;
        kit.fill(left, underline, right - left, 0.6f, argb(0xFFFFFF, 20 * a));
        float view = BOTTOM - ROW_FIRST + 10;
        float total = 0;
        for (Style3Rows.Line line : lines) {
            if (line.shown()) {
                total += line.height(right - left) + Style3Rows.GAP;
            }
        }
        panelHeight = total;
        panelScroll = Math.clamp(panelScroll, 0, Math.max(0, panelHeight - (BOTTOM - ROW_FIRST)));
        panelScrollShown = ease(panelScrollShown, panelScroll, 0.3f);
        kit.graphics.enableScissor(Math.round(left - 6), Math.round(underline + 4), Math.round(right + 8), Math.round(BOTTOM));
        float y = ROW_FIRST - panelScrollShown;
        int index = 0;
        for (Style3Rows.Line line : lines) {
            if (!line.shown()) {
                continue;
            }
            float h = line.height(right - left);
            if (y + h >= underline && y <= BOTTOM) {
                float deal = smooth((age - index * 0.038f) / 0.26f);
                boolean over = inside(pointerX, pointerY, left, y, right - left, h) && pointerY > underline + 4
                    && pointerY < BOTTOM;
                line.draw(kit, left + (1 - deal) * 14, y, right - left, pointerX, pointerY, over, a * deal);
            }
            y += h + Style3Rows.GAP;
            index++;
        }
        kit.graphics.disableScissor();
        kit.scrollbar(right + 3, ROW_FIRST, BOTTOM - ROW_FIRST, panelHeight, panelScrollShown, a);
    }

    private void drawPage(float a) {
        float x = EDGE;
        float top = LIST_TOP;
        float w = DIVIDER_X - 3 - EDGE;
        kit.container(x, top, w, BOTTOM - top, a);
        float inner = top + 6;
        float left = x + 8;
        kit.graphics.enableScissor(Math.round(x), Math.round(inner), Math.round(x + w), Math.round(BOTTOM - 2));
        float pageTop = inner + 4 - pageScroll;
        NamesPage names = namesPage();
        if (names != null) {
            pageHeight = names.draw(paint, left, pageTop, pointerX, pointerY);
        } else if (page == Page.ITEMS) {
            pageHeight = items.draw(paint, left, pageTop, inner, BOTTOM - inner, pointerX, pointerY);
        } else if (page == Page.ACTIVITY) {
            activity.draw(paint, left, inner + 2, w - 16, BOTTOM - inner - 8, pointerX, pointerY, 7);
            pageHeight = 0;
        } else {
            pageHeight = themes.draw(paint, Math.round(left), pageTop, inner, BOTTOM, pointerX, pointerY);
        }
        kit.graphics.disableScissor();
        pageScroll = Math.clamp(pageScroll, 0, Math.max(0, pageHeight - (BOTTOM - inner) + 10));
    }

    // --- input -------------------------------------------------------------------------------------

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
        stopTyping();
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressNavigation(x, y)) {
            return true;
        }
        if (page != Page.FEATURES) {
            pressPage(x, y, button);
            return true;
        }
        Feature card = cardAt(x, y);
        if (card != null) {
            pressCard(card, x, button);
            return true;
        }
        if (selected != null && !selected.alwaysEnabled() && inside(x, y, PANEL_RIGHT - 16, PANEL_TOP - 2, 18, 14)) {
            toggle(selected);
            return true;
        }
        Located hit = lineAt(x, y);
        if (hit != null) {
            hit.line.click(x, y, hit.x, hit.y, hit.w, button);
            pressed = hit.line;
        }
        return true;
    }

    private boolean pressNavigation(double x, double y) {
        float mid = HEADER_Y + HEADER_BOX_H / 2;
        for (int i = 0; i < PAGES.length; i++) {
            float cx = pageIconX(i) + PAGE_ICON_STEP / 2;
            if (inside(x, y, cx - 8, mid - 8, 16, 16)) {
                if (PAGES[i] == null) {
                    context.client().setScreen(new ChatScreen("", false));
                } else {
                    show(page == PAGES[i] ? Page.FEATURES : PAGES[i]);
                }
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
                return true;
            }
        }
        for (int i = 0; i < categories.size(); i++) {
            float cy = RAIL_FIRST_Y + i * RAIL_STEP;
            if (inside(x, y, RAIL_CX - 11, cy - 11, 22, 22)) {
                category = categories.get(i);
                search.setLength(0);
                searchOpen = false;
                show(Page.FEATURES);
                listScroll = 0;
                categoryAt = System.nanoTime();
                refreshFeatures();
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
                return true;
            }
        }
        if (inside(x, y, RAIL_CX - 11, SEARCH_Y - 11, 22, 22)) {
            show(Page.FEATURES);
            searchOpen = !searchOpen;
            if (!searchOpen) {
                search.setLength(0);
            }
            categoryAt = System.nanoTime();
            refreshFeatures();
            return true;
        }
        return false;
    }

    private void pressCard(Feature feature, double x, int button) {
        if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
            binding = feature;
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT
            || button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= LIST_X + LIST_W - 26) {
            toggle(feature);
        } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            select(feature);
        }
    }

    private void toggle(Feature feature) {
        if (feature.alwaysEnabled()) {
            return;
        }
        catalog.toggle(feature.id());
        interfaceSound(catalog.isEnabled(feature.id()) ? InterfaceEvent.MODULE_ENABLE : InterfaceEvent.MODULE_DISABLE);
    }

    private void pressPage(double x, double y, int button) {
        float inner = LIST_TOP + 6;
        float left = EDGE + 8;
        if (!inside(x, y, EDGE, inner, DIVIDER_X - 3 - EDGE, BOTTOM - inner)) {
            return;
        }
        float pageTop = inner + 4 - pageScroll;
        NamesPage names = namesPage();
        if (names != null) {
            names.click(x, y, left, pageTop, button);
        } else if (page == Page.ITEMS) {
            if (items.click(x, y, left, pageTop, button)) {
                show(Page.FEATURES);
            }
        } else if (page == Page.THEMES && button == GLFW.GLFW_MOUSE_BUTTON_LEFT && x >= left
            && x < left + ThemesPage.CARD_WIDTH) {
            themes.choose(y - pageTop);
        }
    }

    private Feature cardAt(double x, double y) {
        float top = listTop();
        if (!inside(x, y, LIST_X, top, LIST_W, BOTTOM - top)) {
            return null;
        }
        double row = y - top + listScrollShown;
        int index = (int) (row / (CARD_H + CARD_GAP));
        return index >= 0 && index < features.size() && row - index * (CARD_H + CARD_GAP) < CARD_H ? features.get(index) : null;
    }

    private record Located(Style3Rows.Line line, float x, float y, float w) {
    }

    private Located lineAt(double x, double y) {
        float left = PANEL_X + 6;
        float w = PANEL_RIGHT - left;
        if (!inside(x, y, left, PANEL_TOP + 24, w, BOTTOM - PANEL_TOP - 24)) {
            return null;
        }
        float top = ROW_FIRST - panelScrollShown;
        for (Style3Rows.Line line : lines) {
            if (!line.shown()) {
                continue;
            }
            float h = line.height(w);
            if (y >= top && y < top + h) {
                return new Located(line, left, top, w);
            }
            top += h + Style3Rows.GAP;
        }
        return null;
    }

    private Located locate(Style3Rows.Line target) {
        float left = PANEL_X + 6;
        float w = PANEL_RIGHT - left;
        float top = ROW_FIRST - panelScrollShown;
        for (Style3Rows.Line line : lines) {
            if (!line.shown()) {
                continue;
            }
            if (line == target) {
                return new Located(line, left, top, w);
            }
            top += line.height(w) + Style3Rows.GAP;
        }
        return null;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (pressed != null) {
            Located at = locate(pressed);
            if (at != null) {
                pressed.drag(localX(event.x()), localY(event.y()), at.x, at.y, at.w);
            }
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        lines.forEach(Style3Rows.Line::release);
        pressed = null;
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = localX(mouseX);
        double y = localY(mouseY);
        if (page != Page.FEATURES) {
            pageScroll -= (float) scrollY * 26;
            return true;
        }
        if (inside(x, y, LIST_X, LIST_TOP, LIST_W, BOTTOM - LIST_TOP)) {
            listScroll -= (float) scrollY * (CARD_H + CARD_GAP);
            return true;
        }
        if (inside(x, y, PANEL_X, PANEL_TOP, PANEL_RIGHT - PANEL_X + 8, BOTTOM - PANEL_TOP)) {
            panelScroll -= (float) scrollY * 22;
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
        for (Style3Rows.Line line : lines) {
            if (line.listening() && line.key(key)) {
                return true;
            }
        }
        NamesPage names = namesPage();
        if (names != null && names.typing() && names.key(key) || page == Page.ITEMS && items.typing() && items.key(key)) {
            return true;
        }
        if (searchOpen && page == Page.FEATURES) {
            if (key == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) {
                search.setLength(search.length() - (event.hasControlDown() ? search.length() : 1));
                refreshFeatures();
                return true;
            }
            if (event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
                search.append(context.client().keyboardHandler.getClipboard().replace('\n', ' '));
                refreshFeatures();
                return true;
            }
            if (event.hasControlDown() && key == GLFW.GLFW_KEY_A) {
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                searchOpen = false;
                search.setLength(0);
                refreshFeatures();
                return true;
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
                searchOpen = true;
                categoryAt = System.nanoTime();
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
            Feature hovered = cardAt(pointerX, pointerY);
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
        for (Style3Rows.Line line : lines) {
            if (line.listening() && line.type(code)) {
                return true;
            }
        }
        NamesPage names = namesPage();
        if (names != null && names.type(code) || page == Page.ITEMS && items.type(code)) {
            return true;
        }
        if (searchOpen && page == Page.FEATURES && !Character.isISOControl(code) && search.length() < 48) {
            search.appendCodePoint(code);
            listScroll = 0;
            refreshFeatures();
            return true;
        }
        return super.charTyped(event);
    }

    // --- state -------------------------------------------------------------------------------------

    private void refreshFeatures() {
        features.clear();
        String query = FeatureSearch.normalise(search.toString().strip());
        for (Feature feature : catalog.all()) {
            if (feature.visibleInMenu() && (query.isEmpty() ? feature.category() == category
                : FeatureSearch.matches(feature, context.localization(), query))) {
                features.add(feature);
            }
        }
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

    private void select(Feature feature) {
        if (feature == selected) {
            return;
        }
        lines.forEach(Style3Rows.Line::release);
        selected = feature;
        headerOn = -1;
        panelScroll = 0;
        panelScrollShown = 0;
        featureAt = System.nanoTime();
        lines = feature == null ? List.of() : Style3Rows.of(feature.settingList(), this);
    }

    private void stopTyping() {
        for (Style3Rows.Line line : lines) {
            if (line instanceof Style3Rows.Text text) {
                text.stop();
            }
        }
        NamesPage names = namesPage();
        if (names != null) {
            names.stopTyping();
        }
        if (page == Page.ITEMS) {
            items.stopTyping();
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
        stopTyping();
        if (target != page) {
            lines.forEach(Style3Rows.Line::release);
            pageScroll = 0;
            page = target;
            if (target == Page.ACTIVITY) {
                activity.open();
            }
        }
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The window paints its own backdrop.
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void added() {
        super.added();
        openedAt = System.nanoTime();
        categoryAt = openedAt;
        featureAt = openedAt;
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (closingAt == 0) {
            closingAt = System.nanoTime();
            shatterClose = context.theme().menuClose() == MenuClose.SHATTER;
            stopTyping();
            lines.forEach(Style3Rows.Line::release);
        }
    }

    @Override
    public void removed() {
        MenuShatter.cancel(this);
        lines.forEach(Style3Rows.Line::release);
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        return new MenuState(category, page == Page.ITEMS ? "features" : page.key, search.toString(), listScroll);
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
            case "activity" -> Page.ACTIVITY;
            default -> Page.FEATURES;
        };
        search.setLength(0);
        if (state.searchQuery() != null) {
            search.append(state.searchQuery());
        }
        searchOpen = !search.isEmpty();
        listScroll = (float) state.scroll();
        refreshFeatures();
    }

    @Override
    public String lang(String key) {
        return context.localization().get(key);
    }

    @Override
    public String widgetText(String key) {
        return lang(widgetKeys.computeIfAbsent(key, name -> "gui.style3." + name));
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
