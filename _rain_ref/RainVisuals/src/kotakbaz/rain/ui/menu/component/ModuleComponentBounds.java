package kotakbaz.rain.ui.menu.component;

public final class ModuleComponentBounds {
    private float height;
    private float width;
    private float y;
    private float x;

    public final float getX() {
        return this.x;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public final float getY() {
        return this.y;
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final float getHeight() {
        return this.height;
    }

    public final boolean contains(float var1, float var2) {
        return var1 >= this.x
                && var1 <= this.x + this.width
                && var2 >= this.y
                && var2 <= this.y + this.height;
    }

    public final void set(float var1, float var2, float var3, float var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    public final float getWidth() {
        return this.width;
    }
}
