/**
 * Компонент чекбокса для BooleanSetting.
 *
 * <p>Визуал:</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Чекбокс 8x8 справа</li>
 *   <li>Анимация галочки (scale + alpha, 200-300ms)</li>
 *   <li>Outline меняет цвет при active</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

/**
 * Компонент настройки типа Boolean (чекбокс).
 */
public final class CheckboxSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала)
    // ═══════════════════════════════════════════════════════════════

    /** Размер чекбокса */
    private static final float CHECKBOX_SIZE = 8.0f;

    /** Скругление углов чекбокса */
    private static final float CHECKBOX_ROUND = 1.5f;

    /** Толщина outline */
    private static final float CHECKBOX_OUTLINE_THICKNESS = 2.0f;

    /** Мягкость краёв */
    private static final float CHECKBOX_SOFTNESS = 0.5f;

    /** Размер текстуры галочки */
    private static final float CHECKMARK_SIZE = 4.0f;

    /** Отступ справа для чекбокса */
    private static final float CHECKBOX_RIGHT_MARGIN = 16.0f;

    /** Ширина под wrap (оригинал: width - 30.0F - textOffset) */
    private static final float WRAP_RIGHT_MARGIN = 30.0f;

    /** Размер шрифта (оригинал: Fonts.getSize(14, INTER_BOLD)) */
    private static final int NAME_FONT_SIZE = 14;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final BooleanSetting booleanSetting;

    /** Анимация alpha чекбокса (300ms) */
    private final Animation alphaAnimation = Animations.decelerate(300, 255.0);

    /** Анимация scale галочки (200ms) */
    private final Animation scaleAnimation = Animations.decelerate(200, CHECKBOX_SIZE);

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент чекбокса.
     *
     * @param setting настройка типа Boolean
     */
    public CheckboxSettingComponent(@NotNull BooleanSetting setting) {
        super(setting);
        this.booleanSetting = setting;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        MatrixStack matrices = context.getMatrices();

        boolean isEnabled = booleanSetting.isEnabled();
        float textOffset = getTextOffset();

        // Обновляем анимации чекбокса
        alphaAnimation.setDirection(isEnabled ? Direction.FORWARDS : Direction.BACKWARDS);
        scaleAnimation.setDirection(isEnabled ? Direction.FORWARDS : Direction.BACKWARDS);

        float alphaValue = alphaAnimation.getOutputFloat();
        float scaleValue = scaleAnimation.getOutputFloat();

        // 1:1 оригинал CheckboxComponent: StringUtil.wrap(name, (int)(width - 30.0F - textOffset), 14)
        String wrapped = StringUtil.wrap(booleanSetting.displayName(), (int) (width - WRAP_RIGHT_MARGIN - textOffset), NAME_FONT_SIZE);
        float wrappedHeight = Fonts.getSize(NAME_FONT_SIZE).getStringHeight(wrapped);
        // 1:1 оригинал: height = (int)(18.0F + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F))
        height = (int) (DEFAULT_HEIGHT + Math.max(0.0f, (wrappedHeight - 14.0f) / 2.0f));

        FontRenderer nameFont = Fonts.getSize(NAME_FONT_SIZE, Fonts.Type.INTER_BOLD);

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки
        // 1:1 оригинал: Fonts.getSize(14, INTER_BOLD).drawString(matrix, wrapped, textX, y + 9.0F, textColor)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        nameFont.drawString(matrices, wrapped, textX, textY, textColor);

        // Рендерим чекбокс
        // Позиция 1:1 как в оригинале: x + width - 16.0F, y + DEFAULT_HEIGHT / 2.0F - 3.5F
        // ВАЖНО: используем DEFAULT_HEIGHT (18), а не динамический height —
        // иначе при многострочном тексте чекбокс уходит вниз.
        float checkboxX = x + width - CHECKBOX_RIGHT_MARGIN;
        // 1:1 оригинал CheckboxComponent: this.y + this.height / 2.0F - 3.5F
        // height уже пересчитан выше (DEFAULT_HEIGHT + wrap-поправка)
        float checkboxY = y + height / 2.0f - 3.5f;

        renderCheckbox(context, matrices, checkboxX, checkboxY, isEnabled, alphaValue, scaleValue);
    }

    /**
     * Рендерит чекбокс с анимацией.
     * Использует ShapeRenderer для скруглённых углов как в оригинале.
     */
    private void renderCheckbox(
            DrawContext context,
            MatrixStack matrices,
            float checkboxX,
            float checkboxY,
            boolean isEnabled,
            float alphaValue,
            float scaleValue
    ) {
        // Вычисляем цвета как в оригинале CheckComponent (ARGB int format)
        int bgColor;
        int outlineColor;
        // currentAlpha — float 0.0-1.0; конвертируем в байт 0-255 для построения ARGB int
        int alpha = (int)(currentAlpha * 255);

        if (isEnabled) {
            // Включено: залитый клиентским цветом с анимированной alpha
            int clientRgb = GuiColors.CLIENT_COLOR & 0x00FFFFFF;
            int animatedAlpha = (int) (alphaValue * alpha / 255);
            bgColor = (animatedAlpha << 24) | clientRgb;
            outlineColor = (alpha << 24) | clientRgb;
        } else {
            // Выключено: прозрачный фон с серым outline
            int rectRgb = GuiColors.GUI_RECT_COLOR & 0x00FFFFFF;
            int outlineRgb = GuiColors.OUTLINE_COLOR & 0x00FFFFFF;
            bgColor = (alpha << 24) | rectRgb;
            outlineColor = (alpha << 24) | outlineRgb;
        }

        // Рендерим скруглённый чекбокс с outline (как в оригинале)
        // Порядок параметров: matrix, x, y, width, height, radius, thickness, softness, fillColor, outlineColor
        ShapeRenderer.drawRoundedRectOutline(
                matrices,
                checkboxX, checkboxY,
                CHECKBOX_SIZE, CHECKBOX_SIZE,
                CHECKBOX_ROUND,
                CHECKBOX_OUTLINE_THICKNESS,
                CHECKBOX_SOFTNESS,
                bgColor,
                outlineColor
        );

        // Рендерим галочку если есть анимация (как в оригинале)
        // Оригинал: всегда рендерит galochку, scale и alpha анимируются
        if (scaleValue > 0.01f) {
            renderCheckmark(context, matrices, checkboxX, checkboxY, scaleValue, alphaValue);
        }
    }

    /**
     * Рендерит галочку внутри чекбокса используя текстуру check.png.
     * Как в оригинале: белая текстура с alpha = opacity анимации.
     */
    private void renderCheckmark(
            DrawContext context,
            MatrixStack matrices,
            float checkboxX,
            float checkboxY,
            float scale,
            float alphaValue
    ) {
        // Масштабируем от центра как в оригинале
        float centerX = checkboxX + CHECKBOX_SIZE / 2.0f;
        float centerY = checkboxY + CHECKBOX_SIZE / 2.0f;
        float normalizedScale = scale / CHECKBOX_SIZE;

        matrices.push();
        matrices.translate(centerX, centerY, 0);
        matrices.scale(normalizedScale, normalizedScale, 1.0f);
        matrices.translate(-centerX, -centerY, 0);

        // Позиция текстуры (центрировано +2, +2 как в оригинале)
        float texX = checkboxX + 2.0f;
        float texY = checkboxY + 2.0f;

        // Применяем alpha к текстуре (как MathUtil.applyOpacity(-1, opacity) в оригинале)
        // -1 = 0xFFFFFFFF = белый, alpha = opacity
        float alpha = alphaValue / 255.0f * currentAlpha;
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);

        // Рендерим текстуру галочки (MC 1.21.4 API)
        context.drawTexture(
                RenderLayer::getGuiTextured,
                GuiTextures.CHECK,
                (int) texX, (int) texY,
                0.0f, 0.0f,
                (int) CHECKMARK_SIZE, (int) CHECKMARK_SIZE,
                (int) CHECKMARK_SIZE, (int) CHECKMARK_SIZE
        );

        // Сбрасываем shader color
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);

        matrices.pop();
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
            booleanSetting.reset();
            return true;
        }

        // Клик по чекбоксу или тексту
        if (button == 0 && isClickArea(mouseX, mouseY)) {
            boolean wasEnabled = booleanSetting.isEnabled();
            booleanSetting.toggle();
            if (wasEnabled) {
                GuiSounds.turnOff();
            } else {
                GuiSounds.turnOn();
            }
            return true;
        }

        return false;
    }

    /**
     * Проверяет наведение мыши на компонент.
     * 1:1 из оригинала CheckboxComponent.isHover():
     * - Чекбокс: x+9, y+7, 7x7 (оригинальные координаты!)
     * - Текст: x+20, y+7.5, width-20, 14
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        // 1:1 оригинал: MathUtil.isHovered(mouseX, mouseY, x + 9.0F, y + 7.0F, 7.0, 7.0)
        if (GuiMath.isHovered(mouseX, mouseY, x + 9.0f, y + 7.0f, 7.0f, 7.0f)) {
            return true;
        }
        // 1:1 оригинал: MathUtil.isHovered(mouseX, mouseY, x + 20.0F, y + 7.5F, width - 20.0F, 14.0)
        return GuiMath.isHovered(mouseX, mouseY, x + 20.0f, y + 7.5f, width - 20.0f, 14.0f);
    }

    /**
     * Проверяет hover для mouseClicked (чекбокс + текст).
     */
    private boolean isClickArea(double mouseX, double mouseY) {
        // Область чекбокса (позиция 1:1 как в оригинале)
        float checkboxX = x + width - CHECKBOX_RIGHT_MARGIN;
        float checkboxY = y + height / 2.0f - 3.5f;
        if (GuiMath.isHovered(mouseX, mouseY, checkboxX, checkboxY, CHECKBOX_SIZE, CHECKBOX_SIZE)) {
            return true;
        }

        // Область текста
        float textX = x + PADDING_LEFT + getTextOffset();
        float textY = y + 7.0f;
        float textWidth = width - PADDING_LEFT - CHECKBOX_RIGHT_MARGIN - getTextOffset();
        return GuiMath.isHovered(mouseX, mouseY, textX, textY, textWidth, 14.0f);
    }
}
