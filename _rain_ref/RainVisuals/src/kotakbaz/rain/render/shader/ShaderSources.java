package kotakbaz.rain.render.shader;

import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public final class ShaderSources {
    public static final ShaderSourceLoader<InputStream> INPUT_STREAM;
    public static final ShaderSourceLoader<URI> URI;
    public static final ShaderSourceLoader<String> IN_JAR;

    static {
        IN_JAR =
                new ShaderSourceLoader<String>() {
                    public String getContent(String var1) throws Exception {
                        InputStream var2 =
                                ShaderSources.class.getClassLoader().getResourceAsStream(var1);
                        String var3 = IOUtils.toString(var2, StandardCharsets.UTF_8);
                        var2.close();
                        return var3;
                    }
                };
        INPUT_STREAM =
                new ShaderSourceLoader<InputStream>() {
                    public String getContent(InputStream var1) throws Exception {
                        String var2 = IOUtils.toString(var1, StandardCharsets.UTF_8);
                        var1.close();
                        return var2;
                    }
                };
        URI =
                new ShaderSourceLoader<URI>() {
                    public String getContent(URI var1) throws Exception {
                        InputStream var2 = var1.toURL().openStream();
                        String var3 = IOUtils.toString(var1, StandardCharsets.UTF_8);
                        var2.close();
                        return var3;
                    }
                };
    }
}
