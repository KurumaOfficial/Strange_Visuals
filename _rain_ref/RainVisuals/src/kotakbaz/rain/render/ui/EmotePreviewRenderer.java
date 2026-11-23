package kotakbaz.rain.render.ui;

import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.TextureRectRenderer;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class EmotePreviewRenderer {
    @NotNull public static final EmotePreviewRenderer INSTANCE;

    @JvmStatic
    public static final void draw(
            int var0, float var1, float var2, float var3, float var4, float var5) {
        if (var0 > 0 && !(var3 <= 1.0F) && !(var4 <= 1.0F) && !(var5 <= 0.01F)) {
            TextureRectRenderer var10000 =
                    Renderers.INSTANCE
                            .getTEXTURE_RECT()
                            .priority(ClientRenderPipeline.GUI_SPECIAL)
                            .texture(var0);
            Color var10005 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
            var10000.draw(
                    var1,
                    var2,
                    var3,
                    var4,
                    var10005,
                    0.0F,
                    0.0F,
                    0.0F,
                    0.0F,
                    1.0F,
                    1.0F,
                    RangesKt.coerceIn(var5, 0.0F, 1.0F));
        }
    }

    @JvmStatic
    public static final void drawClippedToSector(
            int var0,
            float var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13) {
        Renderers.INSTANCE
                .getTEXTURED_SECTOR()
                .priority(ClientRenderPipeline.GUI_SPECIAL)
                .draw(
                        var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11,
                        var12, var13);
    }

    private EmotePreviewRenderer() {}

    static {
        INSTANCE = new EmotePreviewRenderer();
    }
}
