package dev.kuruma.render.menu;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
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
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.StyleUnits;
import dev.kuruma.render.menu.DockRows.DockRow;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * The dock layout: style 6's click menu ({@code ClickGuiScreen}). One panel 411 by 243.5,
 * radius 9.5, centred on the screen, the client's mark 12 above it and a dock of page buttons 12
 * under it - a bar 34 thick holding buttons 22 across, 28 apart, that can be dragged to either
 * side of the panel. The features page shows the categories as tabs over a two-column grid of
 * cards 26 high, 34 apart, each with its name, a switch and, on hover, a key button; a card's
 * settings open in a popover 150 wide beside the panel with an arrow at the card, several at
 * once; the key button opens a popover with the feature's key over it. Pages slide past one
 * another over 350 ms (out-quart); the menu fades in and out over 200 ms (out-expo) over style 6's
 * dark backdrop.
 *
 * <p>The dock includes local GPS waypoints, themes and the HUD editor. Style 6's colour
 * button sets its client colour; here it opens the themes, where the client's colours are chosen.
 * Style 6 draws the menu into a layer and fades the layer; here every colour fades by the same
 * amount, which differs only where translucent parts overlap during the 200 ms fade.
 */
public final class DockMenuScreen extends BrandedMenuScreen implements MenuStateCarrier, MenuWidgetHost {

    static final float WIDTH = 411;
    static final float HEIGHT = 243.5f;
    static final float RADIUS = 9.5f;
    /** Style 6's unit: two frame pixels. */
    static final float UNIT_PIXELS = 2;
    private static final float X0 = -WIDTH / 2;
    private static final float Y0 = -HEIGHT / 2;
    private static final float INSET = 19;
    private static final float LIST_TOP = 48;
    private static final float CARD_HEIGHT = 26;
    private static final float CARD_STEP = 34;
    private static final float COLUMN_GAP = 6.5f;
    private static final float CARD_WIDTH = (WIDTH - 2 * INSET - COLUMN_GAP) / 2 - 1;
    private static final float LIST_HEIGHT = HEIGHT - LIST_TOP - 5;
    private static final float SCROLL_VIEW = HEIGHT - LIST_TOP - 18;
    private static final float SEARCH_WIDTH = 117.5f;
    private static final float SEARCH_HEIGHT = 15;
    private static final float DOCK_GAP = 12;
    private static final float DOCK_THICKNESS = 34;
    private static final float BUTTON = 22;
    private static final float BUTTON_STEP = 28;
    private static final float POPOVER_GAP = 8;
    private static final float ARROW_WIDTH = 6.5f;
    private static final float ARROW_HEIGHT = 10.5f;
    private static final float TEXT = 7;
    private static final GuiTexture BACKDROP = GuiTexture.classpath("/assets/kuruma/textures/style6/backdrop.png");
    private static final GuiTexture ARROW = GuiTexture.classpath("/assets/kuruma/textures/style6/arrow.png");
    private static final String SEARCH_GLYPH = "";
    private static final String KEY_GLYPH = "";

    /** The pages, in the dock's order; the HUD button opens the HUD editor instead of a page. */
    private enum Page {
        FEATURES("features", ""), WAYPOINTS("waypoints", ""), THEMES("themes", ""), FRIENDS("friends", ""),
        CONFIGS("configs", ""),
        ACTIVITY("activity", ""), HUD("hud", ""), ITEMS("items", null);

        static final Page[] DOCK = {FEATURES, WAYPOINTS, THEMES, FRIENDS, CONFIGS, ACTIVITY, HUD};

        final String key;
        final String glyph;

        Page(String key, String glyph) {
            this.key = key;
            this.glyph = glyph;
        }
    }

    private enum Side {
        BOTTOM("bottom"), LEFT("left"), RIGHT("right");

        final String id;

        Side(String id) {
            this.id = id;
        }

        static Side of(String id) {
            for (Side side : values()) {
                if (side.id.equals(id)) {
                    return side;
                }
            }
            return BOTTOM;
        }
    }

    private static final class Card {
        final Feature feature;
        final boolean hasSettings;
        final DockAnim hover = new DockAnim(0);
        final DockAnim on = new DockAnim();
        final DockAnim keyShown = new DockAnim(0);
        final DockAnim keyHover = new DockAnim(0);
        String name;
        boolean hovered;
        boolean overKey;
        boolean shownOn;
        boolean initialised;

        Card(Feature feature) {
            this.feature = feature;
            this.hasSettings = !feature.settingList().isEmpty();
        }
    }

    private static final class Tab {
        final FeatureCategory category;
        final List<Card> cards = new ArrayList<>();
        final DockAnim selected = new DockAnim(0);
        final DockAnim hover = new DockAnim(0);
        String name;
        float x;
        float width;
        boolean hovered;

        Tab(FeatureCategory category) {
            this.category = category;
        }
    }

    private static final class DockButton {
        final Page page;
        final DockAnim selected = new DockAnim(0);
        final DockAnim hover = new DockAnim(0);
        boolean hovered;

        DockButton(Page page) {
            this.page = page;
        }
    }

    /** Where a popover's arrow sits on its side: near the top, in the middle or near the bottom. */
    private enum ArrowAt { TOP, MIDDLE, BOTTOM }

    /** A popover: a feature's settings beside the panel, or its key over the card. */
    private final class Popover {
        static final float WIDTH = 150;
        /** Units kept between a window and the screen's edge. */
        static final float SCREEN_EDGE = 4;
        static final float MIN = 30;
        static final float MAX = 100;
        /** The note under a shared key: one line of small text. */
        static final float SHARED_LINE = 11;
        static final float SHARED_TEXT = 6.5f;
        final Card card;
        final boolean keyOnly;
        final boolean leftSide;
        final List<DockRow> rows;
        final DockAnim scale = new DockAnim(0);
        final DockAnim scroll = new DockAnim(0);
        final DockAnim more = new DockAnim(1);
        ArrowAt arrowAt;
        boolean closing;
        boolean moreShown = true;
        float scrollTarget;
        float x;
        float y;
        float cardMiddle;
        float keyX;
        float keyY;
        private int sharedFor = Integer.MIN_VALUE;
        private String shared = "";

        Popover(Card card, boolean leftSide, ArrowAt arrowAt) {
            this.card = card;
            this.keyOnly = false;
            this.leftSide = leftSide;
            this.arrowAt = arrowAt;
            this.rows = DockRows.of(card.feature.settingList(), DockMenuScreen.this);
            scale.to(1, 0.25, DockAnim.OUT_BACK);
        }

        Popover(Card card, float keyX, float keyY) {
            this.card = card;
            this.keyOnly = true;
            this.leftSide = false;
            this.arrowAt = ArrowAt.MIDDLE;
            this.keyX = keyX;
            this.keyY = keyY;
            Feature feature = card.feature;
            this.rows = List.of(new DockRows.Bind(null, () -> catalog.bind(feature.id()),
                code -> catalog.setBind(feature.id(), code), widgetText("bind"), DockMenuScreen.this));
            scale.to(1, 0.25, DockAnim.OUT_BACK);
        }

        float content() {
            float height = 0;
            int shown = 0;
            for (DockRow row : rows) {
                if (row.shown()) {
                    height += row.height() - 2;
                    shown++;
                }
            }
            return shown == 0 ? 0 : height + 2;
        }

        float height() {
            return keyOnly ? MIN + (shared().isEmpty() ? 0 : SHARED_LINE) : Math.clamp(content() + 8, MIN, MAX);
        }

        /**
         * As style 6's 2.0 bind window: when other features have the same key, the window says so -
         * they act together. Rebuilt only when the key changes.
         */
        String shared() {
            if (!keyOnly) {
                return "";
            }
            int code = catalog.bind(card.feature.id());
            if (code != sharedFor) {
                sharedFor = code;
                List<String> names = new ArrayList<>();
                if (code != KeyBindSetting.UNBOUND) {
                    for (Feature other : catalog.all()) {
                        if (other != card.feature && catalog.bind(other.id()) == code) {
                            names.add(lang(other.nameKey()));
                        }
                    }
                }
                shared = names.isEmpty() ? "" : widgetText("bindshared").formatted(String.join(", ", names));
            }
            return shared;
        }

        /** Top of the key row in the bind window: centred, or at the top with the note on a shared key. */
        float keyRowTop() {
            return shared().isEmpty() ? y + (height() - 20) / 2 : y + 5;
        }

        float viewport() {
            return height() - 5 - 3;
        }

        float maxScroll() {
            return Math.max(0, content() - viewport());
        }

        float arrowOffset() {
            float height = height();
            return switch (arrowAt) {
                case TOP -> 8 + ARROW_HEIGHT / 2;
                case MIDDLE -> height / 2;
                case BOTTOM -> height - 8 - ARROW_HEIGHT / 2;
            };
        }

