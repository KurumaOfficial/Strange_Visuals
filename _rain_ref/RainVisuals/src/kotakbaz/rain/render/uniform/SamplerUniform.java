package kotakbaz.rain.render.uniform;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.state.TextureBindingState;
import kotakbaz.rain.render.texture.GlTextureHandle;

import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class SamplerUniform extends UniformBuffer {
    private final int samplerId;
    private byte valueType = 0;
    private Object customTexture;
    private static final byte GL_TEXTURE = 3;
    private static final byte CUSTOM = 5;
    private static final byte GL_TEX = 1;
    private GlTextureView glTextureView;
    private int textureId;
    private SamplerValueType<Object> customUploader;
    private GlTexture glTexture;
    private static final byte TEXTURE_ID = 4;
    private static final byte GL_TEXTURE_VIEW = 2;
    private static final byte NONE = 0;
    private GlTextureHandle glTex;

    public void set(int var1) {
        this.valueType = 4;
        this.textureId = var1;
        this.program.addUpdatedUniform(this);
    }

    public void set(GlTexture var1) {
        this.valueType = 3;
        this.glTexture = var1;
        this.program.addUpdatedUniform(this);
    }

    public int getSamplerId() {
        return this.samplerId;
    }

    public void set(GlTextureView var1) {
        this.valueType = 2;
        this.glTextureView = var1;
        this.program.addUpdatedUniform(this);
    }

    @Override
    public void upload() {
        if (this.valueType != 0) {
            GL20.glUniform1i(this.location, this.getSamplerId());
            TextureBindingState.useTextureFiltering(this.samplerId);
            switch (this.valueType) {
                case 1:
                    GlStateManager._activeTexture(33984 + this.samplerId);
                    GlStateManager._bindTexture(this.glTex.getTexId());
                    break;
                case 2:
                    GlStateManager._activeTexture(33984 + this.samplerId);
                    GlTexture var1 = this.glTextureView.texture();
                    char var2;
                    if ((var1.usage() & 16) != 0) {
                        var2 = '蔓';
                        GL11.glBindTexture(var2, var1.getGlId());
                    } else {
                        var2 = 3553;
                        GlStateManager._bindTexture(var1.getGlId());
                    }

                    GlStateManager._texParameter(var2, 33084, this.glTextureView.baseMipLevel());
                    GlStateManager._texParameter(
                            var2,
                            33085,
                            this.glTextureView.baseMipLevel() + this.glTextureView.mipLevels() - 1);
                    break;
                case 3:
                    GlStateManager._activeTexture(33984 + this.samplerId);
                    if ((this.glTexture.usage() & 16) != 0) {
                        GL11.glBindTexture(34067, this.glTexture.getGlId());
                    } else {
                        GlStateManager._bindTexture(this.glTexture.getGlId());
                    }
                    break;
                case 4:
                    GlStateManager._activeTexture(33984 + this.samplerId);
                    GlStateManager._bindTexture(this.textureId);
                    break;
                case 5:
                    if (this.customUploader != null) {
                        this.customUploader.uploadConsumer().accept(this, this.customTexture);
                    }
            }
        }
    }

    public void set(GlTextureHandle var1) {
        this.valueType = 1;
        this.glTex = var1;
        this.program.addUpdatedUniform(this);
    }

    private <T> void setUnchecked(SamplerValueType<T> var1, T var2) {
        this.valueType = 5;
        this.customUploader = (SamplerValueType) var1;
        this.customTexture = var2;
        this.program.addUpdatedUniform(this);
    }

    public <T> void set(SamplerValueType<T> var1, T var2) {
        this.setUnchecked(var1, var2);
    }

    public SamplerUniform(String var1, int var2, GlProgram var3) {
        super(var1, var2, var3);
        this.samplerId = var3.getSamplersAmount() + 1;
        var3.setSamplersAmount(this.samplerId);
    }
}
