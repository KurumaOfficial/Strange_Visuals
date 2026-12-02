package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTheme.MenuBlur;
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
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Style7Anim;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Icons;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.menu.Style7Rows.Style7Row;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;

/**
 * The style 7 layout: style 7's click menu ({@code ClickGuiScreen}). A window 425 by 250, radius
 * 10 (4 % of its height), centred and drawn at style 7's default size of 120 % (less where the screen
 * is too small), opening from 92 % over 220 ms (emphasized decelerate). At its left a sidebar 100
 * wide: the client's mark and name, a page switcher with arrows and dots, the page's categories 20
 * high and 23 apart under a sliding accent indicator, and the profile card at the foot. At its
 * right a top bar 27 high with the category (icon, name and description) and the search, and under
 * it the category's modules: cards in two columns laid out as style 7 lays them (each new card in the
 * shorter column), 33 high, opening into their settings with a right click, toggled with a left
 * one and bound with the middle button; a scrollbar 2.5 wide at the window's right edge.
 *
 * <p>Departures, each for parity or because Kuruma lacks the part: style 7's pages hold its categories
 * (render, player, HUD, configs; waypoints, friends, events; models, cosmetics); here they hold
 * Kuruma's feature categories, then its configs, friends, themes and the HUD editor, so every Kuruma
 * layout shows the same pages (ADR-0026). Style 7's cloud configs, events, models and its account
 * popup are not Kuruma's; the profile card opens the shared palette controls or the themes page
 * and shows the current player's face and name. Configs and friends have
 * dedicated grids backed by the common page models (ADR-0147). Themes use the shared page.
 */