        /** Places the popover for the panel at its resting place; returns false when its card left the view. */
        boolean place(float panelX, float panelY) {
            if (keyOnly) {
                x = keyX + 6 - WIDTH / 2;
                y = keyY - height() - 4;
                return true;
            }
            int index = shownCards.indexOf(card);
            if (index < 0) {
                return false;
            }
            float listTop = panelY + LIST_TOP;
            float cardY = listTop - listScroll.get() + index / 2 * CARD_STEP + 1;
            cardMiddle = cardY + CARD_HEIGHT / 2;
            if (cardMiddle < listTop || cardMiddle > listTop + LIST_HEIGHT) {
                return false;
            }
            y = cardMiddle - arrowOffset();
            // Style 6 lets a popover cover a dock on its side; here it stands clear of the dock.
            float clear = side == (leftSide ? Side.LEFT : Side.RIGHT) && !dockDragging ? DOCK_THICKNESS + DOCK_GAP : 0;
            x = leftSide ? panelX - POPOVER_GAP - ARROW_WIDTH - WIDTH - clear
                : panelX + DockMenuScreen.WIDTH + POPOVER_GAP + ARROW_WIDTH + clear;
            // A side too narrow for the window (a small screen, or a large interface scale) would put it past the
            // screen's edge, out of reach; it moves in over the panel instead (ADR-0495).
            float half = DockMenuScreen.this.width / 2f / DockMenuScreen.this.scale;
            float least = -half + SCREEN_EDGE + ARROW_WIDTH;
            float most = half - SCREEN_EDGE - ARROW_WIDTH - WIDTH;
            if (least <= most) {
                x = Math.clamp(x, least, most);
            }
            return true;
        }

        void close() {
            if (!closing) {
                closing = true;
                scale.to(0, 0.15, DockAnim.IN_QUAD);
                for (DockRow row : rows) {
                    row.close();
                    row.release();
                }
            }
        }

        boolean gone() {
            return closing && scale.done() && scale.get() < 0.01f;
        }

        boolean inside(double px, double py) {
            return !closing && scale.get() > 0.5f && Row.inside(px, py, x, y, WIDTH, height());
        }

        boolean rowOpen() {
            for (DockRow row : rows) {
                if (row.shown() && row.open()) {
                    return true;
                }
            }
            return false;
        }

        /** The pointer in the popover's own unscaled frame. */
        double localX(double px) {
            float s = scale.get();
            float cx = x + WIDTH / 2;
            return s <= 0.01f ? -1e4 : cx + (px - cx) / s;
        }

        double localY(double py) {
            float s = scale.get();
            float cy = y + height() / 2;
            return s <= 0.01f ? -1e4 : cy + (py - cy) / s;
        }

        void draw(float alpha, boolean blocked) {
            float s = scale.get();
            if (s < 0.01f) {
                return;
            }
            scrollTarget = Math.clamp(scrollTarget, 0, maxScroll());
            float height = height();
            float cx = x + WIDTH / 2;
            float cy = y + height / 2;
            float w = WIDTH * s;
            float h = height * s;
            float left = cx - w / 2;
            float top = cy - h / 2;
            float a = Math.clamp(s, 0, 1) * alpha;
            int edgeTop = DockTones.fade(tones.edgeTop, a);
            int edgeBottom = DockTones.fade(tones.edgeBottom, a);
            paint.gradient(left - 0.5f * s, top - 0.5f * s, w + s, h + s, RADIUS * s, edgeTop, edgeBottom);
            paint.gradient(left, top, w, h, RADIUS * s, DockTones.fade(tones.surfaceTop, a),
                DockTones.fade(tones.surfaceBottom, a));
            arrow(left, top, w, h, s, a);
            if (s <= 0.1f) {
                return;
            }
            double mx = blocked ? -1e4 : localX(pointerX);
            double my = blocked ? -1e4 : localY(pointerY);
            paint.graphics().pose().pushMatrix();
            paint.graphics().pose().translate(cx, cy).scale(s, s).translate(-cx, -cy);
            if (keyOnly) {
                rows.getFirst().draw(paint, tones, x + 3, keyRowTop(), WIDTH - 6, mx, my, a);
                String note = shared();
                if (!note.isEmpty()) {
                    DockRows.label(paint, SHARED_TEXT, DockRows.fit(paint, SHARED_TEXT, note, WIDTH - 2 * 11),
                        x + 11, y + 25, DockTones.fade(tones.text, a * 0.55f));
                }
            } else {
                clip(x, y + 7, WIDTH, height - 13);
                float rowY = y + 5 - scroll.to(scrollTarget, 0.15, DockAnim.OUT_QUAD).get();
                boolean listOpen = rowOpen();
                for (DockRow row : rows) {
                    if (!row.shown()) {
                        continue;
                    }
                    float rowHeight = row.height();
                    if (rowY + rowHeight >= y + 5 && rowY <= y + 5 + viewport()) {
                        boolean takes = !listOpen || row.open();
                        row.draw(paint, tones, x + 3, rowY, WIDTH - 6, takes ? mx : -1e4, takes ? my : -1e4, a);
                    }
                    rowY += rowHeight - 2;
                }
                boolean below = scroll.get() < maxScroll() - 0.5f;
                if (below != moreShown) {
                    more.to(below ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                    moreShown = below;
                }
                float fadeAmount = more.get() * a;
                if (fadeAmount > 0.01f && maxScroll() > 0) {
                    paint.gradient(x, y + height - 25 - 5, WIDTH, 25, 0,
                        DockTones.fade(tones.surfaceBottom, 0), DockTones.fade(tones.surfaceBottom, fadeAmount));
                }
                paint.graphics().disableScissor();
                if (maxScroll() > 0) {
                    scrollbar(x + WIDTH - 3 - 0.5f, y + 5 + 4, viewport() - 8, content(), viewport(), scroll.get(),
                        Row.inside(mx, my, x + WIDTH - 9, y + 5, 12, viewport()), a);
                }
            }
            paint.graphics().pose().popMatrix();
        }

        void drawOver(float alpha) {
            float s = scale.get();
            if (s <= 0.1f || keyOnly) {
                return;
            }
            float cx = x + WIDTH / 2;
            float cy = y + height() / 2;
            paint.graphics().pose().pushMatrix();
            paint.graphics().pose().translate(cx, cy).scale(s, s).translate(-cx, -cy);
            for (DockRow row : rows) {
                if (row.shown()) {
                    row.drawOver(paint, tones, localX(pointerX), localY(pointerY), Math.clamp(s, 0, 1) * alpha);
                }
            }
            paint.graphics().pose().popMatrix();
        }

        private void arrow(float left, float top, float w, float h, float s, float a) {
            float arrowWidth = ARROW_WIDTH * s;
            float arrowHeight = ARROW_HEIGHT * s;
            int tint = DockTones.fade(DockTones.mix(tones.surfaceTop, tones.surfaceBottom, 0.5f), a);
            if (keyOnly) {
                float ax = left + w / 2;
                float ay = top + h + arrowWidth / 2 + 1;
                paint.graphics().pose().pushMatrix();
                paint.graphics().pose().translate(ax, ay).rotate((float) Math.toRadians(90)).translate(-ax, -ay);
                Draw.sprite(paint.graphics(), ARROW, ax - arrowWidth / 2 - 0.5f, ay - arrowHeight / 2, arrowWidth,
                    arrowHeight, tint);
                paint.graphics().pose().popMatrix();
                return;
            }
            float arrowY = cardMiddle - arrowHeight / 2;
            if (leftSide) {
                Draw.sprite(paint.graphics(), ARROW, left + w, arrowY, arrowWidth, arrowHeight, 0, 0, 1, 1, tint);
            } else {
                Draw.sprite(paint.graphics(), ARROW, left - arrowWidth, arrowY, arrowWidth, arrowHeight, 1, 0, 0, 1, tint);
            }
        }

        /** Whether a row of this window takes a press at the pointer or is being worked. */
        boolean points() {
            if (closing || scale.get() < 0.5f) {
                return false;
            }
            double mx = localX(pointerX);
            double my = localY(pointerY);
            for (DockRow row : rows) {
                if (row.shown() && row.points(mx, my)) {
                    return true;
                }
            }
            return false;
        }

        /** Hands the wheel to the open row's list. */
        boolean scrollOver(double px, double py, double amount) {
            double mx = localX(px);
            double my = localY(py);
            for (DockRow row : rows) {
                if (row.shown() && row.open() && row.scrollOver(mx, my, amount)) {
                    return true;
                }
            }
            return false;
        }

        boolean click(double px, double py, int button) {
            double mx = localX(px);
            double my = localY(py);
            for (DockRow row : rows) {
                if (row.shown() && row.open() && row.clickOver(mx, my, button)) {
                    return true;
                }
            }
            boolean listOpen = rowOpen();
            if (listOpen) {
                for (DockRow row : rows) {
                    row.close();
                }
                if (!inside(px, py)) {
                    return true;
                }
            }
            if (!inside(px, py) && !rowsListening()) {
                return false;
            }
            if (keyOnly) {
                return rows.getFirst().click(mx, my, x + 3, keyRowTop(), WIDTH - 6, button) || inside(px, py);
            }
            float rowY = y + 5 - scroll.get();
            for (DockRow row : rows) {
                if (!row.shown()) {
                    continue;
                }
                // As style 6's 2.0 panel: a middle click on a row puts its setting back to the default.
                if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && row.setting != null && !row.listening()
                    && Row.inside(mx, my, x + 3, rowY, WIDTH - 6, row.height())) {
                    row.setting.reset();
                    return true;
                }
                if (row.click(mx, my, x + 3, rowY, WIDTH - 6, button)) {
                    return true;
                }
                rowY += row.height() - 2;
            }
            return inside(px, py);
        }

