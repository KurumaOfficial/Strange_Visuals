package dev.kuruma.render.menu;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import dev.kuruma.api.client.ClientTheme.MenuBlur;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.client.CommandBinds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.StyleUnits;
import dev.kuruma.render.menu.KeysPopups.Hover;
import dev.kuruma.render.menu.KeysPopups.Popup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Style 6's key manager ({@code KeybindManagerScreen}): a keyboard 434 by 152 in the middle with
 * the title above it and a tab holding the quick bind on its top right, a tab with the reset and the
 * last keys bound under it, the list of every bound key on its left and a mouse on its right, both
 * 128 by 152 and 6 away, a back button above and a welcome note below. A key or mouse button with a
 * feature on it wears the accent; a click opens its window, where the feature is removed or one is
 * added by name. Bindings already shared by several features stay intact. The screen fades in
 * and out over 0.2 s (out-quart) over style 6's dark backdrop.
 *
 * <p>Slash commands are chat drafts. Only the player can send them.
 */
public final class KeysScreen extends BrandedMenuScreen {

    static final float BOARD_WIDTH = 434;
    static final float BOARD_HEIGHT = 152;
    static final float SIDE = 128;
    private static final float GAP = 6;
    private static final float BOARD_X = -BOARD_WIDTH / 2;
    private static final float BOARD_Y = -BOARD_HEIGHT / 2;
    private static final float TAB_WIDTH = 77.5f;
    private static final float TAB_HEIGHT = 28;
    private static final float TAB_BUTTON = 61.5f;
    private static final float LIST_TOP = 8 + 16 + 6;
    private static final float LIST_VIEW = 114;
    private static final float ROW = 25.5f;
    private static final float ROW_STEP = 29.5f;
    private static final GuiTexture BACKDROP = GuiTexture.classpath("/assets/kuruma/textures/style6/backdrop.png");

    /** One key of the keyboard: its label, code ({@code -1}: not a key Kuruma can bind) and box. */
    private record Key(String label, int code, float x, float y, float width, Hover hover) {
    }

    /** A region of the mouse diagram that can be bound. */
    private static final class Zone {
        final int code;
        final float x;
        final float y;
        final float width;
        final float height;
        final float labelX;
        final float labelY;
        final MouseSprites sprites;
        final Hover hover = new Hover();

        /**
         * A button of the mouse. {@code x}, {@code y}, {@code pixelsWide} and {@code pixelsHigh} are the cell the
         * button has in the frame's own pixels; the picture is centred on it and has the size its file gives.
         */
        Zone(int index, float x, float y, float pixelsWide, float pixelsHigh, float labelX, float labelY,
             MouseSprites sprites) {
            this.code = index;
            this.sprites = sprites;
            this.width = sprites.width();
            this.height = sprites.height();
            this.x = x + pixelsWide / 2 - width;
            this.y = y + pixelsHigh / 2 - height;
            this.labelX = labelX;
            this.labelY = labelY;
        }
    }

    /** The mouse body, in the frame's pixels: the cell of its picture. */
    private static final MouseSprites BODY = new MouseSprites("body", 243, 371);
    private static final float BODY_CELL_X = 134.83f + 115 / 2f;
    private static final float BODY_CELL_Y = 141.55f + 179 / 2f;

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final MenuMemory memory;
    private final FadingPaint paint;
    private final DockTones tones = new DockTones();
    private final KeysKit.Tones kit = new KeysKit.Tones();
    private final String widgetPrefix;
    private final Screen parent;
    private final List<Key> keys = new ArrayList<>();
    private final List<Zone> zones = new ArrayList<>();
    private final List<Feature> features = new ArrayList<>();
    record Binding(Feature feature, int code, String command) { }

    private final CommandBinds commands;
    private final List<Binding> rows = new ArrayList<>();
    private final Binding[] byCode = new Binding[GLFW.GLFW_KEY_LAST + 1];
    private final List<Popup> popups = new ArrayList<>();
    private final List<Integer> recentShown = new ArrayList<>(MenuMemory.RECENT_KEYS);
    private final Map<String, String> widgetKeys = new HashMap<>();
    private final Map<String, List<String>> wrapped = new HashMap<>();
    private final String[] keyNames = new String[GLFW.GLFW_KEY_LAST + 1];
    private final float[] backBox = new float[5];
    private final float[] welcomeBox = new float[7];
    private String wrapLanguage = "";
    private final DockAnim fade = new DockAnim(0);
    private final DockAnim dim = new DockAnim(0);
    private final DockAnim shine = new DockAnim(0);
    private final DockAnim listScroll = new DockAnim(0);
    private final DockAnim welcome = new DockAnim(1);
    private final Hover back = new Hover();
    private final Hover reset = new Hover();
    private final Hover welcomeClose = new Hover();
    private final Hover[] recent = {new Hover(), new Hover(), new Hover(), new Hover()};
    private boolean welcomeGone;
    private String welcomeName;
    private String welcomePattern;
    private String welcomeText = "";
    private boolean dimShown;
    private boolean closing;
    private boolean pointing;
    private boolean draggingThumb;
    private float thumbGrab;
    private float scrollTarget;
    private float scale = 1;
    private double pointerX;
    private double pointerY;

