package kotakbaz.rain.ui.hud;

import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.ui.animation.AnimationUtil;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class AnimatedHudEntry {
    private float progress;
    @NotNull private HudEntrySecond second;
    @NotNull private HudEntryFirst first;
    private int cachedTextSizeBits;
    private float cachedWidthLeading;
    private boolean sizeDirty;
    private boolean valid;
    @NotNull private final AnimationUtil animation;
    private float cachedWidthSecond;
    private int seenGeneration;
    private float cachedWidthFirst;

    public final float totalWidth(float var1) {
        return this.cachedWidthFirst + var1 + this.cachedWidthSecond;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final void setCachedWidthLeading(float var1) {
        this.cachedWidthLeading = var1;
    }

    public final void setSeenGeneration(int var1) {
        this.seenGeneration = var1;
    }

    @NotNull
    public final HudEntrySecond getSecond() {
        return this.second;
    }

    public final void updateSize(float var1) {
        int var2 = Float.floatToRawIntBits(var1);
        if (this.sizeDirty || this.cachedTextSizeBits != var2) {
            this.cachedTextSizeBits = var2;
            this.sizeDirty = false;
            float var3 = HudStyle.INSTANCE.rowLeadingSize(var1);
            DataLeading var4 = this.first.getLeading();
            float var10001;
            if (var4 instanceof DataLeadingGlyph) {
                var10001 =
                        MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getICON(),
                                ((DataLeadingGlyph) var4).getText(),
                                var3,
                                0.0F,
                                4,
                                null);
            } else if (var4 instanceof DataLeadingTexture) {
                var10001 = var3;
            } else if (var4 instanceof DataLeadingResourceTexture) {
                var10001 = var3;
            } else if (var4 instanceof DataLeadingItem) {
                var10001 = var3;
            } else {
                if (var4 != null) {
                    throw new NoWhenBranchMatchedException();
                }

                var10001 = 0.0F;
            }

            this.cachedWidthLeading = var10001;
            float var5 = this.first.getLeading() != null ? HudStyle.INSTANCE.rowLeadingGap() : 0.0F;
            this.cachedWidthFirst =
                    this.cachedWidthLeading
                            + var5
                            + MsdfFont.getWidth$default(
                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                    this.first.getText(),
                                    var1,
                                    0.0F,
                                    4,
                                    null);
            this.cachedWidthSecond =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM(),
                            this.second.getText(),
                            var1,
                            0.0F,
                            4,
                            null);
        }
    }

    public final float getCachedWidthSecond() {
        return this.cachedWidthSecond;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final void setProgress(float var1) {
        this.progress = var1;
    }

    private final boolean leadingWidthChanged(DataLeading var1, DataLeading var2) {
        if (var1 == null || var2 == null) {
            return var1 != var2;
        } else {
            return !(var1 instanceof DataLeadingGlyph) && !(var2 instanceof DataLeadingGlyph)
                    ? false
                    : !(var1 instanceof DataLeadingGlyph)
                            || !(var2 instanceof DataLeadingGlyph)
                            || !Intrinsics.areEqual(
                                    ((DataLeadingGlyph) var1).getText(),
                                    ((DataLeadingGlyph) var2).getText());
        }
    }

    public final void setCachedWidthSecond(float var1) {
        this.cachedWidthSecond = var1;
    }

    @NotNull
    public final HudEntryFirst getFirst() {
        return this.first;
    }

    public final void setValid(boolean var1) {
        this.valid = var1;
    }

    public AnimatedHudEntry(@NotNull HudEntryFirst var1, @NotNull HudEntrySecond var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public final float getCachedWidthLeading() {
        return this.cachedWidthLeading;
    }

    public final int getSeenGeneration() {
        return this.seenGeneration;
    }

    public final float getCachedWidthFirst() {
        return this.cachedWidthFirst;
    }

    public final void setFirst(@NotNull HudEntryFirst var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.first = var1;
    }

    public final void setCachedWidthFirst(float var1) {
        this.cachedWidthFirst = var1;
    }

    public final void updateData(@NotNull HudEntryFirst var1, @NotNull HudEntrySecond var2) {
        Intrinsics.checkNotNullParameter(var1, "first");
        Intrinsics.checkNotNullParameter(var2, "second");
        if (!Intrinsics.areEqual(this.first.getText(), var1.getText())
                || !Intrinsics.areEqual(this.second.getText(), var2.getText())
                || this.leadingWidthChanged(this.first.getLeading(), var1.getLeading())) {
            this.sizeDirty = true;
        }

        this.first = var1;
        this.second = var2;
    }

    @NotNull
    public final AnimationUtil getAnimation() {
        return this.animation;
    }

    public final void setSecond(@NotNull HudEntrySecond var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.second = var1;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull HudEntryFirst var1, @NotNull HudEntrySecond var2) {

        Intrinsics.checkNotNullParameter(var1, "first");
        Intrinsics.checkNotNullParameter(var2, "second");

        return null;
    }

    private AnimatedHudEntry(
            ConstructorPrelude1 constructorPrelude,
            @NotNull HudEntryFirst var1,
            @NotNull HudEntrySecond var2) {
        super();
        this.first = var1;
        this.second = var2;
        this.valid = true;
        this.sizeDirty = true;
        this.animation = new AnimationUtil(0.0F);
    }
}
