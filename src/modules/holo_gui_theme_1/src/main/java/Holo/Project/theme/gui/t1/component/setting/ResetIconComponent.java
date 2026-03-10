/**
 * Компонент иконки сброса настройки к дефолтному значению.
 *
 * <p>Показывается когда настройка изменена (isModified).
 * При клике сбрасывает настройку к дефолтному значению.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/**
 * Иконка сброса настройки.
 */
public final class ResetIconComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 с оригиналом ResetIconComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Размер иконки (оригинал: 8.0f) */
    private static final float ICON_SIZE = 8.0f;

    /** Отступ текста когда иконка показана (оригинал: 10.0f) */
    public static final float TEXT_OFFSET = 10.0f;

    /** Отступ иконки слева (оригинал: 8.0f) */
    private static final float ICON_OFFSET_X = 8.0f;

    /** Отступ иконки сверху (оригинал: 6.5f) */
    private static final float ICON_OFFSET_Y = 6.5f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private float x;
    private float y;
    private float alpha = 1.0f;
    private boolean modified = false;

    /** Анимация появления */
    private final Animation showAnimation = Animations.decelerate(200, 1.0);

    /** Анимация hover */
    private final Animation hoverAnimation = Animations.decelerate(150, 1.0);

    private boolean hovered = false;

    // ═══════════════════════════════════════════════════════════════
    // Fluent API
    // ═══════════════════════════════════════════════════════════════

    /**
     * Устанавливает позицию.
     *
     * @param x X координата контейнера
     * @param y Y координата контейнера
     * @return this
     */
    public ResetIconComponent position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    /**
     * Устанавливает прозрачность.
     *
     * @param alpha значение 0.0 - 1.0
     * @return this
     */
    public ResetIconComponent alpha(float alpha) {
        this.alpha = alpha;
        return this;
    }

    /**
     * Устанавливает состояние modified.
     *
     * @param modified true если настройка изменена
     * @return this
     */
    public ResetIconComponent modified(boolean modified) {
        this.modified = modified;
        return this;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рендерит иконку сброса.
     *
     * @param context контекст рисования
     * @param mouseX  позиция мыши X
     * @param mouseY  позиция мыши Y
     */
    public void render(DrawContext context, int mouseX, int mouseY) {
        // Обновляем анимации
        showAnimation.setDirection(modified ? Direction.FORWARDS : Direction.BACKWARDS);
        hovered = isHovered(mouseX, mouseY);
        hoverAnimation.setDirection(hovered ? Direction.FORWARDS : Direction.BACKWARDS);

        float showProgress = showAnimation.getOutputFloat();
        if (showProgress <= 0.01f) {
            return; // Не рендерим если скрыто
        }

        float hoverProgress = hoverAnimation.getOutputFloat();

        MatrixStack matrices = context.getMatrices();
        float iconX = x + ICON_OFFSET_X;
        float iconY = y + ICON_OFFSET_Y; // Используем константу из оригинала

        // Применяем масштаб для анимации появления
        matrices.push();
        float centerX = iconX + ICON_SIZE / 2.0f;
        float centerY = iconY + ICON_SIZE / 2.0f;
        matrices.translate(centerX, centerY, 0);
        matrices.scale(showProgress, showProgress, 1.0f);
        matrices.translate(-centerX, -centerY, 0);

        // Вычисляем цвет (hover делает ярче)
        int baseColor = GuiColors.TEXT_COLOR;
        int hoverColor = GuiColors.CLIENT_COLOR;
        int finalColor = GuiColors.lerpColor(baseColor, hoverColor, hoverProgress);
        finalColor = GuiColors.withAlpha(finalColor, alpha * showProgress);

        // Рисуем текстуру reset.png (1:1 с оригиналом)
        // Оригинал: image().setTexture("textures/reset.png").render(ShapeProperties.create(matrix, this.x, this.y, 8.0, 8.0).color(iconColor).build())
        // Применяем цвет через setShaderColor
        float r = ((finalColor >> 16) & 0xFF) / 255.0f;
        float g = ((finalColor >> 8) & 0xFF) / 255.0f;
        float b = (finalColor & 0xFF) / 255.0f;
        float a = ((finalColor >> 24) & 0xFF) / 255.0f;

        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(r, g, b, a);
        context.drawTexture(
            net.minecraft.client.render.RenderLayer::getGuiTextured,
            GuiTextures.RESET,
            (int) iconX, (int) iconY,
            0.0f, 0.0f,  // u, v (float)
            (int) ICON_SIZE, (int) ICON_SIZE,  // width, height
            (int) ICON_SIZE, (int) ICON_SIZE   // textureWidth, textureHeight
        );
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);

        matrices.pop();
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет, наведена ли мышь на иконку.
     *
     * @param mouseX позиция мыши X
     * @param mouseY позиция мыши Y
     * @return true если мышь над иконкой
     */
    public boolean isHovered(double mouseX, double mouseY) {
        if (!modified) return false;
        float iconX = x + ICON_OFFSET_X;
        float iconY = y + ICON_OFFSET_Y;
        return GuiMath.isHovered(mouseX, mouseY, iconX, iconY, ICON_SIZE, ICON_SIZE);
    }
}
