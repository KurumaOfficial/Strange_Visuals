package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.AutoIndexBuffer;
import kotakbaz.rain.render.buffer.BufferTarget;
import kotakbaz.rain.render.buffer.GlBuffer;
import kotakbaz.rain.render.exception.BufferTargetException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;

import net.minecraft.client.render.BuiltBuffer;

import org.lwjgl.opengl.GL11;

import java.util.function.BiConsumer;

public final class Meshes {
    public static final BiConsumer<IMesh, Boolean> CUSTOM_BUFFER;
    public static final BiConsumer<BuiltBuffer, Boolean> MINECRAFT_BUFFER;

    private static void drawIndexed(int var0, int var1, int var2) {
        GL11.glDrawElements(var1, var0, var2, 0L);
    }

    static {
        MINECRAFT_BUFFER =
                (var0, var1) -> {
                    if (var1) {
                        var0.close();
                    }
                };
        CUSTOM_BUFFER =
                (var0, var1) -> {
                    int var2 = var0.getIndexCount();
                    int var3 = var0.getVertexCount();
                    PrimitiveDrawMode var4 = var0.getDrawMode();
                    if (var3 > 0) {
                        VertexFormatUploaders.uploadFormatToBuffer(
                                var0.getVertexBuffer(), var0.getVertexFormat());
                        if (var4.useIndexBuffer()) {
                            AutoIndexBuffer var5 = var0.getDrawMode().indexBufferGenerator();
                            GlBuffer var6 = var0.getIndexBuffer();
                            if (var6.getTarget() != BufferTarget.ELEMENT_ARRAY_BUFFER) {
                                RenderErrorPrinter.printAndExit(
                                        new BufferTargetException(
                                                var6.getTarget().glId,
                                                BufferTarget.ELEMENT_ARRAY_BUFFER.glId));
                            }

                            var6.bind();
                            GL11.glDrawElements(var4.glId(), var2, var5.getIndexType().glId, 0L);
                        } else {
                            GL11.glDrawArrays(var4.glId(), 0, var3);
                        }
                    }

                    if (var1) {
                        var0.close();
                    }
                };
    }
}
