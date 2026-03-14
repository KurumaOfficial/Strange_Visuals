package Holo.Project.theme.gui.t1.window.component;

import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Компонент редактирования цвета (Hex Input + Alpha %).
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.component.ColorEditorComponent
 *
 * Оригинальные константы:
 * - HEX label X: this.x + 10.0F, Y: this.y + 96.0F
 * - HEX label rect: x + 6, y + 90.5, w = 31, h = 14, round = 1.5F, thickness = 2.0F
 * - HEX input field: x + 40, y + 90.5, w = 80, h = 14
 * - Alpha % rect: x + 122, y + 90.5, w = 22, h = 14
 * - Font: Fonts.getSize(13)
 * - Локализация: "ui.hex" (пока хардкод "HEX")
 */
public final class ColorEditorComponent extends AbstractComponent {

    // Константы (1:1 с оригиналом)
    private static final float HEX_LABEL_X = 10.0f;
    private static final float HEX_LABEL_Y = 96.0f;
    private static final float HEX_LABEL_RECT_X = 6.0f;
    private static final float HEX_LABEL_RECT_Y = 90.5f;
    private static final float HEX_LABEL_RECT_WIDTH = 31.0f;
    private static final float HEX_LABEL_RECT_HEIGHT = 14.0f;

    private static final float HEX_FIELD_X = 40.0f;
    private static final float HEX_FIELD_Y = 90.5f;
    private static final float HEX_FIELD_WIDTH = 80.0f;
    private static final float HEX_FIELD_HEIGHT = 14.0f;
    private static final float HEX_TEXT_PADDING = 5.0f;
    private static final float HEX_TEXT_Y_OFFSET = 4.5f;

    private static final float ALPHA_RECT_X = 122.0f;
    private static final float ALPHA_RECT_Y = 90.5f;
    private static final float ALPHA_RECT_WIDTH = 22.0f;
    private static final float ALPHA_RECT_HEIGHT = 14.0f;
    private static final float ALPHA_TEXT_Y_OFFSET = 5.5f;

    private static final float RECT_ROUND = 1.5f;
    private static final float RECT_THICKNESS = 2.0f;

    private static final int MAX_HEX_LENGTH = 8;
    private static final long DOUBLE_CLICK_TIME = 250L;
    private static final long CURSOR_BLINK_INTERVAL = 1000L;

    private static final int SELECTION_COLOR = -11172376;

    private final Supplier<Integer> colorGetter;
    private final Consumer<Integer> colorSetter;
    private final Supplier<Float> alphaGetter;
    private final Consumer<Float> alphaSetter;

    // Hex input state
    private boolean typing = false;
    private String hexInput = "";
    private int cursorPosition = 0;
    private int selectionStart = -1;
    private int selectionEnd = -1;
    private float xOffset = 0.0f;
    private boolean dragging = false;
    private long lastClickTime = 0L;

