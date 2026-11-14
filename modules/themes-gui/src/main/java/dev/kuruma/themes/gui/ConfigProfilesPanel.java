package dev.kuruma.themes.gui;

import dev.kuruma.api.config.ConfigProfile;
import dev.kuruma.api.config.ConfigProfileService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Soup-compatible configuration profile list for the Home tab.
 *
 * <p>Geometry follows Soup's {@code ConfigManagerComponent}: 18 px header, 15 px input, 14 px rows
 * with a 2 px gap, 9 px padding and a 130 px minimum height. The panel owns no filesystem logic;
 * names, active state and persistence are provided by {@link ConfigProfileService}.</p>
 */
final class ConfigProfilesPanel {
    private static final int HEADER_HEIGHT = 18;
    private static final int INPUT_HEIGHT = 15;
    private static final int ENTRY_HEIGHT = 14;
    private static final int ENTRY_SPACING = 2;
    private static final int PADDING = 9;
    private static final int MIN_HEIGHT = 130;
    private static final int MAX_LIST_HEIGHT = 120;
    private static final long REFRESH_INTERVAL_MILLIS = 3_000L;
    private static final Pattern VALID_NAME = Pattern.compile("[A-Za-z0-9 _-]+");
    private static final Identifier EDIT_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/edit.png"
    );
    private static final Identifier TRASH_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/trash.png"
    );

    private final ConfigProfileService profiles;
    private final LocalizationService localization;
    private final String activeIndicator;
    private final TextInputModel input = new TextInputModel();
    private final TextInputModel renameInput = new TextInputModel();
    private final HoverScale hover = new HoverScale(0.95f, 1.0f);
    private final List<ConfigProfile> cached = new ArrayList<>();
    private final List<ConfigProfile> visible = new ArrayList<>();
    private final Map<ConfigProfile, String> labels = new HashMap<>();
    private int visibleVersion = -1;
    private int x;
    private int y;
    private int width;
    private int height;
    private double scroll;
    private double smoothScroll;
    private long lastRefresh;
    private String renaming;

    ConfigProfilesPanel(ConfigProfileService profiles, LocalizationService localization) {
        this.profiles = profiles;
        this.localization = localization;
        this.activeIndicator = localization.get("ui.config.active_indicator");
    }

    /**
     * Positions the panel for this frame.
     *
     * @param x     left edge
     * @param y     top edge
     * @param width panel width
     */
    void position(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    /**
     * Returns whether the input field currently owns keyboard focus.
     *
     * @return typing state
     */
    boolean typing() {
        return input.typing() || renameInput.typing();
    }

    /**
     * Releases keyboard focus without changing the filter.
     */
    void blur() {
        input.blur();
        cancelRename();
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
        List<ConfigProfile> visible = visibleProfiles();
        height = computeHeight(visible);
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
        drawFrame(graphics, palette, accent);
        drawInput(graphics, mouseX, mouseY, palette, accent);
        drawList(graphics, visible, mouseX, mouseY, palette, accent);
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
            cancelRename();
            input.click(mouseX, x + PADDING + 4, width - PADDING * 2 - 8, 13);
            return true;
        }
        List<ConfigProfile> visible = visibleProfiles();
        int listY = listY();
        int listHeight = listHeight();
        if (!GuiPaint.hovered(mouseX, mouseY, x + PADDING, listY, width - PADDING * 2, listHeight)) {
            cancelRename();
            input.blur();
            return false;
        }
        int start = firstVisibleRow(visible.size(), listHeight);
        int end = lastVisibleRow(start, visible.size(), listHeight);
        int iconSize = 8;
        int editX = x + width - PADDING - iconSize * 2 - 8;
        int trashX = x + width - PADDING - iconSize - 4;
        for (int index = start; index < end; index++) {
            int entryY = entryY(index, listY);
            ConfigProfile profile = visible.get(index);
            if (GuiPaint.hovered(mouseX, mouseY, editX - 2, entryY + 3, iconSize + 4, iconSize + 4)) {
                startRename(profile);
                return true;
            }
            if (GuiPaint.hovered(mouseX, mouseY, trashX - 2, entryY + 3, iconSize + 4, iconSize + 4)) {
                cancelRename();
                if (profiles.delete(profile.name())) {
                    invalidate();
                }
                return true;
            }
            if (GuiPaint.hovered(mouseX, mouseY, x + PADDING, entryY, width - PADDING * 2, ENTRY_HEIGHT)) {
                if (profile.name().equals(renaming)) {
                    int fieldX = x + PADDING + 5;
                    int fieldWidth = width - PADDING * 2 - 50;
                    if (mouseX >= fieldX && mouseX <= fieldX + fieldWidth) {
                        renameInput.click(mouseX, fieldX, fieldWidth, 12);
                    }
                    return true;
                }
                cancelRename();
                if (!profile.active()) {
                    profiles.load(profile.name());
                }
                input.blur();
                invalidate();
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
        List<ConfigProfile> visible = visibleProfiles();
        int max = maxScroll(visible.size(), listHeight);
        if (max <= 0) {
            return false;
        }
        scroll = Math.max(0.0, Math.min(max, scroll - amount * 15.0));
        return true;
    }

    boolean keyPressed(int key) {
        if (renameInput.typing()) {
            switch (key) {
                case GLFW.GLFW_KEY_ESCAPE -> {
                    cancelRename();
                    return true;
                }
                case GLFW.GLFW_KEY_ENTER -> {
                    commitRename();
                    return true;
                }
                case GLFW.GLFW_KEY_BACKSPACE -> {
                    renameInput.backspace();
                    return true;
                }
                case GLFW.GLFW_KEY_DELETE -> {
                    renameInput.delete();
                    return true;
                }
                case GLFW.GLFW_KEY_LEFT -> {
                    renameInput.left();
                    return true;
                }
                case GLFW.GLFW_KEY_RIGHT -> {
                    renameInput.right();
                    return true;
                }
                case GLFW.GLFW_KEY_HOME -> {
                    renameInput.home();
                    return true;
                }
                case GLFW.GLFW_KEY_END -> {
                    renameInput.end();
                    return true;
                }
                default -> {
                    return true;
                }
            }
        }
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
                submit();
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
        if (renameInput.typing()) {
            if (renameInput.value().length() < ConfigProfileService.MAX_NAME_LENGTH && isNameChar(codepoint)) {
                renameInput.insert(codepoint);
            }
            return true;
        }
        if (!input.typing() || input.value().length() >= ConfigProfileService.MAX_NAME_LENGTH
            || !isNameChar(codepoint)) {
            return false;
        }
        input.insert(codepoint);
        return true;
    }

    private static boolean isNameChar(int codepoint) {
        return codepoint >= 32
            && codepoint <= Character.MAX_VALUE
            && (codepoint >= 'A' && codepoint <= 'Z'
                || codepoint >= 'a' && codepoint <= 'z'
                || codepoint >= '0' && codepoint <= '9'
                || codepoint == ' ' || codepoint == '_' || codepoint == '-');
    }

    private void drawFrame(GuiGraphics graphics, ThemePalette palette, int accent) {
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
            localization.get("ui.config_manager"),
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
        boolean active = input.typing()
            || GuiPaint.hovered(mouseX, mouseY, fieldX, inputY, fieldWidth, INPUT_HEIGHT);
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
        String visible = input.value();
        int textColor = visible.isEmpty() ? palette.descriptionColor() : palette.textColor();
        if (visible.isEmpty() && !input.typing()) {
            visible = localization.get("ui.config.placeholder");
        }
        float offset = input.scrollOffset(13, fieldWidth - 8);
        GuiPaint.text(graphics, visible, fieldX + 4 - Math.round(offset), inputY + 5, textColor, 13);
        if (input.typing() && System.currentTimeMillis() % 1000 < 500) {
            int caretX = fieldX + 4 + Math.round(input.caretX(13, fieldWidth - 8));
            GuiPaint.fill(graphics, caretX, inputY + 3, 1, INPUT_HEIGHT - 6, 0xFFFFFFFF);
        }
        String name = input.value().trim();
        String instruction;
        if (name.isEmpty()) {
            instruction = localization.get("ui.config.instruction_empty");
        } else if (!isNameValid(name)) {
            instruction = localization.get("ui.config.invalid_name");
        } else if (find(name) != null) {
            instruction = localization.get("ui.config.instruction_exists");
        } else {
            instruction = localization.get("ui.config.instruction_new");
        }
        GuiPaint.centeredText(
            graphics,
            instruction,
            x + width / 2,
            inputY + INPUT_HEIGHT + 4,
            palette.descriptionColor(),
            10
        );
    }

    private void drawList(
        GuiGraphics graphics,
        List<ConfigProfile> visible,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent
    ) {
        int listY = listY();
        int listHeight = listHeight();
        if (visible.isEmpty()) {
            String title = input.value().trim().isEmpty()
                ? localization.get("ui.config.empty_title")
                : localization.get("ui.config.no_match_title");
            String subtitle = input.value().trim().isEmpty()
                ? localization.get("ui.config.empty_subtitle")
                : localization.get("ui.config.no_match_subtitle");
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
            return;
        }
        int max = maxScroll(visible.size(), listHeight);
        scroll = Math.max(0.0, Math.min(max, scroll));
        smoothScroll += (scroll - smoothScroll) * 0.35;
        int start = firstVisibleRow(visible.size(), listHeight);
        int end = lastVisibleRow(start, visible.size(), listHeight);
        int iconSize = 8;
        int editX = x + width - PADDING - iconSize * 2 - 8;
        int trashX = x + width - PADDING - iconSize - 4;
        for (int index = start; index < end; index++) {
            ConfigProfile profile = visible.get(index);
            int entryY = entryY(index, listY);
            if (entryY < listY || entryY + ENTRY_HEIGHT > listY + listHeight) {
                continue;
            }
            boolean hovered = mouseY >= entryY && mouseY < entryY + ENTRY_HEIGHT
                && mouseX >= x + PADDING && mouseX < x + width - PADDING;
            int fill = GuiPaint.opaqueMix(
                palette.mainGuiColor(),
                palette.guiRectColor(),
                hovered ? 0.45f : 0.25f
            );
            int outline = profile.active() || hovered ? accent : palette.outlineColor();
            GuiPaint.outlinedRoundedRect(
                graphics,
                x + PADDING,
                entryY,
                width - PADDING * 2,
                ENTRY_HEIGHT,
                2,
                GuiPaint.SOFTNESS,
                fill,
                outline
            );
            String label = rowLabel(profile);
            int textColor = profile.active() ? accent : palette.textColor();
            if (profile.name().equals(renaming)) {
                drawInlineEdit(graphics, entryY, palette);
            } else {
                GuiPaint.text(graphics, label, x + PADDING + 5, entryY + 5, textColor, 12);
            }
            if (profile.active()) {
                KurumaRender.roundedRect(
                    graphics,
                    x + width - PADDING - 44,
                    entryY + 5,
                    4,
                    4,
                    2,
                    GuiPaint.SOFTNESS,
                    accent
                );
            }
            GuiPaint.icon(
                graphics,
                EDIT_ICON,
                editX,
                entryY + 3,
                iconSize,
                palette.descriptionColor()
            );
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

    private void submit() {
        String name = input.value().trim();
        if (name.isEmpty()) {
            input.blur();
            return;
        }
        if (!isNameValid(name)) {
            return;
        }
        ConfigProfile existing = find(name);
        if (existing == null) {
            profiles.save(name);
        } else if (!existing.active()) {
            profiles.load(existing.name());
        }
        input.clear();
        input.blur();
        invalidate();
    }

    private void startRename(ConfigProfile profile) {
        input.blur();
        renaming = profile.name();
        renameInput.setValue(profile.name());
        renameInput.focus();
        invalidate();
    }

    private void commitRename() {
        String name = renameInput.value().trim();
        if (name.isEmpty() || !isNameValid(name)) {
            return;
        }
        if (name.equals(renaming)) {
            cancelRename();
            return;
        }
        if (profiles.rename(renaming, name)) {
            cancelRename();
            invalidate();
        }
    }

    private void cancelRename() {
        renaming = null;
        renameInput.clear();
        renameInput.blur();
    }

    private String rowLabel(ConfigProfile profile) {
        String cachedLabel = labels.get(profile);
        if (cachedLabel != null) {
            return cachedLabel;
        }
        String suffix = profile.active() ? activeIndicator : "";
        String label = profile.name();
        int maxWidth = width - PADDING * 2 - 50;
        if (KurumaFonts.width(label + suffix, 12) > maxWidth) {
            while (!label.isEmpty() && KurumaFonts.width(label + "..." + suffix, 12) > maxWidth) {
                label = label.substring(0, label.length() - 1);
            }
            label += "...";
        }
        label += suffix;
        labels.put(profile, label);
        return label;
    }

    private void drawInlineEdit(GuiGraphics graphics, int entryY, ThemePalette palette) {
        int fieldX = x + PADDING + 5;
        int fieldWidth = width - PADDING * 2 - 50;
        float offset = renameInput.scrollOffset(12, fieldWidth);
        graphics.enableScissor(fieldX, entryY + 1, fieldX + fieldWidth, entryY + 13);
        GuiPaint.text(
            graphics,
            renameInput.value(),
            fieldX - Math.round(offset),
            entryY + 5,
            palette.textColor(),
            12
        );
        if (System.currentTimeMillis() % 1000 < 500) {
            int caretX = fieldX + Math.round(renameInput.caretX(12, fieldWidth));
            if (caretX >= fieldX && caretX <= fieldX + fieldWidth) {
                GuiPaint.fill(graphics, caretX, entryY + 3, 1, ENTRY_HEIGHT - 6, 0xFFFFFFFF);
            }
        }
        graphics.disableScissor();
    }

    private void invalidate() {
        lastRefresh = 0L;
        refresh();
    }

    private ConfigProfile find(String name) {
        for (ConfigProfile profile : cached) {
            if (profile.name().equalsIgnoreCase(name)) {
                return profile;
            }
        }
        return null;
    }

    private List<ConfigProfile> visibleProfiles() {
        refresh();
        if (renaming == null && input.version() != visibleVersion) {
            rebuildVisible(input.value().trim().toLowerCase(Locale.ROOT));
        }
        return visible;
    }

    private void rebuildVisible(String filter) {
        visibleVersion = input.version();
        visible.clear();
        for (ConfigProfile profile : cached) {
            if (filter.isEmpty() || profile.name().toLowerCase(Locale.ROOT).contains(filter)) {
                visible.add(profile);
            }
        }
    }

    private void refresh() {
        long now = System.currentTimeMillis();
        if (now - lastRefresh < REFRESH_INTERVAL_MILLIS) {
            return;
        }
        lastRefresh = now;
        cached.clear();
        cached.addAll(profiles.profiles());
        labels.clear();
        if (renaming == null) {
            rebuildVisible(input.value().trim().toLowerCase(Locale.ROOT));
        }
    }

    private int computeHeight(List<ConfigProfile> visible) {
        int listHeight = Math.min(visible.size() * (ENTRY_HEIGHT + ENTRY_SPACING), MAX_LIST_HEIGHT);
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

    private int firstVisibleRow(int count, int listHeight) {
        int maxScroll = maxScroll(count, listHeight);
        if (maxScroll <= 0) {
            return 0;
        }
        return Math.max(0, (int) Math.floor(smoothScroll / (ENTRY_HEIGHT + ENTRY_SPACING)));
    }

    private int lastVisibleRow(int start, int count, int listHeight) {
        int rows = Math.max(1, listHeight / (ENTRY_HEIGHT + ENTRY_SPACING));
        return Math.min(count, start + rows + 1);
    }

    private int maxScroll(int count, int listHeight) {
        return Math.max(0, count * (ENTRY_HEIGHT + ENTRY_SPACING) - listHeight);
    }

    private static boolean isNameValid(String name) {
        return name.length() <= ConfigProfileService.MAX_NAME_LENGTH
            && VALID_NAME.matcher(name).matches()
            && !name.equalsIgnoreCase("active");
    }
}
