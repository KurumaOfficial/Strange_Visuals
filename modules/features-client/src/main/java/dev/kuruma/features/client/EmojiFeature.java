package dev.kuruma.features.client;

import dev.kuruma.api.client.ChatEmoji;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.StringSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * Emoji in the chat. A received message shows each code between colons
 * ({@code :joy:}) as a picture, and the emoji characters players send as the same pictures; the chat
 * screen has a button and a hotkey (Ctrl and the key) for a palette whose cells put the code into the
 * input line. Only the display changes: the message the chat keeps and copies, and what is sent, are
 * the text, so other players see the code.
 *
 * <p>The pictures are glyphs of three fonts, {@code emoji_12}, {@code emoji_14} and {@code emoji_19} (the
 * sizes of the reference's pictures), so the game wraps, fades and clips them with the text. The font of the
 * size nearest the line's size on screen is used. They are decoded when the fonts are loaded and
 * baked into the game's glyph textures only when one is drawn; there is no atlas of all 414 of them.
 */
public final class EmojiFeature extends Feature implements ChatEmoji {

    /** A picture is as tall as a line of text. */
    static final int LINE = 9;
    private static final int BUTTON = 12;
    private static final int PAD = 4;
    private static final int TITLE = 13;
    private static final int FOOTER = 13;
    private static final int VISIBLE_ROWS = 6;
    private static final int PANEL_WIDTH = EmojiGrid.COLUMNS * EmojiGrid.CELL + 2 * PAD;
    private static final int VIEW = VISIBLE_ROWS * EmojiGrid.CELL;
    private static final int PANEL_HEIGHT = TITLE + VIEW + FOOTER;
    private static final float PICTURE_SCALE = 1.5f;
    private static final int GLFW_ESCAPE = GLFW.GLFW_KEY_ESCAPE;

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_PERIOD);
    private final BooleanSetting button = settings().bool("button", true);
    private final BooleanSetting characters = settings().bool("characters", true);
    private final StringSetting recentCodes = settings().when(() -> false).string("recent", "", 160);
    private final Consumer<Boolean> rescale = value -> rescaleChat();
    private final EmojiCatalog catalog = EmojiCatalog.shared();
    private final Component[] pictures = new Component[catalog.size()];
    private final List<String> recent = new ArrayList<>();
    private Overrides overrides;
    private LocalizationService localization;
    private ClientTheme theme;
    private boolean open;
    private float scroll;

    public EmojiFeature() {
        super("emoji", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        localization = services.require(LocalizationService.class);
        theme = services.require(ClientTheme.class);
        loadRecent();
        characters.addListener(rescale);
        overrides.set(OverrideSlots.CHAT_EMOJI, this);
        rescaleChat();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        characters.removeListener(rescale);
        open = false;
        if (overrides != null) {
            overrides.clear(OverrideSlots.CHAT_EMOJI);
        }
        overrides = null;
        rescaleChat();
    }

    /** Asks the chat to wrap its messages again, now with or without the pictures. */
    private static void rescaleChat() {
        Minecraft game = Minecraft.getInstance();
        if (game.gui != null) {
            game.gui.getChat().rescaleChat();
        }
    }

    // --- display -------------------------------------------------------------------------------------

    /** The size of the picture file whose pixels a line of text of this scale shows nearest, never smaller than the line. */
    static int sizeFor(double guiScale, double chatScale) {
        double wanted = LINE * guiScale * chatScale;
        for (int size : EmojiCatalog.SIZES) {
            if (size >= wanted - 1) {
                return size;
            }
        }
        return EmojiCatalog.SIZES[EmojiCatalog.SIZES.length - 1];
    }

    static FontDescription fontOf(int size) {
        return new FontDescription.Resource(Identifier.fromNamespaceAndPath("kuruma", "emoji_" + size));
    }

    /** The style of a picture: its font, white and plain, with no shadow, so it is shown as it is drawn. */
    static Style pictureStyle(Style around, int size) {
        return around.withFont(fontOf(size)).withColor(0xFFFFFF).withBold(false).withItalic(false)
            .withUnderlined(false).withStrikethrough(false).withObfuscated(false).withoutShadow();
    }

    @Override
    public Component display(Component message) {
        Minecraft game = Minecraft.getInstance();
        int size = sizeFor(game.getWindow().getGuiScale(), game.options.chatScale().get());
        return rewrite(message, catalog, characters.get(), size);
    }

    /**
     * {@code message} with every emoji in it a picture of the font of {@code size}, each stretch of text keeping the
     * style (colour, click, hover) it had; {@code message} itself when it holds no emoji.
     */
    static Component rewrite(Component message, EmojiCatalog catalog, boolean characters, int size) {
        if (!EmojiText.contains(message.getString(), catalog, characters)) {
            return message;
        }
        MutableComponent out = Component.empty();
        message.visit((style, text) -> {
            for (EmojiText.Part part : EmojiText.split(text, catalog, characters)) {
                if (part.isEmoji()) {
                    out.append(Component.literal(String.valueOf(part.emoji().glyph())).setStyle(pictureStyle(style, size)));
                } else {
                    out.append(Component.literal(part.text()).setStyle(style));
                }
            }
            return Optional.empty();
        }, Style.EMPTY);
        return out;
    }

    // --- palette -------------------------------------------------------------------------------------

    @Override
    public int inputReserve() {
        return button.get() ? BUTTON + 2 : 0;
    }

    private EmojiGrid grid() {
        return new EmojiGrid(recent.size(), catalog.size());
    }

    private int panelX(int width) {
        return width - 2 - PANEL_WIDTH;
    }

    private int panelY(int height) {
        return height - 16 - PANEL_HEIGHT;
    }

    private boolean overPanel(double x, double y, int width, int height) {
        return open && x >= panelX(width) && x < panelX(width) + PANEL_WIDTH && y >= panelY(height) && y < panelY(height) + PANEL_HEIGHT;
    }

    private boolean overButton(double x, double y, int width, int height) {
        return button.get() && x >= width - BUTTON - 2 && x < width - 2 && y >= height - 14 && y < height - 2;
    }

    /** The emoji at this point of the open palette, or {@code null}. */
    private EmojiCatalog.Entry entryAt(double x, double y, int width, int height) {
        if (!overPanel(x, y, width, height)) {
            return null;
        }
        double localX = x - panelX(width) - PAD;
        double localY = y - panelY(height) - TITLE;
        if (localY < 0 || localY >= VIEW) {
            return null;
        }
        EmojiGrid.Hit hit = grid().cellAt(localX, localY + scroll);
        if (hit == null) {
            return null;
        }
        return hit.recent() ? catalog.byCode(recent.get(hit.index())) : catalog.entries().get(hit.index());
    }

    private Component picture(EmojiCatalog.Entry entry) {
        Component component = pictures[entry.index()];
        if (component == null) {
            component = Component.literal(String.valueOf(entry.glyph())).setStyle(pictureStyle(Style.EMPTY, EmojiCatalog.SIZES[2]));
            pictures[entry.index()] = component;
        }
        return component;
    }

    private void drawPicture(GuiGraphics graphics, EmojiCatalog.Entry entry, float x, float y, float scale) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(scale, scale);
        graphics.drawString(Minecraft.getInstance().font, picture(entry), 0, 0, 0xFFFFFFFF, false);
        graphics.pose().popMatrix();
    }

    @Override
    public void draw(GuiGraphics graphics, int mouseX, int mouseY, int width, int height) {
        int accent = theme.accent();
        int line = 0xFF000000 | accent;
        boolean over = overButton(mouseX, mouseY, width, height);
        if (button.get()) {
            int x = width - BUTTON - 2;
            int y = height - 14;
            graphics.fill(x, y, x + BUTTON, y + BUTTON, over || open ? 0xE0202028 : 0xB0101014);
            graphics.renderOutline(x, y, BUTTON, BUTTON, open || over ? line : 0x60FFFFFF);
            drawPicture(graphics, catalog.byName("blush"), x + 1.5f, y + 2.5f, 1.0f);
        }
        if (!open) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        int px = panelX(width);
        int py = panelY(height);
        graphics.fill(px, py, px + PANEL_WIDTH, py + PANEL_HEIGHT, 0xE8101014);
        graphics.renderOutline(px, py, PANEL_WIDTH, PANEL_HEIGHT, line);
        graphics.drawString(font, localization.get("emoji.title"), px + PAD, py + 3, 0xFFFFFFFF, false);
        EmojiGrid grid = grid();
        scroll = Math.max(0, Math.min(scroll, grid.maxScroll(VIEW)));
        int cx = px + PAD;
        int cy = py + TITLE;
        EmojiCatalog.Entry hovered = entryAt(mouseX, mouseY, width, height);
        graphics.enableScissor(cx, cy, cx + EmojiGrid.COLUMNS * EmojiGrid.CELL, cy + VIEW);
        if (!recent.isEmpty()) {
            graphics.drawString(font, localization.get("emoji.recent"), cx, cy + 2 - Math.round(scroll), 0xFFAAAAAA, false);
        }
        graphics.drawString(font, localization.get("emoji.all"), cx, cy + grid.allTop() + 2 - Math.round(scroll), 0xFFAAAAAA, false);
        for (int i = 0; i < recent.size(); i++) {
            EmojiCatalog.Entry entry = catalog.byCode(recent.get(i));
            if (entry != null) {
                cell(graphics, entry, cx + grid.cellLeft(i), cy + grid.cellTop(true, i) - scroll, hovered == entry, accent);
            }
        }
        // Only the rows in view are drawn.
        int first = Math.max(0, (int) ((scroll - grid.allTop() - EmojiGrid.HEADING) / EmojiGrid.CELL)) * EmojiGrid.COLUMNS;
        int last = Math.min(catalog.size(), first + (VISIBLE_ROWS + 2) * EmojiGrid.COLUMNS);
        for (int i = first; i < last; i++) {
            float top = cy + grid.cellTop(false, i) - scroll;
            if (top + EmojiGrid.CELL >= cy && top < cy + VIEW) {
                cell(graphics, catalog.entries().get(i), cx + grid.cellLeft(i), top, hovered == catalog.entries().get(i), accent);
            }
        }
        graphics.disableScissor();
        String foot = hovered == null ? localization.get("emoji.hint") : hovered.typed();
        graphics.drawString(font, foot, px + PAD, py + PANEL_HEIGHT - 10, hovered == null ? 0xFF888888 : 0xFFFFFFFF, false);
    }

    private void cell(GuiGraphics graphics, EmojiCatalog.Entry entry, int x, float y, boolean hovered, int accent) {
        if (hovered) {
            graphics.fill(x, Math.round(y), x + EmojiGrid.CELL, Math.round(y) + EmojiGrid.CELL, (accent & 0xFFFFFF) | 0x66000000);
        }
        drawPicture(graphics, entry, x + 1.25f, y + 2.5f, PICTURE_SCALE);
    }

    @Override
    public boolean click(double mouseX, double mouseY, int mouseButton, int width, int height, EditBox input) {
        if (overButton(mouseX, mouseY, width, height)) {
            if (mouseButton == 0) {
                toggle();
            }
            return true;
        }
        if (!open) {
            return false;
        }
        if (!overPanel(mouseX, mouseY, width, height)) {
            open = false;
            return false;
        }
        EmojiCatalog.Entry entry = entryAt(mouseX, mouseY, width, height);
        if (mouseButton == 0 && entry != null) {
            insert(entry, input, Minecraft.getInstance().hasShiftDown());
        }
        return true;
    }

    /** Puts the code of {@code entry} into the input line at the cursor. */
    void insert(EmojiCatalog.Entry entry, EditBox input, boolean keepOpen) {
        input.insertText(entry.typed());
        remember(entry);
        if (!keepOpen) {
            open = false;
        }
    }

    private void toggle() {
        open = !open;
        if (open) {
            scroll = 0;
        }
    }

    @Override
    public boolean key(int pressed, boolean control) {
        if (control && key.isBound() && pressed == key.get()) {
            toggle();
            return true;
        }
        if (open && pressed == GLFW_ESCAPE) {
            open = false;
            return true;
        }
        return false;
    }

    @Override
    public boolean scroll(double mouseX, double mouseY, double amount, int width, int height) {
        if (!overPanel(mouseX, mouseY, width, height)) {
            return false;
        }
        scroll = (float) Math.max(0, Math.min(scroll - amount * EmojiGrid.CELL, grid().maxScroll(VIEW)));
        return true;
    }

    @Override
    public void closed() {
        open = false;
    }

    // --- recent --------------------------------------------------------------------------------------

    private void loadRecent() {
        recent.clear();
        for (String code : recentCodes.value().split(" ")) {
            if (!code.isEmpty() && catalog.byCode(code) != null && recent.size() < EmojiGrid.RECENT_LIMIT) {
                recent.add(code);
            }
        }
    }

    /** Moves the emoji to the front of the recent ones, which are kept between runs. */
    void remember(EmojiCatalog.Entry entry) {
        recent.remove(entry.code());
        recent.add(0, entry.code());
        while (recent.size() > EmojiGrid.RECENT_LIMIT) {
            recent.remove(recent.size() - 1);
        }
        recentCodes.set(String.join(" ", recent));
    }

    List<String> recentCodesForTest() {
        return List.copyOf(recent);
    }
}
