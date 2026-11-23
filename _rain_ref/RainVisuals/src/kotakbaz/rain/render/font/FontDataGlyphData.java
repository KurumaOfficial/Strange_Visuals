package kotakbaz.rain.render.font;

import org.jetbrains.annotations.Nullable;

public final class FontDataGlyphData {
    @Nullable private FontDataBoundsData atlasBounds;
    private int unicode;
    private float advance;
    @Nullable private FontDataBoundsData planeBounds;

    public final int getUnicode() {
        return this.unicode;
    }

    public final void setAdvance(float var1) {
        this.advance = var1;
    }

    @Nullable
    public final FontDataBoundsData getAtlasBounds() {
        return this.atlasBounds;
    }

    @Nullable
    public final FontDataBoundsData getPlaneBounds() {
        return this.planeBounds;
    }

    public final void setPlaneBounds(@Nullable FontDataBoundsData var1) {
        this.planeBounds = var1;
    }

    public final void setUnicode(int var1) {
        this.unicode = var1;
    }

    public final float getAdvance() {
        return this.advance;
    }

    public final void setAtlasBounds(@Nullable FontDataBoundsData var1) {
        this.atlasBounds = var1;
    }
}
