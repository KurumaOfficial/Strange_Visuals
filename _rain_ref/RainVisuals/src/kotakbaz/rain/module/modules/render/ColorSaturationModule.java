package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gl.PostEffectPipeline;
import net.minecraft.client.gl.PostEffectPipeline.Pass;
import net.minecraft.client.gl.PostEffectPipeline.TargetSampler;
import net.minecraft.client.gl.PostEffectPipeline.Targets;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.UniformValue.FloatValue;
import net.minecraft.client.gl.UniformValue.Vec4fValue;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.util.memory.ObjectAllocator;
import net.minecraft.client.util.memory.ObjectPool;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.joml.Vector4fc;

import java.util.Map;
import java.util.Optional;

public final class ColorSaturationModule extends ClientModule {
    @Nullable private static ObjectPool renderPool;
    @NotNull private static final Identifier saturationShaderId;
    @NotNull private static final Identifier swapTargetId;
    private static float cachedSaturation;
    @NotNull private static final Identifier blitShaderId;
    @NotNull private static final SliderSetting saturation;
    @NotNull private static final Identifier screenQuadShaderId;
    @Nullable private static ProjectionMatrix2 projectionMatrix;
    @NotNull private static final Identifier effectId;
    @NotNull public static final ColorSaturationModule INSTANCE;
    @Nullable private static PostEffectProcessor processor;

    private final PostEffectProcessor ensureProcessor(float var1) {
        PostEffectProcessor var2 = processor;
        if (var2 != null && var1 == cachedSaturation) {
            return var2;
        }

        this.releaseProcessor();
        ProjectionMatrix2 var3 =
                new ProjectionMatrix2("rain_color_saturation", 0.05F, 1000.0F, false);
        ColorSaturationModule var5 = this;

        Object var6;
        try {
            var6 = var5;
            boolean var7 = false;
            var6 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            PostEffectProcessor.parseEffect(
                                    ((ColorSaturationModule) var6).createPipeline(var1),
                                    MinecraftAccess.getMc().getTextureManager(),
                                    DefaultFramebufferSet.MAIN_ONLY,
                                    effectId,
                                    var3));
        } catch (Throwable var8) {
            var6 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var8));
        }

        Object var9 = var6;
        if (InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var9) == null) {
            Intrinsics.checkNotNullExpressionValue(var9, "getOrElse(...)");
            PostEffectProcessor var4 = (PostEffectProcessor) var9;
            projectionMatrix = var3;
            processor = var4;
            cachedSaturation = var1;
            return var4;
        } else {
            boolean var11 = false;
            var3.close();
            return null;
        }
    }

    private final void releaseProcessor() {
        if (processor != null) {
            processor.close();
        }

        processor = null;
        if (projectionMatrix != null) {
            projectionMatrix.close();
        }

        projectionMatrix = null;
        if (renderPool != null) {
            renderPool.clear();
        }
    }

    public final void renderWorldIfNeeded() {
        if (this.isEnabled()) {
            if (MinecraftAccess.getMc().world != null && MinecraftAccess.getMc().player != null) {
                float var1 = ((Number) saturation.getValue()).floatValue();
                if (!(Math.abs(var1 - 1.0F) <= 0.001F)) {
                    PostEffectProcessor var10000 = this.ensureProcessor(var1);
                    if (var10000 != null) {
                        PostEffectProcessor var2 = var10000;
                        ObjectPool var14 = renderPool;
                        if (renderPool == null) {
                            ObjectPool var5 = new ObjectPool(3);
                            ObjectPool var6 = var5;
                            boolean var7 = false;
                            renderPool = var6;
                            var14 = var5;
                        }

                        ObjectPool var3 = var14;
                        ColorSaturationModule var4 = this;

                        Object var10;
                        try {
                            var10 = var4;
                            boolean var12 = false;
                            var2.render(
                                    MinecraftAccess.getMc().getFramebuffer(),
                                    (ObjectAllocator) var3);
                            var10 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            Unit.INSTANCE);
                        } catch (Throwable var8) {
                            var10 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            ResultKt.createFailure(var8));
                        }

                        Object var9 = var10;
                        if (InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                        var9)
                                != null) {
                            boolean var13 = false;
                            INSTANCE.releaseEffect();
                        }
                    }
                }
            }
        }
    }

    private final void releaseEffect() {
        this.releaseProcessor();
        if (renderPool != null) {
            renderPool.close();
        }

        renderPool = null;
        cachedSaturation = Float.NaN;
    }

    @Override
    public void onDisable() {
        this.releaseEffect();
    }

    private final PostEffectPipeline createPipeline(float var1) {
        Pass var2 =
                new Pass(
                        screenQuadShaderId,
                        saturationShaderId,
                        CollectionsKt.listOf(
                                new TargetSampler("In", DefaultFramebufferSet.MAIN, false, false)),
                        swapTargetId,
                        MapsKt.mapOf(
                                TuplesKt.to(
                                        "SaturationConfig",
                                        CollectionsKt.listOf(new FloatValue(var1)))));
        Pass var3 =
                new Pass(
                        screenQuadShaderId,
                        blitShaderId,
                        CollectionsKt.listOf(new TargetSampler("In", swapTargetId, false, false)),
                        DefaultFramebufferSet.MAIN,
                        MapsKt.mapOf(
                                TuplesKt.to(
                                        "BlitConfig",
                                        CollectionsKt.listOf(
                                                new Vec4fValue(
                                                        (Vector4fc)
                                                                (new Vector4f(
                                                                        1.0F, 1.0F, 1.0F,
                                                                        1.0F)))))));
        Map var10002 =
                MapsKt.mapOf(
                        TuplesKt.to(
                                swapTargetId,
                                new Targets(Optional.empty(), Optional.empty(), false, 0)));
        Pass[] var4 = new Pass[] {var2, var3};
        return new PostEffectPipeline(var10002, CollectionsKt.listOf(var4));
    }

    private ColorSaturationModule() {
        super(
                "ColorSaturation",
                ModuleCategories.getRENDER(),
                "Изменяет цвет насыщенности",
                "ModuleColorSaturation");
    }

    static {
        Identifier var10000 = Identifier.of("rain", "color_saturation");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        INSTANCE = new ColorSaturationModule();
        saturation =
                ColorSaturationModule.INSTANCE.slider(
                        "Насыщенность", 1.35F, 0.0F, 2.0F, 0.05F, "saturation");
        effectId = var10000;
        var10000 = Identifier.of("rain", "color_saturation_swap");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        swapTargetId = var10000;
        var10000 = Identifier.of("minecraft", "core/screenquad");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        screenQuadShaderId = var10000;
        var10000 = Identifier.of("minecraft", "post/blit");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        blitShaderId = var10000;
        var10000 = Identifier.of("rain", "post/saturation");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        saturationShaderId = var10000;
        cachedSaturation = Float.NaN;
    }
}
