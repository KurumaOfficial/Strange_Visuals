/**
 * Утилиты математики для GUI Theme 1.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.util;

import net.minecraft.util.math.MathHelper;

public final class GuiMath {

    private GuiMath() {
    }

    public static boolean isHovered(double mouseX, double mouseY, double x, double y, double width, double height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public static float lerp(float from, float to, float t) {
        return from + (to - from) * t;
    }

    /**
     * Линейная интерполяция для double.
     *
     * @param from начальное значение
     * @param to   конечное значение
     * @param t    прогресс (0.0 - 1.0)
     * @return интерполированное значение
     */
    public static double lerp(double from, double to, double t) {
        return from + (to - from) * t;
    }

    /**
     * Плавная интерполяция (для анимаций).
     *
     * @param current текущее значение
     * @param target  целевое значение
     * @param speed   скорость (0.0 - 1.0, типично 0.1-0.3)
     * @return новое значение
     */
    public static double smoothLerp(double current, double target, double speed) {
        return current + (target - current) * speed;
    }

    /**
     * Применяет прозрачность к цвету.
     *
     * @param color   исходный цвет (ARGB)
     * @param opacity прозрачность (0-255)
     * @return цвет с новой прозрачностью
     */
    public static int applyOpacity(int color, int opacity) {
        return (color & 0x00FFFFFF) | (opacity << 24);
    }

    /**
     * 1:1 с оригиналом MathUtil.textScrolling().
     *
     * @param textWidth ширина текста
     * @return смещение для эффекта скролла
     */
    public static float textScrolling(float textWidth) {
        int speed = (int) (textWidth * 75.0f);
        if (speed <= 0) {
            return 0.0f;
        }
        return (float) MathHelper.clamp((System.currentTimeMillis() % speed) * Math.PI / speed, 0.0, 1.0) * textWidth;
    }
}
