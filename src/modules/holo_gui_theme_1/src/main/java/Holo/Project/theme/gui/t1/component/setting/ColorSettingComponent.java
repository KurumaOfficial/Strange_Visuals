/**
 * Компонент цвета для ColorSetting.
 *
 * <p>Визуал:</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Цветной круг 7x7 справа</li>
 *   <li>При клике открывает ColorWindow</li>
 *   <li>Outline меняется при hover</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.theme.gui.t1.window.ColorWindow;
import Holo.Project.theme.gui.t1.window.WindowManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

/**
 * Компонент настройки типа Color.
 */
public final class ColorSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы
    // ═══════════════════════════════════════════════════════════════

    /** Размер цветного круга */
    private static final float COLOR_CIRCLE_SIZE = 7.0f;

    /** Скругление круга */
    private static final float COLOR_CIRCLE_ROUND = 3.5f;

    /** Отступ справа */
    private static final float COLOR_RIGHT_MARGIN = 15.5f;

    /** Ширина под wrap (оригинал: width - 29.0F - textOffset) */
    private static final float WRAP_RIGHT_MARGIN = 29.0f;

    /** Размер шрифта (оригинал: Fonts.getSize(14, INTER_BOLD)) */
    private static final int NAME_FONT_SIZE = 14;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Текущий цвет (ARGB) */
    private int currentColor;

    /** Функция получения цвета */
    private final ColorGetter colorGetter;

    /** Функция установки цвета */
    private final ColorSetter colorSetter;

    /** Функция получения пресетов */
    private final Supplier<int[]> presetsGetter;

    // ═══════════════════════════════════════════════════════════════
    // Функциональные интерфейсы
    // ═══════════════════════════════════════════════════════════════

    @FunctionalInterface
    public interface ColorGetter {
        int getColor();
    }

    @FunctionalInterface
    public interface ColorSetter {
        void setColor(int color);
    }

    // ═══════════════════════════════════════════════════════════════
    // Конструкторы
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент цвета.
     *
     * @param setting     настройка
     * @param colorGetter функция получения цвета
     * @param colorSetter функция установки цвета
     * @param presetsGetter функция получения пресетов
     */
    private ColorSettingComponent(
        @NotNull ColorSetting setting,
        @NotNull ColorGetter colorGetter,
        @NotNull ColorSetter colorSetter,
        @NotNull Supplier<int[]> presetsGetter
    ) {
        super(setting);
        this.colorGetter = colorGetter;
        this.colorSetter = colorSetter;
        this.presetsGetter = presetsGetter;
        this.currentColor = colorGetter.getColor();
    }

    /**
     * Создаёт компонент цвета, связанный с ColorSetting.
     *
     * @param setting настройка
     */
    public ColorSettingComponent(@NotNull ColorSetting setting) {
        this(setting, setting::value, setting::setValue, setting::presets);
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        // 1:1 с оригиналом: isModified/textOffset ДО проверки видимости
        boolean isModified = setting.isModified();
        float textOffset = isModified ? ResetIconComponent.TEXT_OFFSET : 0.0f;

        if (!setting.isVisible()) {
            return;
        }

        // 1:1 оригинал ColorComponent: StringUtil.wrap(name, (int)(width - 29.0F - textOffset), 14)
        String wrapped = StringUtil.wrap(((ColorSetting) setting).displayName(), (int) (width - WRAP_RIGHT_MARGIN - textOffset), NAME_FONT_SIZE);
        float wrappedHeight = Fonts.getSize(NAME_FONT_SIZE).getStringHeight(wrapped);
        // 1:1 оригинал: height = (int)(18.0F + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F))
        height = (int) (DEFAULT_HEIGHT + Math.max(0.0f, (wrappedHeight - 14.0f) / 2.0f));

        FontRenderer nameFont = Fonts.getSize(NAME_FONT_SIZE, Fonts.Type.INTER_BOLD);

        // Обновляем текущий цвет
        currentColor = colorGetter.getColor();

        // Рендерим иконку сброса (1:1 с оригиналом)
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified)
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева)
        // 1:1 оригинал: Fonts.getSize(14, INTER_BOLD).drawString(matrix, wrapped, textX, y + 9.0F, textColor)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        nameFont.drawString(context.getMatrices(), wrapped, textX, textY, textColor);

        // Рендерим цветной круг
        // Позиция 1:1 как в оригинале: this.x + this.width - 15.5F, this.y + this.height / 2.0F - 3.5F
        float circleX = x + width - COLOR_RIGHT_MARGIN;
        float circleY = y + height / 2.0f - 3.5f;

        renderColorCircle(context, circleX, circleY, mouseX, mouseY);
    }

    /**
     * Рендерит цветной круг с outline.
     * Использует ShapeRenderer для скруглённых углов (круг).
     *
     * Оригинал: нет hover эффекта, outline всегда OUTLINE_COLOR.
     */
    private void renderColorCircle(DrawContext context, float circleX, float circleY, int mouseX, int mouseY) {
        // Оригинал: заливка БЕЗ alpha модификации (setting.getColor() as-is)
        // Рисуем заполненный круг (round=3.5 для 7x7 = идеальный круг)
        ShapeRenderer.drawRoundedRect(
                context.getMatrices(),
                circleX, circleY,
                COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE,
                COLOR_CIRCLE_ROUND,
                currentColor
        );

        // Outline (thickness=2, softness=1 как в оригинале)
        int outlineColor = GuiColors.multAlpha(GuiColors.OUTLINE_COLOR, currentAlpha);

        ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                circleX, circleY,
                COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE,
                COLOR_CIRCLE_ROUND,
                2.0f,  // thickness
                1.0f,  // softness
                0,     // fillColor - прозрачный
                outlineColor
        );
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет наведение мыши на компонент.
     * 1:1 из оригинала ColorComponent.isHover():
     * - Круг: x+width-15.5, y+h/2-3.5, 7x7
     * - Текст: x+9, y+6, width-24.5, height-12
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        // 1:1 оригинал: hover по кругу
        if (isColorCircleHovered(mouseX, mouseY)) {
            return true;
        }
        // 1:1 оригинал: MathUtil.isHovered(mouseX, mouseY, x + 9.0F, y + 6.0F, width - 24.5F, height - 12.0F)
        return GuiMath.isHovered(mouseX, mouseY,
                x + PADDING_LEFT, y + 6.0f,
                width - 24.5f, height - 12.0f);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible()) {
            return false;
        }

        // Клик по иконке сброса
        if (button == 0 && resetIcon.isHovered(mouseX, mouseY)) {
            setting.reset();
            return true;
        }

        // Клик по цветному кругу - открываем ColorWindow
        if (button == 0 && isColorCircleHovered(mouseX, mouseY)) {
            openColorWindow((int) mouseX, (int) mouseY);
            return true;
        }

        return false;
    }

    /**
     * Открывает или закрывает окно выбора цвета.
     * Поведение 1:1 как в оригинале: если окно уже открыто — закрываем, иначе открываем.
     */
    private void openColorWindow(int mouseX, int mouseY) {
        WindowManager manager = WindowManager.getInstance();

        // Ищем существующее ColorWindow
        ColorWindow existingWindow = manager.findWindow(ColorWindow.class);

        if (existingWindow != null) {
            // Закрываем существующее окно
            GuiSounds.closeGui(1.0f, 1.5f);
            manager.close(existingWindow);
        } else {
            // Открываем новое окно
            GuiSounds.openGui(1.0f, 1.5f);

            int windowWidth = ColorWindow.DEFAULT_WIDTH;
            int windowHeight = ColorWindow.DEFAULT_HEIGHT;

            // Позиция как в оригинале: mouseX + 10, mouseY + 10
            int windowX = mouseX + 10;
            int windowY = mouseY + 10;

            // Clamp к границам экрана
            MinecraftClient mc = MinecraftClient.getInstance();
            int screenWidth = mc.getWindow().getScaledWidth();
            int screenHeight = mc.getWindow().getScaledHeight();
            windowX = Math.max(0, Math.min(windowX, screenWidth - windowWidth));
            windowY = Math.max(0, Math.min(windowY, screenHeight - windowHeight));

            // Создаём окно с getter/setter + presets
            ColorWindow colorWindow = new ColorWindow(
                this::getColor,
                this::setColor,
                presetsGetter
            );
            // 1:1 оригинал: .position(x, y).size(150, 165).draggable(true)
            colorWindow.position(windowX, windowY)
                       .size(windowWidth, windowHeight)
                       .draggable(true);

            manager.add(colorWindow);
        }
    }

    /**
     * Проверяет, наведена ли мышь на цветной круг.
     * Позиция 1:1 как в оригинале.
     */
    private boolean isColorCircleHovered(double mouseX, double mouseY) {
        float circleX = x + width - COLOR_RIGHT_MARGIN;
        float circleY = y + height / 2.0f - 3.5f;
        return GuiMath.isHovered(mouseX, mouseY, circleX, circleY, COLOR_CIRCLE_SIZE, COLOR_CIRCLE_SIZE);
    }

    // ═══════════════════════════════════════════════════════════════
    // API для WindowManager
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает текущий цвет.
     */
    public int getColor() {
        return currentColor;
    }

    /**
     * Устанавливает цвет.
     */
    public void setColor(int color) {
        colorSetter.setColor(color);
        currentColor = color;
    }
}
