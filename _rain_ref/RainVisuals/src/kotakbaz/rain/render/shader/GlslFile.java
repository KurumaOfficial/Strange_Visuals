package kotakbaz.rain.render.shader;

import kotakbaz.rain.util.io.ResourcePathMode;

public class GlslFile {
    private final String path;
    private final ResourcePathMode pathMode;

    public ResourcePathMode getPathMode() {
        return this.pathMode;
    }

    public String getPath() {
        return this.path;
    }

    public GlslFile(String var1, ResourcePathMode var2) {
        this.path = var1;
        this.pathMode = var2;
    }
}
