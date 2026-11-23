package kotakbaz.rain.render.mesh;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.buffer.GlBuffer;

import org.lwjgl.opengl.GL30;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class BindingVertexFormatUploader extends VertexFormatUploader {
    public void applyFormatToBuffer(GlBuffer var1, MeshVertexFormat var2) {
        VertexFormatCache var3 = var2.getVertexFormatBuffer();
        if (var3 == null) {
            var3 = this.createVertexFormatBuffer(var2);
            var2.setVertexFormatBuffer(var3);
        }

        GlStateManager._glBindVertexArray(var3.glId());
        GlBuffer var4 = (GlBuffer) var3.buffer().get();
        if (var4 != var1) {
            var1.bind();
            this.setupBuffer(var2, var4 == null);
            var3.buffer().set(var1);
        }
    }

    public VertexFormatCache createVertexFormatBuffer(MeshVertexFormat var1) {
        int var2 = GL30.glGenVertexArrays();
        GlStateManager._glBindVertexArray(var2);
        return new VertexFormatCache(var2, var1, new AtomicReference());
    }

    private void setupBuffer(MeshVertexFormat var1, boolean var2) {
        int var3 = var1.getVertexSize();
        List var4 = var1.getVertexElements();

        for (int var5 = 0; var5 < var4.size(); var5++) {
            VertexElement var6 = (VertexElement) var4.get(var5);
            if (var2) {
                GL30.glEnableVertexAttribArray(var5);
            }

            if (var6.getType().glId() == 5126) {
                GL30.glVertexAttribPointer(
                        var5,
                        var6.getCount(),
                        var6.getType().glId(),
                        false,
                        var3,
                        var1.getElementOffset(var6));
            } else {
                GL30.glVertexAttribIPointer(
                        var5,
                        var6.getCount(),
                        var6.getType().glId(),
                        var3,
                        var1.getElementOffset(var6));
            }
        }
    }
}