        boolean rowsListening() {
            for (DockRow row : rows) {
                if (row.listening()) {
                    return true;
                }
            }
            return false;
        }
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final FeatureTransfer transfer;
    private final MenuMemory memory;
    private final FadingPaint paint;
    private final DockTones tones = new DockTones();
    private final String widgetPrefix;
    /** Whether the pointer is over something a press acts on this frame: the hand cursor shows. */
    private boolean pointing;
    private final TextEdit search = new TextEdit(ignored -> true, 48);
    private final DockRows.EditMarks searchMarks = new DockRows.EditMarks();
    private final DockRows.Caret searchCaret = new DockRows.Caret();
    private final NamesPage friends;
    private final ActivityPage activity;
    private final NamesPage profiles;
    private final ThemesPage themes;
    private final DockWaypointsPage waypoints;
    private final List<Tab> tabs = new ArrayList<>();
    private final List<Card> allCards = new ArrayList<>();
    private final List<Card> shownCards = new ArrayList<>();
    private final List<DockButton> dockButtons = new ArrayList<>();
    private final List<Popover> popovers = new ArrayList<>();
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final DockAnim fade = new DockAnim(0);
    private final DockAnim slide = new DockAnim(1);
    private final DockAnim listScroll = new DockAnim(0);
    private final DockAnim searchHover = new DockAnim(0);
    private final DockAnim searchFocus = new DockAnim(0);
    private final DockAnim scrollHover = new DockAnim(0);
    private final DockAnim colourHover = new DockAnim(0);
    private final DockAnim dockX = new DockAnim();
    private final DockAnim dockY = new DockAnim();
    private final DockAnim vertical = new DockAnim();
    private final DockAnim lift = new DockAnim(0);
    private final DockAnim follow = new DockAnim(0);
    private ItemThemesPage items;
    private Tab tab;
    private Page page = Page.FEATURES;
    private Page previousPage;
    private int slideDirection = 1;
    private Side side;
    private Side dropTarget;
    private float listScrollTarget;
    private float pageScroll;
    private float pageHeight;
    private float scale = 1;
    private double pointerX;
    private double pointerY;
    private long lastTransfer;
    private boolean closing;
    private boolean searchHovered;
    private boolean colourHovered;
    private boolean scrollHovered;
    private boolean draggingScroll;
    private float scrollGrab;
    private float scrollGrabValue;
    private boolean dockPressed;
    private boolean dockDragging;
    private long dockPressedAt;
    private float dragStartX;
    private float dragStartY;
    private boolean dockPlaced;
    private String language;
    private DesignPreset design;
    private long lastFrame;
    private float frames = 1;
    /** When the screen was made: the key that opened it must not start the search. */
    private final long openedAt = System.nanoTime();

    public DockMenuScreen(GuiThemeContext context, MenuPaint paint, String widgetPrefix) {
        super(context);
        this.context = context;
        this.paint = new FadingPaint(paint);
        this.widgetPrefix = widgetPrefix;
        this.catalog = context.features();
        this.transfer = context.services().require(FeatureTransfer.class);
        this.memory = context.services().require(MenuMemory.class);
        this.friends = new FriendsPage(this, context.services().require(Friends.class));
        this.activity = new ActivityPage(context.services().require(dev.kuruma.api.client.ActivityLog.class),
            context.localization(), () -> context.features().isEnabled("playtime"));
        this.profiles = new ProfilesPage(this, context.services().require(ConfigProfiles.class));
        this.themes = new ThemesPage(this, context, this);
        this.waypoints = new DockWaypointsPage(context, this);
        for (FeatureCategory kind : FeatureCategory.values()) {
            Tab category = new Tab(kind);
            for (Feature feature : catalog.all()) {
                if (feature.visibleInMenu() && feature.category() == kind) {
                    Card card = new Card(feature);
                    category.cards.add(card);
                    allCards.add(card);
                }
            }
            if (!category.cards.isEmpty()) {
                tabs.add(category);
            }
        }
        tab = tabs.isEmpty() ? null : tabs.getFirst();
        if (tab != null) {
            tab.selected.set(1);
        }
        for (Page target : Page.DOCK) {
            DockButton button = new DockButton(target);
            button.selected.set(target == page ? 1 : 0);
            dockButtons.add(button);
        }
        side = Side.of(memory.dockSide());
        vertical.set(side == Side.BOTTOM ? 0 : 1);
        names();
        refresh();
    }

    // --- geometry --------------------------------------------------------------------------------

    private static float dockLength() {
        return 12 + BUTTON_STEP * Page.DOCK.length - 6;
    }

    private static float dockRestX(Side at) {
        return switch (at) {
            case BOTTOM -> X0 + (WIDTH - dockLength()) / 2;
            case LEFT -> X0 - DOCK_THICKNESS - DOCK_GAP;
            case RIGHT -> X0 + WIDTH + DOCK_GAP;
        };
    }

    private static float dockRestY(Side at) {
        return at == Side.BOTTOM ? Y0 + HEIGHT + DOCK_GAP : Y0 + (HEIGHT - dockLength()) / 2;
    }

    private static float dockWidth(Side at) {
        return at == Side.BOTTOM ? dockLength() : DOCK_THICKNESS;
    }

    private static float dockHeight(Side at) {
        return at == Side.BOTTOM ? DOCK_THICKNESS : dockLength();
    }

    private float dockWidthNow() {
        return dockLength() + (DOCK_THICKNESS - dockLength()) * vertical.get();
    }

    private float dockHeightNow() {
        return DOCK_THICKNESS + (dockLength() - DOCK_THICKNESS) * vertical.get();
    }

    private float halfWidth() {
        return width / 2f / scale;
    }

    private float halfHeight() {
        return height / 2f / scale;
    }

    /**
     * As style 6: two frame pixels to the unit, or one GUI pixel with the "unitscale" choice; smaller
     * only when the panel and the dock would not fit (style 6 cuts them off).
     */
    private void place() {
        float needX = WIDTH / 2 + DOCK_GAP + DOCK_THICKNESS + 4;
        float needY = HEIGHT / 2 + DOCK_GAP + DOCK_THICKNESS + 4;
        scale = StyleUnits.fitted(context.theme().unitScale(), UNIT_PIXELS, context.client().getWindow().getGuiScale(),
            width, height, 2 * needX, 2 * needY);
    }

