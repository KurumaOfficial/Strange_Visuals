package kotakbaz.rain.render.state;

public record GlStateCacheSnapshot(
        boolean depthTest,
        boolean blend,
        boolean cull,
        boolean scissor,
        boolean depthMask,
        int colorMask,
        int program,
        int vertexArray,
        int drawFramebuffer,
        int readFramebuffer,
        int viewportX,
        int viewportY,
        int viewportWidth,
        int viewportHeight) {}
