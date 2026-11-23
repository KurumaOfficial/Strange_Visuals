package kotakbaz.rain.render.font;

import com.google.gson.annotations.SerializedName;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class FontData {
    @NotNull private FontDataMetricsData metrics;
    @NotNull private FontDataAtlasData atlas = new FontDataAtlasData();

    @SerializedName("kerning")
    @NotNull
    private List<FontDataKerningData> kernings;

    @NotNull private List<FontDataGlyphData> glyphs;

    @NotNull
    public final List<FontDataGlyphData> getGlyphs() {
        return this.glyphs;
    }

    public final void setAtlas(@NotNull FontDataAtlasData var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.atlas = var1;
    }

    @NotNull
    public final List<FontDataKerningData> getKernings() {
        return this.kernings;
    }

    public FontData() {
        this.metrics = new FontDataMetricsData();
        this.glyphs = CollectionsKt.emptyList();
        this.kernings = CollectionsKt.emptyList();
    }

    public final void setGlyphs(@NotNull List<FontDataGlyphData> var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.glyphs = var1;
    }

    public final void setKernings(@NotNull List<FontDataKerningData> var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.kernings = var1;
    }

    @NotNull
    public final FontDataAtlasData getAtlas() {
        return this.atlas;
    }

    public final void setMetrics(@NotNull FontDataMetricsData var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.metrics = var1;
    }

    @NotNull
    public final FontDataMetricsData getMetrics() {
        return this.metrics;
    }
}