    @Override
    protected void init() {
        place();
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frames = lastFrame == 0 ? 1 : Math.clamp((now - lastFrame) / 16_666_667f, 0, 6);
        lastFrame = now;
        paint.begin(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        tones.update(paint);
        String currentLanguage = context.localization().language();
        DesignPreset currentDesign = context.theme().guiDesign();
        if (!currentLanguage.equals(language) || design != currentDesign) {
            language = currentLanguage;
            design = currentDesign;
            names();
            refresh();
        }
        float shown = fade.get();
        if (closing && fade.done()) {
            super.onClose();
            return;
        }
        paint.fade = shown;
        pointing = false;
        place();
        pointerX = (mouseX - width / 2f) / scale;
        pointerY = (mouseY - height / 2f) / scale;
        if (context.theme().menuBlur() == MenuBlur.ENABLED) {
            Draw.blurred(graphics, 0, 0, width, height, 8, shown);
        }
        Draw.sprite(graphics, BACKDROP, 0, 0, width, height, DockTones.fade(0xFFFFFFFF, shown));
        graphics.pose().pushMatrix();
        graphics.pose().translate(width / 2f, height / 2f).scale(scale, scale);
        if (!dockPlaced) {
            dockX.set(dockRestX(side));
            dockY.set(dockRestY(side));
            dockPlaced = true;
        }
        drawHeader();
        float progress = slide.get();
        boolean sliding = previousPage != null && progress < 1;
        boolean horizontal = vertical.get() < 0.5f;
        float distance = horizontal ? halfWidth() + WIDTH / 2 + 50 : halfHeight() + HEIGHT / 2 + 50;
        if (sliding) {
            float off = -progress * distance * slideDirection;
            drawPanel(previousPage, horizontal ? off : 0, horizontal ? 0 : off, true);
            float in = (1 - progress) * distance * slideDirection;
            drawPanel(page, horizontal ? in : 0, horizontal ? 0 : in, false);
        } else {
            previousPage = null;
            drawPanel(page, 0, 0, false);
        }
        boolean overlaysBlock = dockDragging;
        // As style 6: the dock under the popovers.
        drawDock();
        if (page == Page.FEATURES && !sliding) {
            Iterator<Popover> it = popovers.iterator();
            while (it.hasNext()) {
                Popover popover = it.next();
                if (popover.gone()) {
                    it.remove();
                } else if (!popover.closing && !popover.place(X0, Y0)) {
                    popover.close();
                }
            }
            Popover top = popoverAt(pointerX, pointerY);
            for (Popover popover : popovers) {
                popover.draw(1, overlaysBlock || top != null && top != popover);
            }
            for (Popover popover : popovers) {
                popover.drawOver(1);
            }
            for (Popover popover : popovers) {
                if (!overlaysBlock && (top == null || top == popover) && popover.points()) {
                    pointing = true;
                }
            }
        }
        graphics.pose().popMatrix();
        if (pointing && !closing) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);
        }
    }

    private void drawHeader() {
        String name = clientName();
        float size = 13;
        float mark = 20;
        float textWidth = paint.measure(size, name);
        float total = mark + 6 + textWidth;
        float left = -total / 2;
        float top = Y0 - 25 - 12;
        Draw.sprite(paint.graphics(), BrandMark.GUI, left, top + (25 - mark) / 2, mark, mark,
            DockTones.fade(tones.accentTop, paint.fade));
        DockRows.middleMedium(paint, size, name, left + mark + 6, top + 12.5f, tones.text);
    }

    private void drawPanel(Page shownPage, float offsetX, float offsetY, boolean previous) {
        float x = X0 + offsetX;
        float y = Y0 + offsetY;
        paint.rect(x - 0.5f, y - 0.5f, WIDTH + 1, HEIGHT + 1, RADIUS, tones.hairline);
        paint.gradient(x, y, WIDTH, HEIGHT, RADIUS, tones.surfaceTop, tones.surfaceBottom);
        clip(x, y, WIDTH, HEIGHT);
        paint.glow(x + WIDTH / 2, y - HEIGHT / 2 + 90, 90, tones.topLight);
        paint.graphics().disableScissor();
        boolean live = !previous && previousPage == null;
        double mx = live && !dockDragging ? pointerX : -1e4;
        double my = live && !dockDragging ? pointerY : -1e4;
        if (live && popoverAt(pointerX, pointerY) != null) {
            mx = -1e4;
            my = -1e4;
        }
        if (shownPage == Page.FEATURES) {
            drawFeatures(x, y, mx, my);
        } else {
            drawPage(shownPage, x, y, mx, my);
        }
    }

    private void drawFeatures(float x, float y, double mx, double my) {
        drawTabs(x, y, mx, my);
        float searchX = x + WIDTH - INSET - 15 - 4 - SEARCH_WIDTH;
        float searchY = y + INSET - 3;
        drawSearch(searchX, searchY, mx, my);
        drawColourButton(x + WIDTH - INSET - 15, searchY, mx, my);
        float listX = x + INSET;
        float listY = y + LIST_TOP;
        listScrollTarget = Math.clamp(listScrollTarget, 0, maxListScroll());
        float scrolled = draggingScroll ? listScroll.set(listScrollTarget).get()
            : listScroll.to(listScrollTarget, 0.15, DockAnim.OUT_QUAD).get();
        clip(listX, listY, WIDTH - 2 * INSET, LIST_HEIGHT);
        boolean pointing = Row.inside(mx, my, listX, listY, WIDTH - 2 * INSET, LIST_HEIGHT);
        for (int i = 0; i < shownCards.size(); i++) {
            Card card = shownCards.get(i);
            float cardX = listX + i % 2 * (CARD_WIDTH + COLUMN_GAP) + 1;
            float cardY = listY - scrolled + i / 2 * CARD_STEP + 1;
            if (cardY + CARD_HEIGHT < listY || cardY > listY + LIST_HEIGHT) {
                continue;
            }
            drawCard(card, cardX, cardY, pointing ? mx : -1e4, pointing ? my : -1e4);
        }
        if (shownCards.isEmpty() && !search.text().isBlank()) {
            String text = widgetText("no_match");
            DockRows.middleMedium(paint, TEXT, text, x + (WIDTH - paint.measure(TEXT, text)) / 2, listY + 20, tones.hover);
        }
        paint.graphics().disableScissor();
        paint.gradient(x, y + HEIGHT - 50 - 5 + 0.5f, WIDTH, 50, 25, DockTones.fade(tones.surfaceBottom, 0),
            tones.surfaceBottom);
        if (maxListScroll() > 0) {
            float barX = x + WIDTH - 1;
            boolean over = draggingScroll || Row.inside(mx, my, barX - 5, listY, 12, SCROLL_VIEW);
            if (over != scrollHovered) {
                scrollHover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                scrollHovered = over;
            }
            scrollbar(barX, listY, SCROLL_VIEW, listContent(), LIST_HEIGHT - 13, scrolled, scrollHover.get() > 0.5f, 1);
        }
    }

    private void drawTabs(float x, float y, double mx, double my) {
        float slash = paint.measure(TEXT, "/");
        float tabX = x + INSET;
        float top = y + INSET;
        boolean several = tabs.size() > 1;
        for (int i = 0; i < tabs.size(); i++) {
            Tab category = tabs.get(i);
            boolean active = category == tab;
            boolean over = several && !active && Row.inside(mx, my, tabX, top, category.width, TEXT);
            if (over) {
                pointing = true;
            }
            if (over != category.hovered) {
                category.hover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                category.hovered = over;
            }
            category.selected.to(active ? 1 : 0, 0.2, DockAnim.OUT_QUAD);
            float sel = category.selected.get();
            int color = several
                ? DockTones.mix(DockTones.mix(tones.dim, tones.hover, category.hover.get() * (1 - sel)), tones.white, sel)
                : tones.white;
            category.x = tabX;
            DockRows.labelMedium(paint, TEXT, category.name, tabX, top, color);
            tabX += category.width;
            if (i < tabs.size() - 1) {
                tabX += 6;
                DockRows.labelMedium(paint, TEXT, "/", tabX, top, tones.dim);
                tabX += slash + 6;
            }
        }
        paint.rect(x + INSET, y + 35.5f, WIDTH - 2 * INSET, 0.5f, 0, DockTones.fade(0xFFFFFFFF, 25 / 255f));
    }

    private void drawTitle(String title, float x, float y) {
        DockRows.labelMedium(paint, TEXT, title, x + INSET, y + INSET, tones.white);
        paint.rect(x + INSET, y + 35.5f, WIDTH - 2 * INSET, 0.5f, 0, DockTones.fade(0xFFFFFFFF, 25 / 255f));
    }

