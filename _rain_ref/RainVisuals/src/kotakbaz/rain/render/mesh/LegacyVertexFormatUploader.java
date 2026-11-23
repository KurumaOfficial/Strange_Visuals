package kotakbaz.rain.render.mesh;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.buffer.GlBuffer;

import org.lwjgl.opengl.ARBVertexAttribBinding;
import org.lwjgl.opengl.GL30;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class LegacyVertexFormatUploader extends VertexFormatUploader {
    private final boolean applyMesaWorkaround;

    protected LegacyVertexFormatUploader() {
        if ("Mesa".equals(GL30.glGetString(7936))) {
            String var1 = GL30.glGetString(7938);
            this.applyMesaWorkaround =
                    var1.contains("25.0.0") || var1.contains("25.0.1") || var1.contains("25.0.2");
        } else {
            this.applyMesaWorkaround = false;
        }
    }

    public void applyFormatToBuffer(GlBuffer var1, MeshVertexFormat var2) {
        VertexFormatCache var3 = var2.getVertexFormatBuffer();
        if (var3 == null) {
            var3 = this.createVertexFormatBuffer(var2);
            var2.setVertexFormatBuffer(var3);
        }

        GlStateManager._glBindVertexArray(var3.glId());
        if (var3.buffer().get() != var1) {
            if (this.applyMesaWorkaround
                    && var3.buffer().get() != null
                    && ((GlBuffer) var3.buffer().get()).getId() == var1.getId()) {
                ARBVertexAttribBinding.glBindVertexBuffer(0, 0, 0L, 0);
            }

            ARBVertexAttribBinding.glBindVertexBuffer(0, var1.getId(), 0L, var2.getVertexSize());
            var3.buffer().set(var1);
        }
    }

    public VertexFormatCache createVertexFormatBuffer(MeshVertexFormat var1) {
        int var2 = GL30.glGenVertexArrays();
        GlStateManager._glBindVertexArray(var2);
        List var3 = var1.getVertexElements();

        for (int var4 = 0; var4 < var3.size(); var4++) {
            VertexElement var5 = (VertexElement) var3.get(var4);
            GL30.glEnableVertexAttribArray(var4);
            if (var5.getType().glId() == 5126) {
                ARBVertexAttribBinding.glVertexAttribFormat(
                        var4,
                        var5.getCount(),
                        var5.getType().glId(),
                        false,
                        var1.getElementOffset(var5));
            } else {
                ARBVertexAttribBinding.glVertexAttribIFormat(
                        var4, var5.getCount(), var5.getType().glId(), var1.getElementOffset(var5));
            }

            ARBVertexAttribBinding.glVertexAttribBinding(var4, 0);
        }

        return new VertexFormatCache(var2, var1, new AtomicReference());
    }
}
