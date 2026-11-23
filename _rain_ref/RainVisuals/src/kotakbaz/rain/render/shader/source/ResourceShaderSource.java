package kotakbaz.rain.render.shader.source;

import kotakbaz.rain.render.shader.ShaderSourceLoader;
import kotakbaz.rain.render.shader.ShaderSources;

import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class ResourceShaderSource extends ShaderSourceLoader<String> {
    @Override
    public String getContent(String string) throws Exception {
        InputStream inputStream = ShaderSources.class.getClassLoader().getResourceAsStream(string);
        String string2 = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
        inputStream.close();
        return string2;
    }

    public ResourceShaderSource() {
        super();
    }
}
