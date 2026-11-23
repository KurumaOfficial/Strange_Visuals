package kotakbaz.rain.render.font;

import com.google.gson.annotations.SerializedName;

public final class FontDataKerningData {
    @SerializedName("unicode2")
    private int rightChar;

    @SerializedName("unicode1")
    private int leftChar;

    private float advance;

    public final int getRightChar() {
        return this.rightChar;
    }

    public final int getLeftChar() {
        return this.leftChar;
    }

    public final void setLeftChar(int var1) {
        this.leftChar = var1;
    }

    public final void setRightChar(int var1) {
        this.rightChar = var1;
    }

    public final float getAdvance() {
        return this.advance;
    }

    public final void setAdvance(float var1) {
        this.advance = var1;
    }
}
