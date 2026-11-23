package kotakbaz.rain.render.texture;

import com.mojang.blaze3d.opengl.GlStateManager;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import java.nio.ByteBuffer;

public class GlTextureOperations implements TextureOperations {
    public static final int GL_RGBA = 6408;
    public static final int GL_RGB = 6407;

    public void bindTexture(int var1) {
        GlStateManager._bindTexture(var1);
    }

    public void generateMipmap(int var1) {
        GL30.glGenerateMipmap(var1);
    }

    public void run(Runnable var1) {
        var1.run();
    }

    public void texParameter(int var1, int var2, float var3) {
        GL11.glTexParameterf(var1, var2, var3);
    }

    public void pixelStore(int var1, int var2) {
        GlStateManager._pixelStore(var1, var2);
    }

    public void deleteTexture(int var1) {
        GlStateManager._deleteTexture(var1);
    }

    public int genTexId() {
        return GlStateManager._genTexture();
    }

    public void texParameter(int var1, int var2, int var3) {
        GlStateManager._texParameter(var1, var2, var3);
    }

    public void texSubImage2D(
            int var1,
            int var2,
            int var3,
            int var4,
            int var5,
            int var6,
            int var7,
            int var8,
            long var9) {
        GL11.glTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, var8, var9);
    }

    public void texImage2D(
            int var1,
            int var2,
            int var3,
            int var4,
            int var5,
            int var6,
            int var7,
            int var8,
            ByteBuffer var9) {
        GlStateManager._texImage2D(var1, var2, var3, var4, var5, var6, var7, var8, var9);
    }
}
