package dev.kuruma.gui.style5;

import static dev.kuruma.gui.style5.Style5Kit.BOLD;
import static dev.kuruma.gui.style5.Style5Kit.MEDIUM;
import static dev.kuruma.gui.style5.Style5Kit.REGULAR;

import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.ClientTheme.MenuClose;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.MediaPlayback;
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
import dev.kuruma.render.Draw;
import dev.kuruma.render.menu.ActivityPage;
import dev.kuruma.render.menu.BrandedMenuScreen;
import dev.kuruma.render.menu.CatalogMenuScreen;
import dev.kuruma.render.menu.FriendsPage;
import dev.kuruma.render.menu.ItemThemesPage;
import dev.kuruma.render.menu.MenuShatter;
import dev.kuruma.render.menu.MenuStylePicker;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.NamesPage;
import dev.kuruma.render.menu.ProfilesPage;
import dev.kuruma.render.menu.SettingRows;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Style 5's click menu after the reference's own menu (ADR-0489): over the blurred, tinted game a window in the
 * middle with a top bar (the client's name, the player's head, "all", the search, the side panel's button and the
 * close button), the features as a grid of tiles in three columns - each with its icon, name, switch, two lines of
 * description, its key cap and the "more" button - and the media strip at its foot; a dock of categories under it,
 * the open one widened with its name; at the left the profile card with the player's figure and the settings cards
 * pinned from the grid; at the right the theme and interface panel.
 *
 * <p>A left press on a tile turns the feature on or off, a right press or "more" pins its settings to the left
 * column (a press on the card's cross unpins it), a middle press or the key cap waits for its key. Friends, configs
 * and activity open in the window instead of the grid. The canvas is the reference's 1920 by 1080 at a third, so
 * every number here is the reference's divided by three.
 */
final class Style5MenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    static final float CANVAS_W = 640;
    static final float CANVAS_H = 360;
    static final float TOP = 30;
    static final float LEFT_X = 13.33f;
    static final float LEFT_W = 110;
    static final float WIN_X = 136.67f;
    static final float WIN_W = 363.33f;
    static final float WIN_H = 276.67f;
    static final float WIN_R = 4;
    static final float TOPBAR = 20.67f;
    static final float RIGHT_X = 513.33f;
    static final float RIGHT_W = 113.33f;
    static final float RIGHT_H = 306.67f;
    static final float PROFILE_H = 119.33f;
    static final float DOCK_TILE = 17.33f;
    static final float DOCK_Y = CANVAS_H - 15 - DOCK_TILE;
    static final float DOCK_GAP = 3.33f;
    static final float DOCK_SEP = 5.33f;
    static final float GRID_X = WIN_X + 6.67f;
    static final float GRID_Y = TOP + TOPBAR + 6.67f;
    static final float GRID_W = WIN_W - 13.33f;
    static final float PLAYER_TOP = TOP + WIN_H - 30.67f;
    static final float GRID_H = PLAYER_TOP - GRID_Y - 2.67f;
    static final float CARD_H = 34;
    static final float CARD_GAP = 4;
    static final float COL_W = (GRID_W - 2 * CARD_GAP) / 3;
    static final int MAX_PINS = 4;
    static final long OPEN_NS = 560_000_000L;
    static final long CLOSE_NS = 320_000_000L;
    /** The game's version, at the foot of the side panel as the reference shows its own. */
    private static final String VERSION = net.minecraft.SharedConstants.getCurrentVersion().name();

    enum Page {
        FEATURES("features", null), FRIENDS("friends", Style5Kit.Icon.USERS), CONFIGS("configs", Style5Kit.Icon.GEAR),
        ACTIVITY("activity", Style5Kit.Icon.ACTIVITY), ITEMS("items", null);

        final String key;
        final Style5Kit.Icon icon;

        Page(String key, Style5Kit.Icon icon) {
            this.key = key;
            this.icon = icon;
        }
    }

    /** The dock's page buttons after the categories; {@code null} is the HUD editor. */
    private static final Page[] DOCK_PAGES = {Page.FRIENDS, Page.CONFIGS, Page.ACTIVITY, null};

    /** What a press on a region does. */
    private enum Act {
        CARD, CARD_SWITCH, CARD_KEY, CARD_MORE, AVATAR, ALL, SEARCH, SIDE, CLOSE, CATEGORY, PAGE, HUD_EDITOR,
        PIN_TILE, PIN_CLOSE, ROW, THEME, GUI_STYLE, HUD_STYLE, MEDIA, PROFILE_TOGGLE
    }

    /** A pressable rectangle registered while drawing; reused from frame to frame. */
    private static final class Region {
        float x;
        float y;
        float w;
        float h;
        Act act;
        int index;
        Object target;
        float rowX;
        float rowY;
        float rowW;
    }

    /** A feature pinned to the left column with its rows. */
    private record Pin(Feature feature, List<Style5Rows.Line> lines) {
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final MediaPlayback media;
    private final Style5Paint paint = new Style5Paint();
    private final Style5Kit kit = new Style5Kit();
    private final NamesPage friends;
    private final NamesPage profiles;
    private final ActivityPage activity;
    private final List<SelectOption> guiStyles;
    private final List<SelectOption> hudStyles;
    private final List<FeatureCategory> categories = new ArrayList<>();
    private final List<Feature> features = new ArrayList<>();
    private final List<Pin> pins = new ArrayList<>();
    private final Map<Feature, float[]> motion = new HashMap<>();
    private final Map<Feature, List<String>> descriptions = new HashMap<>();
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final Map<String, Float> dockOpen = new HashMap<>();
    private final List<Region> regions = new ArrayList<>();
    private final StringBuilder search = new StringBuilder();
    private int regionCount;
    private ItemThemesPage items;
    private Page page = Page.FEATURES;
    private FeatureCategory category;
    private Feature binding;
    private Style5Rows.Line pressed;
    private float pressedX;
    private float pressedY;
    private float pressedW;
    private boolean searchFocused;
    private boolean showAll;
    private boolean profileOpen = true;
    private boolean sideOpen = true;
    private float profileShown = 1;
    private float sideShown = 1;
    private float gridScroll;
    private float gridScrollShown;
    private float leftScroll;
    private float leftScrollShown;
    private float leftHeight;
    private float pageScroll;
    private float pageHeight;
    private float scale = 1;
    private float originX;
    private float originY;
    private float lift;
    private double pointerX;
    private double pointerY;
    private int mouseX;
    private int mouseY;
    private long lastFrame;
    private float frames = 1;
    private long openedAt;
    private long closingAt;
    private long lastTransfer;
    private boolean shatterClose;
    private boolean captureAttempted;
    private String language;

    Style5MenuScreen(GuiThemeContext context) {
        super(context);
        this.context = context;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.media = context.services().get(MediaPlayback.class).orElse(null);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.activity = new ActivityPage(context.services().require(ActivityLog.class), context.localization(),
            () -> context.features().isEnabled("playtime"));
        this.guiStyles = context.styles().guiThemeOptions();
        this.hudStyles = context.styles().hudThemeOptions();
        for (FeatureCategory kind : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.visibleInMenu() && feature.category() == kind)) {
                categories.add(kind);
            }
        }
        category = categories.isEmpty() ? null : categories.getFirst();
        for (Feature feature : catalog.all()) {
            if (feature.visibleInMenu() && memory.expanded(feature.id()) && pins.size() < MAX_PINS) {
                pins.add(new Pin(feature, Style5Rows.of(feature.settingList(), this)));
            }
        }
        refreshFeatures();
    }

    // --- geometry ----------------------------------------------------------------------------------

    @Override
    protected void init() {
        place();
    }

    private void place() {
        float fit = Math.min((width - 8f) / CANVAS_W, (height - 8f) / CANVAS_H);
        // Style 5's interface scale (ADR-0445): the menu grows or shrinks with it but never past the screen.
        float base = CatalogMenuScreen.menuScale(Math.min(1, fit), context.theme().style5MenuScale(),
            Math.min(width / CANVAS_W, height / CANVAS_H));
        scale = Math.max(0.01f, base);
        originX = (width - CANVAS_W * scale) / 2;
        originY = (height - CANVAS_H * scale) / 2;
    }

    private double localX(double screenX) {
        return (screenX - originX) / scale;
    }

    private double localY(double screenY) {
        return (screenY - originY) / scale - lift;
    }

    private static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && py >= y && px < x + w && py < y + h;
    }

    private boolean over(float x, float y, float w, float h) {
        return inside(pointerX, pointerY, x, y, w, h);
    }

    private Region region(float x, float y, float w, float h, Act act, int index, Object target) {
        if (regionCount == regions.size()) {
            regions.add(new Region());
        }
        Region r = regions.get(regionCount++);
        r.x = x;
        r.y = y;
        r.w = w;
        r.h = h;
        r.act = act;
        r.index = index;
        r.target = target;
        return r;
    }

    // --- drawing -----------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        String currentLanguage = context.localization().language();
        if (!currentLanguage.equals(language)) {
            language = currentLanguage;
            descriptions.clear();
            refreshFeatures();
        }
        boolean capture = shatterClose && !captureAttempted;
        if (!capture && closingAt != 0 && now - closingAt >= CLOSE_NS) {
            super.onClose();
            return;
        }
        float open = closingAt == 0 || capture ? easeOutCubic(Math.min(1, (now - openedAt) / (float) OPEN_NS))
            : 1 - smooth(Math.min(1, (now - closingAt) / (float) CLOSE_NS));
        paint.graphics(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        kit.graphics = graphics;
        kit.accent = Style5Kit.accentOf(paint.accent());
        kit.fade = 1;
        if (context.theme().menuBlur() != MenuBlur.DISABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 0, open);
        }
        kit.fade = open;
        kit.fill(0, 0, width, height, kit.a(kit.dark(0.55f), 140));
        place();
        lift = (1 - open) * 30;
        pointerX = localX(mouseX);
        pointerY = localY(mouseY);
        regionCount = 0;
        profileShown = ease(profileShown, profileOpen ? 1 : 0, 0.25f);
        sideShown = ease(sideShown, sideOpen ? 1 : 0, 0.25f);
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY + lift * scale).scale(scale, scale);
        drawLeftColumn(graphics);
        drawWindow();
        drawDock();
        if (sideShown > 0.01f) {
            kit.fade = open * sideShown;
            drawSidePanel();
            kit.fade = open;
        }
        graphics.pose().popMatrix();
        if (capture) {
            captureAttempted = true;
            MenuShatter.request(this, context.services().require(WorldRender.class),
                context.services().require(WorldProjection.class), originX, originY, CANVAS_W * scale,
                CANVAS_H * scale, super::onClose);
        }
    }

    private void pose(GuiGraphics graphics) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY + lift * scale).scale(scale, scale);
    }

    private static float smooth(float t) {
        float c = Math.max(0, Math.min(1, t));
        return c * c * (3 - 2 * c);
    }

    private static float easeOutCubic(float t) {
        float c = 1 - Math.max(0, Math.min(1, t));
        return 1 - c * c * c;
    }

    // --- left column -------------------------------------------------------------------------------

    private void drawLeftColumn(GuiGraphics graphics) {
        float x = LEFT_X;
        float w = LEFT_W;
        float top = TOP;
        float bottom = CANVAS_H - 13.33f;
        float total = (PROFILE_H + 4.67f) * profileShown;
        for (Pin pin : pins) {
            total += pinHeight(pin) + 4.67f;
        }
        if (pins.isEmpty()) {
            total += 14;
        }
        leftHeight = total;
        leftScroll = Math.clamp(leftScroll, 0, Math.max(0, leftHeight - (bottom - top)));
        leftScrollShown = ease(leftScrollShown, leftScroll, 0.3f);
        float y = top - leftScrollShown;
        graphics.enableScissor(Math.round(x - 8), Math.round(top - 4), Math.round(x + w + 8), Math.round(bottom + 4));
        if (profileShown > 0.01f) {
            float fade = kit.fade;
            kit.fade = fade * profileShown;
            drawProfile(graphics, x - 3.33f * (1 - profileShown), y, w);
            kit.fade = fade;
            y += (PROFILE_H + 4.67f) * profileShown;
        }
        if (pins.isEmpty()) {
            kit.text(REGULAR, 3.6f, Style5Kit.fit(REGULAR, 3.6f, widgetText("pin_hint"), w), x + 1, y + 5,
                kit.a(Style5Kit.MUTED2, 255));
        }
        for (Pin pin : pins) {
            float h = pinHeight(pin);
            if (y + h > top - 4 && y < bottom + 4) {
                drawPin(pin, x, y, w);
            }
            y += h + 4.67f;
        }
        graphics.disableScissor();
    }

    private void drawProfile(GuiGraphics graphics, float x, float y, float w) {
        kit.glow(x, y, w, PROFILE_H, 2.67f, 5.33f, 40, 1);
        kit.card(x, y, w, PROFILE_H, 2.67f);
        float cx = x + 5.33f;
        float cy = y + 5.33f;
        float cw = w - 10.67f;
        kit.icon(Style5Kit.Icon.PERSON, cx + 2, cy + 2, 4, kit.acc(255));
        String title = widgetText("profile");
        kit.text(MEDIUM, 4.6f, title, cx + 6, cy + 2, kit.a(Style5Kit.TEXT2, 255));
        float lineX = cx + 6 + Style5Kit.width(MEDIUM, 4.6f, title) + 3.33f;
        kit.fill(lineX, cy + 2, cx + cw - lineX, 0.34f, kit.hl(18));
        float rowY = cy + 8;
        head(cx, rowY, 13.33f, 2.67f);
        String nick = context.client().getUser() == null ? clientName() : context.client().getUser().getName();
        kit.text(BOLD, 5, Style5Kit.fit(BOLD, 5, nick, cw - 18), cx + 17.33f, rowY + 3.33f, kit.a(Style5Kit.TEXT, 255));
        String label = widgetText("client") + " ";
        float labelW = Style5Kit.width(REGULAR, 3.9f, label);
        kit.text(REGULAR, 3.9f, label, cx + 17.33f, rowY + 10, kit.a(Style5Kit.MUTED2, 255));
        kit.text(REGULAR, 3.9f, Style5Kit.fit(REGULAR, 3.9f, clientName(), cw - 18 - labelW), cx + 17.33f + labelW, rowY + 10,
            kit.acc(255));
        region(cx, rowY, cw, 13.33f, Act.PROFILE_TOGGLE, 0, null);
        float vy = cy + 25.33f;
        float vh = 79.33f;
        kit.rect(cx, vy, cw, vh, 2.67f, kit.a(kit.dark(0.68f), 140));
        kit.outline(cx, vy, cw, vh, 2.67f, kit.hl(16));
        kit.vertical(cx, vy + vh - 24, cw, 24, 2.67f, kit.acc(0), kit.acc(46));
        kit.fill(cx + 8, vy + vh - 4, cw - 16, 0.34f, kit.acc(90));
        var player = context.client().player;
        if (player != null && kit.fade > 0.2f) {
            graphics.pose().popMatrix();
            float sx = originX + (cx + 5.33f) * scale;
            float sy = originY + (vy + 4 + lift) * scale;
            float sw = (cw - 10.67f) * scale;
            float sh = (vh - 7.33f) * scale;
            int size = Math.round(Math.min(sw, sh) / 3.05f * smooth(kit.fade));
            if (size >= 2) {
                InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, Math.round(sx), Math.round(sy),
                    Math.round(sx + sw), Math.round(sy + sh), size, 0.0625f, mouseX, mouseY, player);
            }
            pose(graphics);
        }
    }

    private void head(float x, float y, float size, float radius) {
        var player = context.client().player;
        if (player == null) {
            kit.rect(x, y, size, size, radius, kit.hl(20));
            return;
        }
        Draw.face(kit.graphics, player.getSkin().body().texturePath(), x, y, size, radius, kit.a(0xFFFFFF, 255));
    }

    private float pinHeight(Pin pin) {
        float rows = 0;
        float w = LEFT_W - 10.67f;
        for (Style5Rows.Line line : pin.lines) {
            if (line.shown()) {
                rows += line.height(w);
            }
        }
        float body = rows == 0 ? 4 + 12 : 4 + rows;
        return 4.67f + 10 + body + 4.67f;
    }

    private void drawPin(Pin pin, float x, float y, float w) {
        Feature feature = pin.feature;
        float h = pinHeight(pin);
        kit.glow(x, y, w, h, 2.67f, 5.33f, 40, 1);
        kit.card(x, y, w, h, 2.67f);
        float cx = x + 5.33f;
        float cy = y + 4.67f;
        float cw = w - 10.67f;
        boolean on = catalog.isEnabled(feature.id());
        float tile = 10;
        kit.glow(cx, cy, tile, tile, 2, 2, 90, on ? 1 : 0);
        kit.rect(cx, cy, tile, tile, 2, on ? kit.acc(28) : kit.hl(8));
        kit.outline(cx, cy, tile, tile, 2, on ? kit.acc(90) : kit.hl(30));
        kit.icon(iconOf(feature.category()), cx + tile / 2, cy + tile / 2, 4.67f,
            on ? kit.acc(255) : kit.a(Style5Kit.MUTED, 255));
        region(cx, cy, tile, tile, Act.PIN_TILE, 0, feature);
        String name = lang(feature.nameKey());
        kit.text(BOLD, 4.4f, Style5Kit.fit(BOLD, 4.4f, name, cw - tile - 14), cx + tile + 3.67f, cy + 2.6f,
            kit.a(Style5Kit.TEXT, 255));
        kit.text(REGULAR, 3.5f, lang(feature.category().nameKey()), cx + tile + 3.67f, cy + 7.3f, kit.a(Style5Kit.MUTED3, 255));
        float bs = 7.33f;
        float bx = cx + cw - bs;
        boolean hot = over(bx, cy, bs, bs);
        kit.rect(bx, cy, bs, bs, 2, hot ? kit.a(Style5Kit.DANGER, 34) : kit.hl(8));
        if (hot) {
            kit.outline(bx, cy, bs, bs, 2, kit.a(Style5Kit.DANGER, 150));
        }
        kit.icon(Style5Kit.Icon.CLOSE, bx + bs / 2, cy + bs / 2, 4, kit.a(hot ? Style5Kit.DANGER : Style5Kit.MUTED, 255));
        region(bx, cy, bs, bs, Act.PIN_CLOSE, 0, feature);
        kit.fill(cx, cy + tile + 2, cw, 0.34f, kit.hl(16));
        float ry = cy + tile + 4;
        boolean any = false;
        for (Style5Rows.Line line : pin.lines) {
            if (!line.shown()) {
                continue;
            }
            any = true;
            float lh = line.height(cw);
            line.draw(kit, cx, ry, cw, pointerX, pointerY, over(cx, ry, cw, lh));
            Region r = region(cx, ry, cw, lh, Act.ROW, 0, line);
            r.rowX = cx;
            r.rowY = ry;
            r.rowW = cw;
            ry += lh;
        }
        if (!any) {
            kit.centred(REGULAR, 3.7f, widgetText("no_settings"), cx + cw / 2, ry + 5, kit.a(Style5Kit.MUTED, 255));
        }
    }

    // --- centre window -----------------------------------------------------------------------------

    private void drawWindow() {
        float x = WIN_X;
        float y = TOP;
        float w = WIN_W;
        float h = WIN_H;
        kit.glow(x, y, w, h, WIN_R, 7.33f, 46, 1);
        if (context.theme().menuBlur() == MenuBlur.STYLE) {
            Draw.blurred(kit.graphics, x, y, w, h, WIN_R, kit.fade);
        }
        kit.vertical(x, y, w, h, WIN_R, kit.a(kit.lite(0.03f), 248), kit.a(kit.dark(0.60f), 248));
        kit.graphics.enableScissor(Math.round(x), Math.round(y), Math.round(x + w), Math.round(y + h));
        kit.hatch(x, y, w, h, 8, kit.hl(4));
        kit.graphics.disableScissor();
        kit.outline(x, y, w, h, WIN_R, kit.hl(23));
        drawTopBar(x, y, w);
        if (page == Page.FEATURES) {
            drawGrid();
        } else {
            drawPage();
        }
        drawPlayer(x, w);
        kit.corner(x + 4.67f, y + 4.67f, true);
        kit.corner(x + w - 4, y + h - 4, false);
    }

    private void drawTopBar(float x, float y, float w) {
        float bx = x + 6.67f;
        float cy = y + TOPBAR / 2;
        String name = clientName().toLowerCase(java.util.Locale.ROOT);
        float logo = 5.6f;
        kit.text(MEDIUM, logo, name, bx, cy, kit.a(Style5Kit.TEXT, 255));
        float nameW = Style5Kit.width(MEDIUM, logo, name);
        kit.text(MEDIUM, logo, ".", bx + nameW, cy, kit.acc(255));
        float cursor = bx + nameW + Style5Kit.width(MEDIUM, logo, ".") + 4;
        kit.rect(cursor, cy - 3.67f, 0.34f, 7.33f, 0.17f, kit.hl(26));
        cursor += 4.33f;
        head(cursor, cy - 5.67f, 11.33f, 2.33f);
        boolean avatarHot = over(cursor, cy - 5.67f, 11.33f, 11.33f);
        if (profileOpen || avatarHot) {
            kit.outline(cursor, cy - 5.67f, 11.33f, 11.33f, 2.33f, 0.6f, kit.acc(profileOpen ? (avatarHot ? 150 : 90) : 130));
        }
        region(cursor, cy - 5.67f, 11.33f, 11.33f, Act.AVATAR, 0, null);
        cursor += 15.33f;
        String all = widgetText("all");
        float allW = Style5Kit.width(MEDIUM, 4, all) + 9.33f;
        boolean allHot = over(cursor, cy - 5.67f, allW, 11.33f);
        if (showAll) {
            kit.glow(cursor, cy - 5.67f, allW, 11.33f, 2.33f, 2.67f, 128, 1);
            kit.rect(cursor, cy - 5.67f, allW, 11.33f, 2.33f, kit.acc(18));
            kit.outline(cursor, cy - 5.67f, allW, 11.33f, 2.33f, 0.6f, kit.acc(140));
            kit.text(MEDIUM, 4, all, cursor + 4.67f, cy, kit.acc(255));
        } else {
            kit.rect(cursor, cy - 5.67f, allW, 11.33f, 2.33f, kit.hl(10));
            kit.outline(cursor, cy - 5.67f, allW, 11.33f, 2.33f, kit.hl(allHot ? 58 : 18));
            kit.text(MEDIUM, 4, all, cursor + 4.67f, cy, kit.a(allHot ? Style5Kit.TEXT : Style5Kit.TEXT3, 255));
        }
        region(cursor, cy - 5.67f, allW, 11.33f, Act.ALL, 0, null);
        cursor += allW + 4;
        float button = 11.33f;
        float searchW = x + w - 6.67f - button - 2.67f - button - 2.67f - cursor;
        float sy = cy - 5.67f;
        if (searchFocused) {
            kit.glow(cursor, sy, searchW, 11.33f, 2.33f, 2.33f, 70, 1);
        }
        kit.rect(cursor, sy, searchW, 11.33f, 2.33f, kit.hl(10));
        kit.outline(cursor, sy, searchW, 11.33f, 2.33f, searchFocused ? kit.acc(150) : kit.hl(18));
        kit.icon(Style5Kit.Icon.SEARCH, cursor + 5.33f, cy, 4.67f, searchFocused ? kit.acc(255) : kit.a(Style5Kit.MUTED, 255));
        String query = search.toString();
        float textX = cursor + 10;
        if (query.isEmpty() && !searchFocused) {
            kit.text(REGULAR, 4.3f, widgetText("search_hint"), textX, cy, kit.a(Style5Kit.MUTED3, 255));
        } else {
            String shown = query;
            while (!shown.isEmpty() && Style5Kit.width(REGULAR, 4.3f, shown) > searchW - 14) {
                shown = shown.substring(1);
            }
            kit.text(REGULAR, 4.3f, shown, textX, cy, kit.a(Style5Kit.TEXT2, 255));
            if (searchFocused) {
                float blink = 0.35f + 0.65f * (0.5f + 0.5f * (float) Math.sin(System.currentTimeMillis() / 1000.0 * Math.PI * 2));
                kit.fill(textX + Style5Kit.width(REGULAR, 4.3f, shown) + 0.33f, cy - 2.33f, 0.34f, 4.67f,
                    kit.a(Style5Kit.TEXT2, 255 * blink));
            }
        }
        region(cursor, sy, searchW, 11.33f, Act.SEARCH, 0, null);
        cursor += searchW + 2.67f;
        boolean sideHot = over(cursor, sy, button, button);
        kit.rect(cursor, sy, button, button, 2.33f, sideOpen ? kit.acc(18) : kit.hl(14));
        kit.outline(cursor, sy, button, button, 2.33f, sideOpen ? kit.acc(90) : kit.hl(sideHot ? 70 : 34));
        kit.icon(Style5Kit.Icon.SLIDERS, cursor + button / 2, cy, 5, sideOpen ? kit.acc(255)
            : kit.a(sideHot ? Style5Kit.TEXT : Style5Kit.TEXT3, 255));
        region(cursor, sy, button, button, Act.SIDE, 0, null);
        cursor += button + 2.67f;
        boolean closeHot = over(cursor, sy, button, button);
        kit.rect(cursor, sy, button, button, 2.33f, kit.hl(14));
        kit.outline(cursor, sy, button, button, 2.33f, closeHot ? kit.a(Style5Kit.DANGER, 160) : kit.hl(34));
        kit.icon(Style5Kit.Icon.CLOSE, cursor + button / 2, cy, 5, kit.a(closeHot ? Style5Kit.DANGER : Style5Kit.TEXT3, 255));
        region(cursor, sy, button, button, Act.CLOSE, 0, null);
        kit.fill(x, y + TOPBAR, w, 0.34f, kit.hl(18));
    }

    private void drawGrid() {
        float contentH = (float) Math.ceil(features.size() / 3.0) * (CARD_H + CARD_GAP);
        gridScroll = Math.clamp(gridScroll, 0, Math.max(0, contentH - GRID_H));
        gridScrollShown = ease(gridScrollShown, gridScroll, 0.3f);
        kit.graphics.enableScissor(Math.round(GRID_X - 6), Math.round(GRID_Y - 2), Math.round(GRID_X + GRID_W + 6),
            Math.round(GRID_Y + GRID_H));
        for (int i = 0; i < features.size(); i++) {
            float cx = GRID_X + (i % 3) * (COL_W + CARD_GAP);
            float cy = GRID_Y + (i / 3) * (CARD_H + CARD_GAP) - gridScrollShown;
            if (cy + CARD_H < GRID_Y - 2 || cy > GRID_Y + GRID_H) {
                continue;
            }
            drawCard(features.get(i), cx, cy, COL_W, CARD_H);
        }
        kit.graphics.disableScissor();
        kit.scrollbar(GRID_X + GRID_W + 2.67f, GRID_Y, GRID_H, contentH, gridScrollShown);
        if (features.isEmpty()) {
            kit.centred(REGULAR, 4.3f, widgetText("no_match"), GRID_X + GRID_W / 2, GRID_Y + GRID_H * 0.38f,
                kit.a(Style5Kit.TEXT3, 255));
        }
    }

    private void drawCard(Feature feature, float x, float y, float w, float h) {
        float[] m = motion.computeIfAbsent(feature, key -> new float[] {0, catalog.isEnabled(key.id()) ? 1 : 0});
        boolean hot = over(x, Math.max(y, GRID_Y), w, Math.min(h, GRID_Y + GRID_H - y)) && pointerY >= y && pointerY < y + h;
        m[0] = ease(m[0], hot ? 1 : 0, 0.3f);
        m[1] = ease(m[1], catalog.isEnabled(feature.id()) ? 1 : 0, 0.25f);
        float hover = m[0];
        float on = m[1];
        float r = 3.33f;
        if (on > 0.02f) {
            kit.glow(x, y, w, h, r, 6, 102, on);
        }
        kit.vertical(x, y, w, h, r, kit.a(kit.lite(0.05f), 178), kit.a(kit.dark(0.06f), 178));
        if (on > 0.001f) {
            kit.vertical(x, y, w, h, r, kit.a(Style5Kit.mix(kit.background, kit.accent, 0.16f), 204 * on),
                kit.a(Style5Kit.mix(kit.background, kit.accent, 0.09f), 204 * on));
            kit.vertical(x + 0.34f, y + 0.34f, w - 0.67f, Math.min(15.33f, h * 0.5f), r, kit.acc(26 * on), kit.acc(0));
        }
        int edge = Style5Kit.mixArgb(on > 0.5f ? kit.acc(66) : kit.hl(20), kit.hl(56), hover);
        kit.outline(x, y, w, h, r, edge);
        kit.fill(x + r, y + 0.34f, w - 2 * r, 0.34f, kit.hl(on > 0.5f ? 15 : 10));
        float padX = 4;
        float hy = y + 3.67f;
        float rowH = 6;
        boolean switchShown = !feature.alwaysEnabled();
        float tgx = x + w - padX - 10.67f;
        kit.icon(iconOf(feature.category()), x + padX + 2.83f, hy + rowH / 2, 5.67f,
            kit.a(Style5Kit.mix(Style5Kit.MUTED, kit.accent, on), 255));
        float nameX = x + padX + 5.67f + 3;
        float nameRight = (switchShown ? tgx : x + w - padX) - 2.67f;
        String name = feature == binding ? widgetText("press") : lang(feature.nameKey());
        kit.text(BOLD, 4.4f, Style5Kit.fit(BOLD, 4.4f, name, nameRight - nameX), nameX, hy + rowH / 2,
            kit.a(Style5Kit.TEXT, 255));
        region(x, Math.max(y, GRID_Y), w, Math.min(h, GRID_Y + GRID_H - Math.max(y, GRID_Y)), Act.CARD, 0, feature);
        if (switchShown) {
            kit.cardSwitch(tgx, hy, on);
            region(tgx, hy, 10.67f, 6, Act.CARD_SWITCH, 0, feature);
        }
        List<String> lines = descriptions.computeIfAbsent(feature, key -> {
            String text = lang(key.descriptionKey());
            return text.equals(key.descriptionKey()) || text.isBlank() ? List.of()
                : Style5Kit.wrap(REGULAR, 3.7f, text, w - 2 * padX, 2);
        });
        for (int i = 0; i < lines.size(); i++) {
            kit.text(REGULAR, 3.7f, lines.get(i), x + padX, hy + rowH + 4.33f + i * 5.33f, kit.a(Style5Kit.MUTED2, 255));
        }
        float footH = 6.67f;
        float fy = y + h - 3 - footH;
        boolean listening = feature == binding;
        if (feature.bindable()) {
            int bind = catalog.bind(feature.id());
            String keyText = listening ? "..." : bind == KeyBindSetting.UNBOUND ? "None" : SettingRows.keyName(bind);
            float tw = Style5Kit.width(MEDIUM, 3.2f, keyText);
            float kh = 6;
            float ky = fy + (footH - kh) / 2;
            float kx = x + padX;
            float kw = 2.33f + 3 + 1.33f + tw + 2.33f;
            float lt = listening ? 1 : 0;
            kit.rect(kx, ky, kw, kh, 1.67f, Style5Kit.mixArgb(kit.hl(10), kit.acc(24), lt));
            kit.rect(kx + 0.5f, ky + kh - 0.67f, kw - 1, 0.67f, 0.33f, Style5Kit.mixArgb(kit.hl(51), kit.acc(120), lt));
            kit.outline(kx, ky, kw, kh, 1.67f, Style5Kit.mixArgb(kit.hl(30), kit.acc(200), lt));
            int ink = listening ? kit.acc(255) : kit.a(Style5Kit.MUTED, 255);
            kit.icon(Style5Kit.Icon.KEYBOARD, kx + 2.33f + 1.5f, ky + kh / 2, 3, ink);
            kit.text(MEDIUM, 3.2f, keyText, kx + 2.33f + 3 + 1.33f, ky + kh / 2, ink);
            region(kx, ky, kw, kh, Act.CARD_KEY, 0, feature);
        }
        if (!feature.settingList().isEmpty()) {
            float dw = 8;
            float dx = x + w - padX - dw;
            boolean dotsHot = over(dx, fy, dw, footH);
            boolean pinned = pinOf(feature) != null;
            if (dotsHot || pinned) {
                kit.rect(dx, fy, dw, footH, 2, pinned ? kit.acc(22) : kit.hl(15));
            }
            kit.icon(Style5Kit.Icon.MORE, dx + dw / 2, fy + footH / 2, 5.33f,
                pinned ? kit.acc(255) : kit.a(dotsHot ? Style5Kit.TEXT2 : Style5Kit.MUTED3, 255));
            region(dx, fy, dw, footH, Act.CARD_MORE, 0, feature);
        }
    }

    private void drawPage() {
        float left = GRID_X;
        float top = GRID_Y;
        float bottom = GRID_Y + GRID_H;
        kit.graphics.enableScissor(Math.round(left - 2), Math.round(top - 2), Math.round(left + GRID_W + 2), Math.round(bottom));
        float pageTop = top + 2 - pageScroll;
        float cardX = left + (GRID_W - 211) / 2;
        NamesPage names = namesPage();
        if (names != null) {
            pageHeight = names.draw(paint, cardX, pageTop, pointerX, pointerY);
        } else if (page == Page.ITEMS) {
            pageHeight = items.draw(paint, cardX, pageTop, top, GRID_H, pointerX, pointerY);
        } else {
            activity.draw(paint, left + 4, top + 2, GRID_W - 8, GRID_H - 6, pointerX, pointerY, 7);
            pageHeight = 0;
        }
        kit.graphics.disableScissor();
        pageScroll = Math.clamp(pageScroll, 0, Math.max(0, pageHeight - GRID_H + 10));
    }

    private void drawPlayer(float x, float w) {
        kit.fill(x + 6.67f, PLAYER_TOP, w - 13.33f, 0.34f, kit.hl(55));
        float px = x + 6.67f;
        float py = PLAYER_TOP + 5.33f;
        float pw = w - 13.33f;
        MediaPlayback.Track track = media == null ? MediaPlayback.Track.NONE : media.track();
        float cover = 12;
        var art = track.present() && media != null ? media.cover() : null;
        if (art != null) {
            Draw.roundPicture(kit.graphics, art, px, py, cover, cover, 1.67f, kit.a(0xFFFFFF, 255));
            kit.outline(px, py, cover, cover, 1.67f, kit.hl(20));
        } else {
            kit.rect(px, py, cover, cover, 1.67f, kit.hl(10));
            kit.outline(px, py, cover, cover, 1.67f, kit.hl(20));
            kit.icon(Style5Kit.Icon.NOTE, px + cover / 2, py + cover / 2, 5.33f, kit.a(Style5Kit.MUTED, 255));
        }
        String title = track.present() ? track.title() : widgetText("media_none");
        String artist = track.present() ? track.artist() : clientName();
        kit.text(BOLD, 4.6f, Style5Kit.fit(BOLD, 4.6f, title, pw * 0.3f), px + cover + 6, py + 3.33f, kit.a(Style5Kit.TEXT, 255));
        kit.text(REGULAR, 3.4f, Style5Kit.fit(REGULAR, 3.4f, artist, pw * 0.3f), px + cover + 6, py + 8.67f,
            kit.a(Style5Kit.MUTED3, 255));
        float mid = px + pw / 2;
        float cy = py + 6;
        Style5Kit.Icon[] controls = {Style5Kit.Icon.PREVIOUS, track.playing() ? Style5Kit.Icon.PAUSE : Style5Kit.Icon.PLAY,
            Style5Kit.Icon.NEXT};
        for (int i = 0; i < 3; i++) {
            float bx = mid + (i - 1) * 14;
            boolean hot = track.present() && over(bx - 4, cy - 4, 8, 8);
            kit.icon(controls[i], bx, cy, i == 1 ? 5 : 4, kit.a(hot ? Style5Kit.TEXT : track.present() ? Style5Kit.TEXT3
                : Style5Kit.MUTED3, 255));
            region(bx - 4, cy - 4, 8, 8, Act.MEDIA, i, null);
        }
        long duration = track.duration();
        long position = track.positionAt(System.nanoTime());
        float share = duration > 0 ? Math.min(1, position / (float) duration) : 0;
        float barY = py + 15.33f;
        String start = time(track.present() ? position : 0);
        String end = time(duration);
        float sw = Style5Kit.width(MEDIUM, 3.2f, start);
        kit.text(MEDIUM, 3.2f, start, px, barY, kit.a(Style5Kit.MUTED2, 255));
        kit.text(MEDIUM, 3.2f, end, px + pw - Style5Kit.width(MEDIUM, 3.2f, end), barY, kit.a(Style5Kit.MUTED2, 255));
        float trackX = px + sw + 4;
        float trackW = pw - sw - 8 - Style5Kit.width(MEDIUM, 3.2f, end);
        kit.rect(trackX, barY - 0.33f, trackW, 0.67f, 0.33f, kit.hl(30));
        kit.rect(trackX, barY - 0.33f, trackW * share, 0.67f, 0.33f, kit.acc(255));
        if (track.present()) {
            kit.circle(trackX + trackW * share, barY, 1.33f, kit.a(Style5Kit.TEXT, 255));
        }
    }

    private static String time(long millis) {
        long seconds = Math.max(0, millis / 1000);
        return seconds / 60 + ":" + (seconds % 60 < 10 ? "0" : "") + seconds % 60;
    }

    // --- dock --------------------------------------------------------------------------------------

    private float dockLabelShare(String id, boolean active) {
        float shown = ease(dockOpen.getOrDefault(id, active ? 1f : 0f), active ? 1 : 0, 0.22f);
        dockOpen.put(id, shown);
        return shown;
    }

    private static float dockWidth(String label, float share) {
        return DOCK_TILE + (4 + Style5Kit.width(MEDIUM, 4, label) + 6) * share;
    }

    private void drawDock() {
        float total = 0;
        boolean featuresPage = page == Page.FEATURES && !showAll && search.isEmpty();
        for (FeatureCategory kind : categories) {
            float share = dockLabelShare(kind.name(), featuresPage && kind == category);
            total += dockWidth(lang(kind.nameKey()), share) + DOCK_GAP;
        }
        total += DOCK_SEP;
        for (Page target : DOCK_PAGES) {
            String id = target == null ? "hud" : target.key;
            float share = dockLabelShare(id, target != null && page == target);
            total += dockWidth(widgetText(target == null ? "hud" : target.key), share) + DOCK_GAP;
        }
        total -= DOCK_GAP;
        float x = WIN_X + (WIN_W - total) / 2;
        for (int i = 0; i < categories.size(); i++) {
            FeatureCategory kind = categories.get(i);
            float share = dockOpen.get(kind.name());
            x += dockButton(x, lang(kind.nameKey()), iconOf(kind), share, featuresPage && kind == category, Act.CATEGORY, i)
                + DOCK_GAP;
        }
        kit.rect(x - DOCK_GAP + (DOCK_SEP - 0.34f) / 2, DOCK_Y + DOCK_TILE / 2 - 4, 0.34f, 8, 0.17f, kit.hl(22));
        x += DOCK_SEP - DOCK_GAP;
        for (int i = 0; i < DOCK_PAGES.length; i++) {
            Page target = DOCK_PAGES[i];
            String id = target == null ? "hud" : target.key;
            float share = dockOpen.get(id);
            Style5Kit.Icon icon = target == null ? Style5Kit.Icon.SLIDERS : target.icon;
            x += dockButton(x, widgetText(id), icon, share, target != null && page == target,
                target == null ? Act.HUD_EDITOR : Act.PAGE, i) + DOCK_GAP;
        }
    }

    private float dockButton(float x, String label, Style5Kit.Icon icon, float share, boolean active, Act act, int index) {
        float bw = dockWidth(label, share);
        boolean hot = over(x, DOCK_Y, bw, DOCK_TILE) && !active;
        float y = DOCK_Y - (hot ? 0.67f : 0);
        kit.glow(x, y, bw, DOCK_TILE, 2.67f, 4, 90, share);
        if (share < 0.999f) {
            kit.card(x, y, bw, DOCK_TILE, 2.67f);
        }
        if (share > 0.001f) {
            kit.rect(x, y, bw, DOCK_TILE, 2.67f, kit.acc(255 * share));
        }
        float iconX = x + DOCK_TILE / 2 + (6 + 2.67f - DOCK_TILE / 2) * share;
        int ink = kit.a(Style5Kit.mix(Style5Kit.mix(Style5Kit.MUTED, Style5Kit.TEXT2, hot ? 1 : 0), Style5Kit.INK, share), 255);
        kit.icon(icon, iconX, y + DOCK_TILE / 2, 5.67f - share * 0.33f, ink);
        if (share > 0.02f) {
            kit.text(MEDIUM, 4, label, x + 6 + 8, y + DOCK_TILE / 2, kit.a(Style5Kit.INK, 255 * share));
        }
        region(x, DOCK_Y - 0.67f, bw, DOCK_TILE + 0.67f, act, index, null);
        return bw;
    }

    // --- side panel --------------------------------------------------------------------------------

    private void drawSidePanel() {
        float x = RIGHT_X;
        float y = TOP;
        float w = RIGHT_W;
        float h = RIGHT_H;
        kit.glow(x, y, w, h, WIN_R, 7.33f, 46, 1);
        kit.rect(x, y, w, h, WIN_R, kit.a(kit.dark(0.50f), 248));
        kit.vertical(x + 0.34f, y + 0.34f, w - 0.67f, 66.67f, WIN_R, kit.acc(14), kit.acc(0));
        kit.outline(x, y, w, h, WIN_R, kit.hl(23));
        float px = x + 6.67f;
        float cw = w - 13.33f;
        float cy = y + 6.67f;
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = theme.choices();
        if (!choices.isEmpty()) {
            cy = sectionTitle(px, cy, cw, Style5Kit.Icon.DROPLET, widgetText("palette"));
            float gap = 2.67f;
            float chipW = (cw - gap) / 2;
            float chipH = 9.33f;
            String chosen = theme.chosen();
            for (int i = 0; i < choices.size(); i++) {
                ClientTheme.Choice choice = choices.get(i);
                float chx = px + (i % 2) * (chipW + gap);
                float chy = cy + (i / 2) * (chipH + gap);
                if (chy + chipH > y + h - 72) {
                    break;
                }
                boolean active = choice.id().equals(chosen);
                boolean hot = over(chx, chy, chipW, chipH);
                kit.glow(chx, chy, chipW, chipH, 3.33f, 2.67f, 140, active ? 1 : 0);
                var palette = choice.palette();
                kit.vertical(chx, chy, chipW, chipH, 3.33f, kit.a(palette.guiRect(), 235), kit.a(palette.mainGui(), 235));
                kit.outline(chx, chy, chipW, chipH, 3.33f, active ? kit.acc(140) : kit.hl(20 + (hot ? 69 : 0)));
                kit.circle(chx + 5.67f, chy + chipH / 2, 1.33f, kit.a(palette.text(), 255));
                kit.text(REGULAR, 3.9f, Style5Kit.fit(REGULAR, 3.9f, lang(choice.nameKey()), chipW - 15), chx + 8.67f,
                    chy + chipH / 2, kit.a(palette.text(), 255));
                if (active) {
                    kit.icon(Style5Kit.Icon.CHECK, chx + chipW - 4.67f, chy + chipH / 2, 4, kit.acc(255));
                }
                region(chx, chy, chipW, chipH, Act.THEME, i, null);
            }
            int rows = (choices.size() + 1) / 2;
            cy = Math.min(cy + rows * (chipH + gap), y + h - 72) + 2.67f;
        }
        cy = sectionTitle(px, cy, cw, Style5Kit.Icon.SLIDERS, widgetText("interface"));
        float groupH = 4.33f + 3 * 18.67f + 1;
        kit.group(px, cy, cw, groupH);
        float gx = px + 4.33f;
        float gw = cw - 8.67f;
        float gy = cy + 4.33f;
        select(gx, gy, gw, widgetText("menu_style"), optionLabel(guiStyles, context.styles().activeGuiTheme()), Act.GUI_STYLE);
        gy += 18.67f;
        select(gx, gy, gw, widgetText("hud_style"), optionLabel(hudStyles, context.styles().activeHudTheme()), Act.HUD_STYLE);
        gy += 18.67f;
        boolean hot = over(gx, gy + 1, gw, 11.33f);
        kit.glow(gx, gy + 1, gw, 11.33f, 2.33f, 2.33f, 128, 1);
        kit.rect(gx, gy + 1, gw, 11.33f, 2.33f, Style5Kit.mixArgb(kit.acc(255), kit.hl(255), hot ? 0.07f : 0));
        kit.centred(MEDIUM, 3.6f, widgetText("hud"), gx + gw / 2, gy + 1 + 5.67f, kit.a(Style5Kit.INK, 255));
        region(gx, gy + 1, gw, 11.33f, Act.HUD_EDITOR, 0, null);
        kit.text(MEDIUM, 3.6f, clientName().toLowerCase(java.util.Locale.ROOT) + ".", px, y + h - 9, kit.a(Style5Kit.TEXT3, 255));
        kit.text(MEDIUM, 3, VERSION, px + cw - Style5Kit.width(MEDIUM, 3, VERSION), y + h - 9, kit.a(Style5Kit.MUTED3, 255));
    }

    private float sectionTitle(float px, float cy, float cw, Style5Kit.Icon icon, String title) {
        kit.icon(icon, px + 2, cy + 2, 4, kit.acc(255));
        kit.text(MEDIUM, 4.6f, title, px + 6, cy + 2, kit.a(Style5Kit.TEXT2, 255));
        float lineX = px + 6 + Style5Kit.width(MEDIUM, 4.6f, title) + 3.33f;
        kit.fill(lineX, cy + 2, px + cw - lineX, 0.34f, kit.hl(18));
        return cy + 8;
    }

    private void select(float x, float y, float w, String label, String value, Act act) {
        kit.text(REGULAR, 3.7f, label, x, y + 2, kit.a(Style5Kit.TEXT3, 255));
        float fy = y + 5.33f;
        float fh = 10;
        boolean hot = over(x, fy, w, fh);
        kit.rect(x, fy, w, fh, 2.33f, kit.hl(10));
        kit.outline(x, fy, w, fh, 2.33f, kit.hl(hot ? 50 : 22));
        kit.text(BOLD, 3.9f, Style5Kit.fit(BOLD, 3.9f, value, w - 12), x + 4, fy + fh / 2, kit.a(Style5Kit.TEXT, 255));
        float chevX = x + w - 4.67f;
        float chevY = fy + fh / 2;
        int ink = kit.a(Style5Kit.MUTED, 255);
        kit.line(chevX - 1.33f, chevY - 0.67f, chevX, chevY + 0.67f, 0.45f, ink);
        kit.line(chevX, chevY + 0.67f, chevX + 1.33f, chevY - 0.67f, 0.45f, ink);
        region(x, fy, w, fh, act, 0, null);
    }

    private String optionLabel(List<SelectOption> options, String active) {
        for (SelectOption option : options) {
            if (option.id().equals(active)) {
                return lang(option.labelKey());
            }
        }
        return active == null ? "" : active;
    }

    static Style5Kit.Icon iconOf(FeatureCategory kind) {
        return switch (kind) {
            case VISUALS -> Style5Kit.Icon.VISUALS;
            case WORLD -> Style5Kit.Icon.WORLD;
            case PARTICLES -> Style5Kit.Icon.PARTICLES;
            case CLIENT -> Style5Kit.Icon.CLIENT;
            case OTHER -> Style5Kit.Icon.OTHER;
            case HUD -> Style5Kit.Icon.HUD;
            case MCTIERS -> Style5Kit.Icon.TIERS;
        };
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
        boolean wasSearching = searchFocused;
        searchFocused = false;
        for (int i = regionCount - 1; i >= 0; i--) {
            Region r = regions.get(i);
            if (inside(x, y, r.x, r.y, r.w, r.h) && press(r, x, y, button)) {
                return true;
            }
        }
        if (page != Page.FEATURES && inside(x, y, GRID_X, GRID_Y, GRID_W, GRID_H)) {
            pressPage(x, y, button);
            return true;
        }
        if (wasSearching && search.isEmpty()) {
            refreshFeatures();
        }
        return true;
    }

    private boolean press(Region r, double x, double y, int button) {
        boolean left = button == GLFW.GLFW_MOUSE_BUTTON_LEFT;
        Feature feature = r.target instanceof Feature f ? f : null;
        switch (r.act) {
            case CARD -> {
                if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
                    binding = feature;
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    togglePin(feature);
                } else if (left) {
                    toggle(feature);
                }
            }
            case CARD_SWITCH, PIN_TILE -> {
                if (!left) {
                    return false;
                }
                toggle(feature);
            }
            case CARD_KEY -> {
                if (left) {
                    binding = feature;
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    catalog.setBind(feature.id(), KeyBindSetting.UNBOUND);
                } else {
                    return false;
                }
            }
            case CARD_MORE -> togglePin(feature);
            case PIN_CLOSE -> unpin(feature);
            case ROW -> {
                Style5Rows.Line line = (Style5Rows.Line) r.target;
                line.click(x, y, r.rowX, r.rowY, r.rowW, button);
                pressed = line;
                pressedX = r.rowX;
                pressedY = r.rowY;
                pressedW = r.rowW;
            }
            case AVATAR, PROFILE_TOGGLE -> profileOpen = !profileOpen;
            case ALL -> {
                showAll = !showAll;
                search.setLength(0);
                show(Page.FEATURES);
                gridScroll = 0;
                refreshFeatures();
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
            }
            case SEARCH -> {
                show(Page.FEATURES);
                searchFocused = true;
            }
            case SIDE -> sideOpen = !sideOpen;
            case CLOSE -> onClose();
            case CATEGORY -> {
                category = categories.get(r.index);
                showAll = false;
                search.setLength(0);
                show(Page.FEATURES);
                gridScroll = 0;
                refreshFeatures();
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
            }
            case PAGE -> {
                Page target = DOCK_PAGES[r.index];
                show(page == target ? Page.FEATURES : target);
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
            }
            case HUD_EDITOR -> {
                context.client().setScreen(new ChatScreen("", false));
                interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
            }
            case THEME -> {
                List<ClientTheme.Choice> choices = context.theme().choices();
                if (r.index < choices.size()) {
                    context.theme().choose(choices.get(r.index).id());
                }
            }
            case GUI_STYLE -> stepGuiStyle(button == GLFW.GLFW_MOUSE_BUTTON_RIGHT ? -1 : 1);
            case HUD_STYLE -> stepHudStyle(button == GLFW.GLFW_MOUSE_BUTTON_RIGHT ? -1 : 1);
            case MEDIA -> {
                if (media == null || !media.track().present()) {
                    return false;
                }
                media.command(switch (r.index) {
                    case 0 -> MediaPlayback.Command.PREVIOUS;
                    case 1 -> MediaPlayback.Command.TOGGLE;
                    default -> MediaPlayback.Command.NEXT;
                });
            }
        }
        return true;
    }

    private void stepGuiStyle(int step) {
        if (guiStyles.isEmpty()) {
            return;
        }
        int at = 0;
        for (int i = 0; i < guiStyles.size(); i++) {
            if (guiStyles.get(i).id().equals(context.styles().activeGuiTheme())) {
                at = i;
            }
        }
        MenuStylePicker.select(guiStyles.get(Math.floorMod(at + step, guiStyles.size())).id(), context, this);
    }

    private void stepHudStyle(int step) {
        if (hudStyles.isEmpty()) {
            return;
        }
        int at = 0;
        for (int i = 0; i < hudStyles.size(); i++) {
            if (hudStyles.get(i).id().equals(context.styles().activeHudTheme())) {
                at = i;
            }
        }
        context.styles().setActiveHudTheme(hudStyles.get(Math.floorMod(at + step, hudStyles.size())).id());
    }

    private void toggle(Feature feature) {
        if (feature.alwaysEnabled()) {
            return;
        }
        catalog.toggle(feature.id());
        interfaceSound(catalog.isEnabled(feature.id()) ? InterfaceEvent.MODULE_ENABLE : InterfaceEvent.MODULE_DISABLE);
    }

    private Pin pinOf(Feature feature) {
        for (Pin pin : pins) {
            if (pin.feature == feature) {
                return pin;
            }
        }
        return null;
    }

    private void togglePin(Feature feature) {
        if (pinOf(feature) != null) {
            unpin(feature);
            return;
        }
        if (feature.settingList().isEmpty()) {
            return;
        }
        if (pins.size() >= MAX_PINS) {
            unpin(pins.getFirst().feature);
        }
        pins.add(new Pin(feature, Style5Rows.of(feature.settingList(), this)));
        memory.setExpanded(feature.id(), true);
        profileOpen = pins.size() <= 1 && profileOpen;
        leftScroll = Float.MAX_VALUE;
        interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
    }

    private void unpin(Feature feature) {
        Pin pin = pinOf(feature);
        if (pin == null) {
            return;
        }
        pin.lines.forEach(Style5Rows.Line::release);
        pins.remove(pin);
        memory.setExpanded(feature.id(), false);
    }

    private void pressPage(double x, double y, int button) {
        float cardX = GRID_X + (GRID_W - 211) / 2;
        float pageTop = GRID_Y + 2 - pageScroll;
        NamesPage names = namesPage();
        if (names != null) {
            names.click(x, y, cardX, pageTop, button);
        } else if (page == Page.ITEMS && items.click(x, y, cardX, pageTop, button)) {
            show(Page.FEATURES);
        }
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (pressed != null) {
            pressed.drag(localX(event.x()), localY(event.y()), pressedX, pressedY, pressedW);
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        for (Pin pin : pins) {
            pin.lines.forEach(Style5Rows.Line::release);
        }
        pressed = null;
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = localX(mouseX);
        double y = localY(mouseY);
        if (inside(x, y, LEFT_X - 4, TOP, LEFT_W + 8, CANVAS_H - TOP)) {
            leftScroll = Math.clamp(leftScroll - (float) scrollY * 16, 0, Math.max(0, leftHeight - (CANVAS_H - 13.33f - TOP)));
            return true;
        }
        if (inside(x, y, WIN_X, TOP, WIN_W, WIN_H)) {
            if (page == Page.FEATURES) {
                gridScroll -= (float) scrollY * (CARD_H + CARD_GAP);
            } else {
                pageScroll -= (float) scrollY * 26;
            }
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
        for (Pin pin : pins) {
            for (Style5Rows.Line line : pin.lines) {
                if (line.listening() && line.key(key)) {
                    return true;
                }
            }
        }
        NamesPage names = namesPage();
        if (names != null && names.typing() && names.key(key) || page == Page.ITEMS && items.typing() && items.key(key)) {
            return true;
        }
        if (searchFocused) {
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
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER) {
                searchFocused = false;
                if (key == GLFW.GLFW_KEY_ESCAPE) {
                    search.setLength(0);
                    refreshFeatures();
                }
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
                searchFocused = true;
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
            Feature hovered = null;
            for (int i = regionCount - 1; i >= 0; i--) {
                Region r = regions.get(i);
                if (r.act == Act.CARD && inside(pointerX, pointerY, r.x, r.y, r.w, r.h)) {
                    hovered = (Feature) r.target;
                    break;
                }
            }
            if (hovered == null) {
                return;
            }
            context.client().keyboardHandler.setClipboard(transfer.copy(hovered.id()));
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
        for (Pin pin : pins) {
            for (Style5Rows.Line line : pin.lines) {
                if (line.listening() && line.type(code)) {
                    return true;
                }
            }
        }
        NamesPage names = namesPage();
        if (names != null && names.type(code) || page == Page.ITEMS && items.type(code)) {
            return true;
        }
        if (searchFocused && !Character.isISOControl(code) && search.length() < 48) {
            search.appendCodePoint(code);
            gridScroll = 0;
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
            if (!feature.visibleInMenu()) {
                continue;
            }
            boolean shown = !query.isEmpty() ? FeatureSearch.matches(feature, context.localization(), query)
                : showAll || feature.category() == category;
            if (shown) {
                features.add(feature);
            }
        }
    }

    private void stopTyping() {
        for (Pin pin : pins) {
            for (Style5Rows.Line line : pin.lines) {
                if (line instanceof Style5Rows.Text text) {
                    text.stop();
                }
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
            pageScroll = 0;
            page = target;
            if (target == Page.ACTIVITY) {
                activity.open();
            }
        }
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
        if (media != null) {
            media.acquire();
        }
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (closingAt == 0) {
            closingAt = System.nanoTime();
            shatterClose = context.theme().menuClose() == MenuClose.SHATTER;
            stopTyping();
            for (Pin pin : pins) {
                pin.lines.forEach(Style5Rows.Line::release);
            }
        }
    }

    @Override
    public void removed() {
        MenuShatter.cancel(this);
        if (media != null) {
            media.release();
        }
        for (Pin pin : pins) {
            pin.lines.forEach(Style5Rows.Line::release);
        }
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        return new MenuState(category, page == Page.ITEMS ? "features" : page.key, search.toString(), gridScroll);
    }

    @Override
    public void restoreState(MenuState state) {
        if (categories.contains(state.category())) {
            category = state.category();
        }
        page = switch (state.tab() == null ? "" : state.tab()) {
            case "friends" -> Page.FRIENDS;
            case "configs" -> Page.CONFIGS;
            case "activity" -> Page.ACTIVITY;
            default -> Page.FEATURES;
        };
        search.setLength(0);
        if (state.searchQuery() != null) {
            search.append(state.searchQuery());
        }
        gridScroll = (float) state.scroll();
        refreshFeatures();
    }

    @Override
    public String lang(String key) {
        return context.localization().get(key);
    }

    @Override
    public String widgetText(String key) {
        return lang(widgetKeys.computeIfAbsent(key, name -> "gui.style5." + name));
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
