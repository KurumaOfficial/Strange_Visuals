package Holo.Project.theme.gui.t1.window.component;

import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Компонент выбора прозрачности (Alpha) - горизонтальный градиент.
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.component.AlphaComponent
 *
 * Оригинальные константы:
 * - X: this.x + 6.0F
 * - Y: this.y + 83.5F
 * - Width: 138.0F
 * - Height: 4.0F
 * - Thumb: 4x4, round = H/2 = 2.0F, thickness = 3.0F
 * - Текстура: "textures/color_picker/alpha.png" (checker pattern)
 * - Gradient: от прозрачного (Integer.MIN_VALUE) к непрозрачному (setting.getColorWithAlpha())
 */
public final class AlphaComponent extends AbstractComponent {

    // Константы (1:1 с оригиналом)
    private static final float OFFSET_X = 6.0f;
    private static final float OFFSET_Y = 83.5f;
    private static final float WIDTH = 138.0f;
    private static final float HEIGHT = 4.0f;
    private static final float GRADIENT_Y_OFFSET = -0.2f;
    private static final float GRADIENT_WIDTH_EXTRA = 0.5f;
    private static final float GRADIENT_ROUND = 1.5f;
    private static final float THUMB_SIZE = 4.0f;
    private static final float THUMB_ROUND = THUMB_SIZE / 2.0f;
    private static final float THUMB_THICKNESS = 3.0f;
    private static final float THUMB_SOFTNESS = 0.0f;  // 1:1 с оригиналом

    /** Shared alpha checker texture from holo_core pillar. */
    private static final Identifier ALPHA_TEXTURE = Identifier.of("holo_core", "textures/gui/color_picker/alpha.png");

    private final Supplier<Float> alphaGetter;
    private final Consumer<Float> alphaSetter;
    private final Supplier<Integer> colorWithAlphaGetter;  // Для градиента

    private boolean alphaDragging = false;

    private float sliderX;
    private float sliderY;

    public AlphaComponent(
        Supplier<Float> alphaGetter,
        Consumer<Float> alphaSetter,
        Supplier<Integer> colorWithAlphaGetter
    ) {
        this.alphaGetter = alphaGetter;
        this.alphaSetter = alphaSetter;
        this.colorWithAlphaGetter = colorWithAlphaGetter;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.sliderX = this.x + OFFSET_X;
        this.sliderY = this.y + OFFSET_Y;

        float alpha = alphaGetter.get();
        int colorWithAlpha = colorWithAlphaGetter.get();

        // Рисуем текстуру alpha.png (checker pattern)
        // Оригинал: image().setTexture("textures/color_picker/alpha.png").render(ShapeProperties.create(matrix, this.X, this.Y, this.W, this.H).build())
        context.drawTexture(
            net.minecraft.client.render.RenderLayer::getGuiTextured,
            ALPHA_TEXTURE,
            (int) sliderX, (int) sliderY,
            0.0f, 0.0f,  // u, v (float)
            (int) WIDTH, (int) HEIGHT,
            (int) WIDTH, (int) HEIGHT
        );
        // Flush перед ShapeRenderer: текстура checker должна быть под градиентом и ползунком.
        context.draw();

        // Градиент прозрачности (от прозрачного к непрозрачному)
        // Оригинал: color(Integer.MIN_VALUE, 134217728, colorWithAlpha, colorWithAlpha)
        // Integer.MIN_VALUE = 0x80000000 (полупрозрачный черный)
        // 134217728 = 0x08000000 (почти прозрачный черный)

        ShapeRenderer.drawGradientRect(
            context.getMatrices(),
            sliderX, sliderY + GRADIENT_Y_OFFSET,
            WIDTH + GRADIENT_WIDTH_EXTRA, HEIGHT,
            GRADIENT_ROUND,
            Integer.MIN_VALUE,  // Top Left: 0x80000000
            0x08000000,         // Bottom Left: 134217728
            colorWithAlpha,     // Top Right: цвет с alpha
            colorWithAlpha      // Bottom Right: цвет с alpha
        );

        // Thumb (курсор)
        float clampedX = MathHelper.clamp(sliderX + WIDTH * alpha, sliderX, sliderX + WIDTH - THUMB_SIZE);

        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            clampedX, sliderY,
            THUMB_SIZE, THUMB_SIZE,
            THUMB_ROUND,
            0xFFFFFFFF  // Белый цвет
        );

        // Outline thumb
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            clampedX, sliderY,
            THUMB_SIZE, THUMB_SIZE,
            THUMB_ROUND,
            THUMB_THICKNESS,
            THUMB_SOFTNESS,
            0xFFFFFFFF,  // Белый fill
            0xFFFFFFFF   // Белый outline
        );

        // Обновление значения при перетаскивании
        if (alphaDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            alphaSetter.accept(min);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.alphaDragging = button == 0 &&
            GuiMath.isHovered(mouseX, mouseY, sliderX, sliderY, WIDTH, HEIGHT);

        if (alphaDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            alphaSetter.accept(min);
        }

        return alphaDragging;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.alphaDragging = false;
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (alphaDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            alphaSetter.accept(min);
            return true;
        }
        return false;
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        return GuiMath.isHovered(mouseX, mouseY, sliderX, sliderY, WIDTH, HEIGHT);
    }
}

