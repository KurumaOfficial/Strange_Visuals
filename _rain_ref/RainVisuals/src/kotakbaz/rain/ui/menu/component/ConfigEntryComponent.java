package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.ConfigEntryActionBounds;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class ConfigEntryComponent extends BaseComponent implements PipelinedRender {
    @NotNull private final AnimationUtil renameWidthAnimation;
    @NotNull private final AnimationUtil sharedIndicatorAnimation;
    private final float nameEditorTextSize;
    private boolean selected;
    private final boolean ownedCloudConfig;
    @NotNull private final Function1<String, Unit> onDelete;
    private final float nameEditorSelectedExpand;
    @NotNull private final AnimationUtil cardHoverAnimation;
    @NotNull private final String authorName;
    @NotNull private final AnimationUtil deleteHoverAnimation;
    @NotNull private final String displayName;
    private final float nameEditorTextPadding;
    private boolean loaded;
    private final float nameEditorMinWidth;
    private final float rowHeight;
    @NotNull private String renameText;
    private final float defaultHeight;
    @NotNull private final AnimationUtil renameFocusAnimation;
    @NotNull private final AnimationUtil settingsHoverAnimation;
    private final boolean cloudConfig;
    @NotNull private final String configName;
    @NotNull private final AnimationUtil loadedAnimation;
    private final boolean sharedCloudConfig;
    @NotNull private final AnimationUtil selectedAnimation;
    private final float nameEditorHeight;
    private float lastRenameInputWidth;
    @NotNull private final Function1<String, Unit> onSettings;
    private boolean renaming;
    private float lastRenameMaxInputWidth;
    @NotNull private final Function1<String, Unit> onLoad;

    public final boolean getSelected() {
        return this.selected;
    }

    private final float cloudIconX(float f) {
        return this.deleteIconX(6.2f)
                - this.getPadding()
                - MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON2(), "4", f, 0.0f, 4, null);
    }

    public final float getDefaultHeight() {
        return this.defaultHeight;
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private final String trimTextToFit(String string, float f) {
        if (f <= 0.0f) {
            return "";
        }
        String string2 = string;
        while (((CharSequence) string2).length() > 0
                && MsdfFont.getWidth$default(
                                this.getDefaultFont(),
                                string2,
                                this.nameEditorTextSize,
                                0.0f,
                                4,
                                null)
                        > f) {
            string2 = StringsKt.dropLast(string2, 1);
        }
        return string2;
    }

    @NotNull
    public final String getRenameText() {
        return this.renameText;
    }

    private final float deleteIconX(float f) {
        return this.getX()
                + this.getWidth()
                - this.getPadding() * 1.6f
                - MsdfFont.getWidth$default(this.getIconFont(), "i", f, 0.0f, 4, null);
    }

    public ConfigEntryComponent(
            @NotNull String string,
            @NotNull String string2,
            @NotNull String string3,
            boolean bl,
            boolean bl2,
            boolean bl3,
            @NotNull Function1<? super String, Unit> function1,
            @NotNull Function1<? super String, Unit> function12,
            @NotNull Function1<? super String, Unit> function13) {
        this(
                prepareConstructor1(
                        string, string2, string3, bl, bl2, bl3, function1, function12, function13),
                string,
                string2,
                string3,
                bl,
                bl2,
                bl3,
                function1,
                function12,
                function13);
    }

    @NotNull
    public final ConfigEntryActionBounds settingsButtonBounds() {
        float f = 5.5f;
        float f2 = 10.0f;
        float f3 = this.settingsIconX(f);
        float f4 = MsdfFont.getWidth$default(this.getIconFont(), "f", f, 0.0f, 4, null);
        return new ConfigEntryActionBounds(
                f3 - (f2 - f4) * 0.5f, this.getY() + (this.getHeight() - f2) * 0.5f, f2, f2);
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final void setRenameText(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.renameText = string;
    }

    @Override
    public void onMouseClick(int n, int n2, int n3) {
        super.onMouseClick(n, n2, n3);
        if (n3 != 0) {
            return;
        }
        if ((float) n < this.getX()
                || (float) n > this.getX() + this.getWidth()
                || (float) n2 < this.getY()
                || (float) n2 > this.getY() + this.getHeight()) {
            return;
        }
        if (this.isInsideSettings(n, n2)) {
            this.onSettings.invoke(this.configName);
            return;
        }
        if (this.isInsideDelete(n, n2)) {
            this.onDelete.invoke(this.configName);
            return;
        }
        this.onLoad.invoke(this.configName);
    }

    @NotNull
    public final String getConfigName() {
        return this.configName;
    }

    public final void setSelected(boolean bl) {
        this.selected = bl;
    }

    private final float settingsIconX(float f) {
        float f2 = MsdfFont.getWidth$default(this.getIconFont(), "f", f, 0.0f, 4, null);
        return this.cloudConfig
                ? this.cloudIconX(5.5f) - this.getPadding() - f2
                : this.deleteIconX(6.2f) - this.getPadding() - f2;
    }

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    public final void setLoaded(boolean bl) {
        this.loaded = bl;
    }

    private final void renderNameEditor(ConfigEntryActionBounds configEntryActionBounds) {
        if (configEntryActionBounds.getWidth() <= 0.0f
                || configEntryActionBounds.getHeight() <= 0.0f) {
            return;
        }
        Easings easings = Easings.INSTANCE;
        float f =
                this.renameFocusAnimation.animate(1.0f, 220.0f, new StandardEasingAdapter(easings));
        float f2 =
                RangesKt.coerceAtLeast(
                        configEntryActionBounds.getWidth()
                                - this.nameEditorTextPadding * 2.0f
                                - 1.0f,
                        0.0f);
        boolean bl = configEntryActionBounds.getWidth() >= this.lastRenameMaxInputWidth - 1.0f;
        String string = bl ? this.trimTextToFit(this.renameText, f2) : this.renameText;
        Color color =
                ((CharSequence) this.renameText).length() == 0
                        ? ThemeColors.INSTANCE.value(this.getAlpha() * 0.42f)
                        : ThemeColors.INSTANCE.value(this.getAlpha() * (0.82f + 0.1f * f));
        boolean bl2 = System.currentTimeMillis() / 450L % 2L == 0L;
        float f3 =
                MsdfFont.getWidth$default(
                                this.getDefaultFont(), "|", this.nameEditorTextSize, 0.0f, 4, null)
                        + 0.5f;
        float f4 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(), string, this.nameEditorTextSize, 0.0f, 4, null);
        float f5 =
                configEntryActionBounds.getLeft()
                        + (configEntryActionBounds.getWidth() - f4 - f3) * 0.5f;
        float f6 = configEntryActionBounds.getTop() + 1.8f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(ThemeColors.INSTANCE.surface(this.getAlpha() * 0.05f))
                .round(2.2f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, ThemeColors.INSTANCE.title(this.getAlpha() * 0.08f))
                .draw(
                        configEntryActionBounds.getLeft(),
                        configEntryActionBounds.getTop(),
                        configEntryActionBounds.getWidth(),
                        configEntryActionBounds.getHeight());
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                string,
                f5,
                f6,
                this.nameEditorTextSize,
                color,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        if (bl2) {
            MsdfFont.drawText$default(
                    this.getDefaultFont().priority(this.textPipeline()),
                    "|",
                    f5 + f4 + 0.5f,
                    f6,
                    this.nameEditorTextSize,
                    color,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
    }

    public final boolean getRenaming() {
        return this.renaming;
    }

    public final boolean isInsideSettings(float f, float f2) {
        return this.settingsButtonBounds().contains(f, f2);
    }

    public final void setRenaming(boolean bl) {
        this.renaming = bl;
    }

    private final boolean isInsideDelete(float f, float f2) {
        float f3 = 8.0f;
        float f4 = 14.0f;
        float f5 = this.deleteIconX(f3);
        float f6 =
                this.getY() + (this.getHeight() - this.getIconFont().getHeight(f3)) * 0.5f - 0.6f;
        float f7 =
                f5
                        - (f4
                                        - MsdfFont.getWidth$default(
                                                this.getIconFont(), "i", f3, 0.0f, 4, null))
                                * 0.5f;
        float f8 = this.getY() + (this.getHeight() - f4) * 0.5f;
        return f >= f7 && f <= f7 + f4 && f2 >= f8 && f2 <= f8 + f4;
    }

    private final ConfigEntryActionBounds nameEditorBounds() {
        float f;
        CharSequence charSequence;
        float f2 = this.getX() + this.getPadding() * 1.5f;
        float f3 =
                RangesKt.coerceAtLeast(
                        this.settingsButtonBounds().getLeft() - f2 - this.getPadding() * 0.8f,
                        0.0f);
        CharSequence charSequence2 = this.renameText;
        if (charSequence2.length() == 0) {
            boolean bl = false;
            charSequence = "Text..";
        } else {
            charSequence = charSequence2;
        }
        String string = (String) charSequence;
        float f4 =
                MsdfFont.getWidth$default(
                        this.getDefaultFont(), string, this.nameEditorTextSize, 0.0f, 4, null);
        float f5 = f4 + this.nameEditorTextPadding * 2.0f + this.nameEditorSelectedExpand;
        float f6 = RangesKt.coerceAtMost(this.nameEditorMinWidth, f3);
        float f7 = f3 <= 0.0f ? 0.0f : RangesKt.coerceIn(f5, f6, f3);
        float f8 = f7 > this.lastRenameInputWidth ? 70.0f : 240.0f;
        Easings easings = Easings.INSTANCE;
        this.lastRenameInputWidth =
                f = this.renameWidthAnimation.animate(f7, f8, new StandardEasingAdapter(easings));
        this.lastRenameMaxInputWidth = f3;
        return new ConfigEntryActionBounds(
                f2, this.getY() + this.getPadding() * 1.5f - 1.8f, f, this.nameEditorHeight);
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    public final boolean isInsideRenameEditor(float f, float f2) {
        if (!this.renaming) {
            return false;
        }
        float f3 = this.getX() + this.getPadding() * 1.5f;
        float f4 = this.settingsButtonBounds().getLeft() - this.getPadding() * 0.8f;
        float f5 = this.getY() + this.getPadding() * 1.5f - 1.8f;
        return f >= f3 && f <= f4 && f2 >= f5 && f2 <= f5 + this.nameEditorHeight;
    }

    @Override
    public void render(int n, int n2, float f) {
        float f2;
        ConfigEntryActionBounds configEntryActionBounds;
        super.render(n, n2, f);
        boolean bl =
                (float) n >= this.getX()
                        && (float) n <= this.getX() + this.getWidth()
                        && (float) n2 >= this.getY()
                        && (float) n2 <= this.getY() + this.getHeight();
        Easings easings = Easings.INSTANCE;
        float f3 =
                this.selectedAnimation.animate(
                        this.selected ? 1.0f : 0.0f,
                        220.0f,
                        new StandardDecelerateEasingAdapter(easings));
        Easings easings2 = Easings.INSTANCE;
        float f4 =
                this.deleteHoverAnimation.animate(
                        bl && this.isInsideDelete(n, n2) ? 1.0f : 0.0f,
                        180.0f,
                        new StandardDecelerateEasingAdapter(easings2));
        Easings easings3 = Easings.INSTANCE;
        float f5 =
                this.settingsHoverAnimation.animate(
                        bl && this.isInsideSettings(n, n2) ? 1.0f : 0.0f,
                        180.0f,
                        new StandardDecelerateEasingAdapter(easings3));
        Object object = Easings.INSTANCE;
        float f6 =
                RangesKt.coerceIn(
                        this.cardHoverAnimation.animate(
                                bl ? 1.0f : 0.0f,
                                180.0f,
                                new StandardDecelerateEasingAdapter((Easings) object)),
                        0.0f,
                        1.0f);
        object = ThemeColors.INSTANCE.surface(this.getAlpha() * (0.03f + 0.02f * f3 + 0.015f * f6));
        Color color =
                ThemeColors.INSTANCE.title(this.getAlpha() * (0.05f + 0.03f * f3 + 0.035f * f6));
        Color color2 =
                ThemeColors.INSTANCE.title(
                        this.getAlpha() * (0.32f + 0.68f * f3 + 0.1f * f6 * (1.0f - f3)));
        Color color3 =
                ThemeColors.INSTANCE.value(this.getAlpha() * (0.16f + 0.34f * f3 + 0.08f * f6));
        Color color4 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                ThemeColors.icon$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                f3),
                        this.getAlpha()
                                * RangesKt.coerceAtMost(0.28f + 0.42f * f3 + 0.25f * f5, 1.0f));
        Color color5 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                ThemeColors.icon$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                f3),
                        this.getAlpha()
                                * RangesKt.coerceAtMost(0.28f + 0.42f * f3 + 0.25f * f4, 1.0f));
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(4.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, color)
                .draw(this.getX(), this.getY(), this.getWidth(), this.getHeight());
        float f7 = 8.0f;
        float f8 = 5.6f;
        float f9 = this.getX() + this.getPadding() * 1.5f;
        float f10 = this.getY() + this.getPadding() * 1.5f;
        ConfigEntryActionBounds configEntryActionBounds2 =
                configEntryActionBounds = this.renaming ? this.nameEditorBounds() : null;
        if (configEntryActionBounds2 != null) {
            ConfigEntryActionBounds configEntryActionBounds3 = configEntryActionBounds2;
            boolean bl2 = false;
            f2 = configEntryActionBounds3.getTop() + configEntryActionBounds3.getHeight() + 4.0f;
        } else {
            f2 = f10 + this.getDefaultFont().getHeight(f7) + this.getPadding() / 1.5f;
        }
        float f11 = f2;
        float f12 = 6.2f;
        float f13 = this.deleteIconX(f12);
        float f14 =
                this.getY() + (this.getHeight() - this.getIconFont().getHeight(f12)) * 0.5f - 0.2f;
        String string = "f";
        float f15 = 5.5f;
        float f16 = this.settingsIconX(f15);
        MsdfFont msdfFont = this.getIconFont();
        float f17 = this.getY() + (this.getHeight() - msdfFont.getHeight(f15)) * 0.5f;
        float f18 = 5.5f;
        float f19 = this.cloudIconX(f18);
        float f20 =
                this.getY()
                        + (this.getHeight() - FontRegistry.INSTANCE.getICON2().getHeight(f18))
                                * 0.5f;
        Object object2 = Easings.INSTANCE;
        float f21 =
                RangesKt.coerceIn(
                        this.loadedAnimation.animate(
                                this.loaded ? 1.0f : 0.0f,
                                220.0f,
                                new StandardDecelerateEasingAdapter((Easings) object2)),
                        0.0f,
                        1.0f);
        object2 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                ThemeColors.icon$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                                new Color(62, 255, 126),
                                f21),
                        this.getAlpha() * (0.28f + 0.72f * f21));
        Object object3 = Easings.INSTANCE;
        float f22 =
                RangesKt.coerceIn(
                        this.sharedIndicatorAnimation.animate(
                                this.ownedCloudConfig && this.sharedCloudConfig ? 1.0f : 0.0f,
                                220.0f,
                                new StandardDecelerateEasingAdapter((Easings) object3)),
                        0.0f,
                        1.0f);
        object3 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                RenderColors.INSTANCE.interpolateColor(
                                        ThemeColors.value$default(
                                                ThemeColors.INSTANCE, 0.0f, 1, null),
                                        ThemeColors.title$default(
                                                ThemeColors.INSTANCE, 0.0f, 1, null),
                                        f3),
                                new Color(62, 255, 126),
                                f22),
                        this.getAlpha());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color((Color) object3)
                .round(0.3f)
                .draw(
                        this.getX() + this.getWidth() - this.getPadding() * 1.5f,
                        this.getY() + this.getPadding(),
                        2.5f,
                        2.5f);
        if (configEntryActionBounds != null) {
            this.renderNameEditor(configEntryActionBounds);
        } else {
            MsdfFont.drawText$default(
                    this.getDefaultFont().priority(this.textPipeline()),
                    this.displayName,
                    f9,
                    f10,
                    f7,
                    color2,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                "Автор: " + this.authorName,
                f9,
                f11,
                f8,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                msdfFont.priority(this.iconsPipeline()),
                string,
                f16,
                f17,
                f15,
                color4,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        if (this.cloudConfig) {
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getICON2().priority(this.iconsPipeline()),
                    "4",
                    f19,
                    f20,
                    f18,
                    (Color) object2,
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
        MsdfFont.drawText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "i",
                f13,
                f14,
                f12,
                color5,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    public final boolean matchesMetadata(
            @NotNull String string, @NotNull String string2, boolean bl, boolean bl2, boolean bl3) {
        Intrinsics.checkNotNullParameter(string, "displayName");
        Intrinsics.checkNotNullParameter(string2, "authorName");
        return Intrinsics.areEqual(this.displayName, string)
                && Intrinsics.areEqual(this.authorName, string2)
                && this.cloudConfig == bl
                && this.ownedCloudConfig == bl2
                && this.sharedCloudConfig == bl3;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String string,
            @NotNull String string2,
            @NotNull String string3,
            boolean bl,
            boolean bl2,
            boolean bl3,
            @NotNull Function1<? super String, Unit> function1,
            @NotNull Function1<? super String, Unit> function12,
            @NotNull Function1<? super String, Unit> function13) {

        Intrinsics.checkNotNullParameter(string, "configName");
        Intrinsics.checkNotNullParameter(string2, "displayName");
        Intrinsics.checkNotNullParameter(string3, "authorName");
        Intrinsics.checkNotNullParameter(function1, "onLoad");
        Intrinsics.checkNotNullParameter(function12, "onSettings");
        Intrinsics.checkNotNullParameter(function13, "onDelete");

        return null;
    }

    private ConfigEntryComponent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String string,
            @NotNull String string2,
            @NotNull String string3,
            boolean bl,
            boolean bl2,
            boolean bl3,
            @NotNull Function1<? super String, Unit> function1,
            @NotNull Function1<? super String, Unit> function12,
            @NotNull Function1<? super String, Unit> function13) {
        super();
        this.configName = string;
        this.displayName = string2;
        this.authorName = string3;
        this.cloudConfig = bl;
        this.ownedCloudConfig = bl2;
        this.sharedCloudConfig = bl3;
        this.onLoad = (Function1) function1;
        this.onSettings = (Function1) function12;
        this.onDelete = (Function1) function13;
        this.rowHeight = 33.0f;
        this.nameEditorHeight = 10.8f;
        this.nameEditorTextSize = 5.9f;
        this.nameEditorTextPadding = 4.0f;
        this.nameEditorSelectedExpand = 6.0f;
        this.nameEditorMinWidth = 26.0f;
        this.selectedAnimation = new AnimationUtil(0.0f, 1, null);
        this.loadedAnimation = new AnimationUtil(0.0f, 1, null);
        this.deleteHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.settingsHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.cardHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.sharedIndicatorAnimation = new AnimationUtil(0.0f, 1, null);
        this.renameWidthAnimation = new AnimationUtil(0.0f, 1, null);
        this.renameFocusAnimation = new AnimationUtil(0.0f, 1, null);
        this.lastRenameInputWidth = this.nameEditorMinWidth;
        this.lastRenameMaxInputWidth = this.nameEditorMinWidth;
        this.renameText = "";
        this.defaultHeight = this.rowHeight;
    }
}
