package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public abstract class ModuleSettingComponent<T extends Setting<?>> extends BaseComponent
        implements PipelinedRender {
    private float enableProgress;
    @NotNull private final AnimationUtil visibleAnimation;
    @NotNull private final T setting;
    private float parentOpenProgress;

    public ModuleSettingComponent(@NotNull T t) {
        this(prepareConstructor1(t), t);
    }

    protected final boolean hovered(int n, int n2) {
        return (float) n >= this.getX()
                && (float) n <= this.getX() + this.getWidth()
                && (float) n2 >= this.getY()
                && (float) n2 <= this.getY() + this.getComponentHeight();
    }

    @NotNull
    protected final Color themedTitle(float f, float f2) {
        return ThemeColors.INSTANCE.title(this.alphaByState(f, f2));
    }

    @NotNull
    protected final Color themedSurface(float f, float f2) {
        return ThemeColors.INSTANCE.surface(this.alphaByState(f, f2));
    }

    public final float getEnableProgress() {
        return this.enableProgress;
    }

    public final void setEnableProgress(float f) {
        this.enableProgress = f;
    }

    public final void setParentOpenProgress(float f) {
        this.parentOpenProgress = f;
    }

    @NotNull
    public final T getSetting() {
        return this.setting;
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    @NotNull
    protected final Color themedIcon(float f, float f2) {
        return ThemeColors.INSTANCE.icon(this.alphaByState(f, f2));
    }

    @NotNull
    protected final Color themedValue(float f, float f2) {
        return ThemeColors.INSTANCE.value(this.alphaByState(f, f2));
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    public static /* synthetic */ float visibleProgress$default(
            ModuleSettingComponent moduleSettingComponent, float f, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: visibleProgress");
        }
        if ((n & 1) != 0) {
            f = 170.0f;
        }
        return moduleSettingComponent.visibleProgress(f);
    }

    protected final float alphaByState(float f, float f2) {
        return (f + (f2 - f) * this.enableProgress) * this.getAlpha();
    }

    public final float visibleProgress(float f) {
        if (!((Setting) this.setting).isVisible()) {
            Easings easings = Easings.INSTANCE;
            return this.visibleAnimation.animate(0.0f, 0.0f, new StandardEasingAdapter(easings));
        }
        Easings easings = Easings.INSTANCE;
        return this.visibleAnimation.animate(1.0f, f, new StandardEasingAdapter(easings));
    }

    @NotNull
    protected final Color themedBorder(float f, float f2) {
        return ThemeColors.INSTANCE.title(this.alphaByState(f, f2));
    }

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    public abstract float getComponentHeight();

    public final float getParentOpenProgress() {
        return this.parentOpenProgress;
    }

    private static final class ConstructorPrelude1 {}

    private static <T extends Setting<?>> ConstructorPrelude1 prepareConstructor1(@NotNull T t) {

        Intrinsics.checkNotNullParameter(t, "setting");

        return null;
    }

    private ModuleSettingComponent(ConstructorPrelude1 constructorPrelude, @NotNull T t) {
        super();
        this.setting = t;
        this.enableProgress = 1.0f;
        this.parentOpenProgress = 1.0f;
        this.visibleAnimation =
                new AnimationUtil(((Setting) this.setting).isVisible() ? 1.0f : 0.0f);
    }
}