public final class Style7MenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    static final float WIDTH = 425;
    static final float HEIGHT = 250;
    private static final float PANEL = 100;
    private static final float PAD = 5;
    private static final float TOP_BAR = 27;
    private static final float RADIUS = HEIGHT * 0.04f;
    private static final float CONTENT_INSET = 8;
    private static final float CONTENT_LEFT = PANEL + PAD;
    private static final float CONTENT_RIGHT = WIDTH - 13.333f;
    private static final float CONTENT_WIDTH = CONTENT_RIGHT - CONTENT_LEFT;
    private static final float MODULE_TOP = CONTENT_INSET + TOP_BAR + PAD;
    private static final float SEARCH_WIDTH = CONTENT_WIDTH * 0.36666667f;
    private static final float INFO_WIDTH = CONTENT_WIDTH - SEARCH_WIDTH - PAD;
    private static final float SEARCH_X = CONTENT_LEFT + INFO_WIDTH + PAD;
    private static final float COLUMN_WIDTH = Math.max((CONTENT_WIDTH - PAD) * 0.5f, 0);
    private static final float DEFAULT_SCALE = 1.2f;
    private static final float CATEGORY_SHIFT = 17;
    private static final int PER_PAGE = 4;

    private enum Kind { FEATURES, CONFIGS, FRIENDS, THEMES, ACTIVITY, HUD }

    /** A sidebar entry: a feature category or one of Kuruma's other pages. */
    private final class Entry {
        final Kind kind;
        final FeatureCategory category;
        final String glyph;
        final Style7Font font;
        final List<Card> cards = new ArrayList<>();
        final LinkedHashMap<Card, Boolean> shown = new LinkedHashMap<>();
        final Style7Anim state = new Style7Anim();
        final Style7Anim scroll = new Style7Anim();
        final Style7Anim empty = new Style7Anim();
        float scrollTarget;
        float scrollValue;
        float scrollMax;
        float contentHeight;
        float viewHeight;
        String signature = "";
        String name = "";
        String description = "";

        Entry(Kind kind, FeatureCategory category, String glyph, Style7Font font) {
            this.kind = kind;
            this.category = category;
            this.glyph = glyph;
            this.font = font;
        }

        String key() {
            return kind == Kind.FEATURES ? category.name().toLowerCase(Locale.ROOT) : kind.name().toLowerCase(Locale.ROOT);
        }
    }

    /** Style 7's {@code ModuleSettingsPanel} and its place in the list. */
    private final class Card {
        static final float HEADER = 33;
        static final float SETTING_GAP = 4;
        final Feature feature;
        final List<Style7Row> rows;
        final Style7Anim openAnim = new Style7Anim();
        final Style7Anim bindMenuAnim = new Style7Anim();
        final Style7Anim bindWidthAnim = new Style7Anim();
        final Style7Anim enableAnim;
        final Style7Anim hoverAnim = new Style7Anim();
        final Style7Anim presence = new Style7Anim();
        boolean expanded;
        boolean expandedBeforeBind;
        boolean bindMenuOpen;
        boolean present;
        float column;
        float targetY;
        float prepared = -1;
        float x;
        float y;
        float width;
        float height;
        float alpha = 1;
        float viewTop = Float.NEGATIVE_INFINITY;
        float viewBottom = Float.POSITIVE_INFINITY;
        String name = "";
        String description = "";
        String fittedName = "";
        String fittedDescription = "";
        // The layout of this frame (ModuleComponentLayoutSnapshot).
        float bindProgress;
        float contentVisibility;
        float effectiveOpen;
        float settingsHeight;
        float[] visibility;
        float[] heights;

        Card(Feature feature) {
            this.feature = feature;
            this.rows = Style7Rows.of(feature.settingList(), Style7MenuScreen.this);
            this.enableAnim = new Style7Anim(catalog.isEnabled(feature.id()) ? 1.0f : 0.0f);
            this.visibility = new float[rows.size()];
            this.heights = new float[rows.size()];
        }

        /** Style 7's {@code calculateLayout}: the module's height for this frame. */
        float layout() {
            float open = openAnim.animate(expanded ? 1.0f : 0.0f, 250.0f, Style7Anim.EMPHASIZED_DECELERATE);
            bindProgress = bindMenuAnim.animate(bindMenuOpen ? 1.0f : 0.0f, 240.0f, Style7Anim.STANDARD_DECELERATE);
            contentVisibility = Math.clamp(1.0f - bindProgress, 0.0f, 1.0f);
            effectiveOpen = open * contentVisibility;
            float total = 0.0f;
            boolean any = false;
            for (int i = 0; i < rows.size(); i++) {
                Style7Row row = rows.get(i);
                float vis = row.visibleProgress();
                float h = row.height();
                visibility[i] = vis;
                heights[i] = h;
                if (vis <= 0.001f) {
                    continue;
                }
                if (any) {
                    total += SETTING_GAP * vis;
                }
                total += h * vis;
                any = true;
            }
            settingsHeight = Math.max(total, 0.0f);
            return HEADER + (settingsHeight > 0.001f ? (PAD + settingsHeight) * effectiveOpen : 0.0f);
        }

        boolean overHeader(double mx, double my) {
            return Style7Rows.inside(mx, my, x, y, width, HEADER);
        }

        boolean over(double mx, double my) {
            return Style7Rows.inside(mx, my, x, y, width, height);
        }
    }

    private final GuiThemeContext context;
    private final MenuPaint paint;
    private final Style7Tones tones = new Style7Tones();
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final String widgetPrefix;
    private final Style7NamesPanel friends;
    private final ActivityPage activity;
    private final Style7NamesPanel profiles;
    private final ThemesPage themes;
    private final Style7PalettePopup palettePopup;
    private final Field search = new Field(ignored -> true, 48);
    private final List<Entry> entries = new ArrayList<>();
    private final List<List<Entry>> pages = new ArrayList<>();
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final Style7Anim openAnim = new Style7Anim();
    private final Style7Anim avatarHover = new Style7Anim();
    private final Style7Anim pageAnim = new Style7Anim(1);
    private final Style7Anim indicatorX = new Style7Anim();
    private final Style7Anim indicatorY = new Style7Anim();
    private final Style7Anim indicatorW = new Style7Anim();
    private final Style7Anim indicatorH = new Style7Anim();
    private final Style7Anim categoryAnim = new Style7Anim(1);
    private final Style7Anim headerText = new Style7Anim(1);
    private final Style7Anim searchFocus = new Style7Anim();
    private final Style7Anim placeholderAnim = new Style7Anim(1);
    private final Style7Anim switcherHover = new Style7Anim();
    private final Style7Anim leftArrow = new Style7Anim();
    private final Style7Anim rightArrow = new Style7Anim();
    private final Style7Anim[] dots;
    private final Style7Anim barShown = new Style7Anim();
    private final Style7Anim barHover = new Style7Anim();
    private final Style7Anim barHeight = new Style7Anim();
    private final Style7Anim barY = new Style7Anim();
    private ItemThemesPage items;
    private Entry current;
    private Entry next;
    private Entry headerShown;
    private Entry headerPrevious;
    private int page;
    private Integer previousPage;
    private int switchDirection;
    private boolean indicatorReady;
    private String placeholder = "";
    private String placeholderPrevious = "";
    private float pageScroll;
    private float pageHeight;
    private float scale = DEFAULT_SCALE;
    private float originX;
    private float originY;
    private double pointerX;
    private double pointerY;
    private boolean closing;
    /** The menu is to be copied for the world (ADR-0399): it stays whole until the frame that is copied is drawn. */
    private ClientTheme.MenuGhost ghostClose;
    private boolean ghostAsked;
    private boolean draggingBar;
    private float barGrab;
    private float[] barState;
    private long lastTransfer;
    private String language;
    private dev.kuruma.api.client.DesignPreset design;

    public Style7MenuScreen(GuiThemeContext context, MenuPaint paint, String widgetPrefix) {
        super(context);
        this.context = context;
        this.paint = paint;
        this.widgetPrefix = widgetPrefix;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.friends = new Style7NamesPanel(new FriendsPage(this, context.services().require(Friends.class)), false);
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        this.profiles = new Style7NamesPanel(new ProfilesPage(this, context.services().require(ConfigProfiles.class)), true);
        this.themes = new ThemesPage(this, context, this);
        this.palettePopup = Style7PalettePopup.create(catalog, this, () -> select(entryOf(Kind.THEMES)));
        List<Entry> featurePages = new ArrayList<>();
        for (FeatureCategory kind : FeatureCategory.values()) {
            Entry entry = new Entry(Kind.FEATURES, kind, Style7Icons.glyph(kind), Style7Icons.font(kind));
            for (Feature feature : catalog.all()) {
                if (feature.visibleInMenu() && feature.category() == kind) {
                    entry.cards.add(new Card(feature));
                }
            }
            if (!entry.cards.isEmpty()) {
                featurePages.add(entry);
            }
        }
        for (int i = 0; i < featurePages.size(); i += PER_PAGE) {
            pages.add(new ArrayList<>(featurePages.subList(i, Math.min(featurePages.size(), i + PER_PAGE))));
        }
        // The sidebar holds four entries a page: the activity page takes the free place of the last
        // category page, or a page of its own when that one is full.
        Entry activityEntry = new Entry(Kind.ACTIVITY, null, "M", Style7Font.ICON);
        if (!pages.isEmpty() && pages.getLast().size() < PER_PAGE) {
            pages.getLast().add(activityEntry);
        } else {
            pages.add(new ArrayList<>(List.of(activityEntry)));
        }
        pages.add(List.of(new Entry(Kind.CONFIGS, null, "e", Style7Font.ICON), new Entry(Kind.FRIENDS, null, "w", Style7Font.ICON),
            new Entry(Kind.THEMES, null, "u", Style7Font.ICON2), new Entry(Kind.HUD, null, "F", Style7Font.ICON)));
        for (List<Entry> list : pages) {
            entries.addAll(list);
        }
        current = entries.getFirst();
        current.state.snap(1);
        headerShown = current;
        dots = new Style7Anim[pages.size()];
        for (int i = 0; i < dots.length; i++) {
            dots[i] = new Style7Anim(i == page ? 1 : 0);
        }
        names();
    }

    // --- geometry --------------------------------------------------------------------------------

    /** Style 7's {@code fitMenuScale}: its size, at most what leaves 8 at each side of the screen. */
    private float fitScale() {
        float fit = Math.max(Math.min((width - 16.0f) / WIDTH, (height - 16.0f) / HEIGHT), 0.01f);
        return Math.clamp(DEFAULT_SCALE, 0.01f, fit);
    }

    /** Style 7's {@code categorySlot}: the place of the {@code index}th category. */
    private static float[] slot(float index) {
        return new float[] {7, 66 + index * (20 + 3), PANEL - 14, 20};
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        paint.graphics(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        tones.update(paint.look(), context.theme());
        String currentLanguage = context.localization().language();
        if (!currentLanguage.equals(language) || design != context.theme().guiDesign()) {
            language = currentLanguage;
            design = context.theme().guiDesign();
            names();
        }
        float open = Math.clamp(openAnim.animate(closing ? 0 : 1, 220.0f, Style7Anim.EMPHASIZED_DECELERATE), 0.0f, 1.0f);
        if (closing && open <= 0.02f) {
            super.onClose();
            return;
        }
        scale = Math.max(fitScale() * (0.92f + 0.07999998f * open), 0.01f);
        originX = width * 0.5f;
        originY = height * 0.5f;
        pointerX = (mouseX - originX) / scale + WIDTH / 2;
        pointerY = (mouseY - originY) / scale + HEIGHT / 2;
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8, open);
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(originX, originY).scale(scale, scale).translate(-WIDTH / 2, -HEIGHT / 2);
        float avatar = Math.clamp(avatarHover.animate(!closing && Style7Rows.inside(pointerX, pointerY, 7, HEIGHT - 31, PANEL - 14,
            22) ? 1 : 0, 180.0f, Style7Anim.STANDARD_DECELERATE), 0.0f, 1.0f);
        float categoryAlpha = categoryAlpha();
        drawBackground(graphics, open);
        drawHeader(graphics, open);
        drawProfile(graphics, open, avatar);
        drawSwitcher(graphics, open);
        drawSidebar(graphics, open);
        float shift = (1.0f - categoryAlpha) * CATEGORY_SHIFT;
        drawContent(graphics, open * categoryAlpha, shift);
        drawTopBar(graphics, open);
        drawScrollbar(graphics, open * categoryAlpha);
        if (palettePopup != null && palettePopup.open()) {
            palettePopup.draw(graphics, tones, pointerX, pointerY);
        }
        graphics.pose().popMatrix();
        if (ghostClose != null && !ghostAsked) {
            ghostAsked = true;
            float panelWidth = WIDTH * scale;
            float panelHeight = HEIGHT * scale;
            MenuGhost.request(this, context.services().require(WorldRender.class),
                context.services().require(WorldProjection.class), originX - panelWidth / 2, originY - panelHeight / 2,
                panelWidth, panelHeight, ghostClose.hold(), ghostClose.fade(), ghostClose.distance(), super::onClose);
            closing = true;
        }
    }

    /** Style 7's {@code SelectionTransition}: out over 70 ms, the new category in over 90 ms. */
    private float categoryAlpha() {
        float alpha;
        if (next != null) {
            alpha = categoryAnim.animate(0.0f, 70.0f, Style7Anim.STANDARD_ACCELERATE);
            if (alpha <= 0.05f) {
                current = next;
                next = null;
                pageScroll = 0;
            }
        } else {
            alpha = categoryAnim.animate(1.0f, 90.0f, Style7Anim.STANDARD_DECELERATE);
        }
        if (alpha <= 0.5f) {
            draggingBar = false;
        }
        return alpha;
    }

    private void drawBackground(GuiGraphics graphics, float open) {
        tones.panelGlow(graphics, 0, 0, WIDTH, HEIGHT, RADIUS, 1, open, paint.look().glowLevel(context.theme()));
        Style7Look.blurred(graphics, 0, 0, WIDTH, HEIGHT, RADIUS, Style7Look.ALL_CORNERS,
            tones.panel((tones.panel >>> 24) / 255.0f * open));
        Style7Look.blurred(graphics, 0, 0, PANEL, HEIGHT, RADIUS, Style7Look.LEFT_CORNERS, tones.surface(tones.surfaceDefault() * open));
    }

    private void drawHeader(GuiGraphics graphics, float open) {
        float mark = 14.5f;
        float top = 11.5f;
        Draw.sprite(graphics, BrandMark.GUI, 11.0f, top, mark, mark, tones.accent(open));
        float left = 27.2f;
        float nameSize = 6.2f;
        float versionSize = 4.8f;
        float gap = 0.8f;
        float textTop = top + (mark - (nameSize + gap + versionSize)) * 0.5f;
        String name = fit(Style7Font.MEDIUM, clientName(), nameSize, PANEL - left - PAD);
        Style7Look.text(graphics, Style7Font.MEDIUM, name, left, textTop, nameSize, tones.accent(open));
        Style7Look.text(graphics, Style7Font.REGULAR, "1.21.11", left, textTop + nameSize + gap, versionSize,
            Style7Tones.withAlpha(0xFF5F646E, open * 0.8f));
    }

    /**
     * Style 7's {@code BoxMeshRenderer}: a blurred surface with a hairline, drawn on the screen's own
     * scale (its radius scaled down with the box) so its edge is as soft as at the GUI's scale.
     */
    private void boxMesh(GuiGraphics graphics, float x, float y, float w, float h, float radius, float alpha) {
        if (w <= 0 || h <= 0 || alpha <= 0) {
            return;
        }
        float x0 = originX + (x - WIDTH / 2) * scale;
        float y0 = originY + (y - HEIGHT / 2) * scale;
        float x1 = originX + (x + w - WIDTH / 2) * scale;
        float y1 = originY + (y + h - HEIGHT / 2) * scale;
        float sw = x1 - x0;
        float sh = y1 - y0;
        float r = radius * Math.min(sw / w, sh / h);
        graphics.pose().pushMatrix();
        graphics.pose().identity();
        Style7Look.blurred(graphics, x0, y0, sw, sh, r, tones.surface(tones.surfaceDefault() * alpha), 1.0f,
            tones.title(0.055f * alpha));
        graphics.pose().popMatrix();
    }

    private void drawProfile(GuiGraphics graphics, float open, float hover) {
        float x = 7;
        float y = HEIGHT - 31;
        float w = PANEL - 14;
        float h = 22;
        boxMesh(graphics, x, y, w, h, 5.5f, open);
        float face = 14;
        float faceX = x + 4;
        float faceY = y + (h - face) * 0.5f;
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            Draw.face(graphics, player.getSkin().body().texturePath(), faceX, faceY, face, 3.5f,
                Style7Tones.withAlpha(0xFFFFFFFF, open));
        } else {
            Style7Look.rect(graphics, faceX, faceY, face, face, 3.5f, 40 << 16 | 45 << 8 | 55 | (int) (200 * open) << 24);
        }
        float gearSize = 6;
        float gearX = x + w - 8.5f - Style7Look.width(Style7Font.ICON, "f", gearSize);
        float gearY = y + (h - gearSize) * 0.5f;
        float textX = faceX + face + 3.5f;
        float room = gearX - textX - 3.0f;
        String user = player != null ? player.getGameProfile().name() : clientName();
        Style7Look.pushClip(graphics, textX, y, Math.max(room, 0), h);
        Style7Look.text(graphics, Style7Font.MEDIUM, user, textX, y + 3.8f, 6.0f, Style7Tones.withAlpha(0xFFFFFFFF, open));
        Style7Look.text(graphics, Style7Font.REGULAR, clientName(), textX, y + 12.0f, 4.8f,
            Style7Tones.withAlpha(0xFF5F646E, open * 0.85f));
        Style7Look.popClip();
        Style7Look.text(graphics, Style7Font.ICON, "f", gearX, gearY, gearSize,
            Style7Tones.withAlpha(Style7Tones.lerp(0xFF6E737D, 0xFFFFFFFF, hover * 0.5f), open));
    }

    /** Style 7's {@code ModuleComponent}: the page switcher, arrows at either end and a dot for each page. */
    private void drawSwitcher(GuiGraphics graphics, float open) {
        int count = pages.size();
        if (count <= 1) {
            return;
        }
        float x = 7;
        float y = 36;
        float w = PANEL - 14;
        float h = 22;
        boolean over = Style7Rows.inside(pointerX, pointerY, x, y, w, h);
        switcherHover.animate(over ? 1 : 0, 180.0f, Style7Anim.STANDARD_DECELERATE);
        boxMesh(graphics, x, y, w, h, 5.5f, open);
        float arrow = 8.5f;
        float arrowY = y + (h - arrow) * 0.5f;
        float leftLit = leftArrow.animate(Style7Rows.inside(pointerX, pointerY, x, y, 18, h) ? 1 : 0, 140.0f,
            Style7Anim.STANDARD_DECELERATE);
        Style7Look.text(graphics, Style7Font.ICON2, "<", x + 8.5f, arrowY, arrow,
            Style7Tones.withAlpha(Style7Tones.lerp(0xFF646973, 0xFFFFFFFF, leftLit), open));
        float[] widths = new float[count];
        float[] alphas = new float[count];
        int[] colors = new int[count];
        float total = 0;
        for (int i = 0; i < count; i++) {
            float sel = dots[i].animate(i == page ? 1 : 0, 220.0f, Style7Anim.STANDARD_DECELERATE);
            widths[i] = 3.6f + (10.8f - 3.6f) * sel;
            alphas[i] = (0.5f + 0.5f * sel) * open;
            colors[i] = Style7Tones.lerp(0xFF50555F, 0xFFFFFFFF, sel);
            total += widths[i];
        }
        total += 4.0f * (count - 1);
        float dotX = x + (w - total) * 0.5f;
        float dotY = y + (h - 3.6f) * 0.5f;
        for (int i = 0; i < count; i++) {
            Style7Look.rect(graphics, dotX, dotY, widths[i], 3.6f, 1.2f, Style7Tones.withAlpha(colors[i], alphas[i]));
            dotX += widths[i] + 4.0f;
        }
        float rightLit = rightArrow.animate(Style7Rows.inside(pointerX, pointerY, x + w - 18, y, 18, h) ? 1 : 0, 140.0f,
            Style7Anim.STANDARD_DECELERATE);
        Style7Look.text(graphics, Style7Font.ICON2, ">", x + w - 8.5f - arrow * 0.5f, arrowY, arrow,
            Style7Tones.withAlpha(Style7Tones.lerp(0xFF646973, 0xFFFFFFFF, rightLit), open));
    }

    private void drawSidebar(GuiGraphics graphics, float open) {
        float progress = pageAnim.animate(1.0f, 130.0f, Style7Anim.STANDARD_DECELERATE);
        boolean switching = previousPage != null && progress < 0.999f;
        if (!switching) {
            previousPage = null;
            switchDirection = 0;
        }
        float pageOffset = -(10.0f + PAD * 0.5f) * switchDirection;
        float activeOffset = switching ? -pageOffset * (1.0f - progress) : 0.0f;
        Style7Look.pushClip(graphics, -1, 61, PANEL + 2, HEIGHT - 33 - 61);
        Entry selected = next != null ? next : current;
        List<Entry> shown = pages.get(page);
        int index = Math.max(shown.indexOf(selected), 0);
        float[] target = slot(index);
        float ix;
        float iy;
        float iw;
        float ih;
        if (!indicatorReady) {
            indicatorReady = true;
            ix = indicatorX.snap(target[0]);
            iy = indicatorY.snap(target[1]);
            iw = indicatorW.snap(target[2]);
            ih = indicatorH.snap(target[3]);
        } else {
            ix = indicatorX.animate(target[0], 140.0f, Style7Anim.STANDARD_DECELERATE);
            iy = indicatorY.animate(target[1], 140.0f, Style7Anim.STANDARD_DECELERATE);
            iw = indicatorW.animate(target[2], 140.0f, Style7Anim.STANDARD_DECELERATE);
            ih = indicatorH.animate(target[3], 140.0f, Style7Anim.STANDARD_DECELERATE);
        }
        Style7Look.rect(graphics, ix + activeOffset, iy, iw, ih, 4.0f, tones.accent(shown.contains(selected) ? open : 0));
        if (switching) {
            float previousAlpha = open * (1.0f - progress);
            drawItems(graphics, pages.get(previousPage), pageOffset * progress, previousAlpha, selected);
        }
        drawItems(graphics, shown, activeOffset, open * (switching ? progress : 1.0f), selected);
        Style7Look.popClip();
    }

    /** Style 7's {@code CategoryComponent}: an icon 7 and a name 6.8, grey, dark over the indicator (250 ms). */
    private void drawItems(GuiGraphics graphics, List<Entry> list, float offset, float alpha, Entry selected) {
        for (int i = 0; i < list.size(); i++) {
            Entry entry = list.get(i);
            float[] s = slot(i);
            float x = s[0] + offset;
            float y = s[1];
            float h = s[3];
            float active = entry.state.animate(entry == selected ? 1 : 0, 250.0f, Style7Anim.EMPHASIZED_DECELERATE);
            int mixed = Style7Tones.lerp(0xFF737882, 0xFF141619, active);
            int color = Style7Tones.withAlpha(mixed, (mixed >>> 24) / 255.0f * alpha);
            float iconSize = 7.0f;
            float iconX = x + 7.0f;
            Style7Look.text(graphics, entry.font, entry.glyph, iconX, y + (h - iconSize) * 0.5f, iconSize, color);
            float nameSize = 6.8f;
            Style7Look.text(graphics, Style7Font.MEDIUM, entry.name, iconX + iconSize + 6.0f, y + (h - nameSize) * 0.5f - 0.8f,
                nameSize, color);
        }
    }

    private void drawTopBar(GuiGraphics graphics, float open) {
        float top = CONTENT_INSET;
        Style7Look.bordered(graphics, CONTENT_LEFT, top, INFO_WIDTH, TOP_BAR, 4.0f, tones.surface(0.01f * open), 1.0f,
            tones.surface(0.06f * open));
        Entry shown = next != null ? next : current;
        if (shown != headerShown) {
            headerPrevious = headerShown;
            headerShown = shown;
            headerText.snap(0);
        }
        float t = Math.clamp(headerText.animate(1.0f, 190.0f, Style7Anim.STANDARD_DECELERATE), 0.0f, 1.0f);
        if (headerPrevious != null) {
            drawCategoryContent(graphics, headerPrevious, open * (1.0f - t), -2.0f * t);
        }
        drawCategoryContent(graphics, headerShown, open * t, 2.0f * (1.0f - t));
        if (t >= 0.999f) {
            headerPrevious = null;
        }
        drawSearch(graphics, open);
    }

    private void drawCategoryContent(GuiGraphics graphics, Entry entry, float alpha, float offset) {
        if (alpha <= 0.001f) {
            return;
        }
        float iconSize = TOP_BAR * 0.35f;
        float nameSize = TOP_BAR * 0.25f;
        float iconX = CONTENT_LEFT + PAD * 1.5f;
        float iconY = CONTENT_INSET + (TOP_BAR - iconSize) * 0.5f + offset;
        float iconWidth = Style7Look.width(entry.font, entry.glyph, iconSize);
        float nameX = iconX + iconWidth + PAD;
        float textY = CONTENT_INSET + (TOP_BAR - nameSize) * 0.46f + offset;
        float right = CONTENT_LEFT + INFO_WIDTH - PAD * 1.5f;
        float minGap = Math.max(INFO_WIDTH * 0.05f, 6.0f);
        float descLeft = nameX + PAD + minGap;
        float room = Math.max(right - descLeft, 0.0f);
        float least = Math.min(Math.max(INFO_WIDTH * 0.34f, 0.0f), room);
        float grow = Math.clamp((Math.max(scale, 0.01f) - 0.75f) / 0.35f, 0.0f, 1.0f);
        float descWidth = least + (room - least) * grow;
        float descX = Math.max(right - descWidth, descLeft);
        Style7Look.text(graphics, entry.font, entry.glyph, iconX, iconY, iconSize, tones.icon(0.86f * alpha));
        Style7Look.text(graphics, Style7Font.MEDIUM, entry.name, nameX, textY, nameSize, tones.title(0.86f * alpha));
        float width = Style7Look.width(Style7Font.MEDIUM, entry.description, nameSize);
        Style7Look.text(graphics, Style7Font.MEDIUM, entry.description, descX + descWidth - width, textY, nameSize,
            tones.value(0.4f * alpha));
    }

    private void drawSearch(GuiGraphics graphics, float alpha) {
        Field input = searchField();
        if (input == null) {
            return;
        }
        float focus = Math.clamp(searchFocus.animate(input.typing() ? 1 : 0, 190.0f, Style7Anim.STANDARD_DECELERATE), 0, 1);
        float top = CONTENT_INSET;
        Style7Look.bordered(graphics, SEARCH_X, top, SEARCH_WIDTH, TOP_BAR, 4.0f, tones.surface((0.01f + 0.03f * focus) * alpha),
            1.0f, tones.title((0.07f + 0.06f * focus) * alpha));
        float size = TOP_BAR * 0.24f;
        float textX = SEARCH_X + PAD * 1.3f;
        float textY = top + (TOP_BAR - size) * 0.46f;
        String query = input.text();
        String shown = query.isBlank() ? " " : query;
        float shownWidth = Style7Look.width(Style7Font.MEDIUM, shown, size);
        if (!query.isBlank() || input.typing()) {
            Style7Look.text(graphics, Style7Font.MEDIUM, shown, textX, textY, size,
                query.isBlank() ? tones.value(0.45f * alpha) : tones.title(0.76f * alpha));
        }
        String wanted = query.isBlank() && !input.typing() ? widgetText("search") : "";
        if (!wanted.equals(placeholder)) {
            placeholderPrevious = placeholder;
            placeholder = wanted;
            placeholderAnim.snap(0);
        }
        float t = Math.clamp(placeholderAnim.animate(1.0f, 190.0f, Style7Anim.STANDARD_DECELERATE), 0.0f, 1.0f);
        if (!placeholderPrevious.isEmpty() && t < 0.999f) {
            Style7Look.text(graphics, Style7Font.MEDIUM, placeholderPrevious, textX, textY - 2.0f * t, size,
                tones.value(0.45f * alpha * (1.0f - t)));
        }
        if (!placeholder.isEmpty() && t > 0.001f) {
            Style7Look.text(graphics, Style7Font.MEDIUM, placeholder, textX, textY + 2.0f * (1.0f - t), size,
                tones.value(0.45f * alpha * t));
        }
        if (t >= 0.999f) {
            placeholderPrevious = "";
        }
        Style7Look.text(graphics, Style7Font.ICON, "g", SEARCH_X + SEARCH_WIDTH - PAD * 2.7f, textY + 1.0f, size,
            tones.icon(0.45f * alpha));
        if (input.typing() && System.currentTimeMillis() / 450L % 2L == 0L) {
            Style7Look.text(graphics, Style7Font.MEDIUM, "|", textX + shownWidth + 1.0f, textY, size, tones.title(0.86f * alpha));
        }
    }

    // --- content ---------------------------------------------------------------------------------

    private void drawContent(GuiGraphics graphics, float alpha, float shift) {
        if (items != null) {
            drawShared(graphics, alpha, shift);
            return;
        }
        switch (current.kind) {
            case FEATURES -> drawModules(graphics, current, alpha, shift);
            case CONFIGS, FRIENDS, THEMES, ACTIVITY -> drawShared(graphics, alpha, shift);
            case HUD -> {
            }
        }
    }

    private List<Card> filtered(Entry entry) {
        String query = FeatureSearch.normalise(search.text().strip());
        List<Card> list = new ArrayList<>();
        for (Card card : entry.cards) {
            if (query.isEmpty() || FeatureSearch.matches(card.feature, context.localization(), query)) {
                list.add(card);
            }
        }
        return list;
    }

    /** Style 7's {@code syncModuleStates}: each newly listed card goes to the shorter column. */
    private void sync(Entry entry) {
        List<Card> list = filtered(entry);
        StringBuilder signature = new StringBuilder();
        for (Card card : list) {
            signature.append(card.feature.id()).append('\u0000');
        }
        if (signature.toString().equals(entry.signature)) {
            return;
        }
        entry.signature = signature.toString();
        for (Card card : entry.shown.keySet()) {
            card.present = false;
        }
        float left = 0;
        float right = 0;
        for (Card card : list) {
            if (!entry.shown.containsKey(card)) {
                entry.shown.put(card, true);
            }
            card.present = true;
            float h = card.prepared > 0 ? card.prepared : card.layout();
            if (left <= right) {
                card.column = 0;
                left += h + PAD;
            } else {
                card.column = 1;
                right += h + PAD;
            }
        }
    }

    /** Style 7's {@code layoutModules}: each column's cards one under another, PAD apart. */
    private float layout(Entry entry) {
        float left = 0;
        float right = 0;
        for (Card card : entry.shown.keySet()) {
            if (!card.present) {
                continue;
            }
            float h = card.layout();
            card.prepared = h;
            if (card.column < 0.5f) {
                card.targetY = left;
                left += h + PAD;
            } else {
                card.targetY = right;
                right += h + PAD;
            }
        }
        for (Card card : entry.shown.keySet()) {
            if (!card.present) {
                card.prepared = card.layout();
            }
        }
        return Math.max(Math.max(left, right) - PAD, 0);
    }

    private void drawModules(GuiGraphics graphics, Entry entry, float alpha, float shift) {
        float left = CONTENT_LEFT;
        float top = MODULE_TOP + shift;
        float w = CONTENT_WIDTH;
        float h = Math.max(HEIGHT + shift - top - PAD, 0);
        float columnWidth = Math.max((w - PAD) * 0.5f, 0);
        sync(entry);
        float total = layout(entry);
        entry.contentHeight = total;
        entry.viewHeight = h;
        entry.scrollMax = Math.max(total - h, 0);
        updateScroll(entry);
        float offset = -entry.scrollValue;
        Style7Look.pushClip(graphics, left, top, w, h);
        float bottom = top + h;
        Iterator<Map.Entry<Card, Boolean>> it = entry.shown.entrySet().iterator();
        while (it.hasNext()) {
            Card card = it.next().getKey();
            float p = Math.clamp(card.presence.animate(card.present ? 1 : 0, 190.0f, Style7Anim.STANDARD_DECELERATE), 0, 1);
            if (!card.present && p <= 0.001f) {
                it.remove();
                continue;
            }
            float y = top - offset + card.targetY + (1.0f - p) * 5.0f;
            card.alpha = alpha * p;
            card.x = left + card.column * (columnWidth + PAD);
            card.y = y;
            card.width = columnWidth;
            card.height = card.prepared;
            card.viewTop = top;
            card.viewBottom = bottom;
            if (y + card.height > top && y < bottom) {
                drawCard(graphics, card);
            }
        }
        Style7Look.popClip();
        float empty = Math.clamp(entry.empty.animate(filtered(entry).isEmpty() ? 1 : 0, 190.0f,
            Style7Anim.STANDARD_DECELERATE), 0, 1);
        if (empty > 0.001f) {
            float textSize = 12.0f;
            float yOffset = -Math.max(h - textSize, 0) * 0.1f;
            float textY = top + Math.max(h - textSize, 0) * 0.5f + yOffset;
            Style7Look.centeredText(graphics, Style7Font.MEDIUM, widgetText("empty"), left + w * 0.5f, textY, textSize,
                tones.value(alpha * empty * 0.5f));
        }
    }

    /** Style 7's {@code ScrollUtil}: the value eases to the target over 80 ms (standard accelerate). */
    private void updateScroll(Entry entry) {
        entry.scrollTarget = Math.clamp(entry.scrollTarget, -entry.scrollMax, 0.0f);
        float distance = entry.scrollTarget - (-entry.scrollValue);
        float value = entry.scroll.animate(entry.scrollTarget, 80.0f, Style7Anim.STANDARD_ACCELERATE);
        if (Math.abs(distance) < 0.1f) {
            value = entry.scrollTarget;
        }
        entry.scrollValue = -value;
    }

    private void drawCard(GuiGraphics graphics, Card card) {
        float bind = card.bindProgress;
        float visible = card.contentVisibility;
        float open = card.effectiveOpen;
        boolean enabled = catalog.isEnabled(card.feature.id());
        float on = card.enableAnim.animate(enabled ? 1 : 0, 220.0f, Style7Anim.EMPHASIZED_DECELERATE);
        boolean overHeader = card.overHeader(pointerX, pointerY);
        float hover = Math.clamp(card.hoverAnim.animate(overHeader ? 1 : 0, 180.0f, Style7Anim.STANDARD_DECELERATE), 0, 1);
        float surface = 0.03f + 0.020000001f * on + 0.015f * hover;
        float border = 0.05f + 0.029999997f * on + 0.03f * hover;
        float title = (0.32f + 0.68f * on + 0.12f * hover * (1.0f - on)) * visible;
        float description = (0.16f + 0.34f * on + 0.08f * hover * (1.0f - on)) * visible;
        float a = card.alpha;
        Style7Look.blurred(graphics, card.x, card.y, card.width, card.height, 4.0f, tones.surface(surface * a), 1.0f,
            tones.title(border * a));
        float nameSize = 8.0f;
        float descSize = 5.6f;
        float textX = card.x + PAD * 1.5f;
        float nameY = card.y + PAD * 1.5f;
        float descY = nameY + nameSize + PAD / 1.5f;
        // Kuruma's names and descriptions run longer than style 7's: what would pass the card's padding
        // (or the gear, for the name) ends in an ellipsis instead of running into the next card.
        Style7Look.text(graphics, Style7Font.REGULAR, card.fittedName, textX, nameY, nameSize, tones.title(title * a));
        Style7Look.text(graphics, Style7Font.REGULAR, card.fittedDescription, textX, descY, descSize,
            tones.value(description * a));
        int dot = Style7Tones.withAlpha(Style7Tones.lerp(tones.value, tones.title, on), a * visible);
        Style7Look.rect(graphics, card.x + card.width - PAD * 1.5f, card.y + PAD, 2.5f, 2.5f, 0.3f, dot);
        if (!card.feature.settingList().isEmpty() && visible > 0.01f) {
            float gearSize = 5.5f;
            int gear = Style7Tones.withAlpha(Style7Tones.lerp(tones.icon, tones.title, on), 0.55f * a * visible);
            float gearX = card.x + card.width - PAD * 3.0f;
            float gearY = card.y + PAD * 2.0f;
            float centreX = gearX + Style7Look.width(Style7Font.ICON, "f", gearSize) * 0.5f;
            float centreY = gearY + gearSize * 0.5f;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centreX, centreY).rotate(open * 180.0f * ((float) Math.PI / 180))
                .translate(-centreX, -centreY);
            Style7Look.text(graphics, Style7Font.ICON, "f", gearX, gearY, gearSize, gear);
            graphics.pose().popMatrix();
        }
        if (bind > 0.01f) {
            drawBindMenu(graphics, card, bind);
        }
        if (open <= 0.01f || card.rows.isEmpty() || card.settingsHeight <= 0.001f) {
            return;
        }
        Style7Look.rect(graphics, card.x + PAD + card.width / 2.0f * (1.0f - open), card.y + Card.HEADER - PAD / 2.0f,
            (card.width - PAD * 2.0f) * open, 1.0f, 0.5f, tones.surface(0.12f * a * open));
        float rowX = card.x + PAD * 1.2f;
        float rowWidth = card.width - PAD * 2.4f;
        float rowY = card.y + Card.HEADER + PAD * 0.45f;
        Style7Look.pushClip(graphics, card.x, card.y, card.width, card.height);
        boolean any = false;
        for (int i = 0; i < card.rows.size(); i++) {
            float vis = card.visibility[i];
            if (vis <= 0.001f) {
                continue;
            }
            float h = card.heights[i];
            if (any) {
                rowY += Card.SETTING_GAP * open * vis;
            }
            Style7Row row = card.rows.get(i);
            row.alpha = a * open * vis;
            row.enable = on;
            row.parentOpen = open;
            row.x = rowX;
            row.y = rowY;
            row.width = rowWidth;
            if (rowY + h > card.viewTop && rowY < card.viewBottom) {
                row.render(graphics, tones, pointerX, pointerY);
            }
            rowY += h * open * vis;
            any = true;
        }
        Style7Look.popClip();
    }

    /** {@code text} cut to {@code room} with an ellipsis, in the requested face at {@code size}. */
    private static String fit(Style7Font font, String text, float size, float room) {
        if (Style7Look.width(font, text, size) <= room) {
            return text;
        }
        String ellipsis = "\u2026";
        float limit = room - Style7Look.width(font, ellipsis, size);
        int end = text.length();
        while (end > 0 && Style7Look.width(font, text.substring(0, end), size) > limit) {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, end).stripTrailing() + ellipsis;
    }

    /** Style 7's bind menu over a card's header: "Bind:" and the key in a box at the right. */
    private void drawBindMenu(GuiGraphics graphics, Card card, float progress) {
        float rise = (1.0f - progress) * 4.0f;
        float inset = PAD * 1.15f;
        float x = card.x + inset;
        float y = card.y + PAD * 0.75f + rise;
        float w = Math.max(card.width - inset * 2.0f, 0.0f);
        float h = Math.max(Card.HEADER - PAD * 1.4f, 0.0f);
        if (w <= 0 || h <= 0) {
            return;
        }
        float a = card.alpha;
        int surface = tones.surface(0.04f * a * progress);
        int border = tones.title(0.08f * a * progress);
        int label = tones.value(0.78f * a * progress);
        int keyColor = tones.title(0.92f * a * progress);
        int boxSurface = tones.surface(0.03f * a * progress);
        int boxBorder = tones.title(0.28f * a * progress);
        float labelSize = 7.0f;
        float keySize = 6.8f;
        float padX = 4.8f;
        float padTop = 2.1f;
        float padBottom = 3.2f;
        String text = widgetText("bind");
        int code = catalog.bind(card.feature.id());
        String key = code == KeyBindSetting.UNBOUND ? widgetText("none") : SettingRows.keyName(code).toUpperCase(Locale.ROOT);
        Style7Look.blurred(graphics, x, y, w, h, 3.2f, surface, 1.0f, border);
        float boxHeight = Math.max(keySize + padTop + padBottom, 11.0f);
        float boxY = y + (h - boxHeight) * 0.5f;
        float labelWidth = Style7Look.width(Style7Font.REGULAR, text, labelSize);
        float labelY = boxY + (boxHeight - labelSize) * 0.5f;
        float keyWidth = Style7Look.width(Style7Font.REGULAR, key, keySize);
        float least = 18.0f;
        float side = 5.0f;
        float gap = 2.0f;
        float left = x + side;
        float right = x + w - side;
        float room = Math.max(right - left - labelWidth - gap, 0.0f);
        if (room <= 0.0f) {
            return;
        }
        float min = Math.min(least, room);
        float wanted = Math.clamp(keyWidth + padX * 2.0f, min, room);
        float boxWidth = Math.clamp(card.bindWidthAnim.animate(wanted, 170.0f, Style7Anim.STANDARD_DECELERATE), min, room);
        float boxX = right - boxWidth;
        Style7Look.text(graphics, Style7Font.REGULAR, text, left, labelY, labelSize, label);
        Style7Look.blurred(graphics, boxX, boxY, boxWidth, boxHeight, 3.0f, boxSurface, 1.0f, boxBorder);
        Style7Look.text(graphics, Style7Font.REGULAR, key, boxX + (boxWidth - keyWidth) * 0.5f, boxY + padTop, keySize, keyColor);
    }

    private Style7NamesPanel namesPanel() {
        if (items != null) {
            return null;
        }
        return switch (current.kind) {
            case CONFIGS -> profiles;
            case FRIENDS -> friends;
            default -> null;
        };
    }

    private Field searchField() {
        var names = namesPanel();
        return names != null ? names.filter : current.kind == Kind.FEATURES && items == null ? search : null;
    }

    /** Auxiliary pages in the content area. */
    private void drawShared(GuiGraphics graphics, float alpha, float shift) {
        float top = MODULE_TOP + shift;
        float h = Math.max(HEIGHT + shift - top - PAD, 0);
        clip(graphics, CONTENT_LEFT, top, CONTENT_WIDTH, h);
        int left = Math.round(CONTENT_LEFT + (CONTENT_WIDTH - ThemesPage.CARD_WIDTH) / 2f);
        float pageTop = top + 2 - pageScroll;
        double mx = pointerX;
        double my = pointerY;
        if (items != null) {
            pageHeight = items.draw(paint, left, pageTop, top, h, mx, my);
        } else if (current.kind == Kind.THEMES) {
            pageHeight = themes.draw(paint, left, pageTop, top, top + h, mx, my);
        } else if (current.kind == Kind.ACTIVITY) {
            activity.draw(paint, CONTENT_LEFT, top, CONTENT_WIDTH, h, mx, my, 8);
            pageHeight = 0;
        } else {
            Style7NamesPanel names = namesPanel();
            if (names != null) {
                names.draw(paint, CONTENT_LEFT, top, CONTENT_WIDTH, h, mx, my);
            }
            pageHeight = 0;
        }
        graphics.disableScissor();
        pageScroll = Math.clamp(pageScroll, 0, Math.max(0, pageHeight - h + 4));
    }

    private void clip(GuiGraphics graphics, float x, float y, float w, float h) {
        float sx = originX + (x - WIDTH / 2) * scale;
        float sy = originY + (y - HEIGHT / 2) * scale;
        graphics.pose().pushMatrix();
        graphics.pose().identity();
        graphics.enableScissor((int) Math.floor(sx), (int) Math.floor(sy), (int) Math.ceil(sx + w * scale),
            (int) Math.ceil(sy + h * scale));
        graphics.pose().popMatrix();
    }

    /** Style 7's {@code AnimatedScrollBar}: 2.5 wide at the window's right, a thumb at least 12 high. */
    private void drawScrollbar(GuiGraphics graphics, float alpha) {
        Entry entry = current;
        float content = entry.kind == Kind.FEATURES && items == null ? entry.contentHeight : 0;
        float view = entry.viewHeight;
        float offset = entry.scrollValue;
        float x = WIDTH - PAD * 2.0f;
        float y = MODULE_TOP;
        float w = 2.5f;
        float h = HEIGHT - MODULE_TOP - PAD * 2.0f;
        boolean needed = content > view + 0.5f && h > 0;
        float shown = Math.clamp(barShown.animate(needed ? 1 : 0, 200.0f, Style7Anim.STANDARD_DECELERATE), 0, 1);
        float thumb = !needed ? h : Math.clamp(h * (view / content), 12.0f, h);
        float travel = Math.max(h - thumb, 0);
        float max = Math.max(content - view, 0);
        float progress = !needed || max <= 0 ? 0 : Math.clamp(offset / max, 0, 1);
        float thumbTarget = y + travel * progress;
        float thumbHeight = Math.clamp(barHeight.animate(thumb, 180.0f, Style7Anim.STANDARD_DECELERATE), 0, h);
        float thumbY = Math.clamp(barY.animate(thumbTarget, 120.0f, Style7Anim.STANDARD_DECELERATE), y,
            Math.max(y + h - thumbHeight, y));
        boolean over = draggingBar || Style7Rows.inside(pointerX, pointerY, x, y, w, h);
        float lit = Math.clamp(barHover.animate(over && needed ? 1 : 0, 160.0f, Style7Anim.STANDARD_DECELERATE), 0, 1);
        float drawn = w + lit;
        float left = x - (drawn - w) * 0.5f;
        float a = alpha * shown;
        Style7Look.blurred(graphics, left, y, drawn, h, 1.0f, Style7Look.ALL_CORNERS, tones.surface((0.07f + 0.035f * lit) * a));
        Style7Look.blurred(graphics, left, thumbY, drawn, thumbHeight, 1.0f, Style7Look.ALL_CORNERS,
            tones.title((0.35f + 0.35f * lit) * a));
        barState = new float[] {left, y, drawn, h, thumbY, thumbHeight, needed ? 1 : 0};
        if (draggingBar && needed) {
            float t = travel <= 0 ? 0 : Math.clamp((float) (pointerY - barGrab - y) / travel, 0, 1);
            entry.scrollTarget = -max * t;
        }
    }

    // --- names -----------------------------------------------------------------------------------

    private void names() {
        for (Entry entry : entries) {
            if (entry.kind == Kind.FEATURES) {
                entry.name = lang(entry.category.nameKey());
                entry.description = widgetText("category." + entry.key() + ".desc");
                for (Card card : entry.cards) {
                    card.name = lang(card.feature.nameKey());
                    String description = context.localization().get(card.feature.descriptionKey());
                    card.description = description.equals(card.feature.descriptionKey()) ? "" : description;
                    float nameRoom = COLUMN_WIDTH - PAD * 1.5f
                        - (card.feature.settingList().isEmpty() ? PAD * 1.5f : PAD * 3.0f + 3.0f);
                    card.fittedName = fit(Style7Font.REGULAR, card.name, 8.0f, nameRoom);
                    card.fittedDescription = fit(Style7Font.REGULAR, card.description, 5.6f, COLUMN_WIDTH - PAD * 3.0f);
                }
                entry.cards.sort(Comparator.comparing((Card card) -> card.name, String.CASE_INSENSITIVE_ORDER));
                entry.signature = "";
            } else {
                entry.name = widgetText(entry.key());
                entry.description = widgetText("category." + entry.key() + ".desc");
            }
        }
    }

    // --- input -----------------------------------------------------------------------------------

    private double menuX(double x) {
        return (x - originX) / scale + WIDTH / 2;
    }

    private double menuY(double y) {
        return (y - originY) / scale + HEIGHT / 2;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing) {
            return true;
        }
        double x = menuX(event.x());
        double y = menuY(event.y());
        int button = event.button();
        if (palettePopup != null && palettePopup.open()) {
            palettePopup.click(x, y, button);
            return true;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Style7Rows.inside(x, y, 7, HEIGHT - 31, PANEL - 14, 22)) {
            if (palettePopup != null && palettePopup.available()) {
                closeEverything();
                palettePopup.show();
                interfaceSound(InterfaceEvent.GROUP_OPEN);
            } else {
                select(entryOf(Kind.THEMES));
            }
            return true;
        }
        if (current.kind == Kind.FEATURES && items == null && next == null && clickCards(x, y, button)) {
            return true;
        }
        Field input = searchField();
        if (input != null) {
            boolean overSearch = Style7Rows.inside(x, y, SEARCH_X, CONTENT_INSET, SEARCH_WIDTH, TOP_BAR);
            if (overSearch && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                Style7NamesPanel names = namesPanel();
                if (names != null) {
                    names.page.stopTyping();
                }
                input.focus(true);
                return true;
            }
            input.focus(false);
        }
        if (clickSwitcher(x, y)) {
            return true;
        }
        if (Style7Rows.inside(x, y, 0, 61, PANEL, HEIGHT - 33 - 61)) {
            List<Entry> shown = pages.get(page);
            for (int i = 0; i < shown.size(); i++) {
                float[] s = slot(i);
                if (Style7Rows.inside(x, y, s[0], s[1], s[2], s[3])) {
                    select(shown.get(i));
                    return true;
                }
            }
            return true;
        }
        if (barState != null && barState[6] > 0 && Style7Rows.inside(x, y, barState[0] - 2, barState[1], barState[2] + 4,
            barState[3])) {
            draggingBar = true;
            boolean onThumb = y >= barState[4] && y <= barState[4] + barState[5];
            barGrab = onThumb ? (float) (y - barState[4]) : barState[5] * 0.5f;
            return true;
        }
        if (items != null || current.kind != Kind.FEATURES) {
            clickShared(x, y, button);
        }
        return true;
    }

    private Entry entryOf(Kind kind) {
        for (Entry entry : entries) {
            if (entry.kind == kind) {
                return entry;
            }
        }
        return current;
    }

    private boolean clickSwitcher(double x, double y) {
        int count = pages.size();
        if (count <= 1 || !Style7Rows.inside(x, y, 7, 36, PANEL - 14, 22)) {
            return false;
        }
        if (Style7Rows.inside(x, y, 7, 36, 18, 22)) {
            selectPage(page - 1 < 0 ? count - 1 : page - 1, -1);
            return true;
        }
        if (Style7Rows.inside(x, y, 7 + PANEL - 14 - 18, 36, 18, 22)) {
            selectPage(page + 1 >= count ? 0 : page + 1, 1);
            return true;
        }
        float total = 0;
        float[] widths = new float[count];
        for (int i = 0; i < count; i++) {
            widths[i] = 3.6f + (10.8f - 3.6f) * dots[i].current();
            total += widths[i];
        }
        total += 4.0f * (count - 1);
        float dotX = 7 + (PANEL - 14 - total) * 0.5f;
        for (int i = 0; i < count; i++) {
            if (Style7Rows.inside(x, y, dotX - 2.0f, 36, widths[i] + 4.0f, 22)) {
                selectPage(i, Integer.compare(i, page));
                return true;
            }
            dotX += widths[i] + 4.0f;
        }
        return true;
    }

    private void selectPage(int target, int direction) {
        if (target == page) {
            return;
        }
        previousPage = page;
        switchDirection = direction != 0 ? Math.clamp(direction, -1, 1) : target > page ? 1 : -1;
        pageAnim.snap(0);
        page = target;
        List<Entry> shown = pages.get(page);
        Entry selected = next != null ? next : current;
        if (!shown.contains(selected)) {
            for (Entry entry : shown) {
                if (entry.kind != Kind.HUD) {
                    select(entry);
                    break;
                }
            }
        }
    }

    private void select(Entry entry) {
        if (entry.kind == Kind.HUD) {
            context.client().setScreen(new ChatScreen("", false));
            return;
        }
        items = null;
        Entry selected = next != null ? next : current;
        if (entry == selected) {
            return;
        }
        if (entry.kind == Kind.ACTIVITY) {
            activity.open();
        }
        closeEverything();
        next = entry;
        int at = indexOfPage(entry);
        if (at != page) {
            selectPage(at, Integer.compare(at, page));
        }
        interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
    }

    private int indexOfPage(Entry entry) {
        for (int i = 0; i < pages.size(); i++) {
            if (pages.get(i).contains(entry)) {
                return i;
            }
        }
        return page;
    }

    private boolean clickCards(double x, double y, int button) {
        if (!Style7Rows.inside(x, y, CONTENT_LEFT, MODULE_TOP, CONTENT_WIDTH, HEIGHT - MODULE_TOP - PAD)) {
            for (Card card : current.shown.keySet()) {
                for (Style7Row row : card.rows) {
                    row.close();
                }
            }
            return false;
        }
        for (Card card : current.shown.keySet()) {
            if (!card.present || !card.over(x, y)) {
                continue;
            }
            return clickCard(card, x, y, button);
        }
        return false;
    }

    /** Style 7's {@code ModuleSettingsPanel.onMouseClick}. */
    private boolean clickCard(Card card, double x, double y, int button) {
        boolean header = card.overHeader(x, y);
        if (card.bindMenuOpen) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
                closeBindMenu(card);
                return true;
            }
            catalog.setBind(card.feature.id(), button);
            closeBindMenu(card);
            return true;
        }
        if (header && button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
            if (card.feature.bindable()) {
                card.expandedBeforeBind = card.expanded;
                card.bindMenuOpen = true;
                card.expanded = false;
            }
            return true;
        }
        if (card.bindProgress > 0.05f) {
            return true;
        }
        if (header) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                boolean now = !catalog.isEnabled(card.feature.id());
                catalog.setEnabled(card.feature.id(), now);
                interfaceSound(now ? InterfaceEvent.MODULE_ENABLE : InterfaceEvent.MODULE_DISABLE);
                return true;
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && !card.rows.isEmpty()) {
                card.expanded = !card.expanded;
                interfaceSound(InterfaceEvent.GROUP_OPEN);
                return true;
            }
            return true;
        }
        if (card.effectiveOpen <= 0.05f) {
            return true;
        }
        for (Style7Row row : card.rows) {
            if (row.shown()) {
                row.click(x, y, button);
            }
        }
        return true;
    }

    private void closeBindMenu(Card card) {
        if (card.bindMenuOpen) {
            card.bindMenuOpen = false;
            card.expanded = card.expandedBeforeBind;
        }
    }

    private void clickShared(double x, double y, int button) {
        float top = MODULE_TOP;
        float h = HEIGHT - top - PAD;
        Style7NamesPanel names = namesPanel();
        if (!Style7Rows.inside(x, y, CONTENT_LEFT, top, CONTENT_WIDTH, h)) {
            if (names != null) {
                names.stopTyping();
            }
            if (items != null) {
                items.stopTyping();
            }
            return;
        }
        int left = Math.round(CONTENT_LEFT + (CONTENT_WIDTH - ThemesPage.CARD_WIDTH) / 2f);
        float pageTop = top + 2 - pageScroll;
        if (items != null) {
            if (items.click(x, y, left, pageTop, button)) {
                items = null;
            }
        } else if (names != null) {
            if (next == null && !names.click(x, y, button, CONTENT_LEFT, top, CONTENT_WIDTH, h)) {
                names.page.stopTyping();
            }
        } else if (current.kind == Kind.THEMES && button == GLFW.GLFW_MOUSE_BUTTON_LEFT
            && x >= left && x < left + ThemesPage.CARD_WIDTH) {
            themes.choose(y - pageTop);
        }
    }

    private void closeEverything() {
        if (palettePopup != null) {
            palettePopup.close();
        }
        for (Entry entry : entries) {
            for (Card card : entry.cards) {
                closeBindMenu(card);
                for (Style7Row row : card.rows) {
                    row.close();
                }
            }
        }
        friends.stopTyping();
        profiles.stopTyping();
        search.focus(false);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        double x = menuX(event.x());
        double y = menuY(event.y());
        draggingBar = false;
        if (palettePopup != null && palettePopup.open()) {
            palettePopup.release(x, y, event.button());
            return true;
        }
        for (Card card : current.shown.keySet()) {
            if (card.bindProgress > 0.05f || card.effectiveOpen <= 0.05f) {
                continue;
            }
            for (Style7Row row : card.rows) {
                row.release(x, y, event.button());
            }
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (palettePopup != null && palettePopup.open()) {
            return true;
        }
        double x = menuX(mouseX);
        double y = menuY(mouseY);
        if (!Style7Rows.inside(x, y, CONTENT_LEFT, MODULE_TOP, CONTENT_WIDTH, HEIGHT - MODULE_TOP - PAD)) {
            return true;
        }
        Style7NamesPanel names = namesPanel();
        if (current.kind == Kind.FEATURES && items == null) {
            // Style 7's ScrollUtil.scroll: a notch times 2.5 times its speed of 8.
            current.scrollTarget += (float) scrollY * 2.5f * 8.0f;
        } else if (names != null) {
            float height = HEIGHT - MODULE_TOP - PAD;
            if (y < MODULE_TOP + Style7NamesPanel.listHeight(height)) {
                names.scroll(scrollY, height);
            }
        } else {
            pageScroll -= (float) scrollY * 26;
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (closing) {
            return true;
        }
        int key = event.key();
        if (palettePopup != null && palettePopup.open()) {
            palettePopup.key(key, event.hasShiftDown());
            return true;
        }
        for (Card card : current.shown.keySet()) {
            if (card.bindMenuOpen) {
                catalog.setBind(card.feature.id(), key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_BACKSPACE
                    || key == GLFW.GLFW_KEY_DELETE ? KeyBindSetting.UNBOUND : key);
                closeBindMenu(card);
                return true;
            }
        }
        Field input = searchField();
        if (input != null) {
            if (input.typing() && event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
                input.insert(context.client().keyboardHandler.getClipboard());
                return true;
            }
            if (input.key(key, null, null)) {
                return true;
            }
        }
        for (Card card : current.shown.keySet()) {
            if (card.effectiveOpen <= 0.05f) {
                continue;
            }
            for (Style7Row row : card.rows) {
                if (row.shown() && row.listening() && row.key(key)) {
                    return true;
                }
            }
        }
        Style7NamesPanel panel = namesPanel();
        NamesPage names = panel == null ? null : panel.page;
        if (names != null && names.typing() && event.hasControlDown() && key == GLFW.GLFW_KEY_V) {
            names.focusedField().insert(context.client().keyboardHandler.getClipboard());
            return true;
        }
        if (names != null && names.typing() && names.key(key) || items != null && items.typing() && items.key(key)) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && items != null) {
            items = null;
            return true;
        }
        if (event.hasControlDown()) {
            if (key == GLFW.GLFW_KEY_F && input != null) {
                if (names != null) {
                    names.stopTyping();
                }
                input.focus(true);
                return true;
            }
            if (key == GLFW.GLFW_KEY_C || key == GLFW.GLFW_KEY_V) {
                transfer(key == GLFW.GLFW_KEY_C);
                return true;
            }
            if (MenuStylePicker.key(event, context, this)) {
                return true;
            }
        }
        return super.keyPressed(event);
    }

    /** As the other layouts: Ctrl+C copies the pointed feature's settings, Ctrl+V pastes copied ones. */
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

    private Feature pointedFeature() {
        if (current.kind != Kind.FEATURES) {
            return null;
        }
        for (Card card : current.shown.keySet()) {
            if (card.present && card.over(pointerX, pointerY)) {
                return card.feature;
            }
        }
        return null;
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (closing || palettePopup != null && palettePopup.open()) {
            return true;
        }
        int code = event.codepoint();
        Field input = searchField();
        if (input != null && input.type(code)) {
            return true;
        }
        for (Card card : current.shown.keySet()) {
            if (card.effectiveOpen <= 0.05f) {
                continue;
            }
            for (Style7Row row : card.rows) {
                if (row.shown() && row.listening() && row.type(code)) {
                    return true;
                }
            }
        }
        Style7NamesPanel panel = namesPanel();
        NamesPage names = panel == null ? null : panel.page;
        if (names != null && names.type(code) || items != null && items.type(code)) {
            return true;
        }
        return super.charTyped(event);
    }

    // --- screen ----------------------------------------------------------------------------------

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Style 7 draws no backdrop by default ("GUI Background" off).
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void added() {
        super.added();
        openAnim.snap(0);
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (!closing && ghostClose == null) {
            Minecraft game = Minecraft.getInstance();
            ClientTheme.MenuGhost ghost = game.level != null && game.player != null ? context.theme().menuGhost() : null;
            if (ghost != null) {
                ghostClose = ghost;
            } else {
                closing = true;
            }
            closeEverything();
            for (Entry entry : entries) {
                for (Card card : entry.cards) {
                    for (Style7Row row : card.rows) {
                        row.release(0, 0, GLFW.GLFW_MOUSE_BUTTON_LEFT);
                    }
                }
            }
        }
    }

    @Override
    public void removed() {
        MenuGhost.cancel(this);
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        Entry shown = next != null ? next : current;
        FeatureCategory category = shown.kind == Kind.FEATURES ? shown.category : null;
        String tab = switch (shown.kind) {
            case CONFIGS -> "configs";
            case FRIENDS -> "friends";
            case THEMES -> "themes";
            case ACTIVITY -> "activity";
            default -> "features";
        };
        return new MenuState(category, tab, search.text(), 0);
    }

    @Override
    public void restoreState(MenuState state) {
        Entry target = null;
        String tab = state.tab() == null ? "" : state.tab();
        for (Entry entry : entries) {
            if (entry.kind == Kind.FEATURES && entry.category == state.category() && "features".equals(tab)
                || entry.kind == Kind.CONFIGS && "configs".equals(tab)
                || entry.kind == Kind.FRIENDS && "friends".equals(tab)
                || entry.kind == Kind.THEMES && "themes".equals(tab)
                || entry.kind == Kind.ACTIVITY && "activity".equals(tab)) {
                target = entry;
                break;
            }
        }
        if (target != null) {
            current.state.snap(0);
            current = target;
            next = null;
            current.state.snap(1);
            headerShown = current;
            page = indexOfPage(current);
            for (int i = 0; i < dots.length; i++) {
                dots[i].snap(i == page ? 1 : 0);
            }
            indicatorReady = false;
        }
        search.text(state.searchQuery() == null ? "" : state.searchQuery());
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
        return to + (from - to) * (1 - factor);
    }

    @Override
    public void interfaceSound(InterfaceEvent event) {
        context.sounds().playInterface(event);
    }

    @Override
    public void openItemThemes(ItemThemesSetting setting) {
        items = new ItemThemesPage(this, setting);
        pageScroll = 0;
    }
}
