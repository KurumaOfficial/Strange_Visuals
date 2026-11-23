package kotakbaz.rain.render.mesh;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public final class BoxMeshRenderer {
    @NotNull private static final Vector3f bottomRight;
    @NotNull public static final BoxMeshRenderer INSTANCE;
    @NotNull private static final Vector3f topLeft;

    public final void draw(
            @NotNull ClientRenderPipeline var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7) {
        Intrinsics.checkNotNullParameter(var1, "pipeline");
        if (!(var4 <= 0.0F) && !(var5 <= 0.0F) && !(var7 <= 0.0F)) {
            topLeft.set(var2, var3, 0.0F);
            bottomRight.set(var2 + var4, var3 + var5, 0.0F);
            RenderMatrices.INSTANCE.transformPosition(topLeft);
            RenderMatrices.INSTANCE.transformPosition(bottomRight);
            float var8 = topLeft.x;
            float var9 = topLeft.y;
            float var10 = bottomRight.x - var8;
            float var11 = bottomRight.y - var9;
            float var12 = var6 * Math.min(var10 / var4, var11 / var5);
            RenderMatrices.INSTANCE.pushMatrix();

            try {
                RenderMatrices.INSTANCE.reset();
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(var1)
                        .color(
                                ThemeColors.INSTANCE.surface(
                                        (ThemeColors.INSTANCE.getSurfaceBase().getAlpha() + 5.0F)
                                                / 255.0F
                                                * var7))
                        .round(var12)
                        .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                        .border(1.0F, ThemeColors.INSTANCE.title(0.055F * var7))
                        .draw(var8, var9, var10, var11);
            } finally {
                RenderMatrices.INSTANCE.popMatrix();
            }
        }
    }

    private BoxMeshRenderer() {}

    static {
        INSTANCE = new BoxMeshRenderer();
        topLeft = new Vector3f();
        bottomRight = new Vector3f();
    }
}
