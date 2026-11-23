package kotakbaz.rain.ui.menu.render;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class EmptyStateRenderer {
    @NotNull public static final EmptyStateRenderer INSTANCE;
    public static final float TEXT_SIZE = 12.0F;

    public final void render(
            @NotNull String var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8) {
        Intrinsics.checkNotNullParameter(var1, "text");
        if (!(var4 <= 0.0F)
                && !(var5 <= 0.0F)
                && !(var6 <= 0.0F)
                && ((CharSequence) var1).length() != 0) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.GUI_TEXT),
                    var1,
                    var2 + var4 * 0.5F,
                    this.textY(var3, var5, var8) + var7,
                    12.0F,
                    ThemeColors.INSTANCE.value(var6 * 0.5F),
                    0.0F,
                    32,
                    null);
        }
    }

    private EmptyStateRenderer() {}

    public final float textY(float var1, float var2, float var3) {
        float var4 =
                FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(12.0F)
                        + RangesKt.coerceAtLeast(var3, 0.0F);
        return var1 + RangesKt.coerceAtLeast(var2 - var4, 0.0F) * 0.5F;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void render$default(
            EmptyStateRenderer emptyStateRenderer,
            String string,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            int n,
            Object object) {
        if ((n & 0x40) != 0) {
            f6 = 0.0f;
        }
        if ((n & 0x80) != 0) {
            f7 = 0.0f;
        }
        emptyStateRenderer.render(string, f, f2, f3, f4, f5, f6, f7);
    }

    public static /* synthetic */ float textY$default(
            EmptyStateRenderer emptyStateRenderer,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            f3 = 0.0f;
        }
        return emptyStateRenderer.textY(f, f2, f3);
    }

    static {
        INSTANCE = new EmptyStateRenderer();
    }
}
