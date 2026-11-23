package kotakbaz.rain.ui.hud;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class HudElements {
    @NotNull public static final HudElements INSTANCE;

    private final float alphaByState(float var1, float var2, float var3, float var4) {
        return (var1 + (var2 - var1) * var3) * var4;
    }

    public final void render(
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            @NotNull ClientRenderPipeline var9,
            boolean var10) {
        Intrinsics.checkNotNullParameter(var9, "pipeline");
        float var11 = var4 * 0.55F;
        float var12 = var11 * 1.7F;
        float var13 = var1 + var3 - var5 - var12;
        float var14 = var2 + (var4 - var11) * 0.5F;
        float var15 = RangesKt.coerceIn(var8, 0.0F, 1.0F);
        float var16 = RangesKt.coerceIn(var7, 0.0F, 1.0F);
        Color var17 = ThemeColors.INSTANCE.value(this.alphaByState(0.06F, 0.12F, var15, var16));
        Color var18 = ThemeColors.INSTANCE.title(this.alphaByState(0.14F, 0.28F, var15, var16));
        Color var19 = RenderColors.INSTANCE.interpolateColor(var17, var18, var6);
        Color var20 = ThemeColors.INSTANCE.title(this.alphaByState(0.45F, 0.9F, var15, var16));
        Color var21 =
                var10
                        ? ThemeColors.INSTANCE.value(this.alphaByState(0.18F, 0.38F, var15, var16))
                        : var20;
        Color var22 = RenderColors.INSTANCE.interpolateColor(var21, var20, var6);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(var9)
                .color(var19)
                .round(var11 / 2.8F)
                .draw(var13, var14, var12, var11);
        float var23 = var11 - 2.0F;
        float var24 = var13 + 1.0F + (var12 - var23 - 2.0F) * var6;
        float var25 = var14 + 1.0F;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(var9)
                .color(var22)
                .round(var23 / 3.0F)
                .draw(var24, var25, var23, var23);
    }

    private HudElements() {}

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void render$default(
            HudElements hudElements,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            ClientRenderPipeline clientRenderPipeline,
            boolean bl,
            int n,
            Object object) {
        if ((n & 0x200) != 0) {
            bl = false;
        }
        hudElements.render(f, f2, f3, f4, f5, f6, f7, f8, clientRenderPipeline, bl);
    }

    static {
        INSTANCE = new HudElements();
    }
}
