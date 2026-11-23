package kotakbaz.rain.ui.menu.render;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.module.ModuleCategory;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.ui.animation.AnimatedText;
import kotakbaz.rain.ui.animation.AnimatedTextLayer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.layout.MenuLayout;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;

public final class MenuHeaderRenderer {
    @Nullable private ModuleCategory displayedCategory;
    @NotNull private final AnimatedText searchPlaceholderTransition;
    @Nullable private ModuleCategory previousCategory;
    @NotNull private final AnimationUtil configRightHoverAnimation;
    @NotNull private final AnimationUtil categoryTextAnimation;
    @NotNull private final AnimationUtil configRightIconAnimation;
    @NotNull private final AnimationUtil configCreateHoverAnimation;
    @NotNull private final PipelinedRender pipelines;
    @NotNull private final AnimatedText searchIconTransition;
    @NotNull private final AnimationUtil searchFocusAnimation;

    private final void renderCategorySection(
            MenuLayout menuLayout, ModuleCategory moduleCategory, float f, float f2) {
        boolean bl;
        ModuleCategory moduleCategory2;
        if (menuLayout.getTopBarInfoWidth() <= 0.0f) {
            return;
        }
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.pipelines.rectPipeline())
                .round(4.0f)
                .color(ThemeColors.INSTANCE.surface(0.01f * f2))
                .border(1.0f, ThemeColors.INSTANCE.surface(0.06f * f2))
                .draw(
                        menuLayout.getTopBarInfoX(),
                        menuLayout.getTopBarY(),
                        menuLayout.getTopBarInfoWidth(),
                        menuLayout.getTopBarHeight());
        if (!Intrinsics.areEqual(moduleCategory, this.displayedCategory)) {
            this.previousCategory = this.displayedCategory;
            this.displayedCategory = moduleCategory;
            AnimationUtil.animate$default(this.categoryTextAnimation, 0.0f, 0.0f, null, 4, null);
        }
        Easings easings = Easings.INSTANCE;
        float f3 =
                RangesKt.coerceIn(
                        this.categoryTextAnimation.animate(
                                1.0f, 190.0f, new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        ModuleCategory moduleCategory3 = this.previousCategory;
        if (moduleCategory3 != null) {
            moduleCategory2 = moduleCategory3;
            bl = false;
            this.renderCategoryContent(
                    menuLayout, moduleCategory2, f, f2 * (1.0f - f3), -2.0f * f3);
        }
        ModuleCategory moduleCategory4 = this.displayedCategory;
        if (moduleCategory4 != null) {
            moduleCategory2 = moduleCategory4;
            bl = false;
            this.renderCategoryContent(menuLayout, moduleCategory2, f, f2 * f3, 2.0f * (1.0f - f3));
        }
        if (f3 >= 0.999f) {
            this.previousCategory = null;
        }
    }

    public final void render(
            @NotNull MenuLayout menuLayout,
            @Nullable ModuleCategory moduleCategory,
            @NotNull String string,
            boolean bl,
            boolean bl2,
            float f,
            boolean bl3,
            boolean bl4,
            float f2,
            float f3,
            float f4) {
        Intrinsics.checkNotNullParameter(menuLayout, "layout");
        Intrinsics.checkNotNullParameter(string, "inputText");
        this.renderCategorySection(menuLayout, moduleCategory, f, f4);
        this.renderSearchSection(menuLayout, moduleCategory, string, bl, bl2, bl3, bl4, f2, f3, f4);
    }

    public MenuHeaderRenderer(@NotNull PipelinedRender pipelinedRender) {
        this(prepareConstructor1(pipelinedRender), pipelinedRender);
    }

    private final void renderConfigActionButton(
            MenuLayout menuLayout, float f, float f2, float f3) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.pipelines.rectPipeline())
                .round(4.0f)
                .color(ThemeColors.INSTANCE.surface((0.01f + 0.035f * f2) * f3))
                .border(1.0f, ThemeColors.INSTANCE.title((0.07f + 0.055f * f2) * f3))
                .draw(
                        f,
                        menuLayout.getTopBarY(),
                        menuLayout.getTopBarConfigButtonSize(),
                        menuLayout.getTopBarHeight());
    }

    private final void renderCategoryContent(
            MenuLayout menuLayout, ModuleCategory moduleCategory, float f, float f2, float f3) {
        if (f2 <= 0.001f) {
            return;
        }
        float f4 = menuLayout.getTopBarHeight() * 0.35f;
        float f5 = menuLayout.getTopBarHeight() * 0.25f;
        float f6 = menuLayout.getTopBarInfoX() + menuLayout.getUiPadding() * 1.5f;
        float f7 = menuLayout.getTopBarY() + (menuLayout.getTopBarHeight() - f4) * 0.5f + f3;
        MsdfFont msdfFont =
                moduleCategory.getUsesIcon2()
                        ? FontRegistry.INSTANCE.getICON2()
                        : FontRegistry.INSTANCE.getICON();
        float f8 = MsdfFont.getWidth$default(msdfFont, moduleCategory.getIcon(), f4, 0.0f, 4, null);
        float f9 = f6 + f8 + menuLayout.getUiPadding();
        float f10 = menuLayout.getTopBarY() + (menuLayout.getTopBarHeight() - f5) * 0.46f + f3;
        float f11 =
                menuLayout.getTopBarInfoX()
                        + menuLayout.getTopBarInfoWidth()
                        - menuLayout.getUiPadding() * 1.5f;
        float f12 = RangesKt.coerceAtLeast(f, 0.01f);
        float f13 = RangesKt.coerceAtLeast(menuLayout.getTopBarInfoWidth() * 0.05f, 6.0f);
        float f14 = f9 + menuLayout.getUiPadding() + f13;
        float f15 = RangesKt.coerceAtLeast(f11 - f14, 0.0f);
        float f16 =
                RangesKt.coerceAtMost(
                        RangesKt.coerceAtLeast(menuLayout.getTopBarInfoWidth() * 0.34f, 0.0f), f15);
        float f17 = RangesKt.coerceIn((f12 - 0.75f) / 0.35f, 0.0f, 1.0f);
        float f18 = f16 + (f15 - f16) * f17;
        float f19 = RangesKt.coerceAtLeast(f11 - f18, f14);
        MsdfFont msdfFont2 =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline());
        MsdfFont.drawText$default(
                msdfFont.priority(this.pipelines.iconsPipeline()),
                moduleCategory.getIcon(),
                f6,
                f7,
                f4,
                ThemeColors.INSTANCE.icon(0.86f * f2),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline()),
                moduleCategory.getName(),
                f9,
                f10,
                f5,
                ThemeColors.INSTANCE.title(0.86f * f2),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f20 =
                MsdfFont.getWidth$default(msdfFont2, moduleCategory.getDesc(), f5, 0.0f, 4, null);
        float f21 = f19 + f18 - f20;
        msdfFont2.resetFade();
        MsdfFont.drawText$default(
                msdfFont2,
                moduleCategory.getDesc(),
                f21,
                f10,
                f5,
                ThemeColors.INSTANCE.value(0.4f * f2),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void renderSearchSection(
            MenuLayout menuLayout,
            ModuleCategory moduleCategory,
            String string,
            boolean bl,
            boolean bl2,
            boolean bl3,
            boolean bl4,
            float f,
            float f2,
            float f3) {
        boolean bl5;
        Object object;
        Object object2;
        float f4;
        float f5;
        float f6;
        float f7;
        block16:
        {
            block15:
            {
                boolean bl6;
                Object object3;
                Object object4;
                CharSequence charSequence;
                Object object5;
                Object object6;
                float f8;
                if (bl3 && menuLayout.getTopBarConfigButtonSize() > 0.0f) {
                    f8 = menuLayout.getTopBarHeight() * 0.34f;
                    float f9 =
                            menuLayout.getTopBarFolderButtonY()
                                    + (menuLayout.getTopBarHeight() - f8) * 0.5f
                                    - 0.1f;
                    Easings easings = Easings.INSTANCE;
                    f7 =
                            RangesKt.coerceIn(
                                    this.configRightIconAnimation.animate(
                                            bl4 ? 1.0f : 0.0f,
                                            220.0f,
                                            new EmphasizedDecelerateEasingAdapter(easings)),
                                    0.0f,
                                    1.0f);
                    Easings easings2 = Easings.INSTANCE;
                    f6 =
                            RangesKt.coerceIn(
                                    this.configCreateHoverAnimation.animate(
                                            menuLayout.isInsideTopBarConfigCreateAction(f, f2)
                                                    ? 1.0f
                                                    : 0.0f,
                                            180.0f,
                                            new StandardDecelerateEasingAdapter(easings2)),
                                    0.0f,
                                    1.0f);
                    Easings easings3 = Easings.INSTANCE;
                    float f10 =
                            RangesKt.coerceIn(
                                    this.configRightHoverAnimation.animate(
                                            menuLayout.isInsideTopBarFolderAction(f, f2)
                                                    ? 1.0f
                                                    : 0.0f,
                                            180.0f,
                                            new StandardDecelerateEasingAdapter(easings3)),
                                    0.0f,
                                    1.0f);
                    this.renderConfigActionButton(
                            menuLayout, menuLayout.getTopBarConfigCreateButtonX(), f6, f3);
                    float f11 =
                            menuLayout.getTopBarConfigCreateButtonX()
                                    + menuLayout.getTopBarConfigButtonSize() * 0.5f;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE
                                    .getICON()
                                    .priority(this.pipelines.iconsPipeline()),
                            "C",
                            f11,
                            f9 + 0.5f,
                            f8,
                            RenderColors.INSTANCE.interpolateColor(
                                    ThemeColors.INSTANCE.icon(0.8f * f3),
                                    ThemeColors.INSTANCE.title(f3),
                                    f6),
                            0.0f,
                            32,
                            null);
                    this.renderConfigActionButton(
                            menuLayout, menuLayout.getTopBarFolderButtonX(), f10, f3);
                    float f12 = 1.0f - f7;
                    float f13 =
                            menuLayout.getTopBarFolderButtonX()
                                    + menuLayout.getTopBarConfigButtonSize() * 0.5f;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE
                                    .getICON()
                                    .priority(this.pipelines.iconsPipeline()),
                            "Q",
                            f13,
                            f9 + f7 * 0.5f,
                            f8 * (0.9f + f12 * 0.1f),
                            RenderColors.INSTANCE.interpolateColor(
                                    ThemeColors.INSTANCE.icon(0.8f * f3 * f12),
                                    ThemeColors.INSTANCE.title(f3 * f12),
                                    f10),
                            0.0f,
                            32,
                            null);
                    float f14 =
                            menuLayout.getTopBarConfigAuxButtonX()
                                    + menuLayout.getTopBarConfigButtonSize() * 0.5f
                                    - 0.5f;
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE
                                    .getICON2()
                                    .priority(this.pipelines.iconsPipeline()),
                            "3",
                            f14,
                            f9 + 0.5f - (1.0f - f7) * 0.5f,
                            f8 * (0.9f + f7 * 0.1f),
                            RenderColors.INSTANCE.interpolateColor(
                                    ThemeColors.INSTANCE.icon(0.8f * f3 * f7),
                                    ThemeColors.INSTANCE.title(f3 * f7),
                                    f10),
                            0.0f,
                            32,
                            null);
                } else {
                    AnimationUtil.animate$default(
                            this.configRightIconAnimation, 0.0f, 0.0f, null, 4, null);
                    AnimationUtil.animate$default(
                            this.configCreateHoverAnimation, 0.0f, 0.0f, null, 4, null);
                    AnimationUtil.animate$default(
                            this.configRightHoverAnimation, 0.0f, 0.0f, null, 4, null);
                }
                if (bl3) {
                    return;
                }
                if (menuLayout.getTopBarSearchWidth() <= 0.0f) {
                    return;
                }
                Easings easings = Easings.INSTANCE;
                f8 =
                        RangesKt.coerceIn(
                                this.searchFocusAnimation.animate(
                                        bl ? 1.0f : 0.0f,
                                        190.0f,
                                        new StandardDecelerateEasingAdapter(easings)),
                                0.0f,
                                1.0f);
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(this.pipelines.rectPipeline())
                        .round(4.0f)
                        .color(ThemeColors.INSTANCE.surface((0.01f + 0.03f * f8) * f3))
                        .border(1.0f, ThemeColors.INSTANCE.title((0.07f + 0.06f * f8) * f3))
                        .draw(
                                menuLayout.getTopBarSearchX(),
                                menuLayout.getTopBarY(),
                                menuLayout.getTopBarSearchWidth(),
                                menuLayout.getTopBarHeight());
                f5 = menuLayout.getTopBarHeight() * 0.24f;
                f7 = menuLayout.getTopBarSearchX() + menuLayout.getUiPadding() * 1.3f;
                f6 = menuLayout.getTopBarY() + (menuLayout.getTopBarHeight() - f5) * 0.46f;
                Object object7 = moduleCategory;
                if (object7 == null
                        || (object7 = ((ModuleCategory) object7).getSearchPlaceholder()) == null) {
                    object7 = "Search..";
                }
                object6 = object7;
                if (StringsKt.isBlank((CharSequence) (object5 = (CharSequence) string))) {
                    boolean bl7 = false;
                    charSequence = " ";
                } else {
                    charSequence = (CharSequence) object5;
                }
                String string2 = (String) charSequence;
                object5 =
                        StringsKt.isBlank(string)
                                ? ThemeColors.INSTANCE.value(0.45f * f3)
                                : ThemeColors.INSTANCE.title(0.76f * f3);
                f4 =
                        MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getGS_MEDIUM(), string2, f5, 0.0f, 4, null);
                List<AnimatedTextLayer> list =
                        this.searchPlaceholderTransition.update(
                                (String) (StringsKt.isBlank(string) && !bl ? object6 : null));
                if (bl2 && ((CharSequence) string).length() > 0) {
                    Renderers.INSTANCE
                            .getBASIC_RECT()
                            .priority(this.pipelines.rectPipeline())
                            .round(2.0f)
                            .color(ThemeColors.INSTANCE.title(0.16f * f3))
                            .draw(f7 - 1.5f, f6 - 1.2f, f4 + 3.0f, f5 + 4.0f);
                }
                if (!StringsKt.isBlank(string) || bl) {
                    MsdfFont.drawText$default(
                            FontRegistry.INSTANCE
                                    .getGS_MEDIUM()
                                    .priority(this.pipelines.textPipeline()),
                            string2,
                            f7,
                            f6,
                            f5,
                            (Color) object5,
                            0.0f,
                            0.0f,
                            0.0f,
                            0,
                            0.0f,
                            992,
                            null);
                }
                object2 = list;
                boolean bl8 = false;
                Iterator iterator2 = ((Iterable) object2).iterator();
                while (iterator2.hasNext()) {
                    object4 = iterator2.next();
                    object3 = (AnimatedTextLayer) object4;
                    bl6 = false;
                    MsdfFont.drawText$default(
                            FontRegistry.INSTANCE
                                    .getGS_MEDIUM()
                                    .priority(this.pipelines.textPipeline()),
                            ((AnimatedTextLayer) object3).getText(),
                            f7,
                            f6 + ((AnimatedTextLayer) object3).getOffsetY(),
                            f5,
                            ThemeColors.INSTANCE.value(
                                    0.45f * f3 * ((AnimatedTextLayer) object3).getAlpha()),
                            0.0f,
                            0.0f,
                            0.0f,
                            0,
                            0.0f,
                            992,
                            null);
                }
                object = moduleCategory;
                if (object == null
                        || (object = ((ModuleCategory) object).getSearchFieldIcon()) == null)
                    break block15;
                object3 = object4 = object;
                bl6 = false;
                object = !StringsKt.isBlank((CharSequence) object3) ? object4 : null;
                if (object != null) break block16;
            }
            object = "g";
        }
        object2 = object;
        Iterable iterable = this.searchIconTransition.update((String) object2);
        boolean bl9 = false;
        for (Object object3 : iterable) {
            AnimatedTextLayer animatedTextLayer = (AnimatedTextLayer) object3;
            boolean bl10 = false;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON().priority(this.pipelines.iconsPipeline()),
                    animatedTextLayer.getText(),
                    menuLayout.getTopBarSearchX()
                            + menuLayout.getTopBarSearchWidth()
                            - menuLayout.getUiPadding() * 2.7f,
                    f6 + 1.0f + animatedTextLayer.getOffsetY(),
                    f5,
                    ThemeColors.INSTANCE.icon(0.45f * f3 * animatedTextLayer.getAlpha()),
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
        boolean bl11 = bl5 = bl && !bl2 && System.currentTimeMillis() / 450L % 2L == 0L;
        if (!bl5) {
            return;
        }
        float f15 = f7 + f4 + 1.0f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline()),
                "|",
                f15,
                f6,
                f5,
                ThemeColors.INSTANCE.title(0.86f * f3),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull PipelinedRender pipelinedRender) {

        Intrinsics.checkNotNullParameter(pipelinedRender, "pipelines");

        return null;
    }

    private MenuHeaderRenderer(
            ConstructorPrelude1 constructorPrelude, @NotNull PipelinedRender pipelinedRender) {
        super();
        this.pipelines = pipelinedRender;
        this.configRightIconAnimation = new AnimationUtil(0.0f, 1, null);
        this.searchFocusAnimation = new AnimationUtil(0.0f, 1, null);
        this.configCreateHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.configRightHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.categoryTextAnimation = new AnimationUtil(1.0f);
        this.searchPlaceholderTransition = new AnimatedText(0.0f, 0.0f, 3, null);
        this.searchIconTransition = new AnimatedText(0.0f, 0.0f, 3, null);
    }
}