    public KeysScreen(GuiThemeContext context, MenuPaint paint, String widgetPrefix, Screen parent) {
        super(context);
        this.context = context;
        this.catalog = context.features();
        this.commands = context.services().require(CommandBinds.class);
        this.memory = context.services().require(MenuMemory.class);
        this.paint = new FadingPaint(paint);
        this.widgetPrefix = widgetPrefix;
        this.parent = parent;
        for (Feature feature : catalog.all()) {
            if (feature.visibleInMenu() && feature.bindable()) {
                features.add(feature);
            }
        }
        refreshBinds();
        welcomeGone = memory.keysWelcomeClosed();
        buildKeyboard();
        // Style 6's mouse: the left and right buttons, the wheel and four side buttons, drawn from the
        // drawing's pictures, each in the cell it had in the frame, which the body's cut-outs confirm.
        zones.add(new Zone(0, 114.08f, 48.03f, 73, 117, 145, 106, new MouseSprites("m1", 154, 242)));
        zones.add(new Zone(1, 198.04f, 48.03f, 73, 117, 239, 106, new MouseSprites("m2", 154, 242)));
        zones.add(new Zone(2, 181.04f, 84.14f, 22, 48, 192, 107, new MouseSprites("m3", 48, 99)));
        zones.add(new Zone(3, 92.96f, 210, 39, 88, 111, 255, new MouseSprites("m4", 82, 183)));
        zones.add(new Zone(4, 110.34f, 153.5f, 31, 82, 124, 193, new MouseSprites("m5", 64, 170)));
        zones.add(new Zone(5, 252.5f, 210, 39, 88, 271, 255, new MouseSprites("m6", 82, 183)));
        zones.add(new Zone(6, 242.79f, 153.5f, 31, 82, 259, 193, new MouseSprites("m7", 64, 170)));
    }

    // --- layout ----------------------------------------------------------------------------------

    private float rowX;
    private float rowY = 8;

    private void key(String label, int code, float pixels) {
        float width = pixels / 2;
        keys.add(new Key(label, code, rowX, rowY, width, new Hover()));
        rowX += width + 4;
    }

    private void row() {
        rowX = 8;
    }

    private void nextRow() {
        rowY += 28;
    }

    /** Style 6's keyboard: five rows of keys 24 high, 4 apart, widths in its frame pixels. */
    private void buildKeyboard() {
        row();
        String[] digits = {"`", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "="};
        int[] digitCodes = {96, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 45, 61};
        for (int i = 0; i < digits.length; i++) {
            key(digits[i], digitCodes[i], 48);
        }
        key("BACK", GLFW.GLFW_KEY_BACKSPACE, 108);
        nextRow();
        row();
        key("TAB", GLFW.GLFW_KEY_TAB, 88);
        for (char letter : "QWERTYUIOP".toCharArray()) {
            key(String.valueOf(letter), letter, 48);
        }
        key("[", 91, 48);
        key("]", 93, 48);
        key("\\", 92, 68);
        nextRow();
        row();
        key("CAPS", GLFW.GLFW_KEY_CAPS_LOCK, 96);
        for (char letter : "ASDFGHJKL".toCharArray()) {
            key(String.valueOf(letter), letter, 48);
        }
        key(";", 59, 48);
        key("'", 39, 48);
        key("ENTER", GLFW.GLFW_KEY_ENTER, 116);
        nextRow();
        row();
        key("SHIFT", GLFW.GLFW_KEY_LEFT_SHIFT, 112);
        for (char letter : "ZXCVBNM".toCharArray()) {
            key(String.valueOf(letter), letter, 48);
        }
        key(",", 44, 48);
        key(".", 46, 48);
        key("/", 47, 48);
        key("SHIFT", GLFW.GLFW_KEY_RIGHT_SHIFT, 156);
        nextRow();
        row();
        key("CTRL", GLFW.GLFW_KEY_LEFT_CONTROL, 81);
        key("FN", -1, 48);
        key("ALT", GLFW.GLFW_KEY_LEFT_ALT, 72);
        key("", GLFW.GLFW_KEY_SPACE, 314);
        key("ALT", GLFW.GLFW_KEY_RIGHT_ALT, 72);
        key("FN", -1, 48);
        key("MENU", GLFW.GLFW_KEY_MENU, 64);
        key("CTRL", GLFW.GLFW_KEY_RIGHT_CONTROL, 81);
    }

    float halfWidth() {
        return width / 2f / scale;
    }

    float halfHeight() {
        return height / 2f / scale;
    }

    /** A coordinate cut to a whole unit of the screen, as style 6 casts its mouse sprites. */
    private float wholeX(float value) {
        return (float) Math.floor(value + halfWidth()) - halfWidth();
    }

    private float wholeY(float value) {
        return (float) Math.floor(value + halfHeight()) - halfHeight();
    }

    private void place() {
        scale = StyleUnits.fitted(context.theme().unitScale(), DockMenuScreen.UNIT_PIXELS,
            context.client().getWindow().getGuiScale(), width, height, BOARD_WIDTH + 2 * (SIDE + GAP) + 8, 2 * 194);
    }

