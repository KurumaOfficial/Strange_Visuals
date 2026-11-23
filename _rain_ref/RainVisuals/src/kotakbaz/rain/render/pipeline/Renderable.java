package kotakbaz.rain.render.pipeline;

import kotakbaz.rain.client.ClientConstants;
import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;
import kotakbaz.rain.render.shader.GlProgram;
import kotakbaz.rain.render.shader.GlProgramBuilder;
import kotakbaz.rain.render.shader.GlShaderType;
import kotakbaz.rain.render.shader.ProgramSnippet;
import kotakbaz.rain.render.shader.ShaderSources;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Renderable {
    @NotNull private static final String SHADER_INCLUDE_PATH;
    @NotNull private static final String SHADER_PATH;
    @Nullable private GlProgram glProgram;
    @NotNull private static final String SHADER_CORE_PATH;
    @NotNull public static final RenderableCompanion Companion;

    public boolean isBatchCompatible(@Nullable Object object, @Nullable Object object2) {
        return Intrinsics.areEqual(object, object2);
    }

    public static final /* synthetic */ String access$getSHADER_PATH$cp() {
        return SHADER_PATH;
    }

    public static final /* synthetic */ String access$getSHADER_INCLUDE_PATH$cp() {
        return SHADER_INCLUDE_PATH;
    }

    @NotNull
    public final GlProgramBuilder<?> createShaderBuilder(
            @Nullable String string, @Nullable String string2, @Nullable String string3) {
        ProgramSnippet[] programSnippetArray = new ProgramSnippet[1];
        programSnippetArray[0] = ChromaRenderer.matrixSnippet;
        GlProgramBuilder<String> glProgramBuilder =
                ShaderSources.IN_JAR
                        .createProgramBuilder(programSnippetArray)
                        .name(string)
                        .shader(
                                ShaderSources.IN_JAR.createGlslFileEntry(
                                        string + "-vertex", SHADER_CORE_PATH + string3 + ".vsh"),
                                GlShaderType.Vertex)
                        .shader(
                                ShaderSources.IN_JAR.createGlslFileEntry(
                                        string + "-fragment", SHADER_CORE_PATH + string2 + ".fsh"),
                                GlShaderType.Fragment);
        Intrinsics.checkNotNullExpressionValue(glProgramBuilder, "shader(...)");
        return glProgramBuilder;
    }

    @Nullable
    public abstract MeshVertexFormat vertexFormat();

    public final void setGlProgram(@Nullable GlProgram glProgramValue2) {
        this.glProgram = glProgramValue2;
    }

    public Renderable() {
        super();
    }

    @NotNull
    public abstract String shader();

    public boolean canBatchWith(@NotNull Renderable renderable) {
        Intrinsics.checkNotNullParameter(renderable, "other");
        return this == renderable;
    }

    public void renderBatch(@Nullable IMesh iMesh, @Nullable Object object) {
        this.setGlobalProgram(this.glProgram);
        this.initMatrix();
        ChromaRenderer.draw(iMesh);
    }

    @Nullable
    public final GlProgram getGlProgram() {
        return this.glProgram;
    }

    static {
        Companion = new RenderableCompanion(null);
        SHADER_PATH = "assets/" + ClientConstants.getCLIENT_ID() + "/shaders/";
        SHADER_CORE_PATH = SHADER_PATH + "core/";
        SHADER_INCLUDE_PATH = SHADER_PATH + "include/";
    }

    public final void initMatrix() {
        ChromaRenderer.initMatrix();
    }

    @NotNull
    public abstract String name();

    @Nullable
    public abstract PrimitiveDrawMode drawMode();

    public final void setGlobalProgram(@Nullable GlProgram glProgramValue2) {
        ChromaRenderer.setGlobalProgram(glProgramValue2);
    }

    public abstract void load();

    public static final /* synthetic */ String access$getSHADER_CORE_PATH$cp() {
        return SHADER_CORE_PATH;
    }
}
