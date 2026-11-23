package kotakbaz.rain.ui.api;

import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;

import org.jetbrains.annotations.NotNull;

public class BaseComponent implements InputHandler {
    private float padding;
    private float y;
    private float width;
    private float alpha = 1.0F;
    private float x;
    private float height;

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    public final float calcMidY(float var1, float var2, float var3) {
        return var1 + (var2 - var3) / 2.0F;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setPadding(float var1) {
        this.padding = var1;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    @NotNull
    public final MsdfFont getDefaultFont() {
        return FontRegistry.INSTANCE.getGS_REGULAR();
    }

    public final float getX() {
        return this.x;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final float getWidth() {
        return this.width;
    }

    public BaseComponent() {
        this.padding = 5.0F;
    }

    public final float centerText(float var1, float var2) {
        return this.calcMidY(0.0F, var2, var1);
    }

    public final float getPadding() {
        return this.padding;
    }

    public final void setAlpha(float var1) {
        this.alpha = var1;
    }

    public final float getY() {
        return this.y;
    }

    @NotNull
    public final MsdfFont getIconFont() {
        return FontRegistry.INSTANCE.getICON();
    }
}