    @Override
    protected void init() {
        place();
    }

    // --- the screen's services to its windows ----------------------------------------------------

    FadingPaint paint() {
        return paint;
    }

    KeysKit.Tones kit() {
        return kit;
    }

    String text(String key) {
        return widgetText(key);
    }

    /** Asks for the hand cursor this frame. */
    void point() {
        pointing = true;
    }

    List<Feature> features() {
        return features;
    }

    String name(Feature feature) {
        return lang(feature.nameKey());
    }

    String name(Binding binding) {
        return binding.feature() != null ? name(binding.feature()) : binding.command();
    }

    String category(Binding binding) {
        return binding.feature() != null ? lang(binding.feature().category().nameKey()) : text("keys.command");
    }

    private String recentName(int code) {
        return KeysKit.fit(paint, KeysKit.SMALL, name(boundTo(code)), 72, true);
    }

    /** The first feature, in the catalog's order, on {@code code}; {@code null} for none. */
    Binding boundTo(int code) {
        return code >= 0 && code < byCode.length ? byCode[code] : null;
    }

    private void refreshBinds() {
        java.util.Arrays.fill(byCode, null);
        rows.clear();
        for (Feature feature : features) {
            int code = catalog.bind(feature.id());
            if (code >= 0 && code < byCode.length) {
                Binding binding = new Binding(feature, code, null);
                rows.add(binding);
                if (byCode[code] == null) {
                    byCode[code] = binding;
                }
            }
        }
        commands.entries().forEach((code, draft) -> {
            if (byCode[code] == null) {
                Binding binding = new Binding(null, code, draft);
                byCode[code] = binding;
                rows.add(binding);
            }
        });
    }

    /** Assigns the selected feature through the same catalog used by the click menu. */
    void bind(int code, Feature feature) {
        commands.set(code, null);
        catalog.setBind(feature.id(), code);
        assigned(code);
    }

    void bindCommand(int code, String text) {
        if (boundTo(code) == null && CommandBinds.valid(text)) {
            commands.set(code, text);
            assigned(code);
        }
    }

    private void assigned(int code) {
        memory.noteKey(code);
        refreshBinds();
        closeAll();
    }

    void unbind(int code) {
        Binding shown = boundTo(code);
        if (shown == null) {
            return;
        }
        if (shown.feature() == null) {
            commands.set(code, null);
        } else {
            catalog.setBind(shown.feature().id(), KeyBindSetting.UNBOUND);
        }
        refreshBinds();
        if (boundTo(code) == null) {
            memory.forgetKey(code);
        }
    }

    void resetAll() {
        for (Feature feature : features) {
            if (catalog.bind(feature.id()) != KeyBindSetting.UNBOUND) {
                catalog.setBind(feature.id(), KeyBindSetting.UNBOUND);
            }
        }
        commands.clear();
        memory.forgetKeys();
        refreshBinds();
        closeAll();
    }

    void open(Popup popup) {
        popups.add(popup);
    }

    private Popup top() {
        for (int i = popups.size() - 1; i >= 0; i--) {
            if (!popups.get(i).closing()) {
                return popups.get(i);
            }
        }
        return null;
    }

    private void closeTop() {
        Popup top = top();
        if (top != null) {
            top.close();
        }
    }

    private void closeAll() {
        for (Popup popup : popups) {
            popup.close();
        }
    }

