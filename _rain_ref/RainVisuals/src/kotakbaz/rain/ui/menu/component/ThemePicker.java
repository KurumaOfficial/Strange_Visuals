package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.client.ClientTheme;
import kotakbaz.rain.client.ClientThemePalette;
import kotakbaz.rain.client.ClientThemePreset;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BasicRectRenderer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.FloatEasing;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class ThemePicker {
    @Deprecated public static final float GRID_Y = 28.0F;
    private long openedAt;
    @Deprecated public static final int COLUMNS = 3;
    @Nullable private Integer keyboardIndex;
    @NotNull private final AnimationUtil selectionXAnimation;
    private boolean opensRight;
    @NotNull private final AnimationUtil[] selectedAnimations;
    @NotNull private ThemePickerRect bounds;
    private float openProgress;
    @NotNull private final long[] pressedAt;
    @Deprecated public static final float CARD_GAP = 4.0F;
    @NotNull private final AnimationUtil selectionYAnimation;
    @NotNull private static final ThemePickerCompanion Companion;
    private long changedAt;
    @Deprecated public static final float PADDING = 8.0F;
    @Deprecated public static final float CARD_WIDTH = 36.0F;
    private boolean isOpen;
    @NotNull private final AnimationUtil openAnimation = new AnimationUtil(0.0F, 1, null);
    @NotNull private final AnimationUtil[] hoverAnimations;
    @NotNull private final List<ClientThemePalette> previewPalettes;
    private float scale;
    @Deprecated public static final float WIDTH = 132.0F;
    private int selectionIndex;
    @Deprecated public static final float CARD_HEIGHT = 32.0F;
    @NotNull private final AnimationUtil selectionAlphaAnimation;
    @NotNull private final AnimationUtil closeHoverAnimation = new AnimationUtil(0.0F, 1, null);
    @Deprecated public static final float HEIGHT = 104.0F;

    private final float getViewX() {
        return this.opensRight
                ? this.bounds.getX()
                : this.bounds.getX() + this.bounds.getWidth() - 132.0F * this.getViewScale();
    }

    private final void drawRect(ThemePickerRect var1, float var2, Color var3, Color var4) {
        BasicRectRenderer var5 =
                Renderers.INSTANCE
                        .getBASIC_RECT()
                        .priority(ClientRenderPipeline.WINDOW_RECT)
                        .color(var3)
                        .round(var2 * this.getViewScale());
        if (var4 != null) {
            var5.border(0.7F * this.getViewScale(), var4);
        }

        var5.draw(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
    }

    private final void drawHeader(float var1, float var2, Color var3, float var4, long var5) {
        ThemePickerRect var7 = this.rect(8.0F, 8.0F, 8.0F, 10.0F);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.WINDOW_TEXT),
                "r",
                var7.getX(),
                var7.getY(),
                7.5F * this.getViewScale(),
                RenderColors.INSTANCE.setAlpha(var3, 0.9F * var4),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        this.text("Темы", 20.0F, 8.0F, 6.8F, ThemeColors.INSTANCE.title(var4));
        ThemePickerRect var8 = this.closeRect();
        float var10001 = this.isOpen && var8.contains(var1, var2) ? 1.0F : 0.0F;
        Easings var10 = Easings.INSTANCE;
        float var9 =
                this.closeHoverAnimation.animate(
                        var10001,
                        170.0F,
                        (FloatEasing)
                                (new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(
                                        var10)));
        RenderColors var10003 = RenderColors.INSTANCE;
        Color var10004 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        drawRect$default(
                this, var8, 3.0F, var10003.setAlpha(var10004, 0.07F * var9 * var4), null, 8, null);
        float var15 = (6.4F + var9 * 0.5F) * this.getViewScale();
        MsdfFont var11 =
                FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.WINDOW_TEXT);
        String var16 = "h";
        float var10002 =
                var8.getX()
                        + (var8.getWidth()
                                        - MsdfFont.getWidth$default(
                                                var11, "h", var15, 0.0F, 4, null))
                                * 0.5F;
        float var17 = var8.getY() + (var8.getHeight() - var11.getHeight(var15)) * 0.5F;
        RenderColors var10005 = RenderColors.INSTANCE;
        Color var10006 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        MsdfFont.drawText$default(
                var11,
                var16,
                var10002,
                var17,
                var15,
                var10005.setAlpha(var10006, (0.35F + var9 * 0.5F) * var4),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        ThemePickerRect var12 = this.rect(8.0F, 22.0F, 116.0F, 0.5F);
        drawRect$default(
                this, var12, 0.25F, ThemeColors.INSTANCE.title(0.07F * var4), null, 8, null);
        float var13 = this.elapsedProgress(this.changedAt, var5, 600.0F);
        if (var13 < 1.0F) {
            ThemePickerRect var14 =
                    this.rect(8.0F, 22.0F, 116.0F * Easings.INSTANCE.standard(var13), 0.7F);
            drawRect$default(
                    this,
                    var14,
                    0.35F,
                    RenderColors.INSTANCE.setAlpha(
                            var3, (float) Math.sin(var13 * Math.PI) * 0.75F * var4),
                    null,
                    8,
                    null);
        }
    }

    private final ThemePickerRect closeRect() {
        return this.rect(112.0F, 6.0F, 12.0F, 12.0F);
    }

    public final void render(float var1, float var2, float var3) {
        boolean var65;

        float var10002 = this.isOpen ? 1.0F : 0.0F;
        Easings var4 = Easings.INSTANCE;
        this.openProgress =
                RangesKt.coerceIn(
                        this.openAnimation.animate(
                                var10002,
                                230.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardEasingAdapter(var4))),
                        0.0F,
                        1.0F);
        float var23 = RangesKt.coerceIn(var3 * this.openProgress, 0.0F, 1.0F);
        if (!(var23 <= 0.01F)) {
            long var5 = this.now();
            int var7 = this.selectedIndex();
            if (var7 >= 0 && this.selectionIndex < 0) {
                AnimationUtil.animate$default(
                        this.selectionXAnimation, this.cardX(var7), 0.0F, null, 4, null);
                AnimationUtil.animate$default(
                        this.selectionYAnimation, this.cardY(var7), 0.0F, null, 4, null);
            }

            this.selectionIndex = var7;
            Color var8 = ClientTheme.INSTANCE.getDisplayColor();
            ThemePickerRect var9 = this.rect(0.0F, 0.0F, 132.0F, 104.0F);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .color(ThemeColors.INSTANCE.panel(var23))
                    .round(7.0F * this.getViewScale())
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .draw(var9.getX(), var9.getY(), var9.getWidth(), var9.getHeight());
            this.drawHeader(var1, var2, var8, var23, var5);
            Iterable var11 =
                    (Iterable)
                            CollectionsKt.getIndices(
                                    (Collection) ClientTheme.INSTANCE.getPresets());
            int var12 = 0;
            Iterable var13 = var11;
            Collection var14 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            int var15 = 0;
            Iterator var16 = var13.iterator();

            while (var16.hasNext()) {
                int var17 = ((IntIterator) var16).nextInt();
                int var18 = var17;
                Collection var22 = var14;
                boolean var19 = false;
                float var20 = this.entrance(var18, var5);
                var22.add(
                        this.rect(
                                this.cardX(var18),
                                this.cardY(var18) + (1.0F - var20) * 3.0F,
                                36.0F,
                                32.0F));
            }

            List var10 = (List) var14;
            var12 = 0;
            int var28 = var10.size();
            float[] var33 = new float[var28];

            while (var12 < var28) {
                label84:
                {
                    label83:
                    {
                        var15 = var12;
                        if (this.isOpen) {
                            if (((ThemePickerRect) var10.get(var15)).contains(var1, var2)) {
                                break label83;
                            }

                            int var47 = var15;
                            if (this.keyboardIndex != null && this.keyboardIndex == var47) {
                                break label83;
                            }
                        }

                        var65 = false;
                        break label84;
                    }

                    var65 = true;
                }

                boolean var42 = var65;
                AnimationUtil var66 = this.hoverAnimations[var15];
                float var10003 = var42 ? 1.0F : 0.0F;
                Easings var48 = Easings.INSTANCE;
                var33[var15] =
                        RangesKt.coerceIn(
                                var66.animate(
                                        var10003,
                                        170.0F,
                                        new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(
                                                var48)),
                                0.0F,
                                1.0F);
                var12++;
            }

            float[] var24 = var33;
            Iterable var26 = (Iterable) var10;
            boolean var29 = false;
            int var34 = 0;

            for (Object var43 : var26) {
                int var49 = var34++;
                if (var49 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }

                ThemePickerRect var52 = (ThemePickerRect) var43;
                int var55 = var49;
                boolean var57 = false;
                float var21 = var23 * this.entrance(var55, var5);
                RenderColors var67 = RenderColors.INSTANCE;
                Color var10004 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
                drawRect$default(
                        this,
                        var52,
                        4.0F,
                        var67.setAlpha(var10004, var21 * (0.025F + 0.035F * var24[var55])),
                        null,
                        8,
                        null);
            }

            float var10001 = var7 >= 0 ? 1.0F : 0.0F;
            Easings var30 = Easings.INSTANCE;
            float var27 =
                    this.selectionAlphaAnimation.animate(
                            var10001,
                            200.0F,
                            new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(var30));
            if (var27 > 0.001F) {
                int var31 = RangesKt.coerceAtLeast(var7, 0);
                AnimationUtil var60 = this.selectionXAnimation;
                var10001 = this.cardX(var31);
                Easings var39 = Easings.INSTANCE;
                float var35 =
                        var60.animate(
                                var10001,
                                290.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardEasingAdapter(var39)));
                var60 = this.selectionYAnimation;
                var10001 = this.cardY(var31);
                Easings var44 = Easings.INSTANCE;
                float var40 =
                        var60.animate(
                                var10001,
                                290.0F,
                                (FloatEasing)
                                        (new kotakbaz.rain.ui.animation.easing
                                                .StandardEasingAdapter(var44)));
                float var45 = this.entrance(var31, var5);
                ThemePickerRect var50 =
                        this.rect(var35, var40 + (1.0F - var45) * 3.0F, 36.0F, 32.0F);
                float var53 = var23 * var27 * var45;
                this.drawRect(
                        var50,
                        4.0F,
                        RenderColors.INSTANCE.setAlpha(var8, 0.09F * var53),
                        RenderColors.INSTANCE.setAlpha(var8, 0.44F * var53));
            }

            var13 = (Iterable) var10;
            boolean var36 = false;
            var15 = 0;

            for (Object var51 : var13) {
                int var54 = var15++;
                if (var54 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }

                ThemePickerRect var56 = (ThemePickerRect) var51;
                int var58 = var54;
                boolean var59 = false;
                this.drawPreset(
                        var58,
                        var56,
                        var24[var58],
                        var7 == var58,
                        var23 * this.entrance(var58, var5),
                        var5);
            }
        }
    }

    private final void select(int var1) {
        if (this.selectedIndex() != var1) {
            this.pressedAt[var1] = this.now();
            this.changedAt = this.pressedAt[var1];
            ClientTheme.INSTANCE.select(
                    ((ClientThemePreset) ClientTheme.INSTANCE.getPresets().get(var1)).getColor());
        }
    }

    private final float getViewY() {
        return this.bounds.getY() + (1.0F - this.openProgress) * 2.0F * this.scale;
    }

    private final float getViewScale() {
        return this.scale * (0.94F + 0.06F * this.openProgress);
    }

    private final float elapsedProgress(long var1, long var3, float var5) {
        return var1 == Long.MIN_VALUE
                ? 1.0F
                : RangesKt.coerceIn((float) (var3 - var1) / var5, 0.0F, 1.0F);
    }

    private final ThemePickerRect rect(float var1, float var2, float var3, float var4) {
        return new ThemePickerRect(
                this.getViewX() + var1 * this.getViewScale(),
                this.getViewY() + var2 * this.getViewScale(),
                var3 * this.getViewScale(),
                var4 * this.getViewScale());
    }

    private final void text(String var1, float var2, float var3, float var4, Color var5) {
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.WINDOW_TEXT),
                var1,
                this.getViewX() + var2 * this.getViewScale(),
                this.getViewY() + var3 * this.getViewScale(),
                var4 * this.getViewScale(),
                var5,
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    private final void drawPreset(
            int var1, ThemePickerRect var2, float var3, boolean var4, float var5, long var6) {
        ClientThemePreset var8 = (ClientThemePreset) ClientTheme.INSTANCE.getPresets().get(var1);
        AnimationUtil var10000 = this.selectedAnimations[var1];
        float var10001 = var4 ? 1.0F : 0.0F;
        Easings var10 = Easings.INSTANCE;
        float var9 =
                var10000.animate(
                        var10001,
                        240.0F,
                        (FloatEasing)
                                (new kotakbaz.rain.ui.animation.easing.StandardEasingAdapter(
                                        var10)));
        float var24 = this.elapsedProgress(this.pressedAt[var1], var6, 380.0F);
        float var11 = var24 < 1.0F ? (1.0F - Easings.INSTANCE.standard(var24)) * 0.08F : 0.0F;
        float var12 = this.getViewScale() * (1.0F + 0.045F * var3 - var11);
        float var13 = 23.0F * var12;
        float var14 = 12.0F * var12;
        ThemePickerRect var15 =
                new ThemePickerRect(
                        var2.getX() + (var2.getWidth() - var13) * 0.5F,
                        var2.getY() + (5.0F - 0.7F * var3) * this.getViewScale(),
                        var13,
                        var14);
        ClientThemePalette var16 = (ClientThemePalette) this.previewPalettes.get(var1);
        Color var17 = var16.getAccent();
        Color var18 = RenderColors.INSTANCE.interpolateColor(var16.getPanel(), var17, 0.14F);
        this.drawRect(
                var15,
                2.5F,
                RenderColors.INSTANCE.setAlpha(var18, var5),
                RenderColors.INSTANCE.setAlpha(var17, (0.18F + var3 * 0.16F) * var5));
        ThemePickerRect var19 =
                new ThemePickerRect(
                        var15.getX() + 3.0F * var12,
                        var15.getY() + 3.0F * var12,
                        11.0F * var12,
                        2.0F * var12);
        drawRect$default(
                this,
                var19,
                0.8F,
                RenderColors.INSTANCE.setAlpha(var17, var5 * (0.75F + var3 * 0.2F)),
                null,
                8,
                null);
        ThemePickerRect var20 =
                new ThemePickerRect(
                        var15.getX() + 3.0F * var12,
                        var15.getY() + 7.0F * var12,
                        16.0F * var12,
                        1.2F * var12);
        drawRect$default(
                this,
                var20,
                0.6F,
                RenderColors.INSTANCE.setAlpha(var17, 0.25F * var5),
                null,
                8,
                null);
        float var21 = 5.4F * this.getViewScale();
        MsdfFont var22 =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.WINDOW_TEXT);
        RenderColors var25 = RenderColors.INSTANCE;
        Color var26 = new Color(155, 155, 161);
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        Color var23 =
                var25.interpolateColor(
                        var26, var10002, RangesKt.coerceIn(var9 * 0.8F + var3 * 0.2F, 0.0F, 1.0F));
        MsdfFont.drawText$default(
                var22,
                var8.getName(),
                var2.getX()
                        + (var2.getWidth()
                                        - MsdfFont.getWidth$default(
                                                var22, var8.getName(), var21, 0.0F, 4, null))
                                * 0.5F,
                var2.getY() + 22.0F * this.getViewScale(),
                var21,
                RenderColors.INSTANCE.setAlpha(var23, var5),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    public final void place(float var1, float var2, float var3, float var4, float var5) {
        float var6 = MinecraftAccess.getMc().getWindow().getScaledWidth();
        float var7 = MinecraftAccess.getMc().getWindow().getScaledHeight();
        this.scale =
                RangesKt.coerceAtLeast(
                        Math.min(var5, Math.min((var6 - 8.0F) / 132.0F, (var7 - 8.0F) / 104.0F)),
                        0.01F);
        float var8 = 132.0F * this.scale;
        float var9 = 104.0F * this.scale;
        float var10 = 6.0F * this.scale;
        float var11 = var1 + var3 + var10;
        this.opensRight = var11 + var8 <= var6 - 4.0F;
        float var12 = this.opensRight ? var11 : var1 - var8 - var10;
        this.bounds =
                new ThemePickerRect(
                        RangesKt.coerceIn(
                                var12, 4.0F, RangesKt.coerceAtLeast(var6 - var8 - 4.0F, 4.0F)),
                        RangesKt.coerceIn(
                                var2 + var4 * 0.5F - 14.0F * this.scale,
                                4.0F,
                                RangesKt.coerceAtLeast(var7 - var9 - 4.0F, 4.0F)),
                        var8,
                        var9);
    }

    public final void toggle() {
        if (this.isOpen) {
            this.close();
        } else {
            this.isOpen = true;
            this.openedAt = this.now();
            this.changedAt = Long.MIN_VALUE;
            KotlinDefaults.fill$default(this.pressedAt, Long.MIN_VALUE, 0, 0, 6, null);
            this.keyboardIndex = null;
            int var1 = this.selectedIndex();
            this.selectionIndex = var1;
            int var2 = RangesKt.coerceAtLeast(var1, 0);
            AnimationUtil.animate$default(
                    this.selectionXAnimation, this.cardX(var2), 0.0F, null, 4, null);
            AnimationUtil.animate$default(
                    this.selectionYAnimation, this.cardY(var2), 0.0F, null, 4, null);
            AnimationUtil.animate$default(
                    this.selectionAlphaAnimation, var1 >= 0 ? 1.0F : 0.0F, 0.0F, null, 4, null);
            AnimationUtil.animate$default(this.closeHoverAnimation, 0.0F, 0.0F, null, 4, null);
            AnimationUtil[] var3 = this.hoverAnimations;
            boolean var4 = false;
            int var5 = 0;

            for (int var6 = var3.length; var5 < var6; var5++) {
                AnimationUtil var7 = var3[var5];
                AnimationUtil var8 = var7;
                boolean var9 = false;
                AnimationUtil.animate$default(var8, 0.0F, 0.0F, null, 4, null);
            }

            var3 = this.selectedAnimations;
            var4 = false;
            var5 = 0;
            int var15 = 0;

            for (int var16 = var3.length; var15 < var16; var15++) {
                AnimationUtil var17 = var3[var15];
                int var10000 = var5++;
                AnimationUtil var18 = var17;
                int var10 = var10000;
                boolean var11 = false;
                AnimationUtil.animate$default(
                        var18, var10 == var1 ? 1.0F : 0.0F, 0.0F, null, 4, null);
            }
        }
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    private final int selectedIndex() {
        List var1 = ClientTheme.INSTANCE.getPresets();
        boolean var2 = false;
        int var3 = 0;
        Iterator var4 = var1.iterator();

        int var10000;
        while (true) {
            if (!var4.hasNext()) {
                var10000 = -1;
                break;
            }

            Object var5 = var4.next();
            ClientThemePreset var6 = (ClientThemePreset) var5;
            boolean var7 = false;
            if (var6.getColor().getRGB() == ClientTheme.INSTANCE.getColor().getRGB()) {
                var10000 = var3;
                break;
            }

            var3++;
        }

        return var10000;
    }

    public final void keyPress(int var1) {
        if (this.isOpen) {
            int var2 =
                    this.keyboardIndex != null
                            ? this.keyboardIndex
                            : RangesKt.coerceAtLeast(this.selectedIndex(), 0);
            if (var1 == 256) {
                this.close();
            } else if (var1 != 258) {
                switch (var1) {
                    case 32:
                    case 257:
                    case 335:
                        this.select(var2);
                        break;
                    case 262:
                        this.keyboardIndex =
                                RangesKt.coerceAtMost(
                                        var2 + 1,
                                        CollectionsKt.getLastIndex(
                                                ClientTheme.INSTANCE.getPresets()));
                        break;
                    case 263:
                        this.keyboardIndex = RangesKt.coerceAtLeast(var2 + -1, 0);
                        break;
                    case 264:
                        this.keyboardIndex =
                                RangesKt.coerceAtMost(
                                        var2 + 3,
                                        CollectionsKt.getLastIndex(
                                                ClientTheme.INSTANCE.getPresets()));
                        break;
                    case 265:
                        this.keyboardIndex = RangesKt.coerceAtLeast(var2 + -3, 0);
                }
            } else {
                boolean var3 =
                        GLFW.glfwGetKey(MinecraftAccess.getMc().getWindow().getHandle(), 340) == 1
                                || GLFW.glfwGetKey(
                                                MinecraftAccess.getMc().getWindow().getHandle(),
                                                344)
                                        == 1;
                int var4 = var2 + (var3 ? -1 : 1);
                int var5 = ClientTheme.INSTANCE.getPresets().size();
                int var6 = var4 % var5;
                this.keyboardIndex = var6 + (var5 & ((var6 ^ var5) & (var6 | -var6)) >> 31);
            }
        }
    }

    public final void close() {
        this.isOpen = false;
        this.keyboardIndex = null;
    }

    public ThemePicker() {
        this.selectionXAnimation = new AnimationUtil(0.0F, 1, null);
        this.selectionYAnimation = new AnimationUtil(0.0F, 1, null);
        this.selectionAlphaAnimation = new AnimationUtil(0.0F, 1, null);
        int var1 = 0;
        int var2 = ClientTheme.INSTANCE.getPresets().size();
        AnimationUtil[] var3 = new AnimationUtil[var2];
        ThemePicker var10 = this;

        while (var1 < var2) {
            int var4 = var1;
            var3[var4] = new AnimationUtil(0.0F, 1, null);
            var1++;
        }

        this.hoverAnimations = var3;
        var1 = 0;
        var2 = ClientTheme.INSTANCE.getPresets().size();
        var3 = new AnimationUtil[var2];
        var10 = this;

        while (var1 < var2) {
            int var21 = var1;
            var3[var21] = new AnimationUtil(0.0F, 1, null);
            var1++;
        }

        this.selectedAnimations = var3;
        var1 = 0;
        var2 = ClientTheme.INSTANCE.getPresets().size();
        long[] var19 = new long[var2];
        var10 = this;

        while (var1 < var2) {
            int var22 = var1;
            var19[var22] = Long.MIN_VALUE;
            var1++;
        }

        this.pressedAt = var19;
        Iterable var14 = (Iterable) ClientTheme.INSTANCE.getPresets();
        var10 = this;
        boolean var17 = false;
        Iterable var20 = var14;
        Collection var23 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10)));
        boolean var5 = false;

        for (Object var7 : var20) {
            ClientThemePreset var8 = (ClientThemePreset) var7;
            Collection var11 = var23;
            boolean var9 = false;
            var11.add(ClientTheme.INSTANCE.paletteFor(var8.getColor()));
        }

        this.previewPalettes = (List<ClientThemePalette>) var23;
        this.bounds = new ThemePickerRect(0.0F, 0.0F, 132.0F, 104.0F);
        this.scale = 1.0F;
        this.changedAt = Long.MIN_VALUE;
        this.opensRight = true;
        this.selectionIndex = -1;
    }

    public final void click(float var1, float var2, int var3) {
        if (this.isOpen && var3 == 0) {
            if (this.closeRect().contains(var1, var2)) {
                this.close();
            } else {
                long var4 = this.now();
                Iterable var7 =
                        (Iterable)
                                CollectionsKt.getIndices(
                                        (Collection) ClientTheme.INSTANCE.getPresets());
                int var8 = 0;
                Iterator var9 = var7.iterator();

                Object var10000;
                while (true) {
                    if (var9.hasNext()) {
                        Object var10 = var9.next();
                        int var11 = ((Number) var10).intValue();
                        boolean var12 = false;
                        if (!this.rect(
                                        this.cardX(var11),
                                        this.cardY(var11)
                                                + (1.0F - this.entrance(var11, var4)) * 3.0F,
                                        36.0F,
                                        32.0F)
                                .contains(var1, var2)) {
                            continue;
                        }

                        var10000 = var10;
                        break;
                    }

                    var10000 = null;
                    break;
                }

                Integer var6 = (Integer) var10000;
                if (var6 != null) {
                    var8 = ((Number) var6).intValue();
                    boolean var14 = false;
                    this.keyboardIndex = null;
                    this.select(var8);
                }
            }
        }
    }

    private final long now() {
        return System.nanoTime() / 1000000L;
    }

    private final float cardX(int var1) {
        return 8.0F + var1 % 3 * 40.0F;
    }

    public final boolean contains(float var1, float var2) {
        return this.isOpen && this.rect(0.0F, 0.0F, 132.0F, 104.0F).contains(var1, var2);
    }

    private final float cardY(int var1) {
        return 28.0F + var1 / 3 * 36.0F;
    }

    private final float entrance(int var1, long var2) {
        return Easings.INSTANCE.standardDecelerate(
                RangesKt.coerceIn(
                        (float) (var2 - this.openedAt - var1 * 18L) / 180.0F, 0.0F, 1.0F));
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void drawRect$default(
            ThemePicker themePicker,
            ThemePickerRect themePickerRect,
            float f,
            Color color,
            Color color2,
            int n,
            Object object) {
        if ((n & 8) != 0) {
            color2 = null;
        }
        themePicker.drawRect(themePickerRect, f, color, color2);
    }

    static {
        Companion = new ThemePickerCompanion(null);
    }
}
