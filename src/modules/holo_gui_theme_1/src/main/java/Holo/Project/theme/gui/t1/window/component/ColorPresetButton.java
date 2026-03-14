package Holo.Project.theme.gui.t1.window.component;

import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;

import java.util.function.Consumer;

/**
 * Кнопка цветового пресета.
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.ColorPresetButton
 *
 * Оригинальные константы:
 * - Размер: 8x8
 * - Round: 2.0F
 */
public final class ColorPresetButton extends AbstractComponent {

    private static final float SIZE = 8.0f;
    private static final float ROUND = 2.0f;

    private final Consumer<Integer> colorSetter;
    private final int color;

    public ColorPresetButton(Consumer<Integer> colorSetter, int color) {
        this.colorSetter = colorSetter;
        this.color = color;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            this.x, this.y,
            SIZE, SIZE,
            ROUND,
            color
        );
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (GuiMath.isHovered(mouseX, mouseY, this.x, this.y, SIZE, SIZE) && button == 0) {
            colorSetter.accept(color);
            return true;
        }

        return false;
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        return GuiMath.isHovered(mouseX, mouseY, this.x, this.y, SIZE, SIZE);
    }
}

