package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Soup-compatible friend list for the Home tab.
 *
 * <p>120 px panel with an 18 px header, a 15 px add field and 14 px rows. Mutations go through
 * {@link FriendManagementService}; the panel never owns file I/O. The list is refreshed at most
 * every three seconds and after every local mutation.</p>
 */
final class FriendsPanel {
    private static final int HEADER_HEIGHT = 18;
    private static final int INPUT_HEIGHT = 15;
    private static final int ENTRY_HEIGHT = 14;
    private static final int ENTRY_SPACING = 2;
    private static final int PADDING = 9;
    private static final int MIN_HEIGHT = 130;
    private static final int MAX_LIST_HEIGHT = 120;
    private static final long REFRESH_INTERVAL_MILLIS = 3_000L;
    private static final Identifier TRASH_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/trash.png"
    );

    private final FriendManagementService friends;
    private final LocalizationService localization;
    private final TextInputModel input = new TextInputModel();
    private final HoverScale hover = new HoverScale(0.95f, 1.0f);
    private final List<String> cached = new ArrayList<>();
    private final List<String> visible = new ArrayList<>();
    private int visibleVersion = -1;
    private int cacheVersion;
    private int visibleCacheVersion = -1;
    private String visibleFilter = "";
    private int x;
    private int y;
    private int width;
    private int height;
    private double scroll;
    private double smoothScroll;
    private long lastRefresh;

    FriendsPanel(FriendManagementService friends, LocalizationService localization) {
        this.friends = friends;
        this.localization = localization;
    }

    void position(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    boolean typing() {
        return input.typing();
    }

    void blur() {
        input.blur();
    }

    void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        float frameSeconds
    ) {
        refresh();
        List<String> visibleFriends = visibleFriends();
        height = computeHeight();
        float scale = hover.update(hovered(mouseX, mouseY), frameSeconds);
        boolean scaled = scale != 1.0f;
        if (scaled) {
            float centerX = x + width / 2.0f;
            float centerY = y + height / 2.0f;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-centerX, -centerY);
        }
        drawFrame(graphics, palette);
        drawInput(graphics, mouseX, mouseY, palette, accent);
        drawList(graphics, visibleFriends, mouseX, mouseY, palette, accent);
        if (scaled) {
            graphics.pose().popMatrix();
        }
    }

    private boolean hovered(int mouseX, int mouseY) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        int inputY = y + HEADER_HEIGHT + PADDING;
        if (GuiPaint.hovered(mouseX, mouseY, x + PADDING, inputY, width - PADDING * 2, INPUT_HEIGHT)) {
            input.click(mouseX, x + PADDING + 4, width - PADDING * 2 - 8, 13);
            return true;
        }
        int listY = listY();
        int listHeight = listHeight();
        if (!GuiPaint.hovered(mouseX, mouseY, x + PADDING, listY, width - PADDING * 2, listHeight)) {
            input.blur();
            return false;
        }
        List<String> visibleFriends = visibleFriends();
        int start = firstVisibleRow(visibleFriends.size());
        int end = lastVisibleRow(start, visibleFriends.size());
        int iconSize = 8;
        int trashX = x + width - PADDING - iconSize - 4;
        for (int index = start; index < end; index++) {
            int entryY = entryY(index, listY);
            if (entryY < listY || entryY + ENTRY_HEIGHT > listY + listHeight) {
                continue;
            }
            if (GuiPaint.hovered(mouseX, mouseY, trashX - 2, entryY + 3, iconSize + 4, iconSize + 4)) {
                if (friends.removeFriend(visibleFriends.get(index))) {
                    invalidate();
                }
                return true;
            }
        }
        return false;
    }

    boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        int listY = listY();
        int listHeight = listHeight();
        if (!GuiPaint.hovered(mouseX, mouseY, x + PADDING, listY, width - PADDING * 2, listHeight)) {
            return false;
        }
        int max = maxScroll(visibleFriends().size());
        if (max <= 0) {
            return false;
        }
        scroll = Math.max(0.0, Math.min(max, scroll - amount * 15.0));
        return true;
    }

    boolean keyPressed(int key) {
        if (!input.typing()) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE -> {
                input.clear();
                input.blur();
                return true;
            }
            case GLFW.GLFW_KEY_ENTER -> {
                String name = input.value().trim();
                if (!name.isEmpty()) {
                    boolean exists = containsIgnoreCase(name);
                    if (exists || friends.addFriend(name)) {
                        input.clear();
                        invalidate();
                    }
                }
                return true;
            }
            case GLFW.GLFW_KEY_BACKSPACE -> {
                input.backspace();
                return true;
            }
            case GLFW.GLFW_KEY_DELETE -> {
                input.delete();
                return true;
            }
            case GLFW.GLFW_KEY_LEFT -> {
                input.left();
                return true;
            }
            case GLFW.GLFW_KEY_RIGHT -> {
                input.right();
                return true;
            }
            case GLFW.GLFW_KEY_HOME -> {
                input.home();
                return true;
            }
            case GLFW.GLFW_KEY_END -> {
                input.end();
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    boolean charTyped(int codepoint) {
        if (!input.typing() || input.value().length() >= 32) {
            return false;
        }
        char character = (char) codepoint;
        if (!(Character.isLetterOrDigit(character) || character == '_' || character == '-')) {
            return false;
        }
        input.insert(codepoint);
        return true;
    }

    private void drawFrame(GuiGraphics graphics, ThemePalette palette) {
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            5,
            GuiPaint.SOFTNESS,
            palette.mainGuiColor(),
            GuiPaint.withAlpha(palette.outlineColor(), 0.56f)
        );
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x + 1.0f,
            y + 1.0f,
            width - 2.0f,
            HEADER_HEIGHT,
            4,
            GuiPaint.SOFTNESS,
            SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT,
            palette.guiRectColor2(),
            palette.guiRectColor2(),
            palette.guiRectColor2(),
            palette.guiRectColor2()
        );
        GuiPaint.centeredText(
            graphics,
            localization.get("ui.friends"),
            x + width / 2,
            y + 5,
            palette.textColor(),
            14
        );
    }

    private void drawInput(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent
    ) {
        int inputY = y + HEADER_HEIGHT + PADDING;
        int fieldX = x + PADDING;
        int fieldWidth = width - PADDING * 2;
        boolean active = input.typing() || GuiPaint.hovered(mouseX, mouseY, fieldX, inputY, fieldWidth, INPUT_HEIGHT);
        GuiPaint.outlinedRoundedRect(
            graphics,
            fieldX,
            inputY,
            fieldWidth,
            INPUT_HEIGHT,
            2,
            GuiPaint.SOFTNESS,
            GuiPaint.opaqueMix(palette.mainGuiColor(), palette.guiRectColor(), active ? 0.8f : 0.5f),
            palette.outlineColor()
        );
        String value = input.value();
        int color = value.isEmpty() ? palette.descriptionColor() : palette.textColor();
        if (value.isEmpty() && !input.typing()) {
            value = localization.get("ui.friends.placeholder");
        }
        float offset = input.scrollOffset(13, fieldWidth - 8);
        GuiPaint.text(graphics, value, fieldX + 4 - Math.round(offset), inputY + 5, color, 13);
        if (input.typing() && System.currentTimeMillis() % 1000 < 500) {
            int caretX = fieldX + 4 + Math.round(input.caretX(13, fieldWidth - 8));
            GuiPaint.fill(graphics, caretX, inputY + 3, 1, INPUT_HEIGHT - 6, 0xFFFFFFFF);
        }
        GuiPaint.centeredText(
            graphics,
            localization.get(input.value().isEmpty()
                ? "ui.friends.instruction_empty"
                : "ui.friends.instruction_add"),
            x + width / 2,
            inputY + INPUT_HEIGHT + 4,
            palette.descriptionColor(),
            10
        );
    }

    private void drawList(
        GuiGraphics graphics,
        List<String> visibleFriends,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent
    ) {
        int listY = listY();
        int listHeight = listHeight();
        if (cached.isEmpty()) {
            drawEmpty(graphics, palette, listY, listHeight,
                localization.get("ui.friends.empty_title"),
                localization.get("ui.friends.empty_subtitle"));
            return;
        }
        if (visibleFriends.isEmpty()) {
            drawEmpty(graphics, palette, listY, listHeight,
                localization.get("ui.friends.no_match_title"),
                localization.get("ui.friends.no_match_subtitle"));
            return;
        }
        int max = maxScroll(visibleFriends.size());
        scroll = Math.max(0.0, Math.min(max, scroll));
        smoothScroll += (scroll - smoothScroll) * 0.35;
        int start = firstVisibleRow(visibleFriends.size());
        int end = lastVisibleRow(start, visibleFriends.size());
        int iconSize = 8;
        int trashX = x + width - PADDING - iconSize - 4;
        for (int index = start; index < end; index++) {
            int entryY = entryY(index, listY);
            if (entryY < listY || entryY + ENTRY_HEIGHT > listY + listHeight) {
                continue;
            }
            boolean hovered = mouseY >= entryY && mouseY < entryY + ENTRY_HEIGHT;
            GuiPaint.outlinedRoundedRect(
                graphics,
                x + PADDING,
                entryY,
                width - PADDING * 2,
                ENTRY_HEIGHT,
                2,
                GuiPaint.SOFTNESS,
                GuiPaint.opaqueMix(
                    palette.mainGuiColor(),
                    palette.guiRectColor(),
                    hovered ? 0.45f : 0.25f
                ),
                hovered ? accent : palette.outlineColor()
            );
            String name = visibleFriends.get(index);
            if (name.length() > 11) {
                name = name.substring(0, 11) + "...";
            }
            GuiPaint.text(graphics, name, x + PADDING + 5, entryY + 5, palette.textColor(), 12);
            GuiPaint.icon(
                graphics,
                TRASH_ICON,
                trashX,
                entryY + 3,
                iconSize,
                palette.descriptionColor()
            );
        }
    }

    private void drawEmpty(
        GuiGraphics graphics,
        ThemePalette palette,
        int listY,
        int listHeight,
        String title,
        String subtitle
    ) {
        int emptyY = listY + listHeight / 2 - 10;
        GuiPaint.centeredText(graphics, title, x + width / 2, emptyY, palette.descriptionColor(), 12);
        GuiPaint.centeredText(
            graphics,
            subtitle,
            x + width / 2,
            emptyY + 12,
            GuiPaint.withAlpha(palette.descriptionColor(), 0.45f),
            10
        );
    }

    private void refresh() {
        long now = System.currentTimeMillis();
        if (now - lastRefresh < REFRESH_INTERVAL_MILLIS) {
            return;
        }
        lastRefresh = now;
        cached.clear();
        cached.addAll(friends.friendNames());
        cacheVersion++;
    }

    private void invalidate() {
        lastRefresh = 0L;
        refresh();
    }

    private List<String> visibleFriends() {
        refresh();
        if (input.version() != visibleVersion || cacheVersion != visibleCacheVersion) {
            rebuildVisible(input.value().trim().toLowerCase(Locale.ROOT));
        }
        return visible;
    }

    private void rebuildVisible(String filter) {
        if (!filter.equals(visibleFilter)) {
            visibleFilter = filter;
            scroll = 0.0;
            smoothScroll = 0.0;
        }
        visibleVersion = input.version();
        visibleCacheVersion = cacheVersion;
        visible.clear();
        for (int index = 0; index < cached.size(); index++) {
            String name = cached.get(index);
            if (filter.isEmpty() || name.toLowerCase(Locale.ROOT).contains(filter)) {
                visible.add(name);
            }
        }
    }

    private boolean containsIgnoreCase(String name) {
        for (int index = 0; index < cached.size(); index++) {
            if (cached.get(index).equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    private int computeHeight() {
        int listHeight = Math.min(cached.size() * (ENTRY_HEIGHT + ENTRY_SPACING), MAX_LIST_HEIGHT);
        return Math.max(MIN_HEIGHT, 20 + listHeight + 10);
    }

    private int listY() {
        return y + HEADER_HEIGHT + INPUT_HEIGHT + PADDING * 2 + 14;
    }

    private int listHeight() {
        return height - (HEADER_HEIGHT + INPUT_HEIGHT + PADDING * 3 + 14) - 5;
    }

    private int entryY(int index, int listY) {
        return listY + Math.round((float) (index * (ENTRY_HEIGHT + ENTRY_SPACING) - smoothScroll));
    }

    private int firstVisibleRow(int count) {
        int maxScroll = maxScroll(count);
        if (maxScroll <= 0) {
            return 0;
        }
        return Math.max(0, (int) Math.floor(smoothScroll / (ENTRY_HEIGHT + ENTRY_SPACING)));
    }

    private int lastVisibleRow(int start, int count) {
        int rows = Math.max(1, listHeight() / (ENTRY_HEIGHT + ENTRY_SPACING));
        return Math.min(count, start + rows + 1);
    }

    private int maxScroll(int count) {
        return Math.max(0, count * (ENTRY_HEIGHT + ENTRY_SPACING) - listHeight());
    }
}
