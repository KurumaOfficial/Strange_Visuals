package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.render.font.MsdfFont;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class WatermarkModuleWatermarkPart {
    @NotNull private final MsdfFont font;
    @NotNull private final Color color;
    @NotNull private String text;
    private float spacingAfter;
    private float measuredWidth;
    private int measuredSizeBits;
    private float size;
    @Nullable private String measuredText;
    private float topOffset;

    public final int getMeasuredSizeBits() {
        return this.measuredSizeBits;
    }

    public final void setTopOffset(float var1) {
        this.topOffset = var1;
    }

    public final float getTopOffset() {
        return this.topOffset;
    }

    public final float getSize() {
        return this.size;
    }

    public final void setMeasuredSizeBits(int var1) {
        this.measuredSizeBits = var1;
    }

    @NotNull
    public final MsdfFont getFont() {
        return this.font;
    }

    public final void setSpacingAfter(float var1) {
        this.spacingAfter = var1;
    }

    public final float getMeasuredWidth() {
        return this.measuredWidth;
    }

    public WatermarkModuleWatermarkPart(
            @NotNull String var1,
            @NotNull MsdfFont var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final void setMeasuredText(@Nullable String var1) {
        this.measuredText = var1;
    }

    public final void setSize(float var1) {
        this.size = var1;
    }

    @Nullable
    public final String getMeasuredText() {
        return this.measuredText;
    }

    @NotNull
    public final Color getColor() {
        return this.color;
    }

    public final void setMeasuredWidth(float var1) {
        this.measuredWidth = var1;
    }

    public final void setText(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.text = var1;
    }

    public final float getSpacingAfter() {
        return this.spacingAfter;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull MsdfFont var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6) {

        Intrinsics.checkNotNullParameter(var1, "text");
        Intrinsics.checkNotNullParameter(var2, "font");
        Intrinsics.checkNotNullParameter(var4, "color");

        return null;
    }

    private WatermarkModuleWatermarkPart(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull MsdfFont var2,
            float var3,
            @NotNull Color var4,
            float var5,
            float var6) {
        super();
        this.text = var1;
        this.font = var2;
        this.size = var3;
        this.color = var4;
        this.topOffset = var5;
        this.spacingAfter = var6;
    }
}
