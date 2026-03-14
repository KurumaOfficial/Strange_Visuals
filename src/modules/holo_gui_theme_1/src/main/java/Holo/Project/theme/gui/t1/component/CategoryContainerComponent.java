/**
 * Контейнер категорий (иконки на левой панели) — 1:1 порт оригинала.
 *
 * <p>Функционал (1:1 оригинал CategoryComponent.drawCategoryTab + sidebar):
 * <ul>
 *   <li>Иконки категорий (текстуры 11×11 из ресурсов GUI Theme 1)</li>
 *   <li>Hover-масштабирование (1.0→1.15) per-category через DecelerateAnimation 200ms</li>
 *   <li>Select-анимация (плавная интерполяция description→clientColor)</li>
 *   <li>Скруглённый selection rectangle (ShapeRenderer, smoothLerp для позиции)</li>
 *   <li>Звук при смене категории</li>
 *   <li>Icon color tinting (1:1: description→clientColor per-category via selectAnimations)</li>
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
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CategoryContainerComponent extends BaseComponent {

    // ── Константы 1:1 из оригинала ──
    private static final float ICON_SIZE     = 11.0f;
    private static final float ICON_PADDING  = 6.0f;
    private static final float OUTLINE_SIZE  = ICON_SIZE + ICON_PADDING * 2.0f; // 23×23
    private static final float CATEGORY_SPACING = ICON_SIZE + 14.0f; // 25px between category tops

    // ── Зависимости ──
    private final CategoryController categoryController;
    private final List<GuiCategory> categories;

    // ── Per-category hover анимации (1:1 оригинал: DecelerateAnimation 200ms, таблица 13.4) ──
    private final Map<GuiCategory, Animation> hoverAnimations = new HashMap<>();
    // ═ Per-category select анимации (1:1 оригинал: DecelerateAnimation 200ms, таблица 13.4) ═
    // Определяет iconColor: description→clientColor при выборе категории
    private final Map<GuiCategory, Animation> selectAnimations = new HashMap<>();
    // ── Выделение активной категории ──
    private float selectionX = 0.0f;
    private float selectionY = 0.0f;
    private GuiCategory previousCategory = null;
    private final Animation selectionColorAnimation = Animations.decelerate(300, 1.0);

    public CategoryContainerComponent(CategoryController categoryController, List<GuiCategory> categories) {
        this.categoryController = categoryController;
        this.categories = categories;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        float offsetY = 0.0f;
        GuiCategory currentCategory = categoryController.currentCategory();

        float targetX = 0.0f;
        float targetY = 0.0f;
        boolean foundTarget = false;

        for (GuiCategory category : categories) {
            if (category.isSpecial()) {
                continue;
            }

            // ── Координаты иконки (1:1 из оригинала drawCategoryTab) ──
            float iconX = x + 11.0f;
            float iconY = y + 49.0f + offsetY;

            // Outine box coordinates (для hover проверки)
            float outlineX = iconX - ICON_PADDING;
            float outlineY = iconY - ICON_PADDING;

            boolean isSelected = currentCategory == category;
            boolean isHovered = GuiMath.isHovered(mouseX, mouseY, outlineX, outlineY, OUTLINE_SIZE, OUTLINE_SIZE);

            // ── Per-category hover animation (1:1 оригинал: DecelerateAnimation 200ms, +15%) ──
            Animation hoverAnim = hoverAnimations.computeIfAbsent(category, k -> Animations.decelerate(200));
            hoverAnim.setDirection(isHovered
                ? Direction.FORWARDS
                : Direction.BACKWARDS);
            float hoverScale = 1.0f + hoverAnim.getOutputFloat() * 0.15f;

            // ── Scale от центра (1:1 оригинал: MathUtil.scale) ──
            float centerX = iconX + ICON_SIZE / 2.0f;
            float centerY = iconY + ICON_SIZE / 2.0f;
            context.getMatrices().push();
            context.getMatrices().translate(centerX, centerY, 0.0f);
            context.getMatrices().scale(hoverScale, hoverScale, 1.0f);
            context.getMatrices().translate(-centerX, -centerY, 0.0f);

            // ══ Per-category select animation (1:1 оригинал: icon color description→clientColor) ══
            Animation selectAnim = selectAnimations.computeIfAbsent(category, k -> Animations.decelerate(200));
            selectAnim.setDirection(isSelected
                ? Direction.FORWARDS
                : Direction.BACKWARDS);
            int iconColor = GuiColors.lerp(GuiColors.DESCRIPTION_COLOR, GuiColors.CLIENT_COLOR, selectAnim.getOutputFloat());

            // ══ Иконка категории (1:1 оригинал: image().color(iconColor)) ══
            Identifier icon = GuiTextures.categoryIcon(category.id());
            if (icon != null) {
                // 1:1: цвет иконки плавно меняется description→clientColor при выборе категории
                GuiTextures.drawTintedTexture(
                    context,
                    icon,
                    (int) iconX, (int) iconY,
                    (int) ICON_SIZE, (int) ICON_SIZE,
                    iconColor
                );
            }

            context.getMatrices().pop();

            if (isSelected) {
                targetX = iconX;
                targetY = iconY;
                foundTarget = true;
            }

            offsetY += CATEGORY_SPACING;
        }

        // ── Анимация выделения активной категории (скруглённый rect 17×17) ──
        if (foundTarget) {
            if (previousCategory != currentCategory) {
                selectionColorAnimation.setDirection(Direction.FORWARDS);
                selectionColorAnimation.reset();
                previousCategory = currentCategory;

                // На первой установке синхронизируем позицию сразу
                if (selectionX == 0.0f && selectionY == 0.0f) {
                    selectionX = targetX;
                    selectionY = targetY;
                }
            }

            // 1:1 оригинал: плавная интерполяция позиции выделения
            selectionX = (float) GuiMath.smoothLerp(selectionX, targetX, 0.35f);
            selectionY = (float) GuiMath.smoothLerp(selectionY, targetY, 0.35f);

            float squareSize = 17.0f;
            float squareX = selectionX + (ICON_SIZE - squareSize) / 2.0f;
            float squareY = selectionY + (ICON_SIZE - squareSize) / 2.0f;
            float colorProgress = (float) selectionColorAnimation.getOutput();
            int outlineColor = GuiColors.lerp(GuiColors.OUTLINE_COLOR, GuiColors.CLIENT_COLOR, colorProgress);

            ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                squareX, squareY, squareSize, squareSize,
                3.0f, 2.0f, 1.0f,
                GuiColors.getGuiRectColor(0.5f),
                outlineColor
            );
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }

        float offsetY = 0.0f;
        for (GuiCategory category : categories) {
            if (category.isSpecial()) {
                continue;
            }

            // 1:1 оригинал: проверяем по outline area (iconX-padding, iconY-padding, outlineSize)
            float iconX = x + 11.0f;
            float iconY = y + 49.0f + offsetY;
            float outlineX = iconX - ICON_PADDING;
            float outlineY = iconY - ICON_PADDING;

            if (GuiMath.isHovered(mouseX, mouseY, outlineX, outlineY, OUTLINE_SIZE, OUTLINE_SIZE)) {
                // 1:1 оригинал: звук только при смене категории
                if (categoryController.currentCategory() != category) {
                    GuiSounds.changeCategory();
                }
                categoryController.setCategory(category);
                return true;
            }

            offsetY += CATEGORY_SPACING;
        }
        return false;
    }
}
