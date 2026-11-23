package kotakbaz.rain.render.effect;

import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.client.ClientTheme;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.AdvancedRectRenderer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

public final class PanelGlowRenderer {
    private static final float OPACITY = 0.4f;
    private static final float LEVEL_SPREAD_STEP = 0.5f;
    @NotNull private static final AnimationUtil visibilityAnimation;
    @NotNull public static final PanelGlowRenderer INSTANCE;
    private static final float LEVEL_OPACITY_STEP = 0.05f;
    private static final float FADE_DURATION = 180.0f;
    private static final float BLUR = 14.0f;
    private static final float SPREAD = 4.0f;
    @NotNull private static final Vector4f corners;

    public static /* synthetic */ PanelGlowRendererAppearance appearance$default(
            PanelGlowRenderer panelGlowRenderer, float f, float f2, int n, Object object) {
        if ((n & 1) != 0) {
            f = 1.0f;
        }
        if ((n & 2) != 0) {
            f2 = 1.0f;
        }
        return panelGlowRenderer.appearance(f, f2);
    }

    public static /* synthetic */ void draw$default(
            PanelGlowRenderer panelGlowRenderer,
            ClientRenderPipeline clientRenderPipeline,
            float f,
            float f2,
            float f3,
            float f4,
            Vector4f vector4f,
            float f5,
            float f6,
            int n,
            Object object) {
        if ((n & 0x40) != 0) {
            f5 = 1.0f;
        }
        if ((n & 0x80) != 0) {
            f6 = 1.0f;
        }
        panelGlowRenderer.draw(clientRenderPipeline, f, f2, f3, f4, vector4f, f5, f6);
    }

    private PanelGlowRenderer() {
        super();
    }

    static {
        INSTANCE = new PanelGlowRenderer();
        visibilityAnimation =
                new AnimationUtil(
                        (Boolean) ClickGuiSettings.INSTANCE.getGlowSetting().getValue() != false
                                ? 1.0f
                                : 0.0f);
        corners = new Vector4f();
    }

    public final void draw(
            @NotNull ClientRenderPipeline clientRenderPipeline,
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull Vector4f vector4f,
            float f5,
            float f6) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        Intrinsics.checkNotNullParameter(vector4f, "radius");
        PanelGlowRendererAppearance panelGlowRendererAppearance = this.appearance(f5, f6);
        if (panelGlowRendererAppearance == null) {
            return;
        }
        PanelGlowRendererAppearance panelGlowRendererAppearance2 = panelGlowRendererAppearance;
        AdvancedRectRenderer advancedRectRenderer = Renderers.INSTANCE.getADVANCED_RECT();
        advancedRectRenderer.priority(clientRenderPipeline);
        advancedRectRenderer.drawShadow(
                f,
                f2,
                f3,
                f4,
                vector4f,
                panelGlowRendererAppearance2.getBlur(),
                panelGlowRendererAppearance2.getColor(),
                panelGlowRendererAppearance2.getSpread());
    }

    @Nullable
    public final PanelGlowRendererAppearance appearance(float f, float f2) {
        Easings easings = Easings.INSTANCE;
        float f3 =
                RangesKt.coerceIn(
                        visibilityAnimation.animate(
                                (Boolean) ClickGuiSettings.INSTANCE.getGlowSetting().getValue()
                                                != false
                                        ? 1.0f
                                        : 0.0f,
                                180.0f,
                                new StandardEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        if (f3 <= 0.001f || f <= 0.0f || f2 <= 0.0f) {
            return null;
        }
        int n =
                RangesKt.coerceIn(
                                (int)
                                        ((Number)
                                                        ClickGuiSettings.INSTANCE
                                                                .getGlowLevelSetting()
                                                                .getValue())
                                                .floatValue(),
                                1,
                                3)
                        - 1;
        float f4 = 4.0f + 0.5f * (float) n;
        float f5 = 0.4f + 0.05f * (float) n;
        return new PanelGlowRendererAppearance(
                14.0f * f2,
                f4 * f2,
                RenderColors.INSTANCE.setAlpha(
                        ClientTheme.INSTANCE.getPalette().getShadow(),
                        f5 * RangesKt.coerceIn(f, 0.0f, 1.0f) * f3));
    }

    public static /* synthetic */ void draw$default(
            PanelGlowRenderer panelGlowRenderer,
            ClientRenderPipeline clientRenderPipeline,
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
            f6 = 1.0f;
        }
        if ((n & 0x80) != 0) {
            f7 = 1.0f;
        }
        panelGlowRenderer.draw(clientRenderPipeline, f, f2, f3, f4, f5, f6, f7);
    }

    public final void draw(
            @NotNull ClientRenderPipeline clientRenderPipeline,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        Vector4f vector4f = corners.set(f5);
        Intrinsics.checkNotNullExpressionValue(vector4f, "set(...)");
        this.draw(clientRenderPipeline, f, f2, f3, f4, vector4f, f6, f7);
    }
}
