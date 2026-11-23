package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.buffer.BufferTarget;
import kotakbaz.rain.render.buffer.GlBuffer;
import kotakbaz.rain.render.exception.BufferTargetException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;

import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

import java.util.Locale;

public class VertexFormatUploaders {
    private static final VertexFormatUploader formatUploader;

    private static VertexFormatUploader createFormatUploader() {
        String var0 = String.valueOf(GL11.glGetString(7936));
        String var1 = String.valueOf(GL11.glGetString(7937));
        boolean var2 = containsAmdMarker(var0) || containsAmdMarker(var1);
        if (!var2 && GL.getCapabilities().GL_ARB_vertex_attrib_binding) {
            ChromaRenderer.getLogger()
                    .info("Using ARB vertex format uploader. vendor={}, renderer={}", var0, var1);
            return new LegacyVertexFormatUploader();
        } else {
            ChromaRenderer.getLogger()
                    .info(
                            "Using default vertex format uploader. vendor={}, renderer={}, arbAttribBinding={}",
                            new Object[] {
                                var0, var1, GL.getCapabilities().GL_ARB_vertex_attrib_binding
                            });
            return new BindingVertexFormatUploader();
        }
    }

    public static void uploadFormatToBuffer(GlBuffer var0, MeshVertexFormat var1) {
        if (var0.getTarget() != BufferTarget.ARRAY_BUFFER) {
            RenderErrorPrinter.printAndExit(
                    new BufferTargetException(
                            var0.getTarget().glId, BufferTarget.ARRAY_BUFFER.glId));
        }

        formatUploader.applyFormatToBuffer(var0, var1);
    }

    private static boolean containsToken(String var0, String var1) {
        for (int var2 = var0.indexOf(var1); var2 >= 0; var2 = var0.indexOf(var1, var2 + 1)) {
            int var3 = var2 + var1.length();
            boolean var4 = var2 == 0 || !Character.isLetterOrDigit(var0.charAt(var2 + -1));
            boolean var5 = var3 >= var0.length() || !Character.isLetterOrDigit(var0.charAt(var3));
            if (var4 && var5) {
                return true;
            }
        }

        return false;
    }

    private static boolean containsAmdMarker(String var0) {
        if (var0 == null) {
            return false;
        }

        String var1 = var0.toLowerCase(Locale.ROOT);
        return var1.contains("advanced micro devices")
                || containsToken(var1, "amd")
                || containsToken(var1, "ati")
                || var1.contains("radeon");
    }

    static {
        formatUploader = createFormatUploader();
    }
}
