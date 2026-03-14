/**
 * Компонент выбора для SelectSetting (enum/список).
 *
 * <p>Визуал:</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Текущее выбранное значение справа</li>
 *   <li>ЛКМ - следующее значение</li>
 *   <li>ПКМ - предыдущее значение</li>
 *   <li>Выпадающий список при клике на стрелку</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ScissorStack;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Компонент настройки типа Select (выпадающий список).
 */
public final class SelectSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 как в оригинале)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина области выбора (кнопка + dropdown) */
    private static final float SELECT_WIDTH = 61.0f;

    /** Высота одного элемента в списке */
    private static final float ITEM_HEIGHT = 12.0f;

    /** Позиция кнопки по X: width - 75 + 2 + 5 = width - 68 (как в оригинале) */
    private static final float BUTTON_X_OFFSET = 68.0f;

    /** Высота кнопки */
    private static final float BUTTON_HEIGHT = 14.0f;

    /** Правый отступ для word-wrap (1:1 оригинал: width - 89 - textOffset → 89 = 75 + 14) */
    private static final float WRAP_RIGHT_MARGIN = 89.0f;

    /** Размер шрифта для названия */
    private static final int NAME_FONT_SIZE = 14;

    // ═══════════════════════════════════════════════════════════════
    // Статические поля для глобального управления dropdown
    // ═══════════════════════════════════════════════════════════════

    /** Все открытые dropdown'ы */
    private static final List<SelectSettingComponent> openDropdowns = new ArrayList<>();

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final SelectSetting<?> selectSetting;

    /** Флаг открытости dropdown */
    private boolean open = false;

    /** Анимация прозрачности dropdown */
    private final Animation alphaAnimation = Animations.decelerate(300, 1.0);

    /** Анимация slide dropdown */
    private final Animation slideAnimation = Animations.decelerate(250, 1.0);

    /**
     * Per-item selection анимации (1:1 с оригиналом SelectedButton).
     * DecelerateAnimation(300ms, 0.5 max value) для каждого option.
     * Ключ: option toString() для стабильной привязки.
     */
    private final Map<String, Animation> itemAnimations = new HashMap<>();

    /** Позиции dropdown */
    private float dropdownX;
    private float dropdownY;
    private float dropdownWidth;
    private float dropdownHeight;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент выбора.
     *
     * @param setting настройка типа Select
     */
    public SelectSettingComponent(@NotNull SelectSetting<?> setting) {
        super(setting);
        this.selectSetting = setting;
        alphaAnimation.setDirection(Direction.BACKWARDS);
        slideAnimation.setDirection(Direction.BACKWARDS);

        // 1:1 с оригиналом: создаём SelectedButton (= анимацию) для каждого option
        for (Object option : setting.options()) {
            Animation anim = Animations.decelerate(300, 0.5);
            anim.setDirection(Direction.BACKWARDS);
            itemAnimations.put(option.toString(), anim);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Static управление dropdown'ами
    // ═══════════════════════════════════════════════════════════════

    /**
     * Закрывает все открытые dropdown'ы.
     */
    public static void closeAllDropdowns() {
        for (SelectSettingComponent dropdown : new ArrayList<>(openDropdowns)) {
            dropdown.open = false;
        }
        openDropdowns.clear();
    }

    /**
     * Обрабатывает глобальный клик для закрытия dropdown'ов.
     */
    public static void handleGlobalClick(double mouseX, double mouseY) {
        for (SelectSettingComponent dropdown : new ArrayList<>(openDropdowns)) {
            if (!dropdown.isDropdownHovered(mouseX, mouseY)) {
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

        float textOffset = getTextOffset();

        // 1:1 оригинал: StringUtil.wrap(name, (int)(width - 89 - textOffset), 14)
        String wrapped = StringUtil.wrap(setting.displayName(), (int) (width - WRAP_RIGHT_MARGIN - textOffset), NAME_FONT_SIZE);
        float wrappedHeight = Fonts.getSize(NAME_FONT_SIZE).getStringHeight(wrapped);
        height = (int) (18.0F + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F));

        // Обновляем позиции dropdown (1:1 как в оригинале)
        // Оригинал: dropdownListX = x + width - 75 + 2 + 5 = x + width - 68
        List<?> options = selectSetting.options();
        dropdownX = x + width - BUTTON_X_OFFSET;
        dropdownY = y + height + 2.0f;
        dropdownWidth = SELECT_WIDTH;
        dropdownHeight = options.size() * ITEM_HEIGHT;

        // Обновляем анимации
        alphaAnimation.setDirection(open ? Direction.FORWARDS : Direction.BACKWARDS);
        slideAnimation.setDirection(open ? Direction.FORWARDS : Direction.BACKWARDS);

        // Рендерим выбранное значение (до текста, как в оригинале)
        renderSelectedValue(context, mouseX, mouseY);

        // Dropdown рендерится отдельно через renderDropdownDeferred() после ScissorStack.pop()
        // родительского контейнера (ModuleCardComponent/GroupWindow), чтобы он не обрезался
        // скиссором настроек. Если контейнер не применяет скиссор — вызов сразу после компонента.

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
    }

    /**
     * Рендерит текущее выбранное значение.
     * Использует ShapeRenderer для скруглённого прямоугольника (round=2).
     *
     * 1:1 с оригиналом:
     * - selectX = x + width - 75 + 2 + 5 = x + width - 68
     * - selectY = y + height/2 - 7
     * - textX = x + width - 75 + 3 + 2 + 5 = x + width - 65
     * - Fonts.getSize(12, INTER_BOLD) для текста значения
     */
    private void renderSelectedValue(DrawContext context, int mouseX, int mouseY) {
        Object currentValue = selectSetting.value();
        String valueStr = currentValue != null ? currentValue.toString() : "";

        // 1:1 с оригиналом: x + width - 75 + 2 + 5 = x + width - 68
        float selectX = x + width - BUTTON_X_OFFSET;
        // 1:1 с оригиналом: y + height/2 - 7
        float selectY = y + height / 2.0f - 7.0f;

        // Фон выбора с ShapeRenderer (round=2, thickness=2)
        int bgColor = GuiColors.multAlpha(GuiColors.GUI_RECT_COLOR, currentAlpha);
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha);

        ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                selectX, selectY,
                SELECT_WIDTH, BUTTON_HEIGHT,
                2.0f,  // round
                2.0f,  // thickness
                bgColor,
                outlineColor
        );

        // Текст значения (1:1: Fonts.getSize(12, INTER_BOLD), x + width - 65, buttonY + 6)
        int valueColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        float textX = x + width - 65.0f;
        FontRenderer valueFont = Fonts.getSize(12, Fonts.Type.INTER_BOLD);
        valueFont.drawString(context.getMatrices(), valueStr, textX, selectY + 6.0f, valueColor);

        // Gradient fade справа (1:1 как оригинал: x + width - 20 + 2 = x + width - 18)
        // Градиент от прозрачного (слева) к GUI_RECT_COLOR (справа)
        float fadeX = x + width - 18.0f;
        float fadeY = selectY + 1.0f;
        float fadeWidth = 10.0f;
        float fadeHeight = 12.0f;
        int fadeTransparent = GuiColors.getGuiRectColor(0.0f);
        int fadeOpaque = GuiColors.getGuiRectColor(1.0f);
        ShapeRenderer.drawGradientRect(
                context.getMatrices(),
                fadeX, fadeY,
                fadeWidth, fadeHeight,
                3.0f,  // round=3 как в оригинале
                fadeTransparent, fadeTransparent, fadeOpaque, fadeOpaque
        );
    }

    /**
     * Рендерит выпадающий список.
     *
     * <p>1:1 с оригиналом:</p>
     * <ul>
     *   <li>Фон: {@code ColorUtil.getGuiRectColor(opacity)} — round=3, thickness=2</li>
     *   <li>Per-item: {@code SelectedButton} с {@code DecelerateAnimation(300, 0.5)}</li>
     *   <li>Selected highlight: {@code clientColor * opacity * alphaAnim} с {@code getRound()}</li>
     *   <li>Text Y: {@code itemY + 5.0f} (как в SelectedButton.render())</li>
     *   <li>Text color: {@code ColorUtil.getText(alpha)} для всех items (не clientColor)</li>
     * </ul>
     */
    private void renderDropdown(DrawContext context, int mouseX, int mouseY) {
        float alpha = alphaAnimation.getOutputFloat();
        float slide = slideAnimation.getOutputFloat();

        List<?> options = selectSetting.options();
        Object currentValue = selectSetting.value();

        // Фон dropdown (1:1: ColorUtil.getGuiRectColor(opacity), round=3, thickness=2)
        float visibleHeight = dropdownHeight * slide;
        float combinedAlpha = currentAlpha * alpha;
        int bgColor = GuiColors.multAlpha(GuiColors.getGuiRectColor(1.0f), combinedAlpha);
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, combinedAlpha);

        ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                dropdownX, dropdownY,
                dropdownWidth, visibleHeight,
                3.0f,  // round (1:1 оригинал)
                2.0f,  // thickness (1:1 оригинал)
                bgColor,
                outlineColor
        );

        // Элементы списка — scissor-клиппинг вместо дискретного visibleItems:
        // (int)(size*slide) создавало попинг-эффект; scissor даёт плавный обрез по высоте
        FontRenderer itemFont = Fonts.getSize(12, Fonts.Type.INTER_BOLD);
        float itemY = dropdownY;

        ScissorStack.push(context,
                dropdownX, dropdownY, dropdownWidth, Math.max(0.5f, visibleHeight));
        try {
            for (int i = 0; i < options.size(); i++) {
                Object option = options.get(i);
                String optionStr = option.toString();
                boolean isSelected = option.equals(currentValue);

                // Per-item анимация (1:1 SelectedButton: DecelerateAnimation 300ms, 0.5 max)
                Animation itemAnim = itemAnimations.computeIfAbsent(optionStr, k -> {
                    Animation anim = Animations.decelerate(300, 0.5);
                    anim.setDirection(Direction.BACKWARDS);
                    return anim;
                });
                itemAnim.setDirection(isSelected ? Direction.FORWARDS : Direction.BACKWARDS);
                float itemOpacity = itemAnim.getOutputFloat();

                // 1:1 SelectedButton.render(): clientColor * opacity, с getRound()
                if (!itemAnim.isFinished(Direction.BACKWARDS)) {
                    int selectedColor = GuiColors.multAlpha(
                            GuiColors.multAlpha(GuiColors.CLIENT_COLOR, itemOpacity),
                            combinedAlpha
                    );
                    float[] round = getRound(options.size(), i);
                    ShapeRenderer.drawRoundedRect(
                            context.getMatrices(),
                            dropdownX, itemY,
                            dropdownWidth, ITEM_HEIGHT + 0.15f,
                            round[0], round[1], round[2], round[3],
                            selectedColor
                    );
                }

                // 1:1 SelectedButton: ColorUtil.getText(alpha) — белый текст с alpha
                int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, combinedAlpha);
                itemFont.drawString(context.getMatrices(), optionStr, dropdownX + 4.0f, itemY + 5.0f, textColor);

                itemY += ITEM_HEIGHT;
            }
        } finally {
            ScissorStack.pop(context);
        }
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
            selectSetting.reset();
            return true;
        }

        // Клик по dropdown
        if (open && isDropdownHovered(mouseX, mouseY)) {
            handleDropdownClick(mouseX, mouseY);
            return true;
        }

        // Клик по области выбора
        // 1:1 с оригиналом: x + width - 75 + 2 = x + width - 73, размер 66x14
        // buttonY = y + height/2 - 7
        float buttonX = x + width - 73.0f;
        float buttonY = y + height / 2.0f - 7.0f;
        if (GuiMath.isHovered(mouseX, mouseY, buttonX, buttonY, 66.0, BUTTON_HEIGHT)) {
            if (button == 0) {
                // ЛКМ - переключаем dropdown или следующее значение
                GuiSounds.click();
                if (!open) {
                    setOpen(true);
                } else {
                    selectSetting.next();
                    setOpen(false);
                }
                return true;
            } else if (button == 1) {
                // ПКМ - предыдущее значение
                selectSetting.previous();
                return true;
            }
        }

        return false;
    }

    /**
     * Обрабатывает клик по элементу dropdown.
     */
    @SuppressWarnings("unchecked")
    private void handleDropdownClick(double mouseX, double mouseY) {
        List<?> options = selectSetting.options();
        float itemY = dropdownY;

        for (Object option : options) {
            if (GuiMath.isHovered(mouseX, mouseY, dropdownX, itemY, dropdownWidth, ITEM_HEIGHT)) {
                // Устанавливаем выбранное значение
                ((SelectSetting<Object>) selectSetting).setValue(option);
                setOpen(false);
                GuiSounds.click();
                return;
            }
            itemY += ITEM_HEIGHT;
        }
    }

    /**
     * Проверяет, наведена ли мышь на dropdown.
     * 1:1 с оригиналом isHoveredList: учитывает slide анимацию + 16px запас вверх.
     */
    private boolean isDropdownHovered(double mouseX, double mouseY) {
        if (!open) return false;
        float slideProgress = slideAnimation.getOutputFloat();
        float animatedHeight = dropdownHeight * slideProgress;
        return GuiMath.isHovered(mouseX, mouseY, dropdownX, dropdownY - 16.0f, dropdownWidth, animatedHeight + 16.0f);
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover / Height overrides (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом isHover:
     * - Зона кнопки: x + width - 73, y + height/2 - 7, 66x14
     * - Зона текста: x + 9, y + 6, width - 75 - 9, height - 12
     * - Открытый dropdown
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        float buttonY = y + height / 2.0f - 7.0f;
        // Зона кнопки выбора
        if (GuiMath.isHovered(mouseX, mouseY, x + width - 75.0f + 2.0f, buttonY, 66.0, 14.0)) {
            return true;
        }
        // Зона текста названия
        if (GuiMath.isHovered(mouseX, mouseY, x + 9.0f, y + 6.0f, width - 75.0f - 9.0f, height - 12.0f)) {
            return true;
        }
        // Открытый dropdown
        return open && isDropdownHovered(mouseX, mouseY);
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
     * <p>Если dropdown закрыт или анимация завершена — no-op.</p>
     *
     * @param context DrawContext
     * @param mouseX  X-координата мыши
     * @param mouseY  Y-координата мыши
     */
    public void renderDropdownDeferred(DrawContext context, int mouseX, int mouseY) {
        if (!alphaAnimation.isFinished(Direction.BACKWARDS)) {
            renderDropdown(context, mouseX, mouseY);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает массив round значений для элемента dropdown.
     *
     * <p>1:1 с оригиналом {@code SelectedButton.getRound(list, text)}:</p>
     * <ul>
     *   <li>1 элемент → все углы = 4.0f</li>
     *   <li>Первый → верхние углы = 4.0f, нижние = 0.0f</li>
     *   <li>Последний → нижние углы = 4.0f, верхние = 0.0f</li>
     *   <li>Средний → все углы = 0.0f</li>
     * </ul>
     *
     * <p>Порядок: [topRight, bottomRight, topLeft, bottomLeft] —
     * как в Vector4f оригинала и ShapeRenderer рекода.</p>
     *
     * @param totalItems общее количество элементов
     * @param index      индекс текущего элемента
     * @return массив [4] с round значениями
     */
    private static float[] getRound(int totalItems, int index) {
        if (totalItems == 1) {
            return new float[]{4.0f, 4.0f, 4.0f, 4.0f}; // все углы
        } else if (index == 0) {
            return new float[]{4.0f, 0.0f, 4.0f, 0.0f}; // верхние
        } else if (index == totalItems - 1) {
            return new float[]{0.0f, 4.0f, 0.0f, 4.0f}; // нижние
        } else {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f}; // без скругления
        }
    }
}
