package kotakbaz.rain.render.font;

public final class FontDataMetricsData {
    private float lineHeight;
    private float descender;
    private float ascender;

    public final void setLineHeight(float var1) {
        this.lineHeight = var1;
    }

    public final void setDescender(float var1) {
        this.descender = var1;
    }

    public final float getAscender() {
        return this.ascender;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final void setAscender(float var1) {
        this.ascender = var1;
    }

    public final float getDescender() {
        return this.descender;
    }

    public final float baselineHeight() {
        return this.lineHeight + this.descender;
    }
}
