/**
 * Кнопка Home — 1:1 порт оригинала.
 *
 * <p>Функционал:
 * <ul>
 *   <li>Hover-масштабирование (1.0→1.15) через DecelerateAnimation 200ms</li>
 *   <li>Плавная select-анимация (цвет outline/icon: OUTLINE→CLIENT_COLOR)</li>
 *   <li>Скруглённый прямоугольник (ShapeRenderer: round=3, thickness=2, softness=1)</li>
 *   <li>Иконка home с цветовым тинтом (DESCRIPTION→CLIENT_COLOR)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.model.GuiCategory;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.gui.DrawContext;

public final class HomeComponent extends BaseComponent {

    // ── Константы 1:1 из оригинала ──
    private static final float COMPONENT_WIDTH  = 17.0f;
    private static final float COMPONENT_HEIGHT = 17.0f;
    private static final float ICON_SIZE        = 7.0f;

    // ── Зависимости ──
    private final CategoryController categoryController;

    // ── Анимации (1:1 оригинал: DecelerateAnimation 200ms) ──
    // Оригинал: hover scale = DecelerateAnimation 200ms, select = DecelerateAnimation 200ms (13.4)
    private Animation hoverAnimation;   // lazy: Animations.decelerate(200)
    private Animation selectAnimation;  // lazy: Animations.decelerate(200)

    public HomeComponent(CategoryController categoryController) {
        this.categoryController = categoryController;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        boolean isHomeSelected = categoryController.currentCategory() == GuiCategory.HOME;
        boolean isHovered = GuiMath.isHovered(mouseX, mouseY, x, y, COMPONENT_WIDTH, COMPONENT_HEIGHT);

        // Ленивая инициализация анимаций (безопасно: render вызывается после инициализации core)
        if (hoverAnimation  == null) hoverAnimation  = Animations.decelerate(200);
        if (selectAnimation == null) selectAnimation = Animations.decelerate(200);

        // Обновление анимаций (1:1 оригинал: DecelerateAnimation 200ms, 13.4)
        hoverAnimation.setDirection(isHovered
            ? Direction.FORWARDS
            : Direction.BACKWARDS);
        selectAnimation.setDirection(isHomeSelected
            ? Direction.FORWARDS
            : Direction.BACKWARDS);

        // 1:1 оригинал: hoverScale = 1.0 + hoverAnimation.getOutput() (max +15%)
        float hoverScale     = 1.0f + hoverAnimation.getOutputFloat() * 0.15f;
        float selectProgress = selectAnimation.getOutputFloat();

        // Цвета (1:1 оригинал: overCol(outline, clientColor, selectProgress))
        int outlineColor = GuiColors.lerp(GuiColors.OUTLINE_COLOR, GuiColors.CLIENT_COLOR, selectProgress);
        int iconColor    = GuiColors.lerp(GuiColors.DESCRIPTION_COLOR, GuiColors.CLIENT_COLOR, selectProgress);

        // Scale от центра (1:1 оригинал: MathUtil.scale(matrix, centerX, centerY, hoverScale, ...))
        float centerX = x + COMPONENT_WIDTH  / 2.0f;
        float centerY = y + COMPONENT_HEIGHT / 2.0f;
        context.getMatrices().push();
        context.getMatrices().translate(centerX, centerY, 0.0f);
        context.getMatrices().scale(hoverScale, hoverScale, 1.0f);
        context.getMatrices().translate(-centerX, -centerY, 0.0f);

        // Фон: скруглённый прямоугольник с outline (1:1 оригинал: round=3, thickness=2, softness=1)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, COMPONENT_WIDTH, COMPONENT_HEIGHT,
            3.0f, 2.0f, 1.0f,
            GuiColors.getGuiRectColor(0.5f),
            outlineColor
        );

        // Иконка home (1:1 оригинал: image().setTexture("textures/home.png").color(iconColor))
        float iconX = x + (COMPONENT_WIDTH  - ICON_SIZE) / 2.0f;
        float iconY = y + (COMPONENT_HEIGHT - ICON_SIZE) / 2.0f;
        // 1:1 оригинал: image().color(iconColor) — тинт DESCRIPTION→CLIENT_COLOR при select
        GuiTextures.drawTintedTexture(
            context,
            GuiTextures.HOME,
            (int) iconX, (int) iconY,
            (int) ICON_SIZE, (int) ICON_SIZE,
            iconColor
        );

        context.getMatrices().pop();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && GuiMath.isHovered(mouseX, mouseY, x, y, COMPONENT_WIDTH, COMPONENT_HEIGHT)) {
            // 1:1 оригинал: звук только при смене категории (UserComponent/CategoryContainerComponent — тот же паттерн)
            if (categoryController.currentCategory() != GuiCategory.HOME) {
                GuiSounds.changeCategory();
            }
            categoryController.setCategory(GuiCategory.HOME);
            return true;
        }
        return false;
    }
}