    public ColorEditorComponent(
        Supplier<Integer> colorGetter,
        Consumer<Integer> colorSetter,
        Supplier<Float> alphaGetter,
        Consumer<Float> alphaSetter
    ) {
        this.colorGetter = colorGetter;
        this.colorSetter = colorSetter;
        this.alphaGetter = alphaGetter;
        this.alphaSetter = alphaSetter;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        FontRenderer font = Fonts.getSize(13);

        // "HEX" label background
        float labelRectX = this.x + HEX_LABEL_RECT_X;
        float labelRectY = this.y + HEX_LABEL_RECT_Y;

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            labelRectX, labelRectY,
            HEX_LABEL_RECT_WIDTH, HEX_LABEL_RECT_HEIGHT,
            RECT_ROUND,
            RECT_THICKNESS,
            GuiColors.multAlpha(GuiColors.GUI_RECT_COLOR, 1.0f),
            GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, 0.8f)
        );

        // "HEX" text
        font.drawString(
            context.getMatrices(),
            GuiLocalization.get("ui.hex"),
            this.x + HEX_LABEL_X,
            this.y + HEX_LABEL_Y,
            0xFFFFFFFF
        );

        // Hex input field
        float hexFieldX = this.x + HEX_FIELD_X;
        float hexFieldY = this.y + HEX_FIELD_Y;

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            hexFieldX, hexFieldY,
            HEX_FIELD_WIDTH, HEX_FIELD_HEIGHT,
            RECT_ROUND,
            RECT_THICKNESS,
            GuiColors.multAlpha(GuiColors.GUI_RECT_COLOR, 1.0f),
            GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, 0.8f)
        );

        // Обновляем hexInput если не в режиме редактирования
        String currentHex = String.format("%08X", colorGetter.get()).toUpperCase();
        if (!typing) {
            hexInput = currentHex;
        }

        updateXOffset(font, cursorPosition);

        float textStartX = hexFieldX + HEX_TEXT_PADDING - xOffset;

        // Selection highlight
        if (typing && hasSelection()) {
            int start = Math.max(0, Math.min(getStartOfSelection(), hexInput.length()));
            int end = Math.max(0, Math.min(getEndOfSelection(), hexInput.length()));

            if (start < end) {
                String textBeforeSelection = "#" + hexInput.substring(0, start);
                String textUpToEndSelection = "#" + hexInput.substring(0, end);

                float selectionXStart = textStartX + font.getStringWidth(textBeforeSelection);
                float selectionXEnd = textStartX + font.getStringWidth(textUpToEndSelection);
                float selectionWidth = selectionXEnd - selectionXStart;

                ShapeRenderer.drawRoundedRect(
                    context.getMatrices(),
                    selectionXStart, hexFieldY + 3.0f,
                    selectionWidth, 8.0f,
                    0,
                    SELECTION_COLOR
                );
            }
        }

        // Hex text
        String displayText = "#" + hexInput;
        int textColor = typing ? 0xFFFFFFFF : GuiColors.DESCRIPTION_COLOR;
        font.drawString(
            context.getMatrices(),
            displayText,
            textStartX,
            hexFieldY + HEX_TEXT_Y_OFFSET,
            textColor
        );

        // Cursor (blinking)
        long currentTime = System.currentTimeMillis();
        boolean cursorVisible = typing && (currentTime % CURSOR_BLINK_INTERVAL < CURSOR_BLINK_INTERVAL / 2);

        if (cursorVisible && (!hasSelection() || selectionStart == selectionEnd)) {
            float cursorX = font.getStringWidth("#" + hexInput.substring(0, cursorPosition));

            ShapeRenderer.drawRoundedRect(
                context.getMatrices(),
                hexFieldX + HEX_TEXT_PADDING - xOffset + cursorX, hexFieldY + 3.5f,
                0.5f, 7.0f,
                0,
                0xFFFFFFFF
            );
        }

        // Alpha % display
        float alphaRectX = this.x + ALPHA_RECT_X;
        float alphaRectY = this.y + ALPHA_RECT_Y;

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            alphaRectX, alphaRectY,
            ALPHA_RECT_WIDTH, ALPHA_RECT_HEIGHT,
            RECT_ROUND,
            RECT_THICKNESS,
            GuiColors.multAlpha(GuiColors.GUI_RECT_COLOR, 1.0f),
            GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, 0.8f)
        );

        int displayValue = (int)(alphaGetter.get() * 100.0f);
        String alphaText = displayValue + "%";
        float alphaTextX = this.x + ALPHA_RECT_X + ALPHA_RECT_WIDTH / 2.0f;
        float alphaTextY = this.y + ALPHA_RECT_Y + ALPHA_TEXT_Y_OFFSET;
        font.drawCenteredString(
            context.getMatrices(),
            alphaText,
            alphaTextX,
            alphaTextY,
            0xFFFFFFFF
        );
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        float alphaRectX = this.x + ALPHA_RECT_X;
        float alphaRectY = this.y + ALPHA_RECT_Y;

        if (GuiMath.isHovered(mouseX, mouseY, alphaRectX, alphaRectY, ALPHA_RECT_WIDTH, ALPHA_RECT_HEIGHT)) {
            float newAlpha = MathHelper.clamp(
                alphaGetter.get() - (float)(amount * 2.0 / 100.0),
                0.0f,
                1.0f
            );
            alphaSetter.accept(newAlpha);
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        float hexFieldX = this.x + HEX_FIELD_X;
        float hexFieldY = this.y + HEX_FIELD_Y;

        if (GuiMath.isHovered(mouseX, mouseY, hexFieldX, hexFieldY, HEX_FIELD_WIDTH, HEX_FIELD_HEIGHT) && button == 0) {
            long currentTime = System.currentTimeMillis();

            // Double click = select all
            if (currentTime - lastClickTime < DOUBLE_CLICK_TIME) {
                selectAllText();
            } else {
                typing = true;
                lastClickTime = currentTime;
                cursorPosition = getCursorIndexAt(mouseX, hexFieldX);
                selectionStart = cursorPosition;
                selectionEnd = cursorPosition;
            }

            return true;
        } else {
            typing = false;
            clearSelection();
            return false;
        }
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (typing) {
            dragging = true;
            float hexFieldX = this.x + HEX_FIELD_X;
            cursorPosition = getCursorIndexAt(mouseX, hexFieldX);

            if (selectionStart == -1) {
                selectionStart = cursorPosition;
            }

            selectionEnd = cursorPosition;
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return false;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (typing && hexInput.length() < MAX_HEX_LENGTH && isHexChar(chr)) {
            deleteSelectedText();
            hexInput = hexInput.substring(0, cursorPosition) +
                      Character.toUpperCase(chr) +
                      hexInput.substring(cursorPosition);
            cursorPosition++;
            clearSelection();
            return true;
        }

        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!typing) return false;

        if (Screen.hasControlDown()) {
            switch (keyCode) {
                case GLFW.GLFW_KEY_A:  // Ctrl+A
                    selectAllText();
                    return true;
                case GLFW.GLFW_KEY_C:  // Ctrl+C
                    copyToClipboard();
                    return true;
                case GLFW.GLFW_KEY_V:  // Ctrl+V
                    pasteFromClipboard();
                    return true;
            }
        } else {
            switch (keyCode) {
                case GLFW.GLFW_KEY_ENTER:
                    applyHexColor();
                    typing = false;
                    return true;
                case GLFW.GLFW_KEY_BACKSPACE:
                    handleBackspace();
                    return true;
                case GLFW.GLFW_KEY_LEFT:
                    moveCursor(-1, Screen.hasShiftDown());
                    return true;
                case GLFW.GLFW_KEY_RIGHT:
                    moveCursor(1, Screen.hasShiftDown());
                    return true;
            }
        }

        return false;
    }

    // ═══════════════════════════════════════════════════════════════
    // Helper methods
    // ═══════════════════════════════════════════════════════════════

    private boolean isHexChar(char chr) {
        return (chr >= '0' && chr <= '9') ||
               (chr >= 'A' && chr <= 'F') ||
               (chr >= 'a' && chr <= 'f');
    }

    private void handleBackspace() {
        if (hasSelection()) {
            replaceText(getStartOfSelection(), getEndOfSelection(), "");
        } else if (cursorPosition > 0) {
            replaceText(cursorPosition - 1, cursorPosition, "");
        }
    }

    private void applyHexColor() {
        try {
            if (hexInput.length() >= 6) {
                long colorValue = Long.parseLong(hexInput, 16);
                colorSetter.accept((int)colorValue);
            }
        } catch (NumberFormatException e) {
            hexInput = String.format("%08X", colorGetter.get()).toUpperCase();
        }
    }

    private void moveCursor(int direction, boolean shift) {
        cursorPosition = MathHelper.clamp(cursorPosition + direction, 0, hexInput.length());

        if (shift) {
            if (selectionStart == -1) {
                selectionStart = cursorPosition - direction;
            }
            selectionEnd = cursorPosition;
        } else {
            clearSelection();
        }
    }

    private void pasteFromClipboard() {
        String clipboardText = MinecraftClient.getInstance().keyboard.getClipboard();
        if (clipboardText != null) {
            StringBuilder filtered = new StringBuilder();

            for (char c : clipboardText.toCharArray()) {
                if (isHexChar(c)) {
                    filtered.append(Character.toUpperCase(c));
                }
                if (filtered.length() >= MAX_HEX_LENGTH) {
                    break;
                }
            }

            replaceText(cursorPosition, cursorPosition, filtered.toString());
        }
    }

    private void copyToClipboard() {
        if (hasSelection()) {
            MinecraftClient.getInstance().keyboard.setClipboard(getSelectedText());
        }
    }

    private void selectAllText() {
        selectionStart = 0;
        selectionEnd = hexInput.length();
    }

    private void replaceText(int start, int end, String replacement) {
        start = MathHelper.clamp(start, 0, hexInput.length());
        end = MathHelper.clamp(end, 0, hexInput.length());

        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }

        int maxLength = MAX_HEX_LENGTH - (hexInput.length() - (end - start));
        if (replacement.length() > maxLength) {
            replacement = replacement.substring(0, maxLength);
        }

        hexInput = hexInput.substring(0, start) + replacement + hexInput.substring(end);
        cursorPosition = start + replacement.length();
        clearSelection();
    }

    private boolean hasSelection() {
        return selectionStart != -1 && selectionEnd != -1 && selectionStart != selectionEnd;
    }

    private String getSelectedText() {
        return hexInput.substring(getStartOfSelection(), getEndOfSelection());
    }

    private int getStartOfSelection() {
        return Math.min(selectionStart, selectionEnd);
    }

    private int getEndOfSelection() {
        return Math.max(selectionStart, selectionEnd);
    }

    private void clearSelection() {
        selectionStart = -1;
        selectionEnd = -1;
    }

    private void deleteSelectedText() {
        if (hasSelection()) {
            replaceText(getStartOfSelection(), getEndOfSelection(), "");
        }
    }

    private int getCursorIndexAt(double mouseX, float hexFieldX) {
        FontRenderer font = Fonts.getSize(13);
        float relativeX = (float)mouseX - hexFieldX - HEX_TEXT_PADDING + xOffset;
        float prefixWidth = font.getStringWidth("#");
        relativeX -= prefixWidth;

        if (relativeX <= 0.0f) {
            return 0;
        }

        // Binary search for cursor position
        int low = 0;
        int high = hexInput.length();

        while (low < high) {
            int mid = (low + high + 1) / 2;
            float width = font.getStringWidth(hexInput.substring(0, mid));
            if (width <= relativeX) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    private void updateXOffset(FontRenderer font, int cursorPos) {
        float cursorX = font.getStringWidth("#" + hexInput.substring(0, cursorPos));

        if (cursorX < xOffset) {
            xOffset = cursorX;
        } else if (cursorX - xOffset > HEX_FIELD_WIDTH - 10.0f) {
            xOffset = cursorX - (HEX_FIELD_WIDTH - 10.0f);
        }
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        float areaX = this.x + HEX_LABEL_RECT_X;
        float areaY = this.y + HEX_LABEL_RECT_Y;
        float areaWidth = (ALPHA_RECT_X + ALPHA_RECT_WIDTH) - HEX_LABEL_RECT_X;
        float areaHeight = HEX_LABEL_RECT_HEIGHT;
        return GuiMath.isHovered(mouseX, mouseY, areaX, areaY, areaWidth, areaHeight);
    }
}

