package ru.method.linkenvisuals.screen.windowgui;

import lombok.experimental.UtilityClass;
import net.minecraft.client.util.math.MatrixStack;
import ru.method.linkenvisuals.utils.render.ColorRGBA;
import ru.method.linkenvisuals.utils.render.Render2D;
import ru.method.linkenvisuals.utils.render.fonts.Font;
import ru.method.linkenvisuals.utils.render.fonts.Instance;

import java.awt.Color;

@UtilityClass
public class WindowGuiRender {
    public void drawPlainRect(MatrixStack stack, float x, float y, float width, float height, Color color) {
        Render2D.drawRoundedRect(stack, x, y, width, height, 0f, color);
    }

    public void drawRoundedRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color color) {
        Render2D.drawRoundedRect(stack, x, y, width, height, radius, color);
    }

    public void drawRoundedOutlineRect(MatrixStack stack, float x, float y, float width, float height, float radius, float thickness, Color color) {
        WindowGuiOutlineRenderer.drawSolidOutline(stack, x, y, width, height, radius, thickness, color);
    }

    public void drawRoundedOutlineVerLinearGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, float thickness, Color top, Color bottom) {
        WindowGuiOutlineRenderer.drawVerGradientOutline(stack, x, y, width, height, radius, thickness, top, bottom);
    }

    public void drawRoundedOutlineHorLinearGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, float thickness, Color left, Color right) {
        WindowGuiOutlineRenderer.drawHorGradientOutline(stack, x, y, width, height, radius, thickness, left, right);
    }

    public void drawRoundedDiagonalGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color first, Color second) {
        ColorRGBA c1 = new ColorRGBA(first);
        ColorRGBA c2 = new ColorRGBA(second);
        Render2D.drawRect(stack, x, y, width, height, radius, c1, c2, c2, c1);
    }

    public void drawRoundedOutlineDiagonalGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, float thickness, Color first, Color second) {
        WindowGuiOutlineRenderer.drawDiagonalGradientOutline(stack, x, y, width, height, radius, thickness, first, second);
    }

    public void drawRoundedVerLinearGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color top, Color bottom) {
        // Раньше вызывался drawVerticalGradient, который хардкодит радиус 0 → острые углы у заливки
        // карточек (торчали за скруглённую обводку). Используем скруглённый вариант с реальным радиусом.
        Render2D.drawRoundedVerticalGradient(stack, x, y, width, height, radius, top, bottom);
    }

    public void drawRoundedHorLinearGradientRect(MatrixStack stack, float x, float y, float width, float height, float radius, Color left, Color right) {
        // Раньше вызывался drawHorizontalGradient с радиусом 0 → квадратные углы слева у авроры
        // карточек/свотчей. Используем скруглённый вариант с реальным радиусом (как у вертикального).
        Render2D.drawRoundedHorizontalGradient(stack, x, y, width, height, radius, left, right);
    }

    public void drawText(MatrixStack stack, Font font, String text, float x, float y, Color color, float size) {
        Render2D.drawFont(stack, font.getFont(size), text, x, y, color);
    }

    public void drawCenteredText(MatrixStack stack, Font font, String text, float centerX, float y, Color color, float size) {
        Instance instance = font.getFont(size);
        float width = instance.getWidth(text);
        Render2D.drawFont(stack, instance, text, centerX - width / 2f, y, color);
    }

    public float textWidth(Font font, String text, float size) {
        return font.getWidth(text, size);
    }

    public float textHeight(Font font, float size) {
        return font.getHeight(size);
    }
}
