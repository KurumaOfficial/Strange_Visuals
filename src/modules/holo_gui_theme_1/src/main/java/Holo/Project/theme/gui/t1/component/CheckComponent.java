/**
 * Визуальный чекбокс (CheckComponent).
 *
 * <p>1:1 порт из оригинала {@code padej.holo.implement.menu.components.implement.other.CheckComponent}.</p>
 *
 * <p>Отображает квадрат 8x8 с анимацией alpha/scale и текстурой check.png.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Компонент-чекбокс для включения/выключения.
 *
 * <p>Оригинальные параметры:</p>
 * <ul>
 *   <li>Размер: 8x8</li>
 *   <li>Round: 1.5F</li>
 *   <li>Thickness: 2.0F</li>
 *   <li>Softness: 0.5F</li>
 *   <li>Анимация alpha: 300ms decelerate, value 255</li>
 *   <li>Анимация stencil (scale): 200ms decelerate, value 8.0</li>
 *   <li>Текстура: textures/check.png (4x4 внутри чекбокса)</li>
 * </ul>
 */
public final class CheckComponent extends BaseComponent {

    /** Размер чекбокса (1:1 с оригиналом) */
    private static final float SIZE = 8.0f;

    /** Размер иконки check (1:1) */
    private static final float ICON_SIZE = 4.0f;

    /** Offset иконки внутри чекбокса (1:1) */
    private static final float ICON_OFFSET = 2.0f;

    private boolean state;

    @Nullable
    private Runnable runnable;

    /** Анимация прозрачности: 300ms, target 255 (1:1) */
    private final Animation alphaAnimation = Animations.decelerate(300, 255.0);

    /** Анимация масштаба check-иконки: 200ms, target 8.0 (1:1) */
    private final Animation stencilAnimation = Animations.decelerate(200, 8.0);

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        alphaAnimation.setDirection(state ? Direction.FORWARDS : Direction.BACKWARDS);
        stencilAnimation.setDirection(state ? Direction.FORWARDS : Direction.BACKWARDS);

        // Цвета (1:1 с оригиналом)
        int stateColor = state ? GuiColors.CLIENT_COLOR : GuiColors.GUI_RECT_COLOR;
        int outlineStateColor = state ? GuiColors.CLIENT_COLOR : GuiColors.OUTLINE_COLOR;
        int opacity = (int) alphaAnimation.getOutput();

        // Фон чекбокса с outline (1:1: round 1.5, thickness 2.0, softness 0.5)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, SIZE, SIZE,
            1.5f,  // round
            2.0f,  // thickness
            0.5f,  // softness
            GuiMath.applyOpacity(stateColor, opacity),
            outlineStateColor
        );

        // Check-иконка с масштабированием (1:1)
        float scale = (float) (stencilAnimation.getOutput() / 8.0);
        float centerX = x + SIZE / 2.0f;
        float centerY = y + SIZE / 2.0f;

        context.getMatrices().push();
        context.getMatrices().translate(centerX, centerY, 0.0f);
        context.getMatrices().scale(scale, scale, 1.0f);
        context.getMatrices().translate(-centerX, -centerY, 0.0f);

        context.drawTexture(
            RenderLayer::getGuiTextured,
            GuiTextures.CHECK,
            (int) (x + ICON_OFFSET),
            (int) (y + ICON_OFFSET),
            0.0f, 0.0f,
            (int) ICON_SIZE, (int) ICON_SIZE,
            (int) ICON_SIZE, (int) ICON_SIZE
        );

        context.getMatrices().pop();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (GuiMath.isHovered(mouseX, mouseY, x, y, SIZE, SIZE) && button == 0) {
            GuiSounds.playToggle(state);
            if (runnable != null) {
                runnable.run();
            }
            return true;
        }
        return false;
    }

    /**
     * Устанавливает состояние чекбокса.
     *
     * @param state новое состояние
     * @return this для fluent API
     */
    @NotNull
    public CheckComponent setState(boolean state) {
        this.state = state;
        return this;
    }

    /**
     * Устанавливает callback при клике.
     *
     * @param runnable действие при клике
     * @return this для fluent API
     */
    @NotNull
    public CheckComponent setRunnable(@Nullable Runnable runnable) {
        this.runnable = runnable;
        return this;
    }

    /**
     * Текущее состояние.
     */
    public boolean getState() {
        return state;
    }
}
