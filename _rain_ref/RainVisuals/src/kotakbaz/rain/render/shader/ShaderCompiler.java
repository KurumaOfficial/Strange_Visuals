package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.exception.DuplicateUniformException;
import kotakbaz.rain.render.exception.MissingShaderLibraryException;
import kotakbaz.rain.render.exception.ProgramLinkException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.exception.ShaderCompileException;
import kotakbaz.rain.render.uniform.UniformType;

import kotlin.Pair;

import org.lwjgl.opengl.GL20;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class ShaderCompiler {
    private static final String includeLibOperator = "#include";
    private static final HashMap<String, GlShaderLibrary> libraries;

    public static void unregisterShaderLibraries(String... var0) {
        for (String var4 : var0) {
            libraries.remove(var4);
        }
    }

    private static void bindAttributes(int var0, String[] var1) {
        for (int var2 = 0; var2 < var1.length; var2++) {
            GL20.glBindAttribLocation(var0, var2, var1[var2]);
        }
    }

    private static void bindKnownAttributeLocations(int var0, String var1) {
        if ("blurred-polygon".equals(var1) || "emote-preview-sector".equals(var1)) {
            bindAttributes(var0, new String[] {"Position", "UV0", "Color"});
        } else if ("font".equals(var1)) {
            bindAttributes(
                    var0,
                    new String[] {
                        "Position", "UV0", "Color", "Style0", "OutlineColor0", "Fade0", "Scissor0"
                    });
        } else if ("advanced-rect".equals(var1)) {
            bindAttributes(
                    var0,
                    new String[] {
                        "Position",
                        "TopRightColor0",
                        "TopLeftColor0",
                        "BottomRightColor0",
                        "BottomLeftColor0",
                        "UV0",
                        "Size0",
                        "Radius0",
                        "Mix0",
                        "Alpha0",
                        "Mode0",
                        "BorderWidth0",
                        "BorderColor0",
                        "Type0",
                        "Scissor0"
                    });
        } else {
            if ("downscale".equals(var1) || "upscale".equals(var1)) {
                bindAttributes(var0, new String[] {"Position"});
            }
        }
    }

    public static GlShaderLibrary getShaderLibrary(String var0) {
        GlShaderLibrary var1 = (GlShaderLibrary) libraries.get(var0);
        if (var1 == null) {
            RenderErrorPrinter.printAndExit(new MissingShaderLibraryException(var0));
        }

        return var1;
    }

    public static GlProgram compileProgram(
            String var0,
            List<GlShader> var1,
            ProgramSnippet[] var2,
            HashMap<String, UniformType<?>> var3) {
        int var4 = GL20.glCreateProgram();
        HashMap var5 = new HashMap(var3);

        try {
            for (GlShader var7 : var1) {
                GL20.glAttachShader(var4, var7.getId());
                var7.getExtraUniforms()
                        .forEach(
                                (var1x, var2x) -> {
                                    if (var5.containsKey(var1x)) {
                                        RenderErrorPrinter.printAndExit(
                                                new DuplicateUniformException(var1x));
                                    }

                                    var5.put(var1x, var2x);
                                });
            }

            bindKnownAttributeLocations(var4, var0);
            GL20.glLinkProgram(var4);
            GlProgram var12 = new GlProgram(var0, var4, new HashSet(Arrays.asList(var2)), var5);
            CompileResult var13 = var12.getCompileResult();
            if (var13.isFailure()) {
                var12.close();
                RenderErrorPrinter.printAndExit(new ProgramLinkException(var0, var13.message()));
            }

            return var12;
        } finally {
            var1.forEach(GlShader::close);
        }
    }

    public static void registerShaderLibraries(GlShaderLibrary... var0) {
        for (GlShaderLibrary var4 : var0) {
            libraries.put(var4.libraryEntry().name(), var4);
        }
    }

    public static void unregisterShaderLibraries(GlShaderLibrary... var0) {
        for (GlShaderLibrary var4 : var0) {
            libraries.remove(var4.libraryEntry().name());
        }
    }

    public static Pair<String, HashMap<String, UniformType<?>>> includeShaderLibraries(
            String var0) {
        HashMap var1 = new HashMap();
        boolean var2 = false;
        boolean var3 = false;
        StringBuilder var4 = new StringBuilder();
        int var5 = 0;

        while (var5 < var0.length()) {
            char var6 = var0.charAt(var5);
            var5++;
            if (var6 == '#') {
                var4 = new StringBuilder("#");
                var2 = true;
            } else if (var6 == '<' && var2) {
                var2 = false;
                if (var4.toString().equals("#include")) {
                    var3 = true;
                }

                var4 = new StringBuilder();
            } else if (var6 == '>' && var3) {
                var3 = false;
                GlShaderLibrary var7 = getShaderLibrary(var4.toString());
                var7.uniforms()
                        .forEach(
                                (var1x, var2x) -> {
                                    if (var1.containsKey(var1x)) {
                                        RenderErrorPrinter.printAndExit(
                                                new DuplicateUniformException(var1x));
                                    }

                                    var1.put(var1x, var2x);
                                });
                var0 =
                        var0.replace(
                                "#include".concat("<").concat(var4.toString()).concat(">"),
                                var7.libraryEntry().content());
                var5 -= "#".concat("#include").concat("<").concat(var4.toString()).length();
                var4 = new StringBuilder();
            } else {
                var4.append(var6);
            }
        }

        return new Pair(var0, var1);
    }

    public static GlShader compileShader(ShaderSource var0, GlShaderType var1) {
        Pair var2 = includeShaderLibraries(var0.content());
        int var3 = GL20.glCreateShader(var1.glId);
        GL20.glShaderSource(var3, (CharSequence) var2.getFirst());
        GL20.glCompileShader(var3);
        GlShader var4 =
                new GlShader(
                        var0.name(),
                        (String) var2.getFirst(),
                        var3,
                        (HashMap) var2.getSecond(),
                        var1);
        CompileResult var5 = var4.getCompileResult();
        if (var5.isFailure()) {
            RenderErrorPrinter.printAndExit(
                    new ShaderCompileException(var0.name(), var5.message()));
        }

        return var4;
    }

    static {
        libraries = new HashMap();
    }
}