    /** A scissor over a box in the screen's units. */
    void clip(float x, float y, float w, float h) {
        float sx = width / 2f + x * scale;
        float sy = height / 2f + y * scale;
        paint.graphics().pose().pushMatrix();
        paint.graphics().pose().identity();
        paint.graphics().enableScissor((int) Math.floor(sx), (int) Math.floor(sy), (int) Math.ceil(sx + w * scale),
            (int) Math.ceil(sy + h * scale));
        paint.graphics().pose().popMatrix();
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        paint.begin(graphics);
        paint.update(context.theme(), System.currentTimeMillis());
        tones.update(paint);
        kit.update(paint, tones);
        float shown = fade.get();
        if (closing && fade.done()) {
            context.client().setScreen(parent);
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
        Popup top = top();
        boolean free = !closing && top == null;
        double mx = free ? pointerX : -1e4;
        double my = free ? pointerY : -1e4;
        drawBack(mx, my);
        drawHeader(mx, my);
        drawBoard(mx, my);
        drawFooter(mx, my);
        drawAllBinds(mx, my);
        drawMouse(mx, my);
        drawWelcome(mx, my);
        boolean anyOpen = top != null;
        if (anyOpen != dimShown) {
            dimShown = anyOpen;
            dim.to(anyOpen ? 1 : 0, 0.2, DockAnim.OUT_QUAD);
        }
        float dimmed = dim.get();
        if (dimmed > 0.01f) {
            paint.rect(-halfWidth(), -halfHeight(), 2 * halfWidth(), 2 * halfHeight(), 0,
                KeysKit.at(0xFF000000, dimmed * 80 / 255f));
        }
        popups.removeIf(Popup::gone);
        for (Popup popup : popups) {
            boolean live = !closing && popup == top;
            popup.draw(live ? pointerX : -1e4, live ? pointerY : -1e4);
        }
        graphics.pose().popMatrix();
        if (pointing && !closing) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);
        }
    }

    private float[] backBox() {
        float glyphWidth = KeysKit.glyphWidth("\uE054", KeysKit.NORMAL);
        float height = Math.max(KeysKit.glyphHeight(KeysKit.NORMAL), paint.lineHeight(KeysKit.NORMAL));
        backBox[0] = BOARD_X + 8;
        backBox[1] = BOARD_Y - 74;
        backBox[2] = glyphWidth + 4 + paint.measure(KeysKit.NORMAL, text("keys.back"));
        backBox[3] = height;
        backBox[4] = glyphWidth;
        return backBox;
    }

    private void drawBack(double mx, double my) {
        float[] box = backBox();
        float hover = back.update(this, insideBack(mx, my, box));
        paint.rect(box[0] - 5, box[1] - 3, box[2] + 10, box[3] + 6, 5,
            DockTones.mix(kit.panel, kit.keyHover, hover));
        int color = DockTones.mix(kit.white, kit.accent, hover);
        float middle = box[1] + box[3] / 2;
        KeysKit.glyph(paint, "\uE054", KeysKit.NORMAL, box[0], middle - KeysKit.glyphHeight(KeysKit.NORMAL) / 2, color);
        DockRows.middleMedium(paint, KeysKit.NORMAL, text("keys.back"), box[0] + box[4] + 4, middle, color);
    }

    private void drawHeader(double mx, double my) {
        float titleSize = 12;
        float middle = BOARD_Y - 14;
        String glyph = "\uE053";
        KeysKit.glyph(paint, glyph, titleSize, BOARD_X + 8, middle - KeysKit.glyphHeight(titleSize) / 2, kit.dim);
        DockRows.middleMedium(paint, titleSize, text("keys.title"),
            BOARD_X + 8 + KeysKit.glyphWidth(glyph, titleSize) + 4, middle, kit.white);
        float tabX = BOARD_X + BOARD_WIDTH - TAB_WIDTH;
        float tabY = BOARD_Y - TAB_HEIGHT + 1;
        KeysKit.corners(paint, tabX, tabY, TAB_WIDTH, TAB_HEIGHT, 8, kit.panel, false, false, true, true);
        float buttonX = tabX + 8;
        float buttonY = tabY + 6;
        if (Row.inside(mx, my, buttonX, buttonY, TAB_BUTTON, 16)) {
            point();
        }
        paint.rect(buttonX, buttonY, TAB_BUTTON, 16, 4, kit.accent);
        paint.border(buttonX, buttonY, TAB_BUTTON, 16, 4, 0.5f, KeysKit.at(kit.white, 0.12f));
        if (shine.done()) {
            shine.set(0).restart(1, 2.4, t -> t);
        }
        KeysKit.runningLight(paint, buttonX, buttonY, TAB_BUTTON, 16, 4, shine.get(), kit.white, 100 / 255f);
        String glyphQuick = "\uE0B7";
        float glyphWidth = KeysKit.glyphWidth(glyphQuick, KeysKit.NORMAL);
        String label = text("keys.quick");
        float total = glyphWidth + 2 + paint.measure(KeysKit.SMALL, label);
        float left = buttonX + (TAB_BUTTON - total) / 2;
        KeysKit.glyph(paint, glyphQuick, KeysKit.NORMAL, left, buttonY + 8 - KeysKit.glyphHeight(KeysKit.NORMAL) / 2,
            kit.white);
        DockRows.middleMedium(paint, KeysKit.SMALL, label, left + glyphWidth + 2, buttonY + 8, kit.white);
    }

    private void drawBoard(double mx, double my) {
        KeysKit.corners(paint, BOARD_X, BOARD_Y, BOARD_WIDTH, BOARD_HEIGHT, 8, kit.panel, false, true, true, false);
        for (Key key : keys) {
            float x = BOARD_X + key.x();
            float y = BOARD_Y + key.y();
            boolean bindable = key.code() >= 0;
            float hover = key.hover().update(this, bindable && Row.inside(mx, my, x, y, key.width(), 24));
            boolean bound = bindable && boundTo(key.code()) != null;
            int fill = bound ? kit.accent : DockTones.mix(kit.key, kit.keyHover, hover);
            paint.rect(x, y, key.width(), 24, 4, fill);
            if (!key.label().isEmpty()) {
                KeysKit.centred(paint, KeysKit.SMALL, key.label(), x + key.width() / 2, y + 12, bound ? kit.white : kit.dim,
                    true);
            }
        }
    }

    /** The recent keys that still carry a feature, newest first, four at most. */
    private List<Integer> recentShown() {
        recentShown.clear();
        for (Integer code : memory.recentKeys()) {
            if (boundTo(code) != null && recentShown.size() < MenuMemory.RECENT_KEYS) {
                recentShown.add(code);
            }
        }
        return recentShown;
    }

    private float recentWidth(int code) {
        return 4 + KeysKit.badgeWidth(paint, keyName(code)) + 4.5f
            + paint.measure(KeysKit.SMALL, recentName(code)) + 4;
    }

    private void drawFooter(double mx, double my) {
        float tabY = BOARD_Y + BOARD_HEIGHT - 1;
        KeysKit.corners(paint, BOARD_X, tabY, TAB_WIDTH, TAB_HEIGHT, 8, kit.panel, true, true, false, false);
        float buttonX = BOARD_X + 8;
        float buttonY = tabY + 6;
        float hover = reset.update(this, Row.inside(mx, my, buttonX, buttonY, TAB_BUTTON, 16));
        paint.rect(buttonX, buttonY, TAB_BUTTON, 16, 4, DockTones.mix(kit.panel, kit.red, hover));
        int ink = DockTones.mix(kit.dim, kit.white, hover);
        String glyph = "\uE0AA";
        float glyphWidth = KeysKit.glyphWidth(glyph, KeysKit.NORMAL);
        String label = text("keys.reset");
        float total = glyphWidth + 4 + paint.measure(KeysKit.SMALL, label);
        float left = buttonX + (TAB_BUTTON - total) / 2;
        KeysKit.glyph(paint, glyph, KeysKit.NORMAL, left, buttonY + 8 - KeysKit.glyphHeight(KeysKit.NORMAL) / 2, ink);
        DockRows.middleMedium(paint, KeysKit.SMALL, label, left + glyphWidth + 4, buttonY + 8, ink);
        float right = BOARD_X + BOARD_WIDTH;
        float pillY = BOARD_Y + BOARD_HEIGHT + 4.5f;
        List<Integer> shown = recentShown();
        for (int i = 0; i < shown.size(); i++) {
            int code = shown.get(i);
            float pillWidth = recentWidth(code);
            float pillX = right - pillWidth;
            float lit = recent[i].update(this, Row.inside(mx, my, pillX, pillY, pillWidth, 19));
            paint.rect(pillX, pillY, pillWidth, 19, 6, KeysKit.at(kit.accent, 0.2f + 0.2f * lit));
            float badge = KeysKit.badge(paint, pillX + 4, pillY + 3.5f, keyName(code), kit.accent, kit.white, 1);
            DockRows.middleMedium(paint, KeysKit.SMALL, recentName(code), pillX + 4 + badge + 4.5f, pillY + 9.5f,
                kit.white);
            right = pillX - 4;
        }
    }

    private float listContent() {
        int count = boundCount();
        return count == 0 ? 0 : count * ROW + (count - 1) * 4;
    }

    private float maxScroll() {
        return Math.max(0, listContent() - LIST_VIEW);
    }

    private int boundCount() {
        return rows.size();
    }

    private float allX() {
        return BOARD_X - GAP - SIDE;
    }

    private void drawAllBinds(double mx, double my) {
        float x = allX();
        paint.rect(x, BOARD_Y, SIDE, BOARD_HEIGHT, 8, kit.panel);
        String glyph = "\uE057";
        float middle = BOARD_Y + 16;
        KeysKit.glyph(paint, glyph, KeysKit.NORMAL, x + 8, middle - KeysKit.glyphHeight(KeysKit.NORMAL) / 2, kit.dim);
        DockRows.middleMedium(paint, KeysKit.NORMAL, text("keys.all"), x + 8 + KeysKit.glyphWidth(glyph, KeysKit.NORMAL) + 4,
            middle, kit.white);
        float top = BOARD_Y + LIST_TOP;
        float max = maxScroll();
        scrollTarget = Math.clamp(scrollTarget, 0, max);
        float scrolled = draggingThumb ? listScroll.set(scrollTarget).get()
            : Math.clamp(listScroll.to(scrollTarget, 0.25, DockAnim.OUT_QUART).get(), 0, max);
        clip(x + 8, top, 116, LIST_VIEW);
        boolean inList = Row.inside(mx, my, x + 8, top, 112, LIST_VIEW);
        int index = 0;
        for (Binding binding : rows) {
            int code = binding.code();
            float rowY = top + index * ROW_STEP - scrolled;
            index++;
            if (rowY + ROW < top || rowY > top + LIST_VIEW) {
                continue;
            }
            if (inList && Row.inside(mx, my, x + 8, rowY, 112, ROW)) {
                point();
            }
            drawBindRow(binding, code, x + 8, rowY);
        }
        paint.graphics().disableScissor();
        if (max > 0) {
            float barX = x + SIDE;
            float thumb = Math.max(8, LIST_VIEW * (LIST_VIEW / listContent()));
            float thumbY = top + scrolled / max * (LIST_VIEW - thumb);
            paint.rect(barX - 0.5f, top, 1, LIST_VIEW, 0.5f, kit.badge);
            paint.rect(barX - 1, thumbY, 2, thumb, 1, kit.thumb);
            if (draggingThumb || Row.inside(mx, my, barX - 3, thumbY, 6, thumb)) {
                point();
            }
        }
    }

    private void drawBindRow(Binding feature, int code, float x, float y) {
        paint.rect(x, y, 112, ROW, 4, kit.key);
        String keyName = keyName(code);
        float badgeWidth = KeysKit.badgeWidth(paint, keyName);
        float room = 104 - badgeWidth - 4;
        String name = KeysKit.fit(paint, KeysKit.NORMAL, name(feature), room, true);
        String kind = KeysKit.fit(paint, KeysKit.SMALL, category(feature), room, false);
        float nameHeight = paint.lineHeight(KeysKit.NORMAL);
        float textTop = y + (ROW - (nameHeight + 1 + paint.lineHeight(KeysKit.SMALL))) / 2;
        DockRows.labelMedium(paint, KeysKit.NORMAL, name, x + 4, textTop, kit.white);
        DockRows.label(paint, KeysKit.SMALL, kind, x + 4, textTop + nameHeight + 1, kit.dim);
        KeysKit.badge(paint, x + 112 - 4 - badgeWidth, y + 6.75f, keyName, kit.accent, kit.white, 1);
    }

    private float mouseX() {
        return BOARD_X + BOARD_WIDTH + GAP;
    }

    private float zoneX(float at) {
        return wholeX(mouseX() + (at - 64) / 2);
    }

    private float zoneY(float at) {
        return wholeY(BOARD_Y + (at - 32) / 2);
    }

    private void drawMouse(double mx, double my) {
        float x = mouseX();
        paint.rect(x, BOARD_Y, SIDE, BOARD_HEIGHT, 8, kit.panel);
        float bodyWidth = BODY.width();
        float bodyHeight = BODY.height();
        float bodyX = zoneX(BODY_CELL_X - bodyWidth);
        float bodyY = zoneY(BODY_CELL_Y - bodyHeight);
        piece(BODY, bodyX, bodyY, bodyWidth, bodyHeight, kit.key, KeysKit.at(kit.dim, 0.48f));
        Zone over = zoneAt(mx, my);
        if (over != null) {
            point();
        }
        for (Zone zone : zones) {
            boolean bound = boundTo(zone.code) != null;
            float hover = zone.hover.update(this, zone == over);
            int tint = bound ? kit.accent : DockTones.mix(kit.panel, kit.keyHover, hover);
            piece(zone.sprites, zoneX(zone.x), zoneY(zone.y), zone.width, zone.height, tint,
                KeysKit.at(kit.dim, bound ? 0 : 0.42f));
        }
        for (Zone zone : zones) {
            float lit = Math.max(boundTo(zone.code) != null ? 1 : 0, zone.hover.get());
            KeysKit.centred(paint, KeysKit.SMALL, keyName(zone.code), x + (zone.labelX - 64) / 2,
                BOARD_Y + (zone.labelY - 32) / 2, DockTones.mix(kit.dim, kit.white, lit), true);
        }
    }

    /** A piece of the mouse: its fill in {@code tint} and its outline over that. */
    private void piece(MouseSprites sprites, float x, float y, float width, float height, int tint, int line) {
        Draw.sprite(paint.graphics(), sprites.fill, x, y, width, height, DockTones.fade(tint, paint.fade));
        Draw.sprite(paint.graphics(), sprites.outline, x, y, width, height, DockTones.fade(line, paint.fade));
    }

    /** The topmost bindable region under the pointer. */
    private Zone zoneAt(double mx, double my) {
        for (int i = zones.size() - 1; i >= 0; i--) {
            Zone zone = zones.get(i);
            float x = zoneX(zone.x);
            float y = zoneY(zone.y);
            if (Row.inside(mx, my, x, y, zone.width, zone.height)
                && zone.sprites.solid((float) ((mx - x) / zone.width), (float) ((my - y) / zone.height))) {
                return zone;
            }
        }
        return null;
    }

    /** The welcome note's box: left, width, glyph width, glyph height, title and body heights, height. */
    private float[] welcomeBox(List<String> title, List<String> body) {
        float glyphWidth = KeysKit.glyphWidth("\uE04E", KeysKit.NORMAL);
        float glyphHeight = KeysKit.glyphHeight(KeysKit.NORMAL);
        float titleHeight = KeysKit.linesHeight(paint, KeysKit.NORMAL, title.size(), 2);
        float bodyHeight = KeysKit.linesHeight(paint, KeysKit.SMALL, body.size(), 2);
        float block = titleHeight + 4 + bodyHeight;
        float width = glyphWidth + 4 + 268;
        welcomeBox[0] = -width / 2;
        welcomeBox[1] = width;
        welcomeBox[2] = glyphWidth;
        welcomeBox[3] = glyphHeight;
        welcomeBox[4] = titleHeight;
        welcomeBox[5] = block;
        welcomeBox[6] = Math.max(glyphHeight, block);
        return welcomeBox;
    }

    private float welcomeTop() {
        return BOARD_Y + BOARD_HEIGHT + 82;
    }

    private List<String> welcomeTitle() {
        return wrap(KeysKit.NORMAL, text("keys.welcome.title"), 220, true);
    }

    private List<String> welcomeBody() {
        String name = clientName();
        if (!name.equals(welcomeName) || !text("keys.welcome.body").equals(welcomePattern)) {
            welcomeName = name;
            welcomePattern = text("keys.welcome.body");
            welcomeText = welcomePattern.formatted(name);
        }
        return wrap(KeysKit.SMALL, welcomeText, 220, false);
    }

    private void drawWelcome(double mx, double my) {
        float alpha = welcomeGone ? welcome.get() : 1;
        if (welcomeGone && alpha < 0.01f) {
            return;
        }
        List<String> title = welcomeTitle();
        List<String> body = welcomeBody();
        float[] box = welcomeBox(title, body);
        float top = welcomeTop();
        paint.rect(box[0] - 6, top - 5, box[1] + 12, box[6] + 10, 6, KeysKit.at(kit.panel, alpha));
        float textX = box[0] + box[2] + 4;
        float textTop = top + (box[6] - box[5]) / 2;
        KeysKit.glyph(paint, "\uE04E", KeysKit.NORMAL, box[0], textTop + (paint.lineHeight(KeysKit.NORMAL) - box[3]) / 2,
            KeysKit.at(kit.accent, alpha));
        KeysKit.lines(paint, KeysKit.NORMAL, title, textX, textTop, 2, KeysKit.at(kit.white, alpha), true);
        KeysKit.lines(paint, KeysKit.SMALL, body, textX, textTop + box[4] + 4, 2, KeysKit.at(kit.dim, alpha), false);
        float crossWidth = KeysKit.glyphWidth(KeysKit.CROSS, KeysKit.NORMAL);
        float crossHeight = KeysKit.glyphHeight(KeysKit.NORMAL);
        float crossX = box[0] + box[1] - crossWidth - 2;
        float hover = welcomeClose.update(this, !welcomeGone && Row.inside(mx, my, crossX, top, crossWidth, crossHeight));
        KeysKit.cross(paint, crossX + crossWidth / 2, top + crossHeight / 2, crossHeight,
            KeysKit.at(DockTones.mix(kit.light, kit.dim, hover), alpha));
    }

    // --- input -----------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing) {
            return true;
        }
        double x = (event.x() - width / 2f) / scale;
        double y = (event.y() - height / 2f) / scale;
        int button = event.button();
        Popup top = top();
        if (top != null) {
            if (top.listening() && button >= GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
                top.capture(button);
                return true;
            }
            if (top.click(x, y, button)) {
                return true;
            }
            if (!top.inside(x, y)) {
                top.close();
                Popup next = top();
                if (next != null && next != top) {
                    next.click(x, y, button);
                }
            }
            return true;
        }
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return true;
        }
        if (pressWelcome(x, y) || pressBack(x, y) || pressHeader(x, y) || pressFooter(x, y) || pressList(x, y)) {
            return true;
        }
        Zone zone = zoneAt(x, y);
        if (zone != null) {
            open(new KeysPopups.KeyPopup(this, zone.code, zoneX(zone.x) + zone.width / 2, zoneY(zone.y) + zone.height));
            return true;
        }
        for (Key key : keys) {
            float kx = BOARD_X + key.x();
            float ky = BOARD_Y + key.y();
            if (key.code() >= 0 && Row.inside(x, y, kx, ky, key.width(), 24)) {
                open(new KeysPopups.KeyPopup(this, key.code(), kx + key.width() / 2, ky + 24));
                return true;
            }
        }
        return true;
    }

    private boolean pressWelcome(double x, double y) {
        if (welcomeGone) {
            return false;
        }
        float[] box = welcomeBox(welcomeTitle(), welcomeBody());
        float crossWidth = KeysKit.glyphWidth(KeysKit.CROSS, KeysKit.NORMAL);
        float crossX = box[0] + box[1] - crossWidth - 2;
        if (!Row.inside(x, y, crossX, welcomeTop(), crossWidth, KeysKit.glyphHeight(KeysKit.NORMAL))) {
            return false;
        }
        welcomeGone = true;
        welcome.to(0, 0.25, DockAnim.OUT_QUAD);
        memory.closeKeysWelcome();
        return true;
    }

    private boolean pressBack(double x, double y) {
        if (insideBack(x, y, backBox())) {
            onClose();
            return true;
        }
        return false;
    }

    private static boolean insideBack(double x, double y, float[] box) {
        return Row.inside(x, y, box[0] - 5, box[1] - 3, box[2] + 10, box[3] + 6);
    }

    private boolean pressHeader(double x, double y) {
        float buttonX = BOARD_X + BOARD_WIDTH - TAB_WIDTH + 8;
        float buttonY = BOARD_Y - TAB_HEIGHT + 1 + 6;
        if (Row.inside(x, y, buttonX, buttonY, TAB_BUTTON, 16)) {
            open(new KeysPopups.QuickBindPopup(this, buttonX + TAB_BUTTON, buttonY + 8));
            return true;
        }
        return false;
    }

    private boolean pressFooter(double x, double y) {
        float buttonX = BOARD_X + 8;
        float buttonY = BOARD_Y + BOARD_HEIGHT - 1 + 6;
        if (Row.inside(x, y, buttonX, buttonY, TAB_BUTTON, 16)) {
            open(new KeysPopups.ResetPopup(this, buttonX + TAB_BUTTON / 2, buttonY + 16));
            return true;
        }
        float right = BOARD_X + BOARD_WIDTH;
        float pillY = BOARD_Y + BOARD_HEIGHT + 4.5f;
        for (int code : recentShown()) {
            float pillWidth = recentWidth(code);
            float pillX = right - pillWidth;
            if (Row.inside(x, y, pillX, pillY, pillWidth, 19)) {
                open(new KeysPopups.KeyPopup(this, code, pillX + pillWidth / 2, pillY + 19));
                return true;
            }
            right = pillX - 4;
        }
        return false;
    }

    private boolean pressList(double x, double y) {
        float left = allX();
        float top = BOARD_Y + LIST_TOP;
        float max = maxScroll();
        float scrolled = Math.clamp(listScroll.get(), 0, max);
        if (max > 0) {
            float thumb = Math.max(8, LIST_VIEW * (LIST_VIEW / listContent()));
            float thumbY = top + scrolled / max * (LIST_VIEW - thumb);
            if (Row.inside(x, y, left + SIDE - 3, thumbY, 6, thumb)) {
                draggingThumb = true;
                thumbGrab = (float) y - thumbY;
                return true;
            }
        }
        if (!Row.inside(x, y, left + 8, top, 112, LIST_VIEW)) {
            return false;
        }
        int index = 0;
        for (Binding binding : rows) {
            int code = binding.code();
            float rowY = top + index * ROW_STEP - scrolled;
            index++;
            if (Row.inside(x, y, left + 8, rowY, 112, ROW)) {
                open(new KeysPopups.KeyPopup(this, code, left + 8 + 56, rowY + ROW));
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (!draggingThumb) {
            return true;
        }
        double y = (event.y() - height / 2f) / scale;
        float top = BOARD_Y + LIST_TOP;
        float max = maxScroll();
        if (max <= 0) {
            draggingThumb = false;
            return true;
        }
        float thumb = Math.max(8, LIST_VIEW * (LIST_VIEW / listContent()));
        float travel = LIST_VIEW - thumb;
        float at = Math.clamp((float) y - thumbGrab, top, top + travel);
        scrollTarget = travel <= 0 ? 0 : max * (at - top) / travel;
        listScroll.set(scrollTarget);
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        draggingThumb = false;
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        double x = (mouseX - width / 2f) / scale;
        double y = (mouseY - height / 2f) / scale;
        if (top() == null && Row.inside(x, y, allX(), BOARD_Y, SIDE, BOARD_HEIGHT)) {
            scrollTarget = Math.clamp(scrollTarget - (float) scrollY * 18, 0, maxScroll());
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (closing) {
            return true;
        }
        int key = event.key();
        Popup top = top();
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (top != null) {
                top.close();
            } else {
                onClose();
            }
            return true;
        }
        if (top != null) {
            if (top.listening()) {
                top.capture(key);
            } else {
                top.key(event);
            }
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        Popup top = top();
        return top != null && top.type(event.codepoint()) || super.charTyped(event);
    }

    // --- screen ----------------------------------------------------------------------------------

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The screen paints its own backdrop.
    }

    @Override
    public boolean isPauseScreen() {
        return parent != null && parent.isPauseScreen();
    }

    @Override
    public void added() {
        super.added();
        fade.set(0).to(1, 0.2, DockAnim.OUT_QUART);
        interfaceSound(InterfaceEvent.MENU_OPEN);
    }

    @Override
    public void onClose() {
        if (!closing) {
            closing = true;
            closeAll();
            fade.to(0, 0.2, DockAnim.OUT_QUART);
        }
    }

    @Override
    public void removed() {
        interfaceSound(InterfaceEvent.MENU_CLOSE);
        super.removed();
    }

    private String lang(String key) {
        return context.localization().get(key);
    }

    private String widgetText(String key) {
        return lang(widgetKeys.computeIfAbsent(key, name -> widgetPrefix + name));
    }

    private void interfaceSound(InterfaceEvent event) {
        context.sounds().playInterface(event);
    }

    /** {@link KeysKit#wrap}, kept while the text, the language and the face stay the same. */
    List<String> wrap(float size, String value, float width, boolean medium) {
        String language = context.localization().language();
        if (!language.equals(wrapLanguage)) {
            wrapLanguage = language;
            wrapped.clear();
        }
        String key = (medium ? 'm' : 'r') + Float.toString(size) + '|' + width + '|' + value;
        List<String> lines = wrapped.get(key);
        if (lines == null) {
            if (wrapped.size() > 64) {
                wrapped.clear();
            }
            lines = List.copyOf(KeysKit.wrap(paint, size, value, width, medium));
            wrapped.put(key, lines);
        }
        return lines;
    }

    /** {@link KeysKit#keyName}, worked out once per key. */
    String keyName(int code) {
        if (code < 0 || code >= keyNames.length) {
            return KeysKit.keyName(code);
        }
        String name = keyNames[code];
        if (name == null) {
            name = KeysKit.keyName(code);
            keyNames[code] = name;
        }
        return name;
    }
}
