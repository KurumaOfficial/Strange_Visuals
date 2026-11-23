package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.shader.SkyShaderRenderer;
import kotakbaz.rain.setting.ModeSetting;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.render.state.SkyRenderState;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public final class CustomSkyModule extends ClientModule {
    @NotNull public static final CustomSkyModule INSTANCE;
    @NotNull private static final ModeSetting shader;
    @NotNull private static final String SHADER_SKY = "sky";
    @NotNull private static final String SHADER_NIGHTFALL = "nightfall";
    @NotNull private static final Map<String, String> shaderNames;
    @NotNull private static final String SHADER_THEMED = "themed";
    @NotNull private static final String SHADER_CINEMATIC = "cinematic";

    @Override
    public void onDisable() {
        SkyShaderRenderer.release();
    }

    private static final String _init_$lambda$0(String var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        String var10000 = (String) shaderNames.get(var0);
        if (var10000 == null) {
            var10000 = var0;
        }

        return var10000;
    }

    private CustomSkyModule() {
        super(
                "CustomSky",
                ModuleCategories.getRENDER(),
                "Кастомные шейдеры на небо",
                "CustomSkyModule");
    }

    public final boolean renderSky(@NotNull SkyRenderState var1) {
        Intrinsics.checkNotNullParameter(var1, "state");
        if (!this.isEnabled()) {
            return false;
        }

        boolean var2 = CustomFogModule.INSTANCE.isEnabled();
        int var3 = var2 ? CustomFogModule.INSTANCE.resolvedFogColor().getRGB() : var1.skyColor;
        float var4 =
                var2
                        ? ((Number) CustomFogModule.INSTANCE.getFogDensity().getValue())
                                        .floatValue()
                                / 100.0F
                        : 0.0F;
        return SkyShaderRenderer.render((String) shader.getValue(), var1, var3, var4);
    }

    static {
        Pair[] var0 =
                new Pair[] {
                    TuplesKt.to("sky", "Небесный"),
                    TuplesKt.to("cinematic", "Кинематографичный"),
                    TuplesKt.to("nightfall", "Сумеречный"),
                    TuplesKt.to("themed", "Тематический")
                };
        INSTANCE = new CustomSkyModule();
        shaderNames = MapsKt.mapOf(var0);
        ClientModule var10000 = INSTANCE;
        String var10001 = "Шейдер";
        String[] var1 = new String[] {"sky", "cinematic", "nightfall", "themed"};
        List var10002 = CollectionsKt.listOf(var1);
        String var10004 = "shader";
        String[] var2 = new String[] {"sky", "cinematic", "nightfall", "themed"};
        shader =
                ClientModule.mode$default(
                        var10000,
                        var10001,
                        var10002,
                        0,
                        var10004,
                        CollectionsKt.listOf(var2),
                        4,
                        null);
        shader.withDisplayNameProvider(CustomSkyModule::_init_$lambda$0);
    }
}
