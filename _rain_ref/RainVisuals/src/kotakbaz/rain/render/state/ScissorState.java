package kotakbaz.rain.render.state;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.util.MinecraftAccess;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class ScissorState {
    @NotNull private static final Vector3f START_POS;
    @NotNull private static final Vector3f END_POS;
    @NotNull private static final Vector4f CACHE_SCISSOR;
    @NotNull private static final Vector4f NO_SCISSOR;
    @NotNull public static final ScissorState INSTANCE;

    private ScissorState() {}

    public final void start(float var1, float var2, float var3, float var4) {
        START_POS.set(var1, var2, 0.0F);
        END_POS.set(var1 + var3, var2 + var4, 0.0F);
        RenderMatrices.INSTANCE.transformPosition(START_POS);
        RenderMatrices.INSTANCE.transformPosition(END_POS);
        float var5 = Math.min(START_POS.x, END_POS.x);
        float var6 = Math.min(START_POS.y, END_POS.y);
        float var7 = Math.abs(END_POS.x - START_POS.x);
        float var8 = Math.abs(END_POS.y - START_POS.y);
        ChromaRenderer.scissorStack.push(new ScissorRect(var5, var6, var7, var8));
    }

    public final void end() {
        ChromaRenderer.scissorStack.pop();
    }

    @NotNull
    public final Vector4f getCurrentScissorValues() {
        if (ChromaRenderer.scissorStack.current == null) {
            return NO_SCISSOR;
        }

        ScissorRect var1 = ChromaRenderer.scissorStack.current;
        float var2 = MinecraftAccess.getMc().getWindow().getScaleFactor();
        float var3 = MinecraftAccess.getMc().getWindow().getFramebufferHeight();
        float var4 = var1.x() * var2;
        float var5 = var1.y() * var2;
        float var6 = var1.width() * var2;
        float var7 = var1.height() * var2;
        float var8 = var3 - (var5 + var7);
        float var9 = var3 - var5;
        float var10 = var4;
        float var11 = var4 + var6;
        CACHE_SCISSOR.set(var10, var8, var11, var9);
        return CACHE_SCISSOR;
    }

    static {
        INSTANCE = new ScissorState();
        NO_SCISSOR = new Vector4f(-100000.0F, -100000.0F, 100000.0F, 100000.0F);
        CACHE_SCISSOR = new Vector4f(-1.0F);
        START_POS = new Vector3f();
        END_POS = new Vector3f();
    }
}
