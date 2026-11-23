package kotakbaz.rain.render.shader;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.exception.MissingUniformException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.state.BindableResource;
import kotakbaz.rain.render.uniform.BufferUniform;
import kotakbaz.rain.render.uniform.SamplerUniform;
import kotakbaz.rain.render.uniform.UniformBuffer;
import kotakbaz.rain.render.uniform.UniformType;

import org.apache.commons.lang3.StringUtils;
import org.lwjgl.opengl.GL20;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class GlProgram implements BindableResource, CompilationResultProvider, Closeable {
    public static GlProgram ACTIVE_PROGRAM;
    private final List<SamplerUniform> samplers;
    private int samplersAmount = 0;
    private final HashMap<String, UniformBuffer> uniformsByName = new HashMap();
    private final HashSet<ProgramSnippet> snippets;
    private final String name;
    private int buffersIndexAmount = 0;
    private final List<UniformBuffer> updatedUniforms;
    private final int id;

    public HashSet<ProgramSnippet> getSnippets() {
        return this.snippets;
    }

    public <T extends UniformBuffer> T getUniform(String string, UniformType<T> uniformType) {
        T t = this.getUniformNullable(string, uniformType);
        if (t == null) {
            RenderErrorPrinter.printAndExit(new MissingUniformException(string, this.name));
        }
        return t;
    }

    public void consumerIfSamplerPresent(int n, Consumer<SamplerUniform> consumer) {
        SamplerUniform samplerUniform = this.getSamplerNullable(n);
        if (samplerUniform != null) {
            consumer.accept(samplerUniform);
        }
    }

    public void setSamplersAmount(int n) {
        this.samplersAmount = n;
    }

    public SamplerUniform getSamplerNullable(int n) {
        return this.samplers.get(n);
    }

    @Override
    public void unbind() {
        if (ACTIVE_PROGRAM == this) {
            GlStateManager._glUseProgram(0);
        }
        ACTIVE_PROGRAM = null;
    }

    @Override
    public void close() {
        this.uniformsByName.values().forEach(UniformBuffer::close);
        GL20.glDeleteProgram(this.getId());
        this.updatedUniforms.clear();
        this.uniformsByName.clear();
        this.samplers.clear();
    }

    @Override
    public CompileResult getCompileResult() {
        CompileStatus compileStatus =
                CompileStatus.fromStatusId(GL20.glGetProgrami(this.getId(), 35714));
        return new CompileResult(
                compileStatus,
                compileStatus == CompileStatus.FAILURE
                        ? StringUtils.trim(GL20.glGetProgramInfoLog(this.getId()))
                        : "");
    }

    public void addUpdatedUniform(UniformBuffer uniformBuffer) {
        this.updatedUniforms.add(uniformBuffer);
    }

    public GlProgram(
            String string,
            int n,
            HashSet<ProgramSnippet> hashSet,
            HashMap<String, UniformType<?>> hashMap) {
        super();
        this.samplers = new ArrayList<SamplerUniform>();
        this.updatedUniforms = new ArrayList<UniformBuffer>();
        this.name = string;
        this.id = n;
        this.snippets = hashSet;
        for (Map.Entry<String, UniformType<?>> entry : hashMap.entrySet()) {
            UniformBuffer uniformBuffer =
                    entry.getValue()
                            .uniformCreator()
                            .apply(
                                    entry.getKey(),
                                    GL20.glGetUniformLocation(this.id, entry.getKey()),
                                    this);
            if (uniformBuffer.getLocation() == -1 && !(uniformBuffer instanceof BufferUniform)) {
                RenderErrorPrinter.printAndExit(
                        new MissingUniformException(uniformBuffer.getName(), this.name));
            }
            this.uniformsByName.put(entry.getKey(), uniformBuffer);
            if (!(uniformBuffer instanceof SamplerUniform)) continue;
            SamplerUniform samplerUniform = (SamplerUniform) uniformBuffer;
            this.samplers.add(samplerUniform);
        }
    }

    public int getBuffersIndexAmount() {
        return this.buffersIndexAmount;
    }

    public String getName() {
        return this.name;
    }

    public int getSamplersAmount() {
        return this.samplersAmount;
    }

    public <T extends UniformBuffer> T getUniformNullable(
            String string, UniformType<T> uniformType) {
        return (T) this.uniformsByName.get(string);
    }

    @Override
    public void bind() {
        if (ACTIVE_PROGRAM != this) {
            GlStateManager._glUseProgram(this.getId());
            ACTIVE_PROGRAM = this;
        }
        if (!this.updatedUniforms.isEmpty()) {
            for (UniformBuffer uniformBuffer : this.updatedUniforms) {
                uniformBuffer.upload();
            }
            this.updatedUniforms.clear();
        }
    }

    public void setBuffersIndexAmount(int n) {
        this.buffersIndexAmount = n;
    }

    public <T extends UniformBuffer> void consumeIfUniformPresent(
            String string, UniformType<T> uniformType, Consumer<T> consumer) {
        T t = this.getUniformNullable(string, uniformType);
        if (t != null) {
            consumer.accept(t);
        }
    }

    public int getId() {
        return this.id;
    }

    public SamplerUniform getSampler(int n) {
        SamplerUniform samplerUniform = this.getSamplerNullable(n);
        if (samplerUniform == null) {
            RenderErrorPrinter.printAndExit(
                    new MissingUniformException("Sampler[" + n + "]", this.name));
        }
        return samplerUniform;
    }

    static {
        ACTIVE_PROGRAM = null;
    }
}