    private void drawSearch(float x, float y, double mx, double my) {
        boolean over = Row.inside(mx, my, x, y, SEARCH_WIDTH, SEARCH_HEIGHT);
        if (over != searchHovered) {
            searchHover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            searchHovered = over;
        }
        searchFocus.to(search.typing() ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
        int lift = Math.round(searchHover.get() * 3);
        paint.gradient(x, y, SEARCH_WIDTH, SEARCH_HEIGHT, 8.5f, DockTones.lift(tones.fieldTop, lift),
            DockTones.lift(tones.fieldBottom, lift));
        float glyphSize = 6;
        float glyphWidth = Fonts.width(FontFamily.STYLE6_GUI_ICONS, glyphSize, SEARCH_GLYPH);
        int iconColor = DockTones.mix(DockTones.mix(tones.dim, tones.text, searchHover.get()), tones.text,
            searchFocus.get());
        float lineHeight = paint.lineHeight(TEXT);
        glyph(FontFamily.STYLE6_GUI_ICONS, SEARCH_GLYPH, glyphSize, x + 10 - glyphWidth / 2 + 2, y + SEARCH_HEIGHT / 2 - lineHeight / 2 + 0.5f,
            iconColor);
        float textX = x + 20;
        float textTop = y + SEARCH_HEIGHT / 2 - lineHeight / 2 - 0.5f;
        float room = SEARCH_WIDTH - 30;
        clip(textX - 2, y, room + 4, SEARCH_HEIGHT);
        String text = search.text();
        float caretAlpha = searchCaret.update(search);
        if (text.isEmpty() && !search.typing()) {
            DockRows.labelMedium(paint, TEXT, widgetText("search"), textX, textTop, tones.dim);
        } else if (text.isEmpty()) {
            // An empty field being edited shows a bar glyph pulsing with the caret.
            DockRows.labelMedium(paint, TEXT, "|", textX, textTop - 0.5f, DockTones.fade(tones.text, caretAlpha));
        } else {
            searchMarks.update(paint, TEXT, search, true);
            float shift = searchMarks.shift(room);
            if (search.typing() && search.hasSelection()) {
                paint.rect(textX - shift + searchMarks.startX, y + 4, searchMarks.endX - searchMarks.startX,
                    SEARCH_HEIGHT - 8, 2, tones.selection);
            }
            DockRows.labelMedium(paint, TEXT, text, textX - shift, textTop, tones.text);
            if (search.typing() && !search.hasSelection() && caretAlpha > 0.3f) {
                paint.rect(textX - shift + searchMarks.caretX, y + 5, 1, SEARCH_HEIGHT - 10, 0,
                    DockTones.fade(tones.text, caretAlpha));
            }
        }
        if (over || search.typing()) {
            pointing = true;
        }
        paint.graphics().disableScissor();
    }

    /** Style 6's colour button: its eyedropper glyph, 8 high, brightening by 40 under the pointer. */
    private void drawColourButton(float x, float y, double mx, double my) {
        boolean over = Row.inside(mx, my, x, y, 15, 15);
        if (over) {
            pointing = true;
        }
        if (over != colourHovered) {
            colourHover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            colourHovered = over;
        }
        String eyedropper = "\ue926";
        float size = 8;
        float glyphWidth = Fonts.width(FontFamily.STYLE6_ICONS, size, eyedropper);
        glyph(FontFamily.STYLE6_ICONS, eyedropper, size, x + (15 - glyphWidth) / 2, y + 11.5f - Fonts.lineHeight(FontFamily.STYLE6_ICONS, size),
            DockTones.lift(tones.dim, Math.round(colourHover.get() * 40)));
    }

    private void drawCard(Card card, float x, float y, double mx, double my) {
        Feature feature = card.feature;
        boolean enabled = catalog.isEnabled(feature.id());
        if (!card.initialised) {
            card.on.set(enabled ? 1 : 0);
            card.shownOn = enabled;
            card.initialised = true;
        } else if (enabled != card.shownOn) {
            card.on.to(enabled ? 1 : 0, 0.2, DockAnim.OUT_QUAD);
            card.shownOn = enabled;
        }
        boolean bindable = feature.bindable();
        float switchX = x + CARD_WIDTH - 11 - 18;
        float switchY = y + CARD_HEIGHT / 2 - 5;
        float keyX = switchX - 4 - 12;
        float keyY = y + CARD_HEIGHT / 2 - 6 - 0.5f;
        boolean over = Row.inside(mx, my, x, y, CARD_WIDTH, CARD_HEIGHT);
        boolean overKey = bindable && over && Row.inside(mx, my, keyX, keyY, 12, 12);
        boolean keyOpen = keyPopover(card) != null;
        if (over != card.hovered) {
            card.hover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            card.keyShown.to(over && bindable || keyOpen ? 1 : 0, 0.2, DockAnim.OUT_QUAD);
            card.hovered = over;
        }
        if (keyOpen) {
            card.keyShown.to(1, 0.2, DockAnim.OUT_QUAD);
        } else if (!over) {
            card.keyShown.to(0, 0.2, DockAnim.OUT_QUAD);
        }
        if (overKey != card.overKey) {
            card.keyHover.to(overKey ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            card.overKey = overKey;
        }
        if (over) {
            pointing = true;
        }
        float hover = card.hover.get();
        int lift = Math.round(hover * 10);
        paint.gradient(x - 0.5f, y - 0.5f, CARD_WIDTH + 1, CARD_HEIGHT + 1, RADIUS,
            DockTones.lift(tones.edgeTop, lift), DockTones.lift(tones.edgeBottom, lift));
        int fill = DockTones.lift(tones.surfaceTop, Math.round(hover * 5));
        paint.rect(x, y, CARD_WIDTH, CARD_HEIGHT, RADIUS, fill);
        float on = card.on.get();
        float room = (bindable ? keyX : switchX) - (x + 11) - 4;
        DockRows.middleMedium(paint, TEXT, DockRows.fit(paint, TEXT, card.name, room, true), Math.round(x + 11),
            y + CARD_HEIGHT / 2, DockTones.mix(tones.dim, tones.white, on));
        float keyShown = card.keyShown.get();
        if (bindable && keyShown > 0.01f) {
            int color = DockTones.fade(DockTones.mix(tones.dim, tones.hover, card.keyHover.get()), keyShown);
            glyph(FontFamily.STYLE6_GUI_ICONS, KEY_GLYPH, 12, keyX, keyY + 6 - Fonts.lineHeight(FontFamily.STYLE6_GUI_ICONS, 12) / 2, color);
        }
        DockRows.toggleSwitch(paint, tones, switchX, switchY, on, 1);
    }

    /** A style 6 icon glyph of {@code family} with the top of its line at {@code top}. */
    private void glyph(FontFamily family, String value, float size, float x, float top, int color) {
        Draw.text(paint.graphics(), family, size, value, x, top, DockTones.fade(color, paint.fade));
    }

    private void scrollbar(float x, float y, float trackHeight, float content, float view, float scrolled,
                           boolean lit, float alpha) {
        if (content <= view) {
            return;
        }
        float thumb = Math.max(15, trackHeight * view / content);
        float top = y + (trackHeight - thumb) * Math.clamp(scrolled / (content - view), 0, 1);
        paint.rect(x, top, 2, thumb, 1, DockTones.fade(lit ? tones.dimHover : tones.dim, alpha));
    }

    private void drawPage(Page shownPage, float x, float y, double mx, double my) {
        String title = shownPage == Page.ITEMS && items != null ? lang(items.setting().nameKey())
            : widgetText(shownPage.key);
        drawTitle(title, x, y);
        float clipTop = y + LIST_TOP;
        float clipBottom = y + HEIGHT - 5;
        clip(x + INSET, clipTop, WIDTH - 2 * INSET, clipBottom - clipTop);
        if (shownPage == Page.WAYPOINTS) {
            waypoints.draw(paint, x + INSET, clipTop + 2, WIDTH - 2 * INSET, clipBottom - clipTop - 4, mx, my);
            paint.graphics().disableScissor();
            return;
        }
        if (shownPage == Page.ACTIVITY) {
            activity.draw(paint, x + INSET, clipTop + 2, WIDTH - 2 * INSET, clipBottom - clipTop - 4, mx, my, 8);
            paint.graphics().disableScissor();
            return;
        }
        int left = Math.round(x + (WIDTH - ThemesPage.CARD_WIDTH) / 2f);
        float top = clipTop + 2 - pageScroll;
        NamesPage names = names(shownPage);
        if (names != null) {
            pageHeight = names.draw(paint, left, top, mx, my);
        } else if (shownPage == Page.ITEMS && items != null) {
            pageHeight = items.draw(paint, left, top, clipTop, clipBottom - clipTop, mx, my);
        } else if (shownPage == Page.THEMES) {
            pageHeight = themes.draw(paint, left, top, clipTop, clipBottom, mx, my);
        }
        paint.graphics().disableScissor();
        pageScroll = Math.clamp(pageScroll, 0, Math.max(0, pageHeight - (clipBottom - clipTop) + 4));
    }

    private void drawDock() {
        float w = dockWidthNow();
        float h = dockHeightNow();
        float x;
        float y;
        float lifted = lift.get();
        if (dockDragging) {
            float wantedX = (float) Math.clamp(pointerX - w / 2, -halfWidth(), halfWidth() - w);
            float wantedY = (float) Math.clamp(pointerY - h / 2, -halfHeight(), halfHeight() - h);
            float t = follow.get();
            x = dragStartX + (wantedX - dragStartX) * t;
            y = dragStartY + (wantedY - dragStartY) * t;
            dropTarget = null;
            for (Side zone : Side.values()) {
                if (zone == side) {
                    continue;
                }
                float zx = dockRestX(zone) - 2;
                float zy = dockRestY(zone) - 2;
                float zw = dockWidth(zone) + 4;
                float zh = dockHeight(zone) + 4;
                boolean near = Row.inside(pointerX, pointerY, zx - 15, zy - 15, zw + 30, zh + 30);
                if (near) {
                    dropTarget = zone;
                }
                paint.rect(zx, zy, zw, zh, RADIUS, DockTones.fade(0xFFFFFFFF, (near ? 50 : 25) / 255f * lifted));
            }
        } else {
            if (dockPressed && System.currentTimeMillis() - dockPressedAt >= 150) {
                startDockDrag();
            }
            x = dockX.get();
            y = dockY.get();
        }
        float alpha = dockDragging ? 200 / 255f : 1;
        paint.gradient(x - 0.5f, y - 0.5f, w + 1, h + 1, RADIUS, DockTones.fade(tones.edgeTop, alpha),
            DockTones.fade(tones.edgeBottom, alpha));
        paint.gradient(x, y, w, h, RADIUS, DockTones.fade(tones.surfaceBottom, alpha),
            DockTones.fade(tones.surfaceTop, alpha));
        float v = vertical.get();
        boolean blocked = dockDragging || dockPressed;
        for (int i = 0; i < dockButtons.size(); i++) {
            DockButton button = dockButtons.get(i);
            float bx = x + 6 + i * BUTTON_STEP * (1 - v);
            float by = y + 6 + i * BUTTON_STEP * v;
            boolean active = button.page == page || button.page == Page.THEMES && page == Page.ITEMS;
            button.selected.to(active ? 1 : 0, 0.25, DockAnim.OUT_QUAD);
            boolean over = !blocked && !active && popoverAt(pointerX, pointerY) == null
                && Row.inside(pointerX, pointerY, bx, by, BUTTON, BUTTON);
            if (over) {
                pointing = true;
            }
            if (over != button.hovered) {
                button.hover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                button.hovered = over;
            }
            drawDockButton(button, bx, by);
        }
    }

    private void drawDockButton(DockButton button, float x, float y) {
        float sel = button.selected.get();
        float hover = button.hover.get();
        if (sel > 0.01f) {
            paint.glow(x + 10.7f, y + 1.5f + 10.7f, 10.7f, DockTones.fade(tones.shadow, sel * 0.7f));
        }
        paint.gradient(x - 0.5f, y - 0.5f, BUTTON + 1, BUTTON + 1, 6,
            DockTones.mix(tones.edgeTop, tones.accentEdgeTop, sel), DockTones.mix(tones.edgeBottom, tones.accentEdgeBottom, sel));
        int lift = Math.round(hover * 8);
        paint.gradient(x, y, BUTTON, BUTTON, 6,
            DockTones.mix(DockTones.lift(tones.surfaceBottom, lift), tones.accentTop, sel),
            DockTones.mix(DockTones.lift(tones.surfaceTop, lift), tones.accentBottom, sel));
        int color = DockTones.mix(DockTones.mix(tones.dim, tones.dimHover, hover * (1 - sel)), tones.text, sel);
        float size = 12;
        float glyphWidth = Fonts.width(FontFamily.STYLE6_GUI_ICONS, size, button.page.glyph);
        glyph(FontFamily.STYLE6_GUI_ICONS, button.page.glyph, size, x + 11 - glyphWidth / 2, y + 11 - Fonts.lineHeight(FontFamily.STYLE6_GUI_ICONS, size) / 2,
            color);
    }

    private void clip(float x, float y, float w, float h) {
        // The pose maps design units to the screen; the scissor wants screen units.
        float sx = width / 2f + x * scale;
        float sy = height / 2f + y * scale;
        paint.graphics().pose().pushMatrix();
        paint.graphics().pose().identity();
        paint.graphics().enableScissor((int) Math.floor(sx), (int) Math.floor(sy),
            (int) Math.ceil(sx + w * scale), (int) Math.ceil(sy + h * scale));
        paint.graphics().pose().popMatrix();
    }

    // --- lists -----------------------------------------------------------------------------------

    private float listContent() {
        int rows = (shownCards.size() + 1) / 2;
        return rows * CARD_STEP - 8;
    }

    private float maxListScroll() {
        return Math.max(0, listContent() - (LIST_HEIGHT - 13));
    }

    private void names() {
        for (Card card : allCards) {
            card.name = lang(card.feature.nameKey());
        }
        for (Tab category : tabs) {
            category.name = lang(category.category.nameKey());
            category.width = paint.measure(TEXT, category.name);
            category.cards.sort(Comparator.comparing((Card card) -> card.name, String.CASE_INSENSITIVE_ORDER));
        }
    }

    private void refresh() {
        shownCards.clear();
        String query = FeatureSearch.normalise(search.text().strip());
        if (!query.isEmpty()) {
            for (Card card : allCards) {
                if (FeatureSearch.matches(card.feature, context.localization(), query)) {
                    shownCards.add(card);
                }
            }
            shownCards.sort(Comparator.comparing((Card card) -> card.name, String.CASE_INSENSITIVE_ORDER));
        } else if (tab != null) {
            shownCards.addAll(tab.cards);
        }
        listScrollTarget = Math.clamp(listScrollTarget, 0, maxListScroll());
    }

    // --- popovers --------------------------------------------------------------------------------

    private Popover popoverAt(double px, double py) {
        for (int i = popovers.size() - 1; i >= 0; i--) {
            Popover popover = popovers.get(i);
            if (popover.inside(px, py)) {
                return popover;
            }
        }
        return null;
    }

    private Popover keyPopover(Card card) {
        for (Popover popover : popovers) {
            if (popover.keyOnly && popover.card == card && !popover.closing) {
                return popover;
            }
        }
        return null;
    }

    private void closeKeyPopovers() {
        for (Popover popover : popovers) {
            if (popover.keyOnly) {
                popover.close();
            }
        }
    }

    private void toggleKeyPopover(Card card, float keyX, float keyY) {
        Popover open = keyPopover(card);
        closeKeyPopovers();
        if (open == null) {
            popovers.add(new Popover(card, keyX, keyY));
        }
    }

    /**
     * Opens or closes a card's settings beside the panel. As style 6: the arrow goes to the middle,
     * or to the top or bottom of the popover when the middle would cover another on that side;
     * when every place does, the popovers in the way close.
     */
    private void toggleSettings(Card card, boolean leftSide) {
        for (Popover popover : popovers) {
            if (!popover.keyOnly && popover.card == card && !popover.closing) {
                popover.close();
                memory.setExpanded(card.feature.id(), false);
                return;
            }
        }
        closeKeyPopovers();
        Popover created = new Popover(card, leftSide, ArrowAt.MIDDLE);
        if (!created.place(X0, Y0)) {
            return;
        }
        List<Popover> sameSide = new ArrayList<>();
        for (Popover popover : popovers) {
            if (!popover.closing && !popover.keyOnly && popover.leftSide == leftSide) {
                sameSide.add(popover);
            }
        }
        List<Popover> blocking = overlapping(created, sameSide);
        if (!blocking.isEmpty()) {
            Popover first = blocking.getFirst();
            ArrowAt preferred = created.cardMiddle < first.y + first.height() / 2 ? ArrowAt.BOTTOM : ArrowAt.TOP;
            created.arrowAt = preferred;
            created.place(X0, Y0);
            if (!overlapping(created, sameSide).isEmpty()) {
                created.arrowAt = preferred == ArrowAt.TOP ? ArrowAt.BOTTOM : ArrowAt.TOP;
                created.place(X0, Y0);
                if (!overlapping(created, sameSide).isEmpty()) {
                    created.arrowAt = ArrowAt.MIDDLE;
                    created.place(X0, Y0);
                    for (Popover popover : blocking) {
                        popover.close();
                    }
                }
            }
        }
        popovers.add(created);
        memory.setExpanded(card.feature.id(), true);
        interfaceSound(InterfaceEvent.GROUP_OPEN);
    }

    private static List<Popover> overlapping(Popover created, List<Popover> others) {
        List<Popover> result = new ArrayList<>();
        for (Popover other : others) {
            if (created.y + created.height() > other.y && created.y < other.y + other.height()) {
                result.add(other);
            }
        }
        return result;
    }

    private void closePopovers() {
        for (Popover popover : popovers) {
            popover.close();
        }
    }

    private boolean anyPopoverOpen() {
        for (Popover popover : popovers) {
            if (!popover.closing) {
                return true;
            }
        }
        return false;
    }

    // --- input -----------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing) {
            return true;
        }
        double x = (event.x() - width / 2f) / scale;
        double y = (event.y() - height / 2f) / scale;
        pointerX = x;
        pointerY = y;
        int button = event.button();
        if (previousPage != null) {
            return true;
        }
        if (page == Page.FEATURES) {
            for (int i = popovers.size() - 1; i >= 0; i--) {
                Popover popover = popovers.get(i);
                if (!popover.closing && popover.click(x, y, button)) {
                    return true;
                }
            }
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && pressDock(x, y)) {
            return true;
        }
        if (page == Page.FEATURES && anyPopoverOpen() && !Row.inside(x, y, X0, Y0 + LIST_TOP, WIDTH, LIST_HEIGHT)) {
            closePopovers();
            return true;
        }
        if (page == Page.FEATURES) {
            pressFeatures(x, y, button);
        } else {
            pressPage(x, y, button);
        }
        return true;
    }

