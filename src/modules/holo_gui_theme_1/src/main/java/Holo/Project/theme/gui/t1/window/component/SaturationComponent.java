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
 * Компонент выбора Hue (оттенка) - горизонтальный градиент радуги.
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.component.SaturationComponent
 *
 * Оригинальные константы:
 * - X: this.x + 6.0F
 * - Y: this.y + 73.5F
 * - Width: 138.0F
 * - Height: 4.0F
 * - Thumb: 4x4, round = H/2 = 2.0F, thickness = 3.0F
 * - Текстура: "textures/color_picker/hue.png"
 */
public final class SaturationComponent extends AbstractComponent {

    // Константы (1:1 с оригиналом)
    private static final float OFFSET_X = 6.0f;
    private static final float OFFSET_Y = 73.5f;
    private static final float WIDTH = 138.0f;
    private static final float HEIGHT = 4.0f;
    private static final float THUMB_SIZE = 4.0f;
    private static final float THUMB_ROUND = THUMB_SIZE / 2.0f;
    private static final float THUMB_THICKNESS = 3.0f;
    private static final float THUMB_SOFTNESS = 0.0f;  // 1:1 с оригиналом

    /** Shared hue gradient texture from holo_core pillar. */
    private static final Identifier HUE_TEXTURE = Identifier.of("holo_core", "textures/gui/color_picker/hue.png");

    private final Supplier<Float> hueGetter;
    private final Consumer<Float> hueSetter;

    private boolean saturationDragging = false;

    private float sliderX;
    private float sliderY;

    public SaturationComponent(Supplier<Float> hueGetter, Consumer<Float> hueSetter) {
        this.hueGetter = hueGetter;
        this.hueSetter = hueSetter;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.sliderX = this.x + OFFSET_X;
        this.sliderY = this.y + OFFSET_Y;

        float hue = hueGetter.get();

        // Рисуем текстуру hue.png (1:1 с оригиналом)
        // Оригинал: image().setTexture("textures/color_picker/hue.png").render(ShapeProperties.create(matrix, this.X, this.Y + 0.5, this.W, this.H - 1.0F).build())
        context.drawTexture(
            net.minecraft.client.render.RenderLayer::getGuiTextured,
            HUE_TEXTURE,
            (int) sliderX, (int) (sliderY + 0.5f),
            0.0f, 0.0f,  // u, v (float)
            (int) WIDTH, (int) (HEIGHT - 1.0f),
            (int) WIDTH, (int) HEIGHT
        );
        // Сбрасываем MC batch перед ShapeRenderer-вызовами: ShapeRenderer пишет
        // в GPU немедленно (собственный Tessellator), а context.drawTexture идёт
        // через lazy batch. Без flush batch сбросится ПОСЛЕ ShapeRenderer → текстура
        // окажется поверх ползунка. context.draw() здесь гарантирует правильный порядок.
        context.draw();

        // Thumb (курсор)
        float clampedX = MathHelper.clamp(sliderX + WIDTH * hue, sliderX, sliderX + WIDTH - THUMB_SIZE);

        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            clampedX, sliderY,
            THUMB_SIZE, THUMB_SIZE,
            THUMB_ROUND,
            0xFFFFFFFF  // Белый цвет
        );

        // Outline thumb (thickness simulation)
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
        if (saturationDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            hueSetter.accept(min);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.saturationDragging = button == 0 &&
            GuiMath.isHovered(mouseX, mouseY, sliderX, sliderY, WIDTH, HEIGHT);

        if (saturationDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            hueSetter.accept(min);
        }

        return saturationDragging;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.saturationDragging = false;
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (saturationDragging) {
            float min = (float) MathHelper.clamp((mouseX - sliderX) / WIDTH, 0.0, 1.0);
            hueSetter.accept(min);
            return true;
        }
        return false;
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        return GuiMath.isHovered(mouseX, mouseY, sliderX, sliderY, WIDTH, HEIGHT);
    }
}

