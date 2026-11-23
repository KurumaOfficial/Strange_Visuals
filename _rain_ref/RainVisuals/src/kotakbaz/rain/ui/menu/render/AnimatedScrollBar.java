package kotakbaz.rain.ui.menu.render;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.layout.MenuLayout;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class AnimatedScrollBar {
    @NotNull private final AnimationUtil thumbYAnimation;
    @NotNull private final AnimationUtil visibilityAnimation;
    @NotNull private final PipelinedRender pipelines;
    @NotNull private final AnimationUtil thumbHeightAnimation;
    @NotNull private final AnimationUtil hoverAnimation;

    public static /* synthetic */ MenuScrollBarRendererState render$default(
            AnimatedScrollBar animatedScrollBar,
            MenuLayout menuLayout,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            boolean bl,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f5 = Float.NaN;
        }
        if ((n & 0x40) != 0) {
            f6 = Float.NaN;
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        return animatedScrollBar.render(menuLayout, f, f2, f3, f4, f5, f6, bl);
    }

    public AnimatedScrollBar(@NotNull PipelinedRender pipelinedRender) {
        this(prepareConstructor1(pipelinedRender), pipelinedRender);
    }

    @NotNull
    public final MenuScrollBarRendererState render(
            @NotNull MenuLayout menuLayout,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            boolean bl) {
        Intrinsics.checkNotNullParameter(menuLayout, "layout");
        float f7 = menuLayout.getScrollBarX();
        float f8 = menuLayout.getScrollBarY();
        float f9 = 2.5f;
        float f10 = menuLayout.getScrollBarHeight();
        boolean bl2 = f > f2 + 0.5f && f10 > 0.0f;
        Easings easings = Easings.INSTANCE;
        float f11 =
                RangesKt.coerceIn(
                        this.visibilityAnimation.animate(
                                bl2 ? 1.0f : 0.0f,
                                200.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f12 = !bl2 ? f10 : RangesKt.coerceIn(f10 * (f2 / f), 12.0f, f10);
        float f13 = RangesKt.coerceAtLeast(f10 - f12, 0.0f);
        float f14 = RangesKt.coerceAtLeast(f - f2, 0.0f);
        float f15 = !bl2 || f14 <= 0.0f ? 0.0f : RangesKt.coerceIn(f3 / f14, 0.0f, 1.0f);
        float f16 = f8 + f13 * f15;
        Easings easings2 = Easings.INSTANCE;
        float f17 =
                RangesKt.coerceIn(
                        this.thumbHeightAnimation.animate(
                                f12, 180.0f, new StandardDecelerateEasingAdapter(easings2)),
                        0.0f,
                        f10);
        Object object = Easings.INSTANCE;
        float f18 =
                RangesKt.coerceIn(
                        this.thumbYAnimation.animate(
                                f16, 120.0f, new StandardDecelerateEasingAdapter((Easings) object)),
                        f8,
                        RangesKt.coerceAtLeast(f8 + f10 - f17, f8));
        object = new MenuScrollBarRendererState(f7, f8, f9, f10, f18, f17, bl2);
        boolean bl3 = bl || ((MenuScrollBarRendererState) object).contains(f5, f6);
        Easings easings3 = Easings.INSTANCE;
        float f19 =
                RangesKt.coerceIn(
                        this.hoverAnimation.animate(
                                bl3 && bl2 ? 1.0f : 0.0f,
                                160.0f,
                                new StandardDecelerateEasingAdapter(easings3)),
                        0.0f,
                        1.0f);
        float f20 = f9 + f19;
        float f21 = f7 - (f20 - f9) * 0.5f;
        float f22 = f4 * f11;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.pipelines.rectPipeline())
                .color(ThemeColors.INSTANCE.surface((0.07f + 0.035f * f19) * f22))
                .round(1.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(f21, f8, f20, f10);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.pipelines.rectPipeline())
                .color(ThemeColors.INSTANCE.title((0.35f + 0.35f * f19) * f22))
                .round(1.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(f21, f18, f20, f17);
        return new MenuScrollBarRendererState(f21, f8, f20, f10, f18, f17, bl2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull PipelinedRender pipelinedRender) {

        Intrinsics.checkNotNullParameter(pipelinedRender, "pipelines");

        return null;
    }

    private AnimatedScrollBar(
            ConstructorPrelude1 constructorPrelude, @NotNull PipelinedRender pipelinedRender) {
        super();
        this.pipelines = pipelinedRender;
        this.visibilityAnimation = new AnimationUtil(0.0f, 1, null);
        this.hoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.thumbHeightAnimation = new AnimationUtil(0.0f, 1, null);
        this.thumbYAnimation = new AnimationUtil(0.0f, 1, null);
    }
}
