package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.ModuleCategory;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class CategoryComponent extends BaseComponent implements PipelinedRender {
    @NotNull private final Function0<Boolean> isActive;
    @NotNull public static final CategoryComponentCompanion Companion;
    @NotNull private final AnimationUtil stateAnim;
    @NotNull private final ModuleCategory category;
    public static final float ACTIVE_OFFSET_X = 0.0f;
    private static final float SIDEBAR_PADDING = 0.5f;

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }

    public CategoryComponent(
            @NotNull ModuleCategory moduleCategory, @NotNull Function0<Boolean> function0) {
        this(prepareConstructor1(moduleCategory, function0), moduleCategory, function0);
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    @Override
    public void render(int n, int n2, float f) {
        super.render(n, n2, f);
        float f2 = this.isActive.invoke() != false ? 1.0f : 0.0f;
        Object object = Easings.INSTANCE;
        float f3 =
                this.stateAnim.animate(
                        f2, 250.0f, new EmphasizedDecelerateEasingAdapter((Easings) object));
        object = new Color(115, 120, 130);
        Color color = new Color(20, 22, 25);
        Color color2 = RenderColors.INSTANCE.interpolateColor((Color) object, color, f3);
        Color color3 =
                RenderColors.INSTANCE.setAlpha(
                        color2, (float) color2.getAlpha() / 255.0f * this.getAlpha());
        MsdfFont msdfFont =
                this.category.getUsesIcon2()
                        ? FontRegistry.INSTANCE.getICON2()
                        : this.getIconFont();
        float f4 = 7.0f;
        float f5 = this.getX() + 7.0f;
        float f6 = this.getY() + (this.getHeight() - msdfFont.getHeight(f4)) * 0.5f;
        MsdfFont.drawText$default(
                msdfFont.priority(this.iconsPipeline()),
                this.category.getIcon(),
                f5,
                f6,
                f4,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        ModuleCategory moduleCategory = this.category;
        String string =
                Intrinsics.areEqual(moduleCategory, ModuleCategories.getHUD())
                        ? "Display"
                        : (Intrinsics.areEqual(moduleCategory, ModuleCategories.getPOINTS())
                                ? "Points"
                                : this.category.getName());
        float f7 = 6.8f;
        float f8 = f5 + f4 + 6.0f;
        float f9 =
                this.getY()
                        + (this.getHeight() - FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(f7))
                                * 0.5f
                        - 0.8f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                string,
                f8,
                f9,
                f7,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @NotNull
    public final ModuleCategory getCategory() {
        return this.category;
    }

    public /* synthetic */ CategoryComponent(
            ModuleCategory moduleCategory,
            Function0 function0,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                moduleCategory,
                (((n & 2) != 0) ? (function0 = CategoryComponent::_init_$lambda$0) : function0));
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ModuleCategory moduleCategory, @NotNull Function0<Boolean> function0) {

        Intrinsics.checkNotNullParameter(moduleCategory, "category");
        Intrinsics.checkNotNullParameter(function0, "isActive");

        return null;
    }

    private CategoryComponent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ModuleCategory moduleCategory,
            @NotNull Function0<Boolean> function0) {
        super();
        this.category = moduleCategory;
        this.isActive = function0;
        this.stateAnim = new AnimationUtil(0.0f, 1, null);
        this.setPadding(0.5f);
    }

    static {
        Companion = new CategoryComponentCompanion(null);
    }
}
