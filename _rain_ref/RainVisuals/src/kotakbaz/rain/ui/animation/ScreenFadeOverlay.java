package kotakbaz.rain.ui.animation;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.DrawContext;

import org.jetbrains.annotations.NotNull;

public final class ScreenFadeOverlay {
    public static final int MAX_ALPHA = 210;
    private static boolean active;
    private static final float DURATION_MS = 260.0F;
    @NotNull public static final ScreenFadeOverlay INSTANCE;
    private static long startMs;

    @JvmStatic
    public static final void render(@NotNull DrawContext var0, int var1, int var2) {
        Intrinsics.checkNotNullParameter(var0, "context");
        if (active) {
            float var3 =
                    RangesKt.coerceIn(
                            (float) (System.currentTimeMillis() - startMs) / 260.0F, 0.0F, 1.0F);
            int var4 = (int) (210 * (1.0F - Easings.INSTANCE.standardDecelerate(var3)));
            if (var4 <= 0) {
                active = false;
            } else {
                var0.fill(0, 0, var1, var2, var4 << 24);
            }
        }
    }

    @JvmStatic
    public static final void fadeIn() {
        startMs = System.currentTimeMillis();
        active = true;
    }

    private ScreenFadeOverlay() {}

    static {
        INSTANCE = new ScreenFadeOverlay();
    }
}
