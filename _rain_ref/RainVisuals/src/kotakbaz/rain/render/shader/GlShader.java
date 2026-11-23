package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.uniform.UniformType;

import org.apache.commons.lang3.StringUtils;
import org.lwjgl.opengl.GL20;

import java.io.Closeable;
import java.util.HashMap;

public class GlShader implements Closeable, CompilationResultProvider {
    private final String name;
    private final String content;
    private final int id;
    private final HashMap<String, UniformType<?>> extraUniforms;
    private final GlShaderType shaderType;

    public String getContent() {
        return this.content;
    }

    public void close() {
        GL20.glDeleteShader(this.getId());
        this.extraUniforms.clear();
    }

    public GlShader(
            String var1,
            String var2,
            int var3,
            HashMap<String, UniformType<?>> var4,
            GlShaderType var5) {
        this.name = var1;
        this.content = var2;
        this.id = var3;
        this.extraUniforms = var4;
        this.shaderType = var5;
    }

    public GlShaderType getShaderType() {
        return this.shaderType;
    }

    public CompileResult getCompileResult() {
        CompileStatus var1 = CompileStatus.fromStatusId(GL20.glGetShaderi(this.getId(), 35713));
        return new CompileResult(
                var1,
                var1 == CompileStatus.FAILURE
                        ? StringUtils.trim(GL20.glGetShaderInfoLog(this.getId()))
                        : "");
    }

    public HashMap<String, UniformType<?>> getExtraUniforms() {
        return this.extraUniforms;
    }

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }
}
