package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.input.KeyNames;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.EmphasizedDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.setting.ModuleSettingComponent;
import kotakbaz.rain.ui.menu.setting.SettingComponentFactory;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class ModuleSettingsPanel extends BaseComponent implements PipelinedRender {
    private float viewportBottom;
    @NotNull private final AnimationUtil openAnim;
    private final float headerHeight;
    private final float settingGap;
    private boolean expandedBeforeBindMenu;
    @NotNull private final ClientModule module;
    private boolean expanded;
    @NotNull private final AnimationUtil hoverAnimation;
    @NotNull private final AnimationUtil enableAnimation;
    @NotNull private final AnimationUtil bindMenuAnim;
    private float viewportTop;
    private boolean bindMenuOpen;
    @NotNull private final List<ModuleSettingComponent<?>> settingComponents;
    @NotNull private final AnimationUtil bindWidthAnim;
    @Nullable private ModuleComponentLayoutSnapshot preparedLayout;

    @Override
    public void onMouseRelease(int n, int n2, int n3) {
        super.onMouseRelease(n, n2, n3);
        float f = this.bindMenuOpen ? 1.0f : 0.0f;
        Object object = Easings.INSTANCE;
        StandardDecelerateEasingAdapter standardDecelerateEasingAdapter =
                new StandardDecelerateEasingAdapter((Easings) object);
        if (this.bindMenuAnim.animate(f, 240.0f, standardDecelerateEasingAdapter) > 0.05f) {
            return;
        }
        float f2 = this.expanded ? 1.0f : 0.0f;
        object = Easings.INSTANCE;
        EmphasizedDecelerateEasingAdapter emphasizedDecelerateEasingAdapter =
                new EmphasizedDecelerateEasingAdapter((Easings) object);
        if (this.openAnim.animate(f2, 250.0f, emphasizedDecelerateEasingAdapter) <= 0.05f) {
            return;
        }
        List<ModuleSettingComponent<?>> components = this.settingComponents;
        boolean bl = false;
        Iterator iterator2 = components.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            ModuleSettingComponent moduleSettingComponent = (ModuleSettingComponent) t;
            boolean bl2 = false;
            moduleSettingComponent.onMouseRelease(n, n2, n3);
        }
    }

    @NotNull
    public final ClientModule getModule() {
        return this.module;
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    @Override
    public void onMouseClick(int n, int n2, int n3) {
        boolean bl;
        super.onMouseClick(n, n2, n3);
        Easings easings = Easings.INSTANCE;
        float f =
                this.bindMenuAnim.animate(
                        this.bindMenuOpen ? 1.0f : 0.0f,
                        240.0f,
                        new StandardDecelerateEasingAdapter(easings));
        boolean bl2 =
                (float) n >= this.getX()
                        && (float) n <= this.getX() + this.getWidth()
                        && (float) n2 >= this.getY()
                        && (float) n2 <= this.getY() + this.getHeight();
        boolean bl3 =
                bl =
                        (float) n >= this.getX()
                                && (float) n <= this.getX() + this.getWidth()
                                && (float) n2 >= this.getY()
                                && (float) n2 <= this.getY() + this.headerHeight;
        if (this.bindMenuOpen) {
            if (!bl2) {
                return;
            }
            if (n3 == 2) {
                this.closeBindMenu();
                return;
            }
            this.module.setKey(n3);
            this.closeBindMenu();
            return;
        }
        if (bl && n3 == 2) {
            if (this.module.canBind()) {
                this.openBindMenu();
            } else {
                this.module.onBindAttempt();
            }
            return;
        }
        if (f > 0.05f) {
            return;
        }
        if (bl) {
            if (n3 == 0) {
                if (this.module.canToggle()) {
                    this.module.toggle();
                }
                return;
            }
            if (n3 == 1 && !((Collection) this.settingComponents).isEmpty()) {
                this.expanded = !this.expanded;
                return;
            }
        }
        float f2 = this.expanded ? 1.0f : 0.0f;
        Object object = Easings.INSTANCE;
        EmphasizedDecelerateEasingAdapter emphasizedDecelerateEasingAdapterValue3 =
                new EmphasizedDecelerateEasingAdapter((Easings) object);
        if (this.openAnim.animate(f2, 250.0f, emphasizedDecelerateEasingAdapterValue3) <= 0.05f) {
            return;
        }
        List<ModuleSettingComponent<?>> components = this.settingComponents;
        boolean bl4 = false;
        Iterator iterator2 = components.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            ModuleSettingComponent moduleSettingComponent = (ModuleSettingComponent) t;
            boolean bl5 = false;
            if (!((Setting) moduleSettingComponent.getSetting()).isVisible()) continue;
            moduleSettingComponent.onMouseClick(n, n2, n3);
        }
    }

    public final float getDefaultHeight() {
        return this.calculateLayout().getModuleHeight();
    }

    public final float getLayoutHeight() {
        ModuleComponentLayoutSnapshot moduleComponentLayoutSnapshot = this.preparedLayout;
        return moduleComponentLayoutSnapshot != null
                ? moduleComponentLayoutSnapshot.getModuleHeight()
                : this.getDefaultHeight();
    }

    private final void openBindMenu() {
        if (this.bindMenuOpen) {
            return;
        }
        this.expandedBeforeBindMenu = this.expanded;
        this.bindMenuOpen = true;
        this.expanded = false;
    }

    private final ModuleComponentLayoutSnapshot calculateLayout() {
        Easings easings = Easings.INSTANCE;
        float f =
                this.openAnim.animate(
                        this.expanded ? 1.0f : 0.0f,
                        250.0f,
                        new EmphasizedDecelerateEasingAdapter(easings));
        Easings easings2 = Easings.INSTANCE;
        float f2 =
                this.bindMenuAnim.animate(
                        this.bindMenuOpen ? 1.0f : 0.0f,
                        240.0f,
                        new StandardDecelerateEasingAdapter(easings2));
        float f3 = RangesKt.coerceIn(1.0f - f2, 0.0f, 1.0f);
        float f4 = f * f3;
        float[] fArray = new float[this.settingComponents.size()];
        float[] fArray2 = new float[this.settingComponents.size()];
        float f5 = 0.0f;
        boolean bl = false;
        Iterable iterable = this.settingComponents;
        boolean bl2 = false;
        int n = 0;
        for (Object t : iterable) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ModuleSettingComponent moduleSettingComponent = (ModuleSettingComponent) t;
            int n3 = n2;
            boolean bl3 = false;
            float f6 =
                    ModuleSettingComponent.visibleProgress$default(
                            moduleSettingComponent, 0.0f, 1, null);
            float f7 = moduleSettingComponent.getComponentHeight();
            fArray[n3] = f6;
            fArray2[n3] = f7;
            if (f6 <= 0.001f) continue;
            if (bl) {
                f5 += this.settingGap * f6;
            }
            f5 += f7 * f6;
            bl = true;
        }
        float f8 = RangesKt.coerceAtLeast(f5, 0.0f);
        float f9 = this.headerHeight + (f8 > 0.001f ? (this.getPadding() + f8) * f4 : 0.0f);
        return new ModuleComponentLayoutSnapshot(f2, f3, f4, f8, f9, fArray, fArray2);
    }

    public ModuleSettingsPanel(@NotNull ClientModule clientModule) {
        this(prepareConstructor1(clientModule), clientModule);
    }

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final void renderBindMenu(float f) {
        float f2 = (1.0f - f) * 4.0f;
        float f3 = this.getPadding() * 1.15f;
        float f4 = this.getX() + f3;
        float f5 = this.getY() + this.getPadding() * 0.75f + f2;
        float f6 = RangesKt.coerceAtLeast(this.getWidth() - f3 * 2.0f, 0.0f);
        float f7 = RangesKt.coerceAtLeast(this.headerHeight - this.getPadding() * 1.4f, 0.0f);
        if (f6 <= 0.0f || f7 <= 0.0f) {
            return;
        }
        Color color = ThemeColors.INSTANCE.surface(0.04f * this.getAlpha() * f);
        Color color2 = ThemeColors.INSTANCE.title(0.08f * this.getAlpha() * f);
        Color color3 = ThemeColors.INSTANCE.value(0.78f * this.getAlpha() * f);
        Color color4 = ThemeColors.INSTANCE.title(0.92f * this.getAlpha() * f);
        Color color5 = ThemeColors.INSTANCE.surface(0.03f * this.getAlpha() * f);
        Color color6 = ThemeColors.INSTANCE.title(0.28f * this.getAlpha() * f);
        float f8 = 7.0f;
        float f9 = 6.8f;
        float f10 = 4.8f;
        float f11 = 2.1f;
        float f12 = 3.2f;
        String string = "Bind:";
        String string2 = KeyNames.INSTANCE.getKey(this.module.getKey());
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(3.2f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color2)
                .draw(f4, f5, f6, f7);
        float f13 = RangesKt.coerceAtLeast(this.getDefaultFont().getHeight(f9) + f11 + f12, 11.0f);
        float f14 = f5 + (f7 - f13) * 0.5f;
        float f15 = MsdfFont.getWidth$default(this.getDefaultFont(), string, f8, 0.0f, 4, null);
        float f16 = f14 + (f13 - this.getDefaultFont().getHeight(f8)) * 0.5f;
        float f17 = MsdfFont.getWidth$default(this.getDefaultFont(), string2, f9, 0.0f, 4, null);
        float f18 = 18.0f;
        float f19 = 5.0f;
        float f20 = 2.0f;
        float f21 = f4 + f19;
        float f22 = f4 + f6 - f19;
        float f23 = f21;
        float f24 = RangesKt.coerceAtLeast(f22 - f23 - f15 - f20, 0.0f);
        if (f24 <= 0.0f) {
            return;
        }
        float f25 = RangesKt.coerceAtMost(f18, f24);
        float f26 = RangesKt.coerceIn(f17 + f10 * 2.0f, f25, f24);
        Easings easings = Easings.INSTANCE;
        float f27 =
                RangesKt.coerceIn(
                        this.bindWidthAnim.animate(
                                f26, 170.0f, new StandardDecelerateEasingAdapter(easings)),
                        f25,
                        f24);
        float f28 = f22 - f27;
        float f29 = f14;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                string,
                f23,
                f16,
                f8,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color5)
                .round(3.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color6)
                .draw(f28, f29, f27, f13);
        float f30 = f28 + (f27 - f17) * 0.5f;
        float f31 = f29 + f11;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                string2,
                f30,
                f31,
                f9,
                color4,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @Override
    public void onKeyPress(int n, int n2, int n3) {
        super.onKeyPress(n, n2, n3);
        Object object = Easings.INSTANCE;
        float f =
                this.bindMenuAnim.animate(
                        this.bindMenuOpen ? 1.0f : 0.0f,
                        240.0f,
                        new StandardDecelerateEasingAdapter((Easings) object));
        if (this.bindMenuOpen) {
            switch (n3) {
                case 256:
                case 259:
                case 261:
                    {
                        this.module.setKey(-1);
                        break;
                    }
                default:
                    {
                        this.module.setKey(n3);
                    }
            }
            this.closeBindMenu();
            return;
        }
        if (f > 0.05f) {
            return;
        }
        float f2 = this.expanded ? 1.0f : 0.0f;
        object = Easings.INSTANCE;
        EmphasizedDecelerateEasingAdapter emphasizedDecelerateEasingAdapterValue2 =
                new EmphasizedDecelerateEasingAdapter((Easings) object);
        if (this.openAnim.animate(f2, 250.0f, emphasizedDecelerateEasingAdapterValue2) <= 0.05f) {
            return;
        }
        List<ModuleSettingComponent<?>> components = this.settingComponents;
        boolean bl = false;
        Iterator iterator2 = components.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            ModuleSettingComponent moduleSettingComponent = (ModuleSettingComponent) t;
            boolean bl2 = false;
            if (!((Setting) moduleSettingComponent.getSetting()).isVisible()) continue;
            moduleSettingComponent.onKeyPress(n, n2, n3);
        }
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    public final float prepareLayout() {
        ModuleComponentLayoutSnapshot moduleComponentLayoutSnapshot;
        this.preparedLayout = moduleComponentLayoutSnapshot = this.calculateLayout();
        return moduleComponentLayoutSnapshot.getModuleHeight();
    }

    private final void closeBindMenu() {
        if (!this.bindMenuOpen) {
            return;
        }
        this.bindMenuOpen = false;
        this.expanded = this.expandedBeforeBindMenu;
    }

    public final void setViewport(float f, float f2) {
        this.viewportTop = f;
        this.viewportBottom = f2;
    }

    @Override
    public void render(int n, int n2, float f) {
        float f2;
        float f3;
        Object object;
        super.render(n, n2, f);
        ModuleComponentLayoutSnapshot moduleComponentLayoutSnapshot = this.preparedLayout;
        if (moduleComponentLayoutSnapshot == null) {
            moduleComponentLayoutSnapshot = this.calculateLayout();
        }
        ModuleComponentLayoutSnapshot moduleComponentLayoutSnapshot2 =
                moduleComponentLayoutSnapshot;
        float f4 = moduleComponentLayoutSnapshot2.getBindProgress();
        float f5 = moduleComponentLayoutSnapshot2.getContentVisibility();
        float f6 = moduleComponentLayoutSnapshot2.getEffectiveOpenProgress();
        Easings easings = Easings.INSTANCE;
        float f7 =
                this.enableAnimation.animate(
                        this.module.isEnabled() ? 1.0f : 0.0f,
                        220.0f,
                        new EmphasizedDecelerateEasingAdapter(easings));
        boolean bl =
                (float) n >= this.getX()
                        && (float) n <= this.getX() + this.getWidth()
                        && (float) n2 >= this.getY()
                        && (float) n2 <= this.getY() + this.headerHeight;
        Easings easings2 = Easings.INSTANCE;
        float f8 =
                RangesKt.coerceIn(
                        this.hoverAnimation.animate(
                                bl ? 1.0f : 0.0f,
                                180.0f,
                                new StandardDecelerateEasingAdapter(easings2)),
                        0.0f,
                        1.0f);
        float f9 = moduleComponentLayoutSnapshot2.getSettingsHeight();
        float f10 = moduleComponentLayoutSnapshot2.getModuleHeight();
        float f11 = 0.03f + 0.020000001f * f7 + 0.015f * f8;
        float f12 = 0.05f + 0.029999997f * f7 + 0.03f * f8;
        float f13 = (0.32f + 0.68f * f7 + 0.12f * f8 * (1.0f - f7)) * f5;
        float f14 = (0.16f + 0.34f * f7 + 0.08f * f8 * (1.0f - f7)) * f5;
        Color color = ThemeColors.INSTANCE.surface(f11 * this.getAlpha());
        Color color2 = ThemeColors.INSTANCE.title(f12 * this.getAlpha());
        Color color3 = ThemeColors.INSTANCE.title(f13 * this.getAlpha());
        Color color4 = ThemeColors.INSTANCE.value(f14 * this.getAlpha());
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(4.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color2)
                .draw(this.getX(), this.getY(), this.getWidth(), f10);
        float f15 = 8.0f;
        float f16 = 5.6f;
        float f17 = this.getX() + this.getPadding() * 1.5f;
        float f18 = this.getY() + this.getPadding() * 1.5f;
        float f19 = f18 + this.getDefaultFont().getHeight(f15) + this.getPadding() / 1.5f;
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                this.module.getName(),
                f17,
                f18,
                f15,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                this.module.getDesc(),
                f17,
                f19,
                f16,
                color4,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        Color color5 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                ThemeColors.value$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                f7),
                        this.getAlpha() * f5);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color5)
                .round(0.3f)
                .draw(
                        this.getX() + this.getWidth() - this.getPadding() * 1.5f,
                        this.getY() + this.getPadding(),
                        2.5f,
                        2.5f);
        if (!((Collection) this.module.getSettings()).isEmpty() && f5 > 0.01f) {
            object = "f";
            f3 = 5.5f;
            Color color6 =
                    RenderColors.INSTANCE.setAlpha(
                            RenderColors.INSTANCE.interpolateColor(
                                    ThemeColors.icon$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                    ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                    f7),
                            0.55f * this.getAlpha() * f5);
            f2 = this.getX() + this.getWidth() - this.getPadding() * 3.0f;
            float f20 = this.getY() + this.getPadding() * 2.0f;
            float f21 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getICON(), (String) object, f3, 0.0f, 4, null);
            float f22 = FontRegistry.INSTANCE.getICON().getHeight(f3);
            float f23 = f2 + f21 * 0.5f;
            float f24 = f20 + f22 * 0.5f;
            float f25 = f6 * 180.0f * ((float) Math.PI / 180);
            RenderMatrices.INSTANCE.pushMatrix();
            RenderMatrices.matrix4fStack.translate(f23, f24, 0.0f);
            RenderMatrices.matrix4fStack.rotateZ(f25);
            RenderMatrices.matrix4fStack.translate(-f23, -f24, 0.0f);
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON().priority(this.textPipeline()),
                    (String) object,
                    f2,
                    f20,
                    f3,
                    color6,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            RenderMatrices.INSTANCE.popMatrix();
        }
        if (f4 > 0.01f) {
            this.renderBindMenu(f4);
        }
        if (f6 <= 0.01f || this.settingComponents.isEmpty() || f9 <= 0.001f) {
            return;
        }
        object = ThemeColors.INSTANCE.surface(0.12f * this.getAlpha() * f6);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(0.5f)
                .draw(
                        this.getX() + this.getPadding() + this.getWidth() / 2.0f * (1.0f - f6),
                        this.getY() + this.headerHeight - this.getPadding() / 2.0f,
                        (this.getWidth() - this.getPadding() * 2.0f) * f6,
                        1.0f);
        f3 = this.getX() + this.getPadding() * 1.2f;
        float f26 = this.getWidth() - this.getPadding() * 2.4f;
        f2 = 0.0f;
        f2 = this.getY() + this.headerHeight + this.getPadding() * 0.45f;
        boolean bl2 = false;
        ScissorState.INSTANCE.start(this.getX(), this.getY(), this.getWidth(), this.getHeight());
        Iterable iterable = this.settingComponents;
        boolean bl3 = false;
        int n3 = 0;
        for (Object t : iterable) {
            int n4;
            if ((n4 = n3++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ModuleSettingComponent moduleSettingComponent = (ModuleSettingComponent) t;
            int n5 = n4;
            boolean bl4 = false;
            float f27 = moduleComponentLayoutSnapshot2.getSettingVisibility()[n5];
            if (f27 <= 0.001f) continue;
            float f28 = moduleComponentLayoutSnapshot2.getSettingHeights()[n5];
            if (bl2) {
                f2 += this.settingGap * f6 * f27;
            }
            moduleSettingComponent.setAlpha(this.getAlpha() * f6 * f27);
            moduleSettingComponent.setEnableProgress(f7);
            moduleSettingComponent.setParentOpenProgress(f6);
            moduleSettingComponent.setX(f3);
            moduleSettingComponent.setY(f2);
            moduleSettingComponent.setWidth(f26);
            moduleSettingComponent.setHeight(f28);
            if (f2 + f28 > this.viewportTop && f2 < this.viewportBottom) {
                moduleSettingComponent.render(n, n2, f);
            }
            f2 += f28 * f6 * f27;
            bl2 = true;
        }
        ScissorState.INSTANCE.end();
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull ClientModule clientModule) {

        Intrinsics.checkNotNullParameter(clientModule, "module");

        return null;
    }

    private ModuleSettingsPanel(
            ConstructorPrelude1 constructorPrelude, @NotNull ClientModule clientModule) {
        super();
        this.module = clientModule;
        this.headerHeight = 33.0f;
        this.settingGap = 4.0f;
        this.openAnim = new AnimationUtil(0.0f, 1, null);
        this.bindMenuAnim = new AnimationUtil(0.0f, 1, null);
        this.bindWidthAnim = new AnimationUtil(0.0f, 1, null);
        this.enableAnimation = new AnimationUtil(this.module.isEnabled() ? 1.0f : 0.0f);
        this.hoverAnimation = new AnimationUtil(0.0f, 1, null);
        Iterable iterable = this.module.getSettings();
        SettingComponentFactory settingComponentFactory = SettingComponentFactory.INSTANCE;
        ModuleSettingsPanel moduleSettingsPanel = this;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        Iterable iterable3 = iterable2;
        boolean bl3 = false;
        Iterator iterator2 = iterable3.iterator();
        while (iterator2.hasNext()) {
            ModuleSettingComponent<?> moduleSettingComponent;
            Object t;
            Object t2 = t = iterator2.next();
            boolean bl4 = false;
            Setting settingValue2 = (Setting) t2;
            boolean bl5 = false;
            if ((moduleSettingComponent = settingComponentFactory.create(settingValue2)) == null)
                continue;
            boolean bl6 = false;
            collection.add(moduleSettingComponent);
        }
        this.settingComponents = (List) collection;
        this.viewportTop = Float.NEGATIVE_INFINITY;
        this.viewportBottom = Float.POSITIVE_INFINITY;
    }
}