    private boolean pressDock(double x, double y) {
        float dx = dockX.get();
        float dy = dockY.get();
        if (!Row.inside(x, y, dx, dy, dockWidthNow(), dockHeightNow())) {
            return false;
        }
        float v = vertical.get();
        for (int i = 0; i < dockButtons.size(); i++) {
            float bx = dx + 6 + i * BUTTON_STEP * (1 - v);
            float by = dy + 6 + i * BUTTON_STEP * v;
            if (Row.inside(x, y, bx, by, BUTTON, BUTTON)) {
                Page target = dockButtons.get(i).page;
                if (target == Page.HUD) {
                    context.client().setScreen(new ChatScreen("", false));
                } else {
                    show(target);
                }
                return true;
            }
        }
        dockPressed = true;
        dockPressedAt = System.currentTimeMillis();
        return true;
    }

    private void startDockDrag() {
        dockPressed = false;
        dockDragging = true;
        dragStartX = dockX.get();
        dragStartY = dockY.get();
        follow.set(0).to(1, 0.2, DockAnim.OUT_QUAD);
        lift.to(1, 0.2, DockAnim.OUT_QUAD);
        closePopovers();
    }

    private void dropDock() {
        dockDragging = false;
        lift.to(0, 0.15, DockAnim.OUT_QUAD);
        float w = dockWidthNow();
        float h = dockHeightNow();
        float x = (float) Math.clamp(pointerX - w / 2, -halfWidth(), halfWidth() - w);
        float y = (float) Math.clamp(pointerY - h / 2, -halfHeight(), halfHeight() - h);
        float t = follow.get();
        float fromX = dragStartX + (x - dragStartX) * t;
        float fromY = dragStartY + (y - dragStartY) * t;
        Side target = dropTarget != null ? dropTarget : side;
        boolean turn = (target == Side.BOTTOM) != (side == Side.BOTTOM);
        side = target;
        memory.setDockSide(side.id);
        dockX.set(fromX).to(dockRestX(side), 0.3, DockAnim.OUT_QUAD);
        dockY.set(fromY).to(dockRestY(side), 0.3, DockAnim.OUT_QUAD);
        if (turn) {
            vertical.to(side == Side.BOTTOM ? 0 : 1, 0.3, DockAnim.OUT_QUAD);
        }
        dropTarget = null;
    }

