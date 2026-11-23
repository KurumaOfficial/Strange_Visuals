package kotakbaz.rain.render.font;

import com.google.gson.annotations.SerializedName;

public final class FontDataAtlasData {
    @SerializedName("distanceRange")
    private float range;

    private float height;
    private float width;

    public final void setRange(float var1) {
        this.range = var1;
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getRange() {
        return this.range;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }
}
