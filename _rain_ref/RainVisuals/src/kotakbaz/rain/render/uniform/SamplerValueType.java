package kotakbaz.rain.render.uniform;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.texture.GlTextureHandle;

import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;

import org.lwjgl.opengl.GL11;

import java.util.function.BiConsumer;

public record SamplerValueType<T>(BiConsumer<SamplerUniform, T> uploadConsumer) {
    public static final SamplerValueType<Integer> TEXTURE_ID =
            new SamplerValueType<>(
                    (var0, var1) -> {
                        GlStateManager._activeTexture(33984 + var0.getSamplerId());
                        GlStateManager._bindTexture(var1);
                    });
    public static final SamplerValueType<GlTextureView> GL_TEXTURE_VIEW =
            new SamplerValueType<>(
                    (var0, var1) -> {
                        GlStateManager._activeTexture(33984 + var0.getSamplerId());
                        GlTexture var2 = var1.texture();
                        char var3;
                        if ((var2.usage() & 16) != 0) {
                            var3 = '蔓';
                            GL11.glBindTexture(34067, var2.getGlId());
                        } else {
                            var3 = 3553;
                            GlStateManager._bindTexture(var2.getGlId());
                        }

                        GlStateManager._texParameter(var3, 33084, var1.baseMipLevel());
                        GlStateManager._texParameter(
                                var3, 33085, var1.baseMipLevel() + var1.mipLevels() - 1);
                    });
    public static final SamplerValueType<GlTextureHandle> GL_TEX =
            new SamplerValueType<>(
                    (var0, var1) -> {
                        GlStateManager._activeTexture(33984 + var0.getSamplerId());
                        GlStateManager._bindTexture(var1.getTexId());
                    });
    public static final SamplerValueType<GlTexture> GL_TEXTURE =
            new SamplerValueType<>(
                    (var0, var1) -> {
                        GlStateManager._activeTexture(33984 + var0.getSamplerId());
                        if ((var1.usage() & 16) != 0) {
                            char var2 = '蔓';
                            GL11.glBindTexture(var2, var1.getGlId());
                        } else {
                            GlStateManager._bindTexture(var1.getGlId());
                        }
                    });
}