    private void pressFeatures(double x, double y, int button) {
        float searchX = X0 + WIDTH - INSET - 15 - 4 - SEARCH_WIDTH;
        float searchY = Y0 + INSET - 3;
        if (Row.inside(x, y, searchX, searchY, SEARCH_WIDTH, SEARCH_HEIGHT)) {
            float room = SEARCH_WIDTH - 30;
            searchMarks.update(paint, TEXT, search, true);
            search.pressAt(searchMarks.indexAt((float) x - (searchX + 20) + searchMarks.shift(room)));
            return;
        }
        search.focus(false);
        if (Row.inside(x, y, X0 + WIDTH - INSET - 15, searchY, 15, 15)) {
            show(Page.THEMES);
            return;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && search.text().isBlank()) {
            for (Tab category : tabs) {
                if (category != tab && Row.inside(x, y, category.x, Y0 + INSET, category.width, TEXT)) {
                    tab = category;
                    closePopovers();
                    listScrollTarget = 0;
                    listScroll.set(0);
                    refresh();
                    return;
                }
            }
        }
        float listX = X0 + INSET;
        float listY = Y0 + LIST_TOP;
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && maxListScroll() > 0
            && Row.inside(x, y, X0 + WIDTH - 1 - 5, listY, 12, SCROLL_VIEW)) {
            draggingScroll = true;
            scrollGrab = (float) y;
            scrollGrabValue = listScrollTarget;
            return;
        }
        if (!Row.inside(x, y, listX, listY, WIDTH - 2 * INSET, LIST_HEIGHT)) {
            return;
        }
        float scrolled = listScroll.get();
        for (int i = 0; i < shownCards.size(); i++) {
            float cardX = listX + i % 2 * (CARD_WIDTH + COLUMN_GAP);
            float cardY = listY - scrolled + i / 2 * CARD_STEP;
            if (!Row.inside(x, y, cardX, cardY, CARD_WIDTH, CARD_HEIGHT)) {
                continue;
            }
            Card card = shownCards.get(i);
            Feature feature = card.feature;
            float keyX = cardX + CARD_WIDTH - 18 - 11 - 4 - 12;
            float keyY = cardY + 13 - 6;
            boolean overKey = feature.bindable() && Row.inside(x, y, keyX, keyY, 12, 12);
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && overKey
                || button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE && feature.bindable()) {
                toggleKeyPopover(card, keyX + 1, keyY + 1);
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && card.hasSettings) {
                toggleSettings(card, i % 2 == 0);
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && !feature.alwaysEnabled()) {
                closeKeyPopovers();
                boolean enabled = !catalog.isEnabled(feature.id());
                catalog.toggle(feature.id());
                interfaceSound(InterfaceEvent.toggle(enabled));
            }
            return;
        }
    }

    private void pressPage(double x, double y, int button) {
        float clipTop = Y0 + LIST_TOP;
        float clipBottom = Y0 + HEIGHT - 5;
        NamesPage names = names(page);
        if (!Row.inside(x, y, X0, clipTop, WIDTH, clipBottom - clipTop)) {
            if (names != null) {
                names.stopTyping();
            }
            if (page == Page.ITEMS && items != null) {
                items.stopTyping();
            }
            if (page == Page.WAYPOINTS) {
                waypoints.stopTyping();
            }
            return;
        }
        if (page == Page.WAYPOINTS) {
            waypoints.click(X0 + INSET, clipTop + 2, WIDTH - 2 * INSET, clipBottom - clipTop - 4, x, y, button);
            return;
        }
        if (page == Page.ACTIVITY) {
            return;
        }
        int left = Math.round(X0 + (WIDTH - ThemesPage.CARD_WIDTH) / 2f);
        float top = clipTop + 2 - pageScroll;
        if (names != null) {
            names.click(x, y, left, top, button);
        } else if (page == Page.ITEMS && items != null) {
            if (items.click(x, y, left, top, button)) {
                show(Page.FEATURES);
            }
        } else if (page == Page.THEMES && button == GLFW.GLFW_MOUSE_BUTTON_LEFT
            && x >= left && x < left + ThemesPage.CARD_WIDTH) {
            themes.choose(y - top);
        }
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        double x = (event.x() - width / 2f) / scale;
        double y = (event.y() - height / 2f) / scale;
        pointerX = x;
        pointerY = y;
        if (draggingScroll) {
            float trackHeight = SCROLL_VIEW;
            float view = LIST_HEIGHT - 13;
            float content = listContent();
            float thumb = Math.max(15, trackHeight * view / content);
            float moved = (float) y - scrollGrab;
            listScrollTarget = Math.clamp(scrollGrabValue + moved / (trackHeight - thumb) * (content - view), 0,
                maxListScroll());
            return true;
        }
        for (Popover popover : popovers) {
            if (!popover.closing) {
                for (DockRow row : popover.rows) {
                    row.drag(popover.localX(x), popover.localY(y));
                }
            }
        }
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        draggingScroll = false;
        if (dockDragging) {
            dropDock();
        }
        dockPressed = false;
        for (Popover popover : popovers) {
            for (DockRow row : popover.rows) {
                row.release();
            }
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = (mouseX - width / 2f) / scale;
        double y = (mouseY - height / 2f) / scale;
        if (page == Page.FEATURES) {
            // An open list scrolls itself, wherever it hangs (below its window too), and the window stays put (ADR-0495).
            for (int i = popovers.size() - 1; i >= 0; i--) {
                Popover open = popovers.get(i);
                if (!open.closing && open.rowOpen() && open.scrollOver(x, y, scrollY)) {
                    return true;
                }
            }
            Popover popover = popoverAt(x, y);
            if (popover != null) {
                if (!popover.keyOnly && !popover.rowOpen()) {
                    popover.scrollTarget = Math.clamp(popover.scrollTarget - (float) scrollY * 20, 0, popover.maxScroll());
                }
                return true;
            }
            if (anyPopoverOpen()) {
                closePopovers();
                return true;
            }
            listScrollTarget = Math.clamp(listScrollTarget - (float) scrollY * 25, 0, maxListScroll());
            return true;
        }
        if (page == Page.WAYPOINTS) {
            waypoints.scroll(X0 + INSET, Y0 + LIST_TOP + 2, LIST_HEIGHT - 4, x, y, scrollY);
            return true;
        }
        pageScroll -= (float) scrollY * 26;
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (closing) {
            return true;
        }
        int key = event.key();
        if (search.typing() && searchKey(key)) {
            return true;
        }
        if (search.key(key, event.hasShiftDown(), event.hasControlDown(), DockRows.CLIPBOARD)) {
            refresh();
            return true;
        }
        for (Popover popover : popovers) {
            if (!popover.closing) {
                for (DockRow row : popover.rows) {
                    if (row.shown() && row.listening() && row.key(event)) {
                        return true;
                    }
                }
            }
        }
        NamesPage names = names(page);
        if (names != null && names.typing() && names.key(key) || page == Page.ITEMS && items != null && items.typing()
            && items.key(key)) {
            return true;
        }
        if (page == Page.WAYPOINTS && waypoints.key(event)) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (page == Page.FEATURES && anyPopoverOpen()) {
                closePopovers();
                return true;
            }
            if (page != Page.FEATURES) {
                show(Page.FEATURES);
                return true;
            }
        }
        if (event.hasControlDown()) {
            if (key == GLFW.GLFW_KEY_F) {
                show(Page.FEATURES);
                search.focus(true);
                return true;
            }
            if (key == GLFW.GLFW_KEY_C || key == GLFW.GLFW_KEY_V) {
                transfer(key == GLFW.GLFW_KEY_C);
                return true;
            }
            if (MenuStylePicker.key(event, context, this)) {
                return true;
            }
        } else if (key == GLFW.GLFW_KEY_RIGHT || key == GLFW.GLFW_KEY_LEFT) {
            step(key == GLFW.GLFW_KEY_RIGHT ? 1 : -1);
            return true;
        } else if (page == Page.FEATURES && (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN)) {
            listScrollTarget = Math.clamp(listScrollTarget + (key == GLFW.GLFW_KEY_DOWN ? 25 : -25), 0, maxListScroll());
            return true;
        }
        return super.keyPressed(event);
    }

    /**
     * As style 6's 2.0 search: Tab completes the query to the best match's name, Enter goes to the best
     * match - its category, the card scrolled into view - and closes the search.
     */
    private boolean searchKey(int key) {
        boolean enter = key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER;
        if (key != GLFW.GLFW_KEY_TAB && !enter) {
            return false;
        }
        Card best = bestMatch();
        if (best == null) {
            return false;
        }
        if (!enter) {
            search.text(best.name);
            refresh();
            return true;
        }
        search.text("");
        search.focus(false);
        for (Tab category : tabs) {
            if (category.cards.contains(best)) {
                tab = category;
            }
        }
        closePopovers();
        refresh();
        int index = shownCards.indexOf(best);
        float cardTop = index / 2 * CARD_STEP;
        listScrollTarget = Math.clamp(cardTop - (LIST_HEIGHT - CARD_HEIGHT) / 2, 0, maxListScroll());
        return true;
    }

    /** The shown card whose name starts with the query, else the first shown; null when none shows. */
    private Card bestMatch() {
        if (page != Page.FEATURES) {
            return null;
        }
        List<String> names = new ArrayList<>(shownCards.size());
        for (Card card : shownCards) {
            names.add(card.name);
        }
        int index = DockLogic.bestMatch(names, search.text());
        return index < 0 ? null : shownCards.get(index);
    }

    /**
     * As style 6's 2.0 menu: a letter or digit typed on the features page with nothing else taking text
     * opens the search with it - except in the first 150 ms, so the key that opened the menu is not typed.
     */
    private boolean startsSearch(int code) {
        return page == Page.FEATURES && !search.typing() && !closing && Character.isLetterOrDigit(code)
            && System.nanoTime() - openedAt > 150_000_000L;
    }

    /** As style 6's arrow keys: the next or previous page of the dock, wrapping round. */
    private void step(int direction) {
        int count = Page.DOCK.length - 1;
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (Page.DOCK[i] == page || page == Page.ITEMS && Page.DOCK[i] == Page.THEMES) {
                index = i;
            }
        }
        show(Page.DOCK[Math.floorMod(index + direction, count)], direction);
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

    private Feature pointedFeature() {
        Popover popover = popoverAt(pointerX, pointerY);
        if (popover != null) {
            return popover.card.feature;
        }
        if (page != Page.FEATURES) {
            return null;
        }
        float listX = X0 + INSET;
        float listY = Y0 + LIST_TOP;
        if (!Row.inside(pointerX, pointerY, listX, listY, WIDTH - 2 * INSET, LIST_HEIGHT)) {
            return null;
        }
        float scrolled = listScroll.get();
        for (int i = 0; i < shownCards.size(); i++) {
            float cardX = listX + i % 2 * (CARD_WIDTH + COLUMN_GAP);
            float cardY = listY - scrolled + i / 2 * CARD_STEP;
            if (Row.inside(pointerX, pointerY, cardX, cardY, CARD_WIDTH, CARD_HEIGHT)) {
                return shownCards.get(i).feature;
            }
        }
        return null;
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (closing) {
            return true;
        }
        int code = event.codepoint();
        if (search.type(code)) {
            refresh();
            return true;
        }
        for (Popover popover : popovers) {
            if (!popover.closing) {
                for (DockRow row : popover.rows) {
                    if (row.shown() && row.listening() && row.type(code)) {
                        return true;
                    }
                }
            }
        }
        NamesPage names = names(page);
        if (names != null && names.type(code) || page == Page.ITEMS && items != null && items.type(code)) {
            return true;
        }
        if (page == Page.WAYPOINTS && waypoints.type(code)) {
            return true;
        }
        if (startsSearch(code)) {
            search.focus(true);
            search.type(code);
            refresh();
            return true;
        }
        return super.charTyped(event);
    }

    private NamesPage names(Page target) {
        return switch (target) {
            case FRIENDS -> friends;
            case CONFIGS -> profiles;
            default -> null;
        };
    }

    private void show(Page target) {
        int from = dockIndex(page);
        int to = dockIndex(target);
        show(target, to >= from ? 1 : -1);
    }

    private static int dockIndex(Page target) {
        for (int i = 0; i < Page.DOCK.length; i++) {
            if (Page.DOCK[i] == target) {
                return i;
            }
        }
        return 1;
    }

    private void show(Page target, int direction) {
        search.focus(false);
        NamesPage names = names(page);
        if (names != null) {
            names.stopTyping();
        }
        if (page == Page.ITEMS && items != null) {
            items.stopTyping();
        }
        if (page == Page.WAYPOINTS) {
            waypoints.stopTyping();
        }
        if (target == page) {
            return;
        }
        closePopovers();
        previousPage = page;
        page = target;
        if (target == Page.WAYPOINTS) {
            waypoints.refresh();
        }
        if (target == Page.ACTIVITY) {
            activity.open();
        }
        pageScroll = 0;
        slideDirection = direction;
        slide.set(0).to(1, 0.35, DockAnim.OUT_QUART);
    }

    // --- screen ----------------------------------------------------------------------------------

    @Override
    public void tick() {
        super.tick();
        if (page == Page.WAYPOINTS) {
            waypoints.refresh();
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
        fade.set(0).to(1, 0.2, DockAnim.OUT_EXPO);
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (!closing) {
            closing = true;
            fade.to(0, 0.2, DockAnim.OUT_EXPO);
            for (Popover popover : popovers) {
                for (DockRow row : popover.rows) {
                    row.release();
                }
            }
        }
    }

    @Override
    public void removed() {
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    @Override
    public MenuState captureState() {
        FeatureCategory category = tab == null ? null : tab.category;
        return new MenuState(category, page == Page.ITEMS || page == Page.HUD ? "features" : page.key, search.text(), 0);
    }

    @Override
    public void restoreState(MenuState state) {
        page = switch (state.tab() == null ? "" : state.tab()) {
            case "waypoints" -> Page.WAYPOINTS;
            case "themes" -> Page.THEMES;
            case "friends" -> Page.FRIENDS;
            case "activity" -> Page.ACTIVITY;
            case "configs" -> Page.CONFIGS;
            default -> Page.FEATURES;
        };
        for (Tab category : tabs) {
            if (category.category == state.category()) {
                tab = category;
            }
        }
        for (Tab category : tabs) {
            category.selected.set(category == tab ? 1 : 0);
        }
        for (DockButton button : dockButtons) {
            button.selected.set(button.page == page ? 1 : 0);
        }
        if (page == Page.WAYPOINTS) {
            waypoints.refresh();
        }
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
        show(Page.ITEMS, 1);
    }

}
