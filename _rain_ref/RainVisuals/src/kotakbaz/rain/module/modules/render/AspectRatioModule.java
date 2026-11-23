package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public final class AspectRatioModule extends ClientModule {
    private static float animatedRatio;
    private static long lastFrameNanos;
    @NotNull private static final SliderSetting ratio;
    @NotNull public static final AspectRatioModule INSTANCE;
    private static final float ANIMATION_SPEED = 9.0F;
    private static final float RATIO_EPSILON = 0.001F;

    @Override
    public void onEnable() {
        lastFrameNanos = 0L;
    }

    @NotNull
    public final Matrix4f applyToProjection(@NotNull Matrix4f var1) {
        Intrinsics.checkNotNullParameter(var1, "matrix");
        float var2 = animatedRatio;
        if (Math.abs(var2 - 1.0F) > 0.001F) {
            var1.m00(var1.m00() * var2);
        }

        return var1;
    }

    private AspectRatioModule() {
        super(
                "AspectRatio",
                ModuleCategories.getRENDER(),
                "Изменение растяга экрана",
                "ModuleAspectRatio");
    }

    public final void onRenderFrame() {
        long var1 = System.nanoTime();
        if (MinecraftAccess.getMc().world != null && MinecraftAccess.getMc().player != null) {
            float var3 =
                    lastFrameNanos == 0L
                            ? 0.0F
                            : RangesKt.coerceAtMost(
                                    (float) RangesKt.coerceAtLeast(var1 - lastFrameNanos, 0L)
                                            / 1.0E9F,
                                    0.05F);
            lastFrameNanos = var1;
            float var4 = this.isEnabled() ? ((Number) ratio.getValue()).floatValue() : 1.0F;
            float var5 = var4 - animatedRatio;
            if (Math.abs(var5) <= 0.001F) {
                animatedRatio = var4;
            } else {
                float var6 = (float) (1.0 - Math.exp(-9.0F * var3));
                animatedRatio += var5 * var6;
            }
        } else {
            lastFrameNanos = var1;
            if (!this.isEnabled()) {
                animatedRatio = 1.0F;
            }
        }
    }

    @JvmStatic
    public static final float worldRatio() {
        return RangesKt.coerceAtLeast(animatedRatio, 1.0F);
    }

    @Override
    public void onDisable() {
        lastFrameNanos = 0L;
    }

    static {
        INSTANCE = new AspectRatioModule();
        ratio = AspectRatioModule.INSTANCE.slider("Разрешение", 1.25F, 1.0F, 2.0F, 0.01F, "ratio");
        animatedRatio = 1.0F;
    }
}
