package kotakbaz.rain.ui.menu.layout;

import kotlin.ranges.RangesKt;

public final class MenuMetrics {
    private static final float LOGO_ICON_SIZE_FACTOR = 0.47F;
    private static final float SIDEBAR_VERTICAL_OFFSET_FACTOR = -0.3F;
    private static final float SIDEBAR_STEP_FACTOR = 0.93F;
    private static final float AVATAR_BOTTOM_GAP = 5.0F;
    private static final float AVATAR_SIZE_FACTOR = 0.84F;

    public static final float fitMenuScale(
            float var0, float var1, float var2, float var3, float var4) {
        float var5 =
                RangesKt.coerceAtLeast(
                        Math.min((var1 - 16.0F) / var3, (var2 - 16.0F) / var4), 0.01F);
        return RangesKt.coerceIn(var0, 0.01F, var5);
    }
}
