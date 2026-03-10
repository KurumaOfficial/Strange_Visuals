package Holo.Project.theme.gui.t1.window.component;

import Holo.Project.api.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

import java.awt.Color;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Компонент поля насыщенности и яркости (Saturation/Brightness Field).
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.component.HueComponent
 *
 * Оригинальные константы:
 * - X: this.x + 6.0F
 * - Y: this.y + 18.5F
 * - Width: 138.0F
 * - Height: 50.0F
 * - Round: 2.0F
 * - Cursor: 5x5, round = 2.5F, softness = 1.0F, thickness = 3.0F
 * - Градиент: 4-угольный (черный, белый, черный, HSB цвет)
 */
public final class HueComponent extends AbstractComponent {

    // Константы (1:1 с оригиналом)
    private static final float OFFSET_X = 6.0f;
    private static final float OFFSET_Y = 18.5f;
    private static final float WIDTH = 138.0f;
    private static final float HEIGHT = 50.0f;
    private static final float ROUND = 2.0f;
    private static final float CURSOR_SIZE = 5.0f;
    private static final float CURSOR_ROUND = 2.5f;
    private static final float CURSOR_SOFTNESS = 1.0f;
    private static final float CURSOR_THICKNESS = 3.0f;

    private final Supplier<Float> hueGetter;
    private final Supplier<Float> saturationGetter;
    private final Supplier<Float> brightnessGetter;
    private final Consumer<Float> saturationSetter;
    private final Consumer<Float> brightnessSetter;

    private boolean hueDragging = false;

    private float fieldX;
    private float fieldY;

    public HueComponent(
        Supplier<Float> hueGetter,
        Supplier<Float> saturationGetter,
        Supplier<Float> brightnessGetter,
        Consumer<Float> saturationSetter,
        Consumer<Float> brightnessSetter
    ) {
        this.hueGetter = hueGetter;
        this.saturationGetter = saturationGetter;
        this.brightnessGetter = brightnessGetter;
        this.saturationSetter = saturationSetter;
        this.brightnessSetter = brightnessSetter;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.fieldX = this.x + OFFSET_X;
        this.fieldY = this.y + OFFSET_Y;

        float hue = hueGetter.get();
        float saturation = saturationGetter.get();
        float brightness = brightnessGetter.get();

        // Базовый цвет (чистый HSB с полной насыщенностью и яркостью)
        int baseColor = Color.HSBtoRGB(hue, 1.0f, 1.0f) | 0xFF000000;

        // Рисуем поле с 4-угольным градиентом
        // Сигнатура: topLeft, bottomLeft, topRight, bottomRight
        ShapeRenderer.drawGradientRect(
            context.getMatrices(),
            fieldX, fieldY,
            WIDTH, HEIGHT,
            ROUND,
            0xFF000000,  // Top Left: черный
            0xFFFFFFFF,  // Bottom Left: белый
            0xFF000000,  // Top Right: черный
            baseColor    // Bottom Right: baseColor
        );

        // Cursor (кружок на позиции saturation/brightness)
        float clampedX = MathHelper.clamp(fieldX + WIDTH * saturation, fieldX, fieldX + WIDTH - CURSOR_SIZE);
        float clampedY = MathHelper.clamp(fieldY + HEIGHT * (1.0f - brightness), fieldY, fieldY + HEIGHT - CURSOR_SIZE);

        // Внутренний круг (белый)
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            clampedX, clampedY,
            CURSOR_SIZE, CURSOR_SIZE,
            CURSOR_ROUND,
            0xFFFFFFFF
        );

        // Outline (белый, с thickness и softness)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            clampedX, clampedY,
            CURSOR_SIZE, CURSOR_SIZE,
            CURSOR_ROUND,
            CURSOR_THICKNESS,
            CURSOR_SOFTNESS,
            0xFFFFFFFF,  // Белый fill
            0xFFFFFFFF   // Белый outline
        );

        // Обновление значений при перетаскивании
        if (hueDragging) {
            float newSaturation = MathHelper.clamp((float)(mouseX - fieldX) / WIDTH, 0.0f, 1.0f);
            float newBrightness = MathHelper.clamp(1.0f - (float)(mouseY - fieldY) / HEIGHT, 0.0f, 1.0f);
            saturationSetter.accept(newSaturation);
            brightnessSetter.accept(newBrightness);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.hueDragging = button == 0 &&
            GuiMath.isHovered(mouseX, mouseY, fieldX, fieldY, WIDTH, HEIGHT);

        if (hueDragging) {
            float newSaturation = MathHelper.clamp((float)(mouseX - fieldX) / WIDTH, 0.0f, 1.0f);
            float newBrightness = MathHelper.clamp(1.0f - (float)(mouseY - fieldY) / HEIGHT, 0.0f, 1.0f);
            saturationSetter.accept(newSaturation);
            brightnessSetter.accept(newBrightness);
        }

        return hueDragging;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.hueDragging = false;
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (hueDragging) {
            float newSaturation = MathHelper.clamp((float)(mouseX - fieldX) / WIDTH, 0.0f, 1.0f);
            float newBrightness = MathHelper.clamp(1.0f - (float)(mouseY - fieldY) / HEIGHT, 0.0f, 1.0f);
            saturationSetter.accept(newSaturation);
            brightnessSetter.accept(newBrightness);
            return true;
        }
        return false;
    }

    @Override
    public boolean isHover(double mouseX, double mouseY) {
        return GuiMath.isHovered(mouseX, mouseY, fieldX, fieldY, WIDTH, HEIGHT);
    }
}

