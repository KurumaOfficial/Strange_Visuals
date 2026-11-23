package kotakbaz.rain.render.texture;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryUtil;

import java.util.Random;

public class RainGlTexture implements GlTextureHandle {
    protected TextureWrapping wrapping;
    protected final String name;
    protected TextureFiltering filtering;
    protected TextureColorMode colorMode;
    protected int width;
    protected int texId;
    protected int height;

    private RainGlTexture create(TexturePixels var1) {
        TextureOperations var2 = GlTextureRegistry.getGlController();
        var2.run(
                () -> {
                    this.texId = var2.genTexId();
                    long var3 = MemoryUtil.memAddress(var1.getPixels());
                    this.width = var1.getWidth();
                    this.height = var1.getHeight();
                    var2.bindTexture(this.texId);
                    this.applyFiltering(var2, var1.getFiltering());
                    this.applyWrapping(var2, var1.getWrapping());
                    this.colorMode = var1.getColorMode();
                    var2.texImage2D(
                            3553,
                            0,
                            var1.getColorMode().glId,
                            this.width,
                            this.height,
                            0,
                            var1.getColorMode().glId,
                            5121,
                            null);
                    var2.pixelStore(3314, 0);
                    var2.pixelStore(3316, 0);
                    var2.pixelStore(3315, 0);
                    var2.pixelStore(3317, 4);
                    var2.texSubImage2D(
                            3553,
                            0,
                            0,
                            0,
                            this.width,
                            this.height,
                            var1.getColorMode().glId,
                            5121,
                            var3);
                    if (this.filtering.mipmapped) {
                        TextureUploader.upload(
                                var2, var1.getPixels(), this.width, this.height, this.colorMode);
                    }

                    var2.bindTexture(0);
                    if (var1.isUsingStb()) {
                        STBImage.nstbi_image_free(var3);
                    } else {
                        MemoryUtil.memFree(var1.getPixels());
                    }
                });
        return this;
    }

    private void applyWrapping(TextureOperations var1, TextureWrapping var2) {
        var1.texParameter(3553, 10242, var2.id);
        var1.texParameter(3553, 10243, var2.id);
        this.wrapping = var2;
    }

    public void bind() {
        GlTextureRegistry.getGlController().bindTexture(this.getTexId());
    }

    private void applyFiltering(TextureOperations var1, TextureFiltering var2) {
        int var3 =
                var2.mipmapped
                        ? 31 - Integer.numberOfLeadingZeros(Math.max(this.width, this.height))
                        : 0;
        var1.texParameter(3553, 33084, 0);
        var1.texParameter(3553, 33085, var3);
        var1.texParameter(3553, 33082, 0.0F);
        var1.texParameter(3553, 33083, var3);
        var1.texParameter(3553, 34049, var2.mipmapped ? -0.35F : 0.0F);
        var1.texParameter(3553, 10240, var2.magFilter);
        var1.texParameter(3553, 10241, var2.minFilter);
        this.filtering = var2;
    }

    public RainGlTexture subTexture(float var1, float var2, float var3, float var4) {
        TextureOperations var5 = GlTextureRegistry.getGlController();
        RainGlTexture var6 =
                new RainGlTexture(
                        this.name.concat(String.format("_sub_%s", new Random().nextInt())));
        var5.run(
                () -> {
                    var6.texId = var5.genTexId();
                    int var7 = GL30.glGenFramebuffers();
                    GL30.glBindFramebuffer(36160, var7);
                    GL30.glFramebufferTexture2D(36160, 36064, 3553, this.texId, 0);
                    if (GL30.glCheckFramebufferStatus(36160) != 36053) {
                        throw new RuntimeException(
                                String.format(
                                        "An error occurred while creating FrameBuffer for subtexture '%s'.",
                                        var6.getName()));
                    }

                    var6.width = (int) ((var3 - var1) * this.width);
                    var6.height = (int) ((var4 - var2) * this.height);
                    var5.bindTexture(var6.texId);
                    var6.applyFiltering(var5, this.filtering);
                    var6.applyWrapping(var5, this.wrapping);
                    var6.colorMode = this.colorMode;
                    var5.texImage2D(
                            3553,
                            0,
                            var6.colorMode.glId,
                            var6.width,
                            var6.height,
                            0,
                            var6.colorMode.glId,
                            5121,
                            null);
                    var5.pixelStore(3314, 0);
                    var5.pixelStore(3316, 0);
                    var5.pixelStore(3315, 0);
                    var5.pixelStore(3317, 4);
                    GL11.glCopyTexSubImage2D(
                            3553,
                            0,
                            0,
                            0,
                            (int) (var1 * this.width),
                            (int) (var2 * this.height),
                            var6.width,
                            var6.height);
                    if (var6.filtering.mipmapped) {
                        var5.generateMipmap(3553);
                    }

                    var5.bindTexture(0);
                    GL30.glBindFramebuffer(36160, 0);
                    GL30.glDeleteFramebuffers(var7);
                });
        return var6;
    }

    protected RainGlTexture(String var1) {
        this.name = var1;
        GlTextureRegistry.addTexture(this);
    }

    public int getHeight() {
        return this.height;
    }

    public String getName() {
        return this.name;
    }

    public int getTexId() {
        return this.texId;
    }

    public void unBind() {
        GlTextureRegistry.getGlController().bindTexture(0);
    }

    public void delete() {
        GlTextureRegistry.getGlController().deleteTexture(this.texId);
        GlTextureRegistry.removeTexture(this);
    }

    public int getWidth() {
        return this.width;
    }

    public static RainGlTexture of(String var0, TexturePixels var1) {
        return new RainGlTexture(var0).create(var1);
    }
}
