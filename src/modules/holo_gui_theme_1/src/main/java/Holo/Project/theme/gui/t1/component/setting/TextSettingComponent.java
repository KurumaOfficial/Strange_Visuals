/**
 * Компонент текстового ввода для TextSetting.
 *
 * <p>Визуал (1:1 с оригиналом):</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Текстовое поле справа (53x12)</li>
 *   <li>Поддержка выделения текста мышью</li>
 *   <li>Ctrl+A/C/V - выделить всё/копировать/вставить</li>
 *   <li>Мигающий курсор (500ms цикл)</li>
 *   <li>Enter для подтверждения</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.TextSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

/**
 * Компонент настройки типа Text (текстовое поле).
 */
public final class TextSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Статические поля
    // ═══════════════════════════════════════════════════════════════

    /** Флаг активности ввода (глобальный) */
    public static boolean typing = false;

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина текстового поля */
    private static final float RECT_WIDTH = 53.0f;

    /** Высота текстового поля */
    private static final float RECT_HEIGHT = 12.0f;

    /** Отступ справа */
    private static final float RIGHT_MARGIN = 61.5f;

    /** Цвет выделения (оригинал: -11172376) */
    private static final int SELECTION_COLOR = 0xFF54558A;

    /** Правый отступ для word-wrap (1:1 оригинал: width - 75 - textOffset) */
    private static final float WRAP_RIGHT_MARGIN = 75.0f;

    /** Размер шрифта для названия */
    private static final int NAME_FONT_SIZE = 14;

    /** Размер шрифта для текста в поле (1:1: Fonts.getSize(12)) */
    private static final int FIELD_FONT_SIZE = 12;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final TextSetting textSetting;

    /** Позиция текстового поля */
    private float rectX;
    private float rectY;

    /** Текущий текст (буфер) */
    private String text = "";

    /** Позиция курсора */
    private int cursorPosition = 0;

    /** Границы выделения */
    private int selectionStart = -1;
    private int selectionEnd = -1;

    /** Флаг перетаскивания (выделение мышью) */
    private boolean dragging = false;

    /** Время последнего клика (для двойного клика) */
    private long lastClickTime = 0L;

    /** Горизонтальный скролл текста */
    private float xOffset = 0.0f;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент текстового ввода.
     *
     * @param setting настройка типа Text
     */
    public TextSettingComponent(@NotNull TextSetting setting) {
        super(setting);
        this.textSetting = setting;
        // Инициализируем текст из настройки
        String value = setting.value();
        this.text = value != null ? value : "";
        this.cursorPosition = text.length();
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        float textOffset = getTextOffset();

        // 1:1 оригинал: StringUtil.wrap(name, (int)(width - 75 - textOffset), 14)
        String wrapped = StringUtil.wrap(setting.displayName(), (int) (width - WRAP_RIGHT_MARGIN - textOffset), NAME_FONT_SIZE);
        float wrappedHeight = Fonts.getSize(NAME_FONT_SIZE).getStringHeight(wrapped);
        height = (int) (18.0F + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F));

        // Вычисляем позиции текстового поля (1:1: rectY = y + height/2 - 6)
        rectX = x + width - RIGHT_MARGIN;
        rectY = y + height / 2.0f - RECT_HEIGHT / 2.0f;

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева) — 1:1: Fonts.getSize(14, INTER_BOLD)
        float textX = x + PADDING_LEFT + textOffset;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        FontRenderer nameFont = Fonts.getSize(NAME_FONT_SIZE, Fonts.Type.INTER_BOLD);
        nameFont.drawString(context.getMatrices(), wrapped, textX, y + 9.0f, textColor);

        // Рендерим текстовое поле (1:1: Fonts.getSize(12) для содержимого)
        renderTextField(context, mouseX, mouseY);

        // Обновляем выделение при перетаскивании
        if (dragging) {
            FontRenderer fieldFont = Fonts.getSize(FIELD_FONT_SIZE);
            cursorPosition = getCursorIndexAt(mouseX, fieldFont);
            if (selectionStart == -1) {
                selectionStart = cursorPosition + 1;
            }
            selectionEnd = cursorPosition;
        }
    }

    /**
     * Рендерит текстовое поле.
     * 1:1 с оригиналом: Fonts.getSize(12) для содержимого поля.
     */
    private void renderTextField(DrawContext ctx, int mouseX, int mouseY) {
        FontRenderer fieldFont = Fonts.getSize(FIELD_FONT_SIZE);

        // Фон + Outline с ShapeRenderer (1:1 оригинал: round=2.0, thickness=2.0)
        int bgColor = GuiColors.multAlpha(GuiColors.GUI_RECT_COLOR, currentAlpha);
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha);

        Holo.Project.rendering.util.ShapeRenderer.drawRoundedRectOutline(
            ctx.getMatrices(),
            rectX, rectY, RECT_WIDTH, RECT_HEIGHT,
            2.0f,        // round
            2.0f,        // thickness
            bgColor,
            outlineColor
        );

        // Обновляем скролл
        updateXOffset(fieldFont, cursorPosition);

        // Рендерим выделение
        if (typing && hasSelection()) {
            renderSelection(ctx, fieldFont);
        }

        // Рендерим текст или placeholder (1:1 оригинал)
        String displayText = text;
        int contentColor;
        if (typing) {
            contentColor = GuiColors.multAlpha(0xFFFFFFFF, currentAlpha);
        } else {
            if (text.isEmpty()) {
                // Загружаем значение из настройки (как в оригинале)
                displayText = textSetting.value() != null ? textSetting.value() : "";
                if (displayText.isEmpty()) {
                    displayText = textSetting.placeholder();
                }
            }
            contentColor = GuiColors.multAlpha(GuiColors.DESCRIPTION_COLOR, currentAlpha);
        }

        // 1:1 оригинал: rectY + rectHeight/2 - 1.0f
        fieldFont.drawString(ctx.getMatrices(), displayText,
                rectX + 3.0f - xOffset,
                rectY + RECT_HEIGHT / 2.0f - 1.0f,
                contentColor);

        // Рендерим курсор (1:1: width=0.5, Y = rectY + rectHeight/2 - 3.5f)
        if (typing && System.currentTimeMillis() % 1000L < 500L && !hasSelection()) {
            float cursorX = fieldFont.getStringWidth(text.substring(0, cursorPosition));
            float cursorDrawX = rectX + 3.0f - xOffset + cursorX;
            float cursorDrawY = rectY + RECT_HEIGHT / 2.0f - 3.5f;

            Holo.Project.rendering.util.ShapeRenderer.drawRoundedRect(
                ctx.getMatrices(),
                cursorDrawX, cursorDrawY, 0.5f, 7.0f,
                0.0f,        // round
                0xFFFFFFFF   // white color
            );
        }
    }

    /**
     * Рендерит выделение текста.
     * 1:1 с оригиналом: использует FontRenderer для измерения ширины.
     */
    private void renderSelection(DrawContext ctx, FontRenderer fieldFont) {
        int start = getStartOfSelection();
        int end = getEndOfSelection();

        if (start >= end) return;

        float selStartX = fieldFont.getStringWidth(text.substring(0, start));
        float selEndX = fieldFont.getStringWidth(text.substring(0, end));

        int selX1 = (int) (rectX + 3.0f - xOffset + selStartX);
        int selX2 = (int) (rectX + 3.0f - xOffset + selEndX);
        // 1:1 оригинал: rectY + rectHeight/2 - 4, height 8
        int selY = (int) (rectY + RECT_HEIGHT / 2.0f - 4.0f);

        ctx.fill(selX1, selY, selX2, selY + 8, SELECTION_COLOR);
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible()) {
            return false;
        }

        // Клик по иконке сброса
        if (button == 0 && resetIcon.isHovered(mouseX, mouseY)) {
            textSetting.reset();
            text = textSetting.value() != null ? textSetting.value() : "";
            cursorPosition = text.length();
            return true;
        }

        // Клик по текстовому полю
        if (GuiMath.isHovered(mouseX, mouseY, rectX, rectY, RECT_WIDTH, RECT_HEIGHT) && button == 0) {
            long currentTime = System.currentTimeMillis();

            // Двойной клик - выделить всё
            if (currentTime - lastClickTime < 250L) {
                selectionStart = 0;
                selectionEnd = text.length();
            } else {
                typing = true;
                dragging = true;
                lastClickTime = currentTime;
                FontRenderer fieldFont = Fonts.getSize(FIELD_FONT_SIZE);
                cursorPosition = getCursorIndexAt(mouseX, fieldFont);
                selectionStart = cursorPosition;
                selectionEnd = cursorPosition;
            }
            GuiSounds.click();
            return true;
        }

        // Клик вне поля - отменить ввод
        if (typing) {
            typing = false;
            clearSelection();
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (typing) {
            dragging = true;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (!typing) return false;

        int maxLen = textSetting.maxLength();
        if (maxLen >= 0 && text.length() >= maxLen) {
            return true;
        }

        deleteSelectedText();
        text = text.substring(0, cursorPosition) + chr + text.substring(cursorPosition);
        cursorPosition++;
        clearSelection();

        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!typing) return false;

        if (Screen.hasControlDown()) {
            return handleCtrlKeys(keyCode);
        }

        return handleRegularKeys(keyCode);
    }

    /**
     * Обрабатывает Ctrl+комбинации.
     */
    private boolean handleCtrlKeys(int keyCode) {
        switch (keyCode) {
            case GLFW.GLFW_KEY_A -> {
                // Ctrl+A - выделить всё
                selectionStart = 0;
                selectionEnd = text.length();
                return true;
            }
            case GLFW.GLFW_KEY_C -> {
                // Ctrl+C - копировать
                if (hasSelection()) {
                    MinecraftClient mc = MinecraftClient.getInstance();
                    GLFW.glfwSetClipboardString(mc.getWindow().getHandle(), getSelectedText());
                }
                return true;
            }
            case GLFW.GLFW_KEY_V -> {
                // Ctrl+V - вставить
                MinecraftClient mc = MinecraftClient.getInstance();
                String clipboard = GLFW.glfwGetClipboardString(mc.getWindow().getHandle());
                if (clipboard != null) {
                    deleteSelectedText();
                    text = text.substring(0, cursorPosition) + clipboard + text.substring(cursorPosition);
                    cursorPosition += clipboard.length();
                    clearSelection();
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Обрабатывает обычные клавиши.
     */
    private boolean handleRegularKeys(int keyCode) {
        switch (keyCode) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (hasSelection()) {
                    deleteSelectedText();
                } else if (cursorPosition > 0) {
                    text = text.substring(0, cursorPosition - 1) + text.substring(cursorPosition);
                    cursorPosition--;
                }
                clearSelection();
                return true;
            }
            case GLFW.GLFW_KEY_DELETE -> {
                if (hasSelection()) {
                    deleteSelectedText();
                } else if (cursorPosition < text.length()) {
                    text = text.substring(0, cursorPosition) + text.substring(cursorPosition + 1);
                }
                clearSelection();
                return true;
            }
            case GLFW.GLFW_KEY_ENTER -> {
                // Подтвердить и сохранить
                int minLen = textSetting.minLength();
                int maxLen = textSetting.maxLength();
                int length = text.length();
                boolean minOk = length >= Math.max(0, minLen);
                boolean maxOk = maxLen < 0 || length <= maxLen;

                if (minOk && maxOk) {
                    textSetting.setValue(text);
                    typing = false;
                    clearSelection();
                }
                return true;
            }
            case GLFW.GLFW_KEY_ESCAPE -> {
                // Отменить без сохранения
                text = textSetting.value() != null ? textSetting.value() : "";
                cursorPosition = text.length();
                typing = false;
                clearSelection();
                return true;
            }
            case GLFW.GLFW_KEY_LEFT -> {
                if (cursorPosition > 0) {
                    cursorPosition--;
                }
                updateSelectionAfterCursorMove();
                return true;
            }
            case GLFW.GLFW_KEY_RIGHT -> {
                if (cursorPosition < text.length()) {
                    cursorPosition++;
                }
                updateSelectionAfterCursorMove();
                return true;
            }
            case GLFW.GLFW_KEY_HOME -> {
                cursorPosition = 0;
                updateSelectionAfterCursorMove();
                return true;
            }
            case GLFW.GLFW_KEY_END -> {
                cursorPosition = text.length();
                updateSelectionAfterCursorMove();
                return true;
            }
        }
        return false;
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты выделения
    // ═══════════════════════════════════════════════════════════════

    private boolean hasSelection() {
        return selectionStart != -1 && selectionEnd != -1 && selectionStart != selectionEnd;
    }

    private String getSelectedText() {
        return text.substring(getStartOfSelection(), getEndOfSelection());
    }

    private int getStartOfSelection() {
        return Math.max(0, Math.min(selectionStart, selectionEnd));
    }

    private int getEndOfSelection() {
        return Math.min(text.length(), Math.max(selectionStart, selectionEnd));
    }

    private void clearSelection() {
        selectionStart = -1;
        selectionEnd = -1;
    }

    private void deleteSelectedText() {
        if (hasSelection()) {
            int start = getStartOfSelection();
            int end = getEndOfSelection();
            text = text.substring(0, start) + text.substring(end);
            cursorPosition = start;
            clearSelection();
        }
    }

    private void updateSelectionAfterCursorMove() {
        if (Screen.hasShiftDown()) {
            if (selectionStart == -1) {
                selectionStart = cursorPosition;
            }
            selectionEnd = cursorPosition;
        } else {
            clearSelection();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты позиционирования
    // ═══════════════════════════════════════════════════════════════

    /**
     * Определяет позицию курсора по X-координате мыши.
     * 1:1 с оригиналом: использует FontRenderer (Fonts.getSize(12)).
     */
    private int getCursorIndexAt(double mouseX, FontRenderer font) {
        float relativeX = (float) mouseX - rectX - 3.0f + xOffset;

        for (int pos = 0; pos < text.length(); pos++) {
            float textWidth = font.getStringWidth(text.substring(0, pos + 1));
            if (textWidth > relativeX) {
                return pos;
            }
        }

        return text.length();
    }

    /**
     * Обновляет горизонтальный скролл текста.
     * 1:1 с оригиналом: rectWidth - 7 как предел видимой области.
     */
    private void updateXOffset(FontRenderer font, int cursorPosition) {
        float cursorX = font.getStringWidth(text.substring(0, cursorPosition));

        if (cursorX < xOffset) {
            xOffset = cursorX;
        } else if (cursorX - xOffset > RECT_WIDTH - 7.0f) {
            xOffset = cursorX - (RECT_WIDTH - 7.0f);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover override (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом isHover:
     * - Зона текстового поля: rectX, rectY, rectWidth, rectHeight
     * - Зона текста названия: x + 9, y + 6, width - rectWidth - 18, height - 12
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        // Зона текстового поля
        if (GuiMath.isHovered(mouseX, mouseY, rectX, rectY, RECT_WIDTH, RECT_HEIGHT)) {
            return true;
        }
        // Зона текста названия
        return GuiMath.isHovered(mouseX, mouseY, x + 9.0f, y + 6.0f, width - RECT_WIDTH - 18.0f, height - 12.0f);
    }

    // ═══════════════════════════════════════════════════════════════
    // Геттеры
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает флаг активности ввода.
     */
    public boolean isTyping() {
        return typing;
    }
}
