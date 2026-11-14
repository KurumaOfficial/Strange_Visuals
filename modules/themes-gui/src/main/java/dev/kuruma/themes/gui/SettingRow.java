package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.localization.Translatable;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * One setting row inside a feature card.
 *
 * <p>Rows keep their geometry and dropdown state between frames. Value strings are cached and only
 * rebuilt when the setting value changes.</p>
 */
final class SettingRow {
    private static final int FONT_SIZE = 14;
    private static final int SMALL_FONT_SIZE = 12;
    private static final int TEXT_BOX_WIDTH = 53;
    private static final int TEXT_BOX_HEIGHT = 12;
    private static final int TEXT_INSET = 3;
    private static final int TEXT_VISIBLE_WIDTH = TEXT_BOX_WIDTH - TEXT_INSET * 2;
    private static final Identifier RESET_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/reset.png"
    );
    private static final Identifier CHECK_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/check.png"
    );

    private final Setting<?> setting;
    private final String label;
    private final String descriptionKey;
    private final LocalizationService localization;
    private final ColorClickHandler colorClickHandler;
    private final RowTextEditor textEditor = new RowTextEditor();
    private final int baseHeight;
    private final Enum<?>[] options;
    private final String[] optionNames;
    private final Enum<?>[] multiOptions;
    private final String[] multiOptionNames;
    private static final MultiColor EMPTY_COLORS = new MultiColor(
        0xFFFFFFFF,
        0xFFFFFFFF,
        0xFFFFFFFF,
        0xFFFFFFFF
    );

    private int x;
    private int y;
    private int width;
    private int height;
    private boolean dropdownOpen;
    private boolean dragging;
    private boolean capturingKey;
    private int selectedColorIndex;
    private Object cachedValueSource;
    private String cachedValue = "";
    private Object cachedMultiSource;
    private String cachedMultiSummary = "";

    SettingRow(
        Setting<?> setting,
        String label,
        String descriptionKey,
        LocalizationService localization,
        ColorClickHandler colorClickHandler
    ) {
        this.setting = Objects.requireNonNull(setting, "setting");
        this.label = Objects.requireNonNull(label, "label");
        this.descriptionKey = Objects.requireNonNull(descriptionKey, "descriptionKey");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.colorClickHandler = Objects.requireNonNull(colorClickHandler, "colorClickHandler");
        this.baseHeight = switch (setting.type()) {
            case FLOAT, INTEGER, DOUBLE -> 24;
            default -> 18;
        };
        this.height = baseHeight;
        this.options = enumOptions(setting);
        this.optionNames = new String[options.length];
        for (int i = 0; i < options.length; i++) {
            optionNames[i] = displayName(options[i]);
        }
        this.multiOptions = multiSelectOptions(setting);
        this.multiOptionNames = new String[multiOptions.length];
        for (int i = 0; i < multiOptions.length; i++) {
            multiOptionNames[i] = displayName(multiOptions[i]);
        }
    }

    private static Enum<?>[] multiSelectOptions(Setting<?> setting) {
        if (!(setting instanceof MultiSelectSetting<?> multiSelect)) {
            return new Enum<?>[0];
        }
        List<? extends Enum<?>> declared = multiSelect.options();
        Enum<?>[] values = new Enum<?>[declared.size()];
        for (int i = 0; i < declared.size(); i++) {
            values[i] = declared.get(i);
        }
        return values;
    }

    private static Enum<?>[] enumOptions(Setting<?> setting) {
        if (setting.type() != SettingType.ENUM) {
            return new Enum<?>[0];
        }
        Object[] constants = setting.valueType().getEnumConstants();
        if (constants == null) {
            return new Enum<?>[0];
        }
        Enum<?>[] values = new Enum<?>[constants.length];
        for (int i = 0; i < constants.length; i++) {
            values[i] = (Enum<?>) constants[i];
        }
        return values;
    }

    Setting<?> setting() {
        return setting;
    }

    String label() {
        return label;
    }

    String descriptionKey() {
        return descriptionKey;
    }

    int height() {
        return height;
    }

    boolean isHover(double mouseX, double mouseY) {
        return GuiPaint.hovered(mouseX, mouseY, x, y, width, baseHeight);
    }

    int baseHeight() {
        return baseHeight;
    }

    boolean isDropdownOpen() {
        return dropdownOpen;
    }

    void closeDropdown() {
        dropdownOpen = false;
    }

    void position(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = dropdownOpen ? baseHeight + 2 + dropdownOptionCount() * 12 : baseHeight;
    }

    private int dropdownOptionCount() {
        return setting.type() == SettingType.MULTI_SELECT ? multiOptions.length : options.length;
    }

    private Enum<?>[] dropdownOptions() {
        return setting.type() == SettingType.MULTI_SELECT ? multiOptions : options;
    }

    private String[] dropdownOptionNames() {
        return setting.type() == SettingType.MULTI_SELECT ? multiOptionNames : optionNames;
    }

    void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent
    ) {
        int textColor = palette.textColor();
        int descriptionColor = palette.descriptionColor();
        int textX = x + 9 + (setting.isDefault() ? 0 : 10);

        if (!setting.isDefault()) {
            GuiPaint.icon(graphics, RESET_ICON, x + 8, y + (baseHeight - 8) / 2, 8, descriptionColor);
        }

        switch (setting.type()) {
            case BOOLEAN -> renderBoolean(graphics, mouseX, mouseY, palette, accent, textX, textColor);
            case ENUM -> renderEnum(graphics, mouseX, mouseY, palette, accent, textX, textColor);
            case FLOAT, INTEGER, DOUBLE ->
                renderNumber(graphics, mouseX, mouseY, palette, accent, textX, textColor);
            case KEYBIND -> renderKeyBind(graphics, palette, accent, textX, textColor);
            case COLOR -> renderColor(graphics, palette, accent, textX, textColor);
            case MULTI_COLOR -> renderMultiColor(graphics, palette, accent, textX, textColor);
            case MULTI_SELECT -> renderMultiSelect(graphics, palette, accent, textX, textColor);
            case STRING -> renderString(graphics, palette, textX, textColor);
            default -> GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);
        }
    }

    private void renderBoolean(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);
        boolean value = Boolean.TRUE.equals(setting.value());
        int boxX = x + width - 16;
        int boxY = y + (baseHeight - 8) / 2;
        int fill = value ? accent : palette.guiRectColor();
        GuiPaint.outlinedRoundedRect(
            graphics,
            boxX,
            boxY,
            8,
            8,
            2,
            0.5f,
            fill,
            value ? accent : palette.outlineColor()
        );
        if (value) {
            GuiPaint.icon(graphics, CHECK_ICON, boxX + 2, boxY + 2, 4, 0xFFFFFFFF);
        }
    }

    private void renderEnum(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);

        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        GuiPaint.outlinedRoundedRect(
            graphics,
            buttonX,
            buttonY,
            61,
            14,
            2,
            0.5f,
            palette.guiRectColor(),
            palette.outlineColor()
        );
        String selected = selectedName();
        GuiPaint.text(
            graphics,
            selected,
            buttonX + 4,
            buttonY + textTop(14),
            textColor,
            SMALL_FONT_SIZE
        );

        if (!dropdownOpen) {
            return;
        }

        Enum<?>[] options = this.options;
        int listX = buttonX;
        int listY = y + baseHeight + 2;
        int listHeight = options.length * 12;
        GuiPaint.outlinedRoundedRect(
            graphics,
            listX,
            listY,
            61,
            listHeight,
            3,
            0.5f,
            palette.guiRectColor(),
            palette.outlineColor()
        );
        int optionY = listY;
        for (int i = 0; i < options.length; i++) {
            boolean selectedOption = options[i] == setting.value();
            if (selectedOption) {
                KurumaRender.roundedRect(
                    graphics,
                    listX + 1,
                    optionY,
                    59,
                    12,
                    2,
                    0.5f,
                    GuiPaint.withAlpha(accent, 0.85f)
                );
            }
            GuiPaint.text(
                graphics,
                optionNames[i],
                listX + 4,
                optionY + textTop(12),
                selectedOption ? palette.mainGuiColor() : textColor,
                SMALL_FONT_SIZE
            );
            optionY += 12;
        }
    }

    private void renderMultiSelect(
        GuiGraphics graphics,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);

        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        GuiPaint.outlinedRoundedRect(
            graphics,
            buttonX,
            buttonY,
            61,
            14,
            2,
            0.5f,
            palette.guiRectColor(),
            palette.outlineColor()
        );
        GuiPaint.text(
            graphics,
            truncateToWidth(multiSelectSummary(), 54),
            buttonX + 4,
            buttonY + textTop(14),
            textColor,
            SMALL_FONT_SIZE
        );

        if (!dropdownOpen) {
            return;
        }

        Enum<?>[] options = dropdownOptions();
        String[] names = dropdownOptionNames();
        int listX = buttonX;
        int listY = y + baseHeight + 2;
        int listHeight = options.length * 12;
        GuiPaint.outlinedRoundedRect(
            graphics,
            listX,
            listY,
            61,
            listHeight,
            3,
            0.5f,
            palette.guiRectColor(),
            palette.outlineColor()
        );
        MultiSelect<?> selection = multiSelectValue();
        int optionY = listY;
        for (int i = 0; i < options.length; i++) {
            boolean selected = selection != null && contains(selection, options[i]);
            if (selected) {
                KurumaRender.roundedRect(
                    graphics,
                    listX + 1,
                    optionY,
                    59,
                    12,
                    2,
                    0.5f,
                    GuiPaint.withAlpha(accent, 0.85f)
                );
            }
            int boxX = listX + 4;
            int boxY = optionY + 2;
            GuiPaint.outlinedRoundedRect(
                graphics,
                boxX,
                boxY,
                8,
                8,
                2,
                0.5f,
                selected ? accent : palette.guiRectColor(),
                selected ? accent : palette.outlineColor()
            );
            if (selected) {
                GuiPaint.icon(graphics, CHECK_ICON, boxX + 2, boxY + 2, 4, 0xFFFFFFFF);
            }
            GuiPaint.text(
                graphics,
                truncateToWidth(names[i], 40),
                listX + 16,
                optionY + textTop(12),
                selected ? palette.mainGuiColor() : textColor,
                SMALL_FONT_SIZE
            );
            optionY += 12;
        }
    }

    private MultiSelect<?> multiSelectValue() {
        Object value = setting.value();
        return value instanceof MultiSelect<?> selection ? selection : null;
    }

    private String multiSelectSummary() {
        MultiSelect<?> selection = multiSelectValue();
        if (Objects.equals(cachedMultiSource, selection)) {
            return cachedMultiSummary;
        }
        cachedMultiSource = selection;
        if (selection == null || selection.isEmpty()) {
            cachedMultiSummary = localization.get("gui.multi.none");
            return cachedMultiSummary;
        }
        String first = displayName(selection.selected().get(0));
        cachedMultiSummary = selection.size() == 1
            ? first
            : first + " +" + (selection.size() - 1);
        return cachedMultiSummary;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static boolean contains(MultiSelect<?> selection, Enum<?> option) {
        return ((MultiSelect) selection).contains(option);
    }

    private static String truncateToWidth(String text, int maxWidth) {
        return truncateToWidth(text, maxWidth, SMALL_FONT_SIZE);
    }

    private static String truncateToWidth(String text, int maxWidth, int size) {
        if (KurumaFonts.width(text, size) <= maxWidth) {
            return text;
        }
        String suffix = "...";
        int end = text.length();
        while (end > 0 && KurumaFonts.width(text.substring(0, end) + suffix, size) > maxWidth) {
            end--;
        }
        return text.substring(0, end) + suffix;
    }

    /**
     * Draws the Soup-style text box: a {@code 53x12} outlined field with clipped, scrollable text,
     * selection highlight and a blinking caret while focused.
     */
    private void renderString(
        GuiGraphics graphics,
        ThemePalette palette,
        int textX,
        int textColor
    ) {
        int boxX = textBoxX();
        int boxY = textBoxY();
        int labelLimit = boxX - textX - 4;
        GuiPaint.text(
            graphics,
            truncateToWidth(label, labelLimit, FONT_SIZE),
            textX,
            y + textTop(baseHeight),
            textColor,
            FONT_SIZE
        );
        GuiPaint.outlinedRoundedRect(
            graphics,
            boxX,
            boxY,
            TEXT_BOX_WIDTH,
            TEXT_BOX_HEIGHT,
            2,
            0.5f,
            palette.guiRectColor(),
            palette.outlineColor()
        );

        int originX = boxX + TEXT_INSET;
        int originY = boxY + 2;
        boolean focused = textEditor.focused();
        if (!focused) {
            GuiPaint.text(
                graphics,
                truncateToWidth(stringValue(), TEXT_VISIBLE_WIDTH, SMALL_FONT_SIZE),
                originX,
                originY,
                palette.descriptionColor(),
                SMALL_FONT_SIZE
            );
            return;
        }

        float offset = textEditor.scrollOffset(SMALL_FONT_SIZE, TEXT_VISIBLE_WIDTH);
        if (textEditor.hasSelection()) {
            float selectionStart = clamp(
                textEditor.widthTo(textEditor.selectionStart(), SMALL_FONT_SIZE) - offset,
                0.0f,
                TEXT_VISIBLE_WIDTH
            );
            float selectionEnd = clamp(
                textEditor.widthTo(textEditor.selectionEnd(), SMALL_FONT_SIZE) - offset,
                0.0f,
                TEXT_VISIBLE_WIDTH
            );
            int selectionWidth = Math.round(selectionEnd - selectionStart);
            if (selectionWidth > 0) {
                KurumaRender.fill(
                    graphics,
                    originX + Math.round(selectionStart),
                    originY,
                    selectionWidth,
                    8,
                    0xFF5585E8
                );
            }
        }

        String value = textEditor.text();
        int first = firstVisible(value, offset);
        int last = firstVisible(value, offset + TEXT_VISIBLE_WIDTH);
        if (first < last) {
            float drawX = originX - offset
                + KurumaFonts.width(value.substring(0, first), SMALL_FONT_SIZE);
            GuiPaint.text(
                graphics,
                value.substring(first, last),
                Math.round(drawX),
                originY,
                0xFFFFFFFF,
                SMALL_FONT_SIZE
            );
        }

        if (!textEditor.hasSelection() && System.currentTimeMillis() % 1000L < 500L) {
            float caret = textEditor.caretX(SMALL_FONT_SIZE, TEXT_VISIBLE_WIDTH);
            if (caret >= 0.0f && caret <= TEXT_VISIBLE_WIDTH) {
                KurumaRender.fill(
                    graphics,
                    originX + Math.round(caret),
                    originY,
                    1,
                    8,
                    0xFFFFFFFF
                );
            }
        }
    }

    private int textBoxX() {
        return Math.round(x + width - 61.5f);
    }

    private int textBoxY() {
        return y + (baseHeight - TEXT_BOX_HEIGHT) / 2;
    }

    private String stringValue() {
        Object value = setting.value();
        return value instanceof String text ? text : "";
    }

    private static int firstVisible(String value, float offset) {
        int index = 0;
        while (index < value.length()
            && KurumaFonts.width(value.substring(0, index + 1), SMALL_FONT_SIZE) <= offset) {
            index++;
        }
        return index;
    }

    private static float clamp(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    private void renderNumber(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + 4, textColor, FONT_SIZE);

        String value = cachedValue();
        int valueWidth = Math.round(KurumaFonts.width(value, SMALL_FONT_SIZE));
        GuiPaint.text(
            graphics,
            value,
            x + width - 9 - valueWidth,
            y + 4,
            accent,
            SMALL_FONT_SIZE
        );

        int trackX = x + width - 54;
        int trackY = y + baseHeight - 6;
        int trackWidth = 45;
        double minimum = setting.minimum();
        double maximum = setting.maximum();
        double valueNumber = numberValue();
        float progress = maximum > minimum
            ? (float) ((valueNumber - minimum) / (maximum - minimum))
            : 0.0f;
        progress = Math.max(0.0f, Math.min(1.0f, progress));

        KurumaRender.fill(graphics, trackX, trackY, trackWidth, 1, 0x2D2E414D);
        KurumaRender.fill(
            graphics,
            trackX,
            trackY,
            Math.max(1, Math.round(trackWidth * progress)),
            1,
            accent
        );
        int thumbX = trackX + Math.round(trackWidth * progress);
        KurumaRender.roundedRect(graphics, thumbX - 3, trackY - 2, 6, 6, 3, 0.5f, palette.mainGuiColor());
        KurumaRender.roundedRect(graphics, thumbX - 2, trackY - 1, 4, 4, 2, 0.5f, accent);
    }

    private void renderKeyBind(
        GuiGraphics graphics,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);
        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        int border = capturingKey ? accent : palette.outlineColor();
        GuiPaint.outlinedRoundedRect(
            graphics,
            buttonX,
            buttonY,
            61,
            14,
            2,
            0.5f,
            palette.guiRectColor(),
            border
        );
        String name = capturingKey ? "..." : keyName();
        GuiPaint.text(
            graphics,
            truncateToWidth(name, 54),
            buttonX + 4,
            buttonY + textTop(14),
            capturingKey ? accent : textColor,
            SMALL_FONT_SIZE
        );
    }

    private String keyName() {
        Object value = setting.value();
        int key = value instanceof Integer integer ? integer : -1;
        if (key < 0) {
            return "...";
        }
        if (key >= GLFW.GLFW_KEY_A && key <= GLFW.GLFW_KEY_Z) {
            return String.valueOf((char) ('A' + key - GLFW.GLFW_KEY_A));
        }
        if (key >= GLFW.GLFW_KEY_0 && key <= GLFW.GLFW_KEY_9) {
            return String.valueOf((char) ('0' + key - GLFW.GLFW_KEY_0));
        }
        String glfwName = GLFW.glfwGetKeyName(key, 0);
        if (glfwName != null && !glfwName.isBlank()) {
            return glfwName.toUpperCase(java.util.Locale.ROOT);
        }
        return InputConstants.Type.KEYSYM.getOrCreate(key).getDisplayName().getString();
    }

    boolean keyPressed(KeyEvent event) {
        if (textEditor.focused()) {
            int key = event.key();
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                textEditor.cancel();
                return true;
            }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                commitText();
                return true;
            }
            textEditor.keyPressed(event, setting.maxLength());
            return true;
        }
        if (!capturingKey) {
            return false;
        }
        capturingKey = false;
        int key = event.key();
        if (key != GLFW.GLFW_KEY_ESCAPE) {
            setValue(key);
        }
        return true;
    }

    boolean charTyped(int codepoint) {
        return textEditor.charTyped(codepoint, setting.maxLength());
    }

    boolean isEditing() {
        return textEditor.focused();
    }

    boolean isTextFieldHovered(double mouseX, double mouseY) {
        return textEditor.focused()
            && GuiPaint.hovered(
                mouseX,
                mouseY,
                textBoxX(),
                textBoxY(),
                TEXT_BOX_WIDTH,
                TEXT_BOX_HEIGHT
            );
    }

    /**
     * Writes the edited buffer to the setting and leaves editing.
     */
    void commitText() {
        if (!textEditor.focused()) {
            return;
        }
        String value = textEditor.text();
        textEditor.cancel();
        setValue(value);
    }

    private void renderColor(
        GuiGraphics graphics,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);
        int color = colorValue();
        int swatchX = x + width - 15;
        int swatchY = y + (baseHeight - 7) / 2;
        KurumaRender.roundedRect(graphics, swatchX, swatchY, 7, 7, 4, 0.5f, color);
        KurumaRender.roundedRect(graphics, swatchX, swatchY, 7, 7, 4, 0.5f, palette.outlineColor());
        KurumaRender.roundedRect(graphics, swatchX + 1, swatchY + 1, 5, 5, 3, 0.5f, color);
    }

    private void renderMultiColor(
        GuiGraphics graphics,
        ThemePalette palette,
        int accent,
        int textX,
        int textColor
    ) {
        GuiPaint.text(graphics, label, textX, y + textTop(baseHeight), textColor, FONT_SIZE);
        MultiColor colors = multiColorValue();
        int[] values = colors.toArray();
        for (int i = 0; i < values.length; i++) {
            int swatchX = x + width - 15 - (values.length - 1 - i) * 9;
            int swatchY = y + (baseHeight - 7) / 2;
            KurumaRender.roundedRect(graphics, swatchX, swatchY, 7, 7, 4, 0.5f, values[i]);
            KurumaRender.roundedRect(
                graphics,
                swatchX,
                swatchY,
                7,
                7,
                4,
                0.5f,
                i == selectedColorIndex ? accent : palette.outlineColor()
            );
            KurumaRender.roundedRect(graphics, swatchX + 1, swatchY + 1, 5, 5, 3, 0.5f, values[i]);
        }
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (!setting.isDefault() && GuiPaint.hovered(mouseX, mouseY, x + 8, y + (baseHeight - 8) / 2, 8, 8)) {
            setting.reset();
            if (textEditor.focused()) {
                textEditor.setText(stringValue());
            }
            return true;
        }

        return switch (setting.type()) {
            case BOOLEAN -> clickBoolean(mouseX, mouseY);
            case ENUM -> clickEnum(mouseX, mouseY);
            case FLOAT, INTEGER, DOUBLE -> clickNumber(mouseX, mouseY);
            case KEYBIND -> clickKeyBind(mouseX, mouseY);
            case COLOR -> clickColor(mouseX, mouseY);
            case MULTI_COLOR -> clickMultiColor(mouseX, mouseY);
            case MULTI_SELECT -> clickMultiSelect(mouseX, mouseY);
            case STRING -> clickString(mouseX, mouseY);
            default -> false;
        };
    }

    private boolean clickString(double mouseX, double mouseY) {
        int boxX = textBoxX();
        int boxY = textBoxY();
        if (!GuiPaint.hovered(mouseX, mouseY, boxX, boxY, TEXT_BOX_WIDTH, TEXT_BOX_HEIGHT)) {
            return false;
        }
        if (!textEditor.focused()) {
            textEditor.begin(stringValue(), stringValue().length());
        }
        textEditor.click(mouseX, boxX + TEXT_INSET, TEXT_VISIBLE_WIDTH, SMALL_FONT_SIZE);
        return true;
    }

    private boolean clickBoolean(double mouseX, double mouseY) {
        if (!GuiPaint.hovered(mouseX, mouseY, x + width - 18, y, 20, baseHeight)) {
            return false;
        }
        setValue(!Boolean.TRUE.equals(setting.value()));
        return true;
    }

    private boolean clickEnum(double mouseX, double mouseY) {
        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        if (GuiPaint.hovered(mouseX, mouseY, buttonX, buttonY, 61, 14)) {
            dropdownOpen = !dropdownOpen;
            return true;
        }
        if (!dropdownOpen) {
            return false;
        }
        Enum<?>[] options = this.options;
        int listX = buttonX;
        int listY = y + baseHeight + 2;
        if (GuiPaint.hovered(mouseX, mouseY, listX, listY, 61, options.length * 12)) {
            int index = (int) ((mouseY - listY) / 12);
            if (index >= 0 && index < options.length) {
                setEnum(options[index]);
            }
            dropdownOpen = false;
            return true;
        }
        dropdownOpen = false;
        return false;
    }

    private boolean clickNumber(double mouseX, double mouseY) {
        int trackX = x + width - 54;
        int trackY = y + baseHeight - 8;
        if (!GuiPaint.hovered(mouseX, mouseY, trackX, trackY, 45, 6)) {
            dragging = false;
            return false;
        }
        dragging = true;
        updateNumber(mouseX, trackX);
        return true;
    }

    private boolean clickKeyBind(double mouseX, double mouseY) {
        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        if (!GuiPaint.hovered(mouseX, mouseY, buttonX, buttonY, 61, 14)) {
            return false;
        }
        capturingKey = true;
        return true;
    }

    private boolean clickColor(double mouseX, double mouseY) {
        int swatchX = x + width - 15;
        int swatchY = y + (baseHeight - 7) / 2;
        if (!GuiPaint.hovered(mouseX, mouseY, swatchX, swatchY, 7, 7)) {
            return false;
        }
        colorClickHandler.open(setting, -1, mouseX, mouseY);
        return true;
    }

    private boolean clickMultiColor(double mouseX, double mouseY) {
        MultiColor colors = multiColorValue();
        int[] values = colors.toArray();
        for (int i = 0; i < values.length; i++) {
            int swatchX = x + width - 15 - (values.length - 1 - i) * 9;
            int swatchY = y + (baseHeight - 7) / 2;
            if (GuiPaint.hovered(mouseX, mouseY, swatchX, swatchY, 7, 7)) {
                selectedColorIndex = i;
                colorClickHandler.open(setting, i, mouseX, mouseY);
                return true;
            }
        }
        return false;
    }

    private boolean clickMultiSelect(double mouseX, double mouseY) {
        int buttonX = x + width - 68;
        int buttonY = y + (baseHeight - 14) / 2;
        if (GuiPaint.hovered(mouseX, mouseY, buttonX, buttonY, 61, 14)) {
            dropdownOpen = !dropdownOpen;
            return true;
        }
        if (!dropdownOpen) {
            return false;
        }
        Enum<?>[] options = dropdownOptions();
        int listX = buttonX;
        int listY = y + baseHeight + 2;
        if (GuiPaint.hovered(mouseX, mouseY, listX, listY, 61, options.length * 12)) {
            int index = (int) ((mouseY - listY) / 12);
            if (index >= 0 && index < options.length) {
                toggleMultiOption(options[index]);
            }
            return true;
        }
        dropdownOpen = false;
        return false;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private void toggleMultiOption(Enum<?> option) {
        if (!(setting instanceof MultiSelectSetting<?> multiSelect)) {
            return;
        }
        MultiSelect<?> selection = multiSelectValue();
        if (selection == null) {
            return;
        }
        List<String> names = new ArrayList<>(selection.size() + 1);
        for (Enum<?> value : selection.selected()) {
            if (!value.equals(option)) {
                names.add(value.name());
            }
        }
        if (!contains(selection, option)) {
            names.add(option.name());
        }
        ((Setting) setting).set(multiSelect.selectionOf(names));
    }

    boolean mouseDragged(double mouseX, double mouseY) {
        if (textEditor.focused()
            && textEditor.drag(
                mouseX,
                textBoxX() + TEXT_INSET,
                TEXT_VISIBLE_WIDTH,
                SMALL_FONT_SIZE
            )) {
            return true;
        }
        if (!dragging) {
            return false;
        }
        updateNumber(mouseX, x + width - 54);
        return true;
    }

    void mouseReleased() {
        textEditor.release();
        dragging = false;
    }

    private void updateNumber(double mouseX, int trackX) {
        double progress = Math.max(0.0, Math.min(1.0, (mouseX - trackX) / 45.0));
        double value = setting.minimum() + progress * (setting.maximum() - setting.minimum());
        if (setting.type() == SettingType.INTEGER) {
            setValue((int) Math.round(value));
        } else if (setting.type() == SettingType.DOUBLE) {
            setValue(value);
        } else {
            setValue((float) Math.round(value * 100.0) / 100.0f);
        }
    }

    private String cachedValue() {
        Object value = setting.value();
        if (!Objects.equals(cachedValueSource, value)) {
            cachedValueSource = value;
            cachedValue = GuiPaint.formatNumber(numberValue());
        }
        return cachedValue;
    }

    private double numberValue() {
        Object value = setting.value();
        return value instanceof Number number ? number.doubleValue() : 0.0;
    }

    @SuppressWarnings("unchecked")
    private void setEnum(Enum<?> value) {
        ((Setting<Enum<?>>) setting).set(value);
    }

    @SuppressWarnings("unchecked")
    private void setValue(Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private String selectedName() {
        Object value = setting.value();
        for (int i = 0; i < options.length; i++) {
            if (options[i] == value) {
                return optionNames[i];
            }
        }
        return displayName(value);
    }

    private String displayName(Object value) {
        if (value instanceof Translatable translatable) {
            return localization.get(translatable.translationKey());
        }
        if (value instanceof KurumaLocale locale) {
            return localization.get(locale.translationKey());
        }
        if (value instanceof Enum<?> enumValue) {
            String name = enumValue.name();
            return name.charAt(0) + name.substring(1).toLowerCase(java.util.Locale.ROOT);
        }
        return String.valueOf(value);
    }

    private int colorValue() {
        Object value = setting.value();
        return value instanceof Integer color ? color : 0xFFFFFFFF;
    }

    private MultiColor multiColorValue() {
        Object value = setting.value();
        return value instanceof MultiColor colors ? colors : EMPTY_COLORS;
    }

    private static int textTop(int rowHeight) {
        return Math.max(2, (rowHeight - 8) / 2);
    }
}
