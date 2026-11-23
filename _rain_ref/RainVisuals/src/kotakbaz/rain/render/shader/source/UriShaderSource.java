package kotakbaz.rain.render.shader.source;

import kotakbaz.rain.render.shader.ShaderSourceLoader;

import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class UriShaderSource extends ShaderSourceLoader<URI> {
    public UriShaderSource() {
        super();
    }

    @Override
    public String getContent(URI uRI) throws Exception {
        InputStream inputStream = uRI.toURL().openStream();
        String string = IOUtils.toString(uRI, StandardCharsets.UTF_8);
        inputStream.close();
        return string;
    }
}
