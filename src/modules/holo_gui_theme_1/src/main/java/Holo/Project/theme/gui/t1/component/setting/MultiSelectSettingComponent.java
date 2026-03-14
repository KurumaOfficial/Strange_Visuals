/**
 * Компонент множественного выбора для MultiSelectSetting.
 *
 * <p>Визуал (1:1 с оригиналом):</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Прямоугольник с выбранными значениями справа (66x14)</li>
 *   <li>Клик по прямоугольнику открывает/закрывает dropdown</li>
 *   <li>В dropdown - чекбоксы для каждого варианта</li>
 *   <li>Анимация slide + alpha (300ms/250ms)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.rendering.util.ScissorStack;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Компонент настройки типа MultiSelect (множественный выбор).
 */
public final class MultiSelectSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина области выбора */
    private static final float SELECT_WIDTH = 66.0f;

    /** Высота одного элемента в списке */
    private static final float ITEM_HEIGHT = 12.0f;

    /** Высота кнопки выбора */
    private static final float SELECT_HEIGHT = 14.0f;

    /** Offset кнопки от правого края (x + width - 73) */
    private static final float BUTTON_X_FROM_RIGHT = 73.0f;

    /** Round для dropdown */
    private static final float DROPDOWN_ROUND = 4.0f;

    /** Round для кнопки */
    private static final float BUTTON_ROUND = 2.0f;

    /** Thickness для outline */
    private static final float OUTLINE_THICKNESS = 2.0f;

    /** Softness для кнопки */
    private static final float BUTTON_SOFTNESS = 0.5f;

    /** Ширина gradient fade */
    private static final float FADE_WIDTH = 4.0f;

    /** Round для gradient fade */
    private static final float FADE_ROUND = 3.0f;

    /** Ширина области текста слева (width - 89 - textOffset) */
    private static final float WRAP_WIDTH_OFFSET = 89.0f;

    /** Ширина скролла текста (как в оригинале) */
    private static final float SELECT_SCROLL_WIDTH = 64.0f;

    /** Разделитель для скролла текста (как в оригинале) */
    private static final String SCROLL_SEPARATOR = "  |  ";

    // ═══════════════════════════════════════════════════════════════
    // Статические поля для глобального управления dropdown
    // ═══════════════════════════════════════════════════════════════

    /** Все открытые dropdown'ы */
    private static final List<MultiSelectSettingComponent> openDropdowns = new ArrayList<>();

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final MultiSelectSetting<?> multiSelectSetting;
    private final String displayName;

    /** Флаг открытости dropdown */
    private boolean open = false;

    /** Анимация прозрачности dropdown (300ms как в оригинале) */
    private final Animation alphaAnimation = Animations.decelerate(300, 1.0);

    /** Анимация slide dropdown (250ms как в оригинале) */
    private final Animation slideAnimation = Animations.decelerate(250, 1.0);

    /** Анимации для каждого элемента (подсветка выбранных) */
    private final List<Animation> itemAnimations = new ArrayList<>();

    /** Позиции dropdown */
    private float dropdownX;
    private float dropdownY;
    private float dropdownWidth;
    private float dropdownHeight;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент множественного выбора.
     *
     * @param setting настройка типа MultiSelect
     */
    public MultiSelectSettingComponent(@NotNull MultiSelectSetting<?> setting) {
        super(setting);
        this.multiSelectSetting = setting;
        this.displayName = setting.displayName();
        alphaAnimation.setDirection(Direction.BACKWARDS);
        slideAnimation.setDirection(Direction.BACKWARDS);

        // Создаём анимации для каждого элемента (300ms, 0.5 max)
        for (int i = 0; i < setting.options().size(); i++) {
            Animation anim = Animations.decelerate(300, 0.5);
            anim.setDirection(Direction.BACKWARDS);
            itemAnimations.add(anim);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Static управление dropdown'ами
    // ═══════════════════════════════════════════════════════════════

    /**
     * Закрывает все открытые dropdown'ы.
     */
    public static void closeAllDropdowns() {
        for (MultiSelectSettingComponent dropdown : new ArrayList<>(openDropdowns)) {
            dropdown.open = false;
        }
        openDropdowns.clear();
    }

    /**
     * Обрабатывает глобальный клик для закрытия dropdown'ов.
     */
    public static void handleGlobalClick(double mouseX, double mouseY) {
        for (MultiSelectSettingComponent dropdown : new ArrayList<>(openDropdowns)) {
            if (!dropdown.isHover(mouseX, mouseY)) {
                dropdown.setOpen(false);
            }
        }
    }

    private void setOpen(boolean open) {
        if (this.open != open) {
            this.open = open;
            if (open) {
                closeAllDropdowns();
                openDropdowns.add(this);
            } else {
                openDropdowns.remove(this);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        FontRenderer labelFont = Fonts.getSize(14);
        FontRenderer selectFont = Fonts.getSize(12);
        float textOffset = getTextOffset();

        // Обновляем позиции dropdown
        List<?> options = multiSelectSetting.options();
        dropdownX = x + width - BUTTON_X_FROM_RIGHT; // x + width - 73 (1:1 с оригиналом)
        dropdownY = y + height + 2.0f;
        dropdownWidth = SELECT_WIDTH;
        dropdownHeight = options.size() * ITEM_HEIGHT;

        // Обновляем анимации
        alphaAnimation.setDirection(open ? Direction.FORWARDS : Direction.BACKWARDS);
        slideAnimation.setDirection(open ? Direction.FORWARDS : Direction.BACKWARDS);

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева) + расчёт высоты (1:1 с оригиналом: fontHeight=14.0f)
        int wrapWidth = (int) (width - WRAP_WIDTH_OFFSET - textOffset);
        List<String> lines = StringUtil.wrapLines(labelFont, displayName, Math.max(0, wrapWidth));
        float fontHeight = 14.0f; // 1:1 оригинал: Fonts.getSize(14) fontHeight
        float wrappedHeight = lines.size() * fontHeight;
        height = (int) (18.0f + Math.max(0.0f, (wrappedHeight - fontHeight) / 2.0f));

        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.withAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            labelFont.drawString(context.getMatrices(), line, textX, textY + i * fontHeight, textColor);
        }

        // Рендерим кнопку с выбранными значениями
        renderSelectedButton(context, selectFont, mouseX, mouseY);

        // Dropdown рендерится отдельно через renderDropdownDeferred() после ScissorStack.pop()
        // родительского контейнера, чтобы он не обрезался скиссором настроек.
    }

    /**
     * Рендерит кнопку с выбранными значениями.
     */
    private void renderSelectedButton(DrawContext ctx, FontRenderer font, int mouseX, int mouseY) {
        float buttonX = x + width - BUTTON_X_FROM_RIGHT; // x + width - 73 (1:1 с оригиналом)
        float buttonY = y + height / 2.0f - 7.0f; // как в оригинале

        // Фон кнопки через ShapeRenderer (round=2, thickness=2, softness=0.5 как в оригинале)
        int bgColor = GuiColors.multAlpha(GuiColors.getGuiRectColor(0.5f), currentAlpha);
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha);

        ShapeRenderer.drawRoundedRectOutline(
            ctx.getMatrices(),
            buttonX, buttonY, SELECT_WIDTH, SELECT_HEIGHT,
            BUTTON_ROUND,           // 2.0f
            OUTLINE_THICKNESS,      // 2.0f
            BUTTON_SOFTNESS,        // 0.5f
            bgColor,
            outlineColor
        );

        // Текст выбранных значений (скролл + scissor, 1:1 с оригиналом)
        String selectedText = buildSelectedText();
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        float textX = buttonX + 3.0f;
        float textY = buttonY + 6.0f; // как в оригинале (buttonY + 6)

        ScissorStack.push(ctx, buttonX + 2.0f, buttonY, 62.0f, SELECT_HEIGHT);
        drawStringWithScroll(ctx, font, selectedText, textX, textY, SELECT_SCROLL_WIDTH, textColor);
        ScissorStack.pop(ctx);

        // Gradient fade если текст выходит за границы (как в оригинале)
        if (font.getStringWidth(selectedText) - SELECT_SCROLL_WIDTH > 0.0f) {
            // 1:1 оригинал: x1 = (int)(x + width - 72 + 2) = x + width - 70
            // left fade X = x1 - 2.25f = x + width - 72.25f
            float textOriginX = buttonX + 3.0f; // = x + width - 70 (= x1 в оригинале)

            // Левый fade (alpha 1.0 -> 0.0)
            ShapeRenderer.drawGradientRect(
                ctx.getMatrices(),
                textOriginX - 2.25f, buttonY + 1.0f, FADE_WIDTH, 12.0f,
                FADE_ROUND,
                GuiColors.getGuiRectColor(1.0f),
                GuiColors.getGuiRectColor(1.0f),
                GuiColors.getGuiRectColor(0.0f),
                GuiColors.getGuiRectColor(0.0f)
            );

            // Правый fade (alpha 0.0 -> 1.0)
            ShapeRenderer.drawGradientRect(
                ctx.getMatrices(),
                x + width - 13.75f + 2.0f, buttonY + 1.0f, FADE_WIDTH, 12.0f,
                FADE_ROUND,
                GuiColors.getGuiRectColor(0.0f),
                GuiColors.getGuiRectColor(0.0f),
                GuiColors.getGuiRectColor(1.0f),
                GuiColors.getGuiRectColor(1.0f)
            );
        }
    }

    /**
     * Строит строку с выбранными значениями.
     */
    private String buildSelectedText() {
        Set<?> selected = multiSelectSetting.value();
        if (selected.isEmpty()) {
            return "None";
        }

        StringBuilder sb = new StringBuilder();
        for (Object opt : selected) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(opt.toString());
        }
        return sb.toString();
    }

    /**
     * Рендерит выпадающий список с чекбоксами.
     */
    private void renderDropdown(DrawContext ctx, FontRenderer font, int mouseX, int mouseY) {
        float alpha = alphaAnimation.getOutputFloat();
        float slide = slideAnimation.getOutputFloat();

        List<?> options = multiSelectSetting.options();
        Set<?> selected = multiSelectSetting.value();

        // Фон dropdown через ShapeRenderer (round=4, thickness=2 как в оригинале)
        float visibleHeight = dropdownHeight * slide;
        int bgColor = GuiColors.multAlpha(GuiColors.getGuiRectColor(1.0f), currentAlpha * alpha);
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha * alpha);

        ShapeRenderer.drawRoundedRectOutline(
            ctx.getMatrices(),
            dropdownX, dropdownY, dropdownWidth, visibleHeight,
            DROPDOWN_ROUND,         // 4.0f
            OUTLINE_THICKNESS,      // 2.0f
            0.0f,                   // softness
            bgColor,
            outlineColor
        );

        // Элементы списка — scissor уже установлен выше, убираем дискретный visibleItems
        float itemY = dropdownY;

        ScissorStack.push(ctx, dropdownX, dropdownY, dropdownWidth, Math.max(0.5f, visibleHeight));

        for (int i = 0; i < options.size(); i++) {
            Object option = options.get(i);
            boolean isSelected = selected.contains(option);

            // Обновляем анимацию элемента
            Animation itemAnim = itemAnimations.get(i);
            itemAnim.setDirection(isSelected ? Direction.FORWARDS : Direction.BACKWARDS);
            float itemAlpha = itemAnim.getOutputFloat();

            // Фон выбранного элемента (со скруглением первого/последнего)
            if (!itemAnim.isFinished(Direction.BACKWARDS)) {
                float[] round = getRound(options.size(), i);
                int selectBg = GuiColors.multAlpha(GuiColors.CLIENT_COLOR, currentAlpha * alpha * itemAlpha);

                ShapeRenderer.drawRoundedRect(
                    ctx.getMatrices(),
                    dropdownX,
                    itemY,
                    dropdownWidth,
                    ITEM_HEIGHT + 0.15f,
                    round[0],
                    round[1],
                    round[2],
                    round[3],
                    selectBg
                );
            }

            // Текст элемента
            int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha * alpha);
            font.drawString(ctx.getMatrices(), option.toString(), dropdownX + 4, itemY + 5, textColor);

            itemY += ITEM_HEIGHT;
        }

        ScissorStack.pop(ctx);
    }

    /**
     * Возвращает массив round значений для элемента dropdown (как в оригинале).
     * Порядок соответствует шейдеру: [topRight, bottomRight, topLeft, bottomLeft]
     *
     * @param totalItems общее количество элементов
     * @param index      индекс текущего элемента
     * @return массив [4] с round значениями
     */
    private static float[] getRound(int totalItems, int index) {
        if (totalItems == 1) {
            return new float[]{4.0f, 4.0f, 4.0f, 4.0f}; // все углы
        } else if (index == totalItems - 1) {
            return new float[]{0.0f, 4.0f, 0.0f, 4.0f}; // нижние
        } else if (index == 0) {
            return new float[]{4.0f, 0.0f, 4.0f, 0.0f}; // верхние
        } else {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f}; // без скругления
        }
    }

    private static void drawStringWithScroll(
        DrawContext ctx,
        FontRenderer font,
        String text,
        float x,
        float y,
        float width,
        int color
    ) {
        float textWidth = font.getStringWidth(text + SCROLL_SEPARATOR);
        if (textWidth - width < 10.0f) {
            font.drawString(ctx.getMatrices(), text, x, y, color);
            return;
        }

        String repeated = text + SCROLL_SEPARATOR + text;
        float scroll = GuiMath.textScrolling(textWidth);
        font.drawString(ctx.getMatrices(), repeated, x - scroll, y, color);
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible()) {
            return false;
        }

        if (button != 0) {
            return false;
        }

        // Клик по иконке сброса
        if (resetIcon.isHovered(mouseX, mouseY)) {
            multiSelectSetting.reset();
            return true;
        }

        // Клик по кнопке выбора
        float buttonX = x + width - BUTTON_X_FROM_RIGHT; // x + width - 73 (1:1 с оригиналом)
        float buttonY = y + height / 2.0f - 7.0f; // как в оригинале
        if (GuiMath.isHovered(mouseX, mouseY, buttonX, buttonY, SELECT_WIDTH, SELECT_HEIGHT)) {
            GuiSounds.click();
            setOpen(!open);
            return true;
        }

        // Если dropdown открыт
        if (open) {
            // Клик вне dropdown - закрыть
            if (!isDropdownHovered(mouseX, mouseY)) {
                setOpen(false);
                return true;
            }

            // Клик по элементу в dropdown
            if (handleDropdownClick(mouseX, mouseY)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Обрабатывает клик по элементу dropdown.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private boolean handleDropdownClick(double mouseX, double mouseY) {
        List<?> options = multiSelectSetting.options();
        float itemY = dropdownY;

        for (int i = 0; i < options.size(); i++) {
            if (GuiMath.isHovered(mouseX, mouseY, dropdownX, itemY, dropdownWidth, ITEM_HEIGHT)) {
                // Переключаем выбор - option гарантированно Enum<?>
                Enum<?> option = (Enum<?>) options.get(i);
                boolean wasSelected = multiSelectSetting.value().contains(option);
                // Безопасный cast через raw type (подавляем warning)
                ((MultiSelectSetting) multiSelectSetting).toggle(option);
                if (wasSelected) {
                    GuiSounds.turnOff(1.0f, 1.5f);
                } else {
                    GuiSounds.turnOn(1.0f, 1.5f);
                }
                return true;
            }
            itemY += ITEM_HEIGHT;
        }

        return false;
    }

    /**
     * Проверяет, наведена ли мышь на dropdown.
     */
    private boolean isDropdownHovered(double mouseX, double mouseY) {
        float slideProgress = slideAnimation.getOutputFloat();
        float animatedHeight = dropdownHeight * slideProgress;
        return GuiMath.isHovered(mouseX, mouseY, dropdownX, dropdownY, dropdownWidth, animatedHeight);
    }

    /**
     * Проверяет, наведена ли мышь на компонент (кнопка + dropdown).
     */
    public boolean isHover(double mouseX, double mouseY) {
        float buttonX = x + width - BUTTON_X_FROM_RIGHT; // x + width - 73 (1:1 с оригиналом)
        float buttonY = y + height / 2.0f - 7.0f; // как в оригинале

        // Кнопка выбора
        if (GuiMath.isHovered(mouseX, mouseY, buttonX, buttonY, SELECT_WIDTH, SELECT_HEIGHT)) {
            return true;
        }

        // Текст настройки
        if (GuiMath.isHovered(mouseX, mouseY, x + PADDING_LEFT, y + 6.0f, width - SELECT_WIDTH - PADDING_LEFT - 6, height - 12.0f)) {
            return true;
        }

        // Dropdown
        if (open && isDropdownHovered(mouseX, mouseY)) {
            return true;
        }

        return false;
    }

    // ═══════════════════════════════════════════════════════════════
    // Геттеры
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает флаг открытости dropdown.
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Рендерит dropdown вне скиссора родительского контейнера (deferred rendering).
     *
     * <p>Этот метод должен вызываться ПОСЛЕ {@code ScissorStack.pop()} родительского
     * контейнера (ModuleCardComponent, GroupWindow), чтобы выпадающий список
     * не обрезался скиссором области настроек модуля.</p>
     *
     * @param context DrawContext
     * @param mouseX  X-координата мыши
     * @param mouseY  Y-координата мыши
     */
    public void renderDropdownDeferred(DrawContext context, int mouseX, int mouseY) {
        if (!alphaAnimation.isFinished(Direction.BACKWARDS)) {
            FontRenderer font = Fonts.getSize(12);
            renderDropdown(context, font, mouseX, mouseY);
        }
    }

    /**
     * Возвращает высоту компонента БЕЗ dropdown.
     *
     * <p>Dropdown рендерится deferred (после ScissorStack.pop родителя)
     * и не должен влиять на расчёт высоты карточки — иначе ModuleCard
     * растягивается при открытии списка (дёрганая анимация).</p>
     */
    @Override
    public float getExpandedHeight() {
        return height;
    }
}
