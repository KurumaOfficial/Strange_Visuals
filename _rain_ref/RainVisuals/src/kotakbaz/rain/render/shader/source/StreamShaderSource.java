package kotakbaz.rain.render.shader.source;

import kotakbaz.rain.render.shader.ShaderSourceLoader;

import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class StreamShaderSource extends ShaderSourceLoader<InputStream> {
    public StreamShaderSource() {
        super();
    }

    @Override
    public String getContent(InputStream inputStream) throws Exception {
        String string = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
        inputStream.close();
        return string;
    }
}
