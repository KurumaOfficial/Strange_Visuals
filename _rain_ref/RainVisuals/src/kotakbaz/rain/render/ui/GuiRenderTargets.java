package kotakbaz.rain.render.ui;

import net.minecraft.client.gl.Framebuffer;

public final class GuiRenderTargets {
    private static final ThreadLocal<GuiRenderTarget> ACTIVE_CONTEXT;

    public static int physicalWidthOr(int var0) {
        GuiRenderTarget var1 = (GuiRenderTarget) ACTIVE_CONTEXT.get();
        return var1 == null ? var0 : var1.physicalWidth();
    }

    public static int physicalHeightOr(int var0) {
        GuiRenderTarget var1 = (GuiRenderTarget) ACTIVE_CONTEXT.get();
        return var1 == null ? var0 : var1.physicalHeight();
    }

    private GuiRenderTargets() {}

    public static int guiScaleOr(int var0) {
        GuiRenderTarget var1 = (GuiRenderTarget) ACTIVE_CONTEXT.get();
        return var1 == null ? var0 : var1.guiScale();
    }

    public static void renderInto(Framebuffer var0, int var1, int var2, int var3, Runnable var4) {
        if (var0 != null && var4 != null && var1 > 0 && var2 > 0 && var3 > 0) {
            GuiRenderTarget var5 = (GuiRenderTarget) ACTIVE_CONTEXT.get();
            ACTIVE_CONTEXT.set(new GuiRenderTarget(var0, var1, var2, var3));

            try {
                var4.run();
            } finally {
                if (var5 == null) {
                    ACTIVE_CONTEXT.remove();
                } else {
                    ACTIVE_CONTEXT.set(var5);
                }
            }
        }
    }

    public static Framebuffer targetOr(Framebuffer var0) {
        GuiRenderTarget var1 = (GuiRenderTarget) ACTIVE_CONTEXT.get();
        return var1 == null ? var0 : var1.target();
    }

    static {
        ACTIVE_CONTEXT = new ThreadLocal();
    }
}
