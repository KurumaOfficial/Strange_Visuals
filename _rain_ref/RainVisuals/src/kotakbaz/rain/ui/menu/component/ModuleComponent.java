package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.mesh.BoxMeshRenderer;
import kotakbaz.rain.render.shape.BasicRectRenderer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.layout.CategoryPage;
import kotakbaz.rain.ui.menu.layout.PanelPageState;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class ModuleComponent {
    @NotNull private final AnimationUtil leftArrowColorAnim;
    @NotNull private final Function2<CategoryPage, Integer, Unit> onPageSelected;
    @NotNull private final AnimationUtil containerHoverAnim;
    @NotNull private final ModuleComponentBounds rightArrowBounds;
    @NotNull private final AnimationUtil[] dotAnims;
    @NotNull private final AnimationUtil rightArrowColorAnim;
    @NotNull private final PipelinedRender pipelines;
    @NotNull private ModuleComponentBounds[] dotBounds;
    @NotNull private final ModuleComponentBounds leftArrowBounds;

    public final void render(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            @NotNull PanelPageState panelPageState) {
        Object object;
        float f8;
        int n;
        Intrinsics.checkNotNullParameter(panelPageState, "pageState");
        int n2 = panelPageState.pageCount();
        if (n2 <= 1) {
            return;
        }
        boolean bl = f5 >= f && f5 <= f + f3 && f6 >= f2 && f6 <= f2 + f4;
        Easings easings = Easings.INSTANCE;
        float f9 =
                this.containerHoverAnim.animate(
                        bl ? 1.0f : 0.0f, 180.0f, new StandardDecelerateEasingAdapter(easings));
        BoxMeshRenderer.INSTANCE.draw(this.pipelines.rectPipeline(), f, f2, f3, f4, 5.5f, f7);
        float f10 = 8.5f;
        float f11 = f10 * 0.5f;
        float f12 = 8.5f;
        float f13 = f + f12;
        float f14 = f + f3 - f12 - f11;
        float f15 = f2 + (f4 - FontRegistry.INSTANCE.getICON2().getHeight(f10)) * 0.5f;
        int n3 = panelPageState.getCurrentPage().ordinal();
        this.leftArrowBounds.set(f, f2, 18.0f, f4);
        boolean bl2 = this.leftArrowBounds.contains(f5, f6);
        Object object2 = Easings.INSTANCE;
        float f16 =
                this.leftArrowColorAnim.animate(
                        bl2 ? 1.0f : 0.0f,
                        140.0f,
                        new StandardDecelerateEasingAdapter((Easings) object2));
        Color color = new Color(100, 105, 115);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        object2 = RenderColors.INSTANCE.interpolateColor(color, color2, f16);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(this.pipelines.iconsPipeline()),
                "<",
                f13,
                f15,
                f10,
                RenderColors.INSTANCE.setAlpha((Color) object2, f7),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f17 = 3.6f;
        float f18 = 1.2f;
        float f19 = 3.6f;
        float f20 = 10.8f;
        float f21 = 4.0f;
        float[] fArray = new float[n2];
        float[] fArray2 = new float[n2];
        int n4 = 0;
        Color[] colorArray = new Color[n2];
        while (n4 < n2) {
            int n5 = n4++;
            colorArray[n5] = Color.WHITE;
        }
        Color[] colorArray2 = colorArray;
        for (n4 = 0; n4 < n2; ++n4) {
            Easings easings2 = Easings.INSTANCE;
            float f22 =
                    this.dotAnims[n4].animate(
                            n4 == n3 ? 1.0f : 0.0f,
                            220.0f,
                            new StandardDecelerateEasingAdapter(easings2));
            fArray[n4] = f19 + (f20 - f19) * f22;
            fArray2[n4] = (0.5f + 0.5f * f22) * f7;
            Color color3 = new Color(80, 85, 95);
            Color color4 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color4, "WHITE");
            colorArray2[n4] = RenderColors.INSTANCE.interpolateColor(color3, color4, f22);
        }
        float f23 = ArraysKt.sum(fArray) + f21 * (float) (n2 - 1);
        float f24 = f + (f3 - f23) * 0.5f;
        float f25 = f2 + (f4 - f17) * 0.5f;
        for (n = 0; n < n2; ++n) {
            f8 = fArray[n];
            object = this.dotBounds[n];
            ((ModuleComponentBounds) object).set(f24 - f21 * 0.5f, f2, f8 + f21, f4);
            BasicRectRenderer basicRectRenderer =
                    Renderers.INSTANCE
                            .getBASIC_RECT()
                            .priority(this.pipelines.rectPipeline())
                            .round(f18);
            Color color5 = colorArray2[n];
            Intrinsics.checkNotNullExpressionValue(color5, "get(...)");
            basicRectRenderer
                    .color(RenderColors.INSTANCE.setAlpha(color5, fArray2[n]))
                    .draw(f24, f25, f8, f17);
            f24 += f8 + f21;
        }
        this.rightArrowBounds.set(f + f3 - 18.0f, f2, 18.0f, f4);
        n = this.rightArrowBounds.contains(f5, f6) ? 1 : 0;
        object = Easings.INSTANCE;
        f8 =
                this.rightArrowColorAnim.animate(
                        n != 0 ? 1.0f : 0.0f,
                        140.0f,
                        new StandardDecelerateEasingAdapter((Easings) object));
        Color color6 = new Color(100, 105, 115);
        Color color7 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color7, "WHITE");
        object = RenderColors.INSTANCE.interpolateColor(color6, color7, f8);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(this.pipelines.iconsPipeline()),
                ">",
                f14,
                f15,
                f10,
                RenderColors.INSTANCE.setAlpha((Color) object, f7),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    public final boolean mouseClicked(float f, float f2, @NotNull PanelPageState panelPageState) {
        Intrinsics.checkNotNullParameter(panelPageState, "pageState");
        int n = panelPageState.pageCount();
        if (n <= 1) {
            return false;
        }
        int n2 = panelPageState.getCurrentPage().ordinal();
        if (this.leftArrowBounds.contains(f, f2)) {
            int n3 = n2 - 1 < 0 ? n - 1 : n2 - 1;
            this.onPageSelected.invoke(
                    (CategoryPage) ((Object) CategoryPage.getEntries().get(n3)), -1);
            return true;
        }
        if (this.rightArrowBounds.contains(f, f2)) {
            int n4 = n2 + 1 >= n ? 0 : n2 + 1;
            this.onPageSelected.invoke(
                    (CategoryPage) ((Object) CategoryPage.getEntries().get(n4)), 1);
            return true;
        }
        for (int i = 0; i < n; ++i) {
            if (!this.dotBounds[i].contains(f, f2)) continue;
            this.onPageSelected.invoke(
                    (CategoryPage) ((Object) CategoryPage.getEntries().get(i)),
                    Intrinsics.compare(i, n2));
            return true;
        }
        return false;
    }

    public ModuleComponent(
            @NotNull PipelinedRender pipelinedRender,
            @NotNull Function2<? super CategoryPage, ? super Integer, Unit> function2) {
        int n;
        Intrinsics.checkNotNullParameter(pipelinedRender, "pipelines");
        Intrinsics.checkNotNullParameter(function2, "onPageSelected");

        this.pipelines = pipelinedRender;
        this.onPageSelected = (Function2) function2;
        this.leftArrowBounds = new ModuleComponentBounds();
        this.rightArrowBounds = new ModuleComponentBounds();
        this.leftArrowColorAnim = new AnimationUtil(0.0f, 1, null);
        this.rightArrowColorAnim = new AnimationUtil(0.0f, 1, null);
        this.containerHoverAnim = new AnimationUtil(0.0f, 1, null);
        int n2 = 0;
        int n3 = CategoryPage.getEntries().size();
        AnimationUtil[] objectArray = new AnimationUtil[n3];
        ModuleComponent moduleComponent = this;
        while (n2 < n3) {
            n = n2;
            objectArray[n] = new AnimationUtil(0.0f, 1, null);
            n2++;
        }
        this.dotAnims = objectArray;
        n2 = 0;
        n3 = CategoryPage.getEntries().size();
        ModuleComponentBounds[] rain$dotBoundsArray = new ModuleComponentBounds[n3];
        moduleComponent = this;
        while (n2 < n3) {
            n = n2;
            rain$dotBoundsArray[n] = new ModuleComponentBounds();
            n2++;
        }
        moduleComponent.dotBounds = rain$dotBoundsArray;
    }
}
