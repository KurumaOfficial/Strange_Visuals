package kotakbaz.rain.render.state;

public record ScissorRect(float x, float y, float width, float height) {
    public ScissorRect intersection(ScissorRect var1) {
        float var2 = Math.max(this.x, var1.x);
        float var3 = Math.max(this.y, var1.y);
        float var4 = Math.min(this.x + this.width, var1.x + var1.width);
        float var5 = Math.min(this.y + this.height, var1.y + var1.height);
        return !(var4 < var2) && !(var5 < var3)
                ? new ScissorRect(var2, var3, var4 - var2, var5 - var3)
                : new ScissorRect(0.0F, 0.0F, 0.0F, 0.0F);
    }
}
