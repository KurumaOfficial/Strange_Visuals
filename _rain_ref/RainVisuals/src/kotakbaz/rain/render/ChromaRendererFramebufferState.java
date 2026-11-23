package kotakbaz.rain.render;

public final class ChromaRendererFramebufferState {
    public int viewportY;
    public int readFramebufferId;
    public int framebufferId;
    public int viewportX;
    public int viewportWidth;
    public int viewportHeight;

    public ChromaRendererFramebufferState() {}

    public ChromaRendererFramebufferState(int var1, int var2, int var3, int var4, int var5) {
        this.framebufferId = var1;
        this.readFramebufferId = var1;
        this.viewportX = var2;
        this.viewportY = var3;
        this.viewportWidth = var4;
        this.viewportHeight = var5;
    }
}
